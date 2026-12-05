import json, subprocess, smtplib, ssl, sys, os, time, hashlib
import re
def guidance(summary):
 rules=[
 (80,r'(?:requested|asked for|demanded|requires?)\s+(?:(?:a|an|the|refundable|upfront|registration|security|advance)\s+){0,4}(?:payment|fee|deposit|transfer)\b','Payment request. Pause payment and verify the terms independently.'),
 (95,r'(?:requested|asked for|demanded)\s+(?:(?:your|the|an?|bank|account)\s+){0,3}(?:otp|pin|password|verification code)\b','Credential request. End contact and keep codes private.'),
 (90,r'(?:asked|instructed|told)\b.{0,24}\bto install\b.{0,20}(?:anydesk|remote access|teamviewer)','Remote access request. Decline installation and screen sharing.')]
 hits=[]
 for sentence in re.split(r'[.;!?]',summary.lower()):
  if re.search(r"\b(no|never|not|without|denied)\b|n't",sentence):continue
  hits.extend((n,msg) for n,pat,msg in rules if re.search(pat,sentence))
 headline=('HIGH CONCERN | Fraud signal score %d/100\n'%max(n for n,_ in hits)+'\n'.join(sorted({msg for _,msg in hits}))) if hits else 'UNVERIFIED | Fraud signal score unavailable. No scorable request identified.'
 return headline+'\nNext step: Find the organization independently and call its published number to confirm the specific request before acting.\nScore uses the highest matched English summary rule (payment 80, remote access 90, credentials 95). It can miss context and is not a probability.\n\n'
from pathlib import Path
from email.message import EmailMessage
os.chdir(Path(__file__).resolve().parent)
folder=Path('data/mail')
folder.mkdir(parents=True,exist_ok=True)
def sync():
 rows=json.loads(subprocess.check_output(['node','--env-file=.env','records.mjs'],timeout=90))
 pending={}
 for x in rows:
  v=x.get('agent_variables') or {}
  if not x.get('end_datetime'):continue
  summary=v.get('screening_summary') or v.get('call_summary') or ''
  if (x.get('num_messages') or 0)>1 and not summary:continue
  report='\n'.join(f'{k.replace("_"," ")}: {x.get(k)}' for k in ['start_datetime','connectivity_status','duration_in_seconds','num_messages','is_debug_call'])
  if (x.get('num_messages') or 0)<=1: report+='\nInsufficient conversation for assessment.'
  else:
   for k in ['call_summary','screening_summary','call_outcome']:
    report+='\n'+k.replace('_',' ')+': '+str(v.get(k) or 'Unavailable')
  report=guidance(str(summary) if (x.get('num_messages') or 0)>1 else '')+report
  path=folder/(hashlib.sha256(('final2'+str(x.get('interaction_id') or x['attempt_id'])).encode()).hexdigest()+'.txt')
  if path.with_suffix('.sent').exists():continue
  path.write_text(report,encoding='utf8')
  if not path.with_suffix('.sent').exists(): pending[path]=report
 if not pending:return 'up to date'
 m=EmailMessage()
 m['From']=os.environ['MAIL_FROM']
 m['To']=os.environ['MAIL_TO']
 m['Subject']=f"Arya's screening assistant | {len(pending)} call records"
 m.set_content('Provider summaries are unverified.\n\n'+'\n\n'.join(pending.values()))
 pw=next(line.split('=',1)[1] for line in Path('.env').read_text().splitlines() if line.startswith('MAIL_PASSWORD='))
 with smtplib.SMTP_SSL('smtp.gmail.com',465,timeout=12,context=ssl.create_default_context()) as smtp:
  smtp.login(str(m['From']),pw)
  smtp.send_message(m)
  for path in pending:path.with_suffix('.sent').touch()
 return f'accepted {len(pending)}'
while True:
 try: status=sync()
 except Exception as e: status=type(e).__name__
 (folder/'status.log').write_text(status)
 if '--watch' not in sys.argv: print(status);break
 if status=='SMTPAuthenticationError':break
 time.sleep(120)
