package in.fraudshield.mobile;
import android.app.*;
import android.app.role.RoleManager;
import android.os.*;
import android.content.*;
import android.content.pm.ResolveInfo;
import android.graphics.*;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.provider.Settings;
import android.view.*;
import android.widget.*;
import org.json.*;
import java.net.*;
import java.io.*;
import java.util.*;
import java.util.regex.*;
public class ShieldActivity extends Activity {
 static final String BASE="https://shera-glariest-bushily.ngrok-free.dev";
 static final int INK=0xff163d33, PAPER=0xfffafaf2;
 LinearLayout root,body; EditText input; TextView result; Button check; int page=0;
 final java.util.concurrent.ExecutorService executor=java.util.concurrent.Executors.newSingleThreadExecutor();
 public void onCreate(Bundle state){super.onCreate(state);getWindow().setStatusBarColor(INK);getWindow().setNavigationBarColor(INK);
  root=new LinearLayout(this);root.setOrientation(1);root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff92eed6,0xffc5defa,0xffd7c1ff}));root.setOnApplyWindowInsetsListener((v,i)->{v.setPadding(0,i.getSystemWindowInsetTop(),0,i.getSystemWindowInsetBottom());return i;});setContentView(root);
  receive();
 }
 protected void onNewIntent(Intent intent){super.onNewIntent(intent);setIntent(intent);receive();}
 void receive(){
  String supplied=getIntent().getDataString();if(supplied==null){CharSequence text=getIntent().getCharSequenceExtra(Intent.EXTRA_TEXT);if(text==null)text=getIntent().getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT);if(text!=null)supplied=text.toString();}
  ClipData clip=getIntent().getClipData();if(supplied==null&&clip!=null&&clip.getItemCount()>0){ClipData.Item item=clip.getItemAt(0);if(item.getUri()!=null)supplied=item.getUri().toString();else if(item.getText()!=null)supplied=item.getText().toString();}
  if(supplied!=null)save(this,"Link intake","Received via "+(Intent.ACTION_VIEW.equals(getIntent().getAction())?"Android open":"share or selection"));
  draw(supplied!=null?1:getIntent().getBooleanExtra("reports",false)?2:0);
  if(supplied!=null){Matcher m=Pattern.compile("https?://[^\\s]+",Pattern.CASE_INSENSITIVE).matcher(supplied);if(m.find()){input.setText(m.group());inspect();}else{input.setText(supplied);result.setText("Share a complete web address to check it.");}}
 }
 protected void onResume(){super.onResume();if(page==0)draw(0);}
 GradientDrawable glass(boolean dark){GradientDrawable g=new GradientDrawable(GradientDrawable.Orientation.TL_BR,dark?new int[]{0xff15494d,0xff293658}:new int[]{0xdfffffff,0x73ffffff});g.setStroke(d(1),0xaaffffff);g.setCornerRadius(d(20));return g;}
 int d(int n){return Math.round(n*getResources().getDisplayMetrics().density);}
 TextView label(LinearLayout where,String s,int size){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);if(size>=22)t.setTypeface(Typeface.create("sans-serif-medium",0));if(size==12)t.setLetterSpacing(.15f);t.setTextColor(INK);t.setPadding(0,d(6),0,d(6));where.addView(t);return t;}
 Button button(LinearLayout where,String s,Runnable action){Button b=new Button(this);b.setBackgroundTintList(null);b.setBackground(glass(true));b.setTextColor(-1);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,d(4),0,d(4));b.setLayoutParams(lp);b.setText(s);b.setAllCaps(false);b.setOnClickListener(v->action.run());where.addView(b);return b;}
 void draw(int n){page=n;root.removeAllViews();LinearLayout mast=new LinearLayout(this);mast.setBackgroundColor(INK);mast.setPadding(d(20),d(12),d(18),d(12));root.addView(mast);label(mast,"Fraud Shield",24).setTextColor(-1);
  LinearLayout nav=new LinearLayout(this);root.addView(nav);String[] items={"Assistant","Links","Reports"};for(int j=0;j<3;j++){final int k=j;Button b=button(nav,items[j],()->draw(k));b.setLayoutParams(new LinearLayout.LayoutParams(0,-2,1));if(k!=n){b.setBackground(glass(false));b.setTextColor(INK);}}
  ScrollView sc=new ScrollView(this);root.addView(sc);body=new LinearLayout(this);body.setOrientation(1);body.setPadding(d(20),d(14),d(20),d(28));sc.setPadding(d(14),d(12),d(14),d(14));body.setBackground(glass(false));sc.addView(body);
  if(n==0){label(body,"01   /   LINK ROUTING",12);
 boolean active=Build.VERSION.SDK_INT>=29&&getSystemService(RoleManager.class).isRoleHeld(RoleManager.ROLE_BROWSER);
 label(body,active?"Review before opening":"Set up link review",30);
 label(body,active?"Default browser active for external web links.":"Select Fraud Shield as your browser in Android Default apps. Each routed address is sent to the check service before you continue.",16);
    button(body,"Choose default link handler",()->{if(Build.VERSION.SDK_INT>=29){RoleManager roles=getSystemService(RoleManager.class);if(roles.isRoleAvailable(RoleManager.ROLE_BROWSER)&&!roles.isRoleHeld(RoleManager.ROLE_BROWSER)){startActivityForResult(roles.createRequestRoleIntent(RoleManager.ROLE_BROWSER),4);return;}}startActivity(new Intent(Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS));});
 button(body,"Check copied link",()->{android.content.ClipboardManager cm=getSystemService(android.content.ClipboardManager.class);ClipData c=cm.getPrimaryClip();if(c==null||c.getItemCount()==0){Toast.makeText(this,"Copy a link first",Toast.LENGTH_SHORT).show();return;}Intent i=new Intent(Intent.ACTION_SEND);i.setClipData(c);setIntent(i);receive();});
 button(body,"Test Android routing",()->startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse("https://example.com")).addCategory(Intent.CATEGORY_BROWSABLE)));
 label(body,"The test should open Links here. For embedded pages or verified app links, share the address to Fraud Shield or paste it in Links.",15);
 label(body,"02   /   VOICE",12);
 label(body,"Screen a conversation",29);label(body,"Speak or type a request in the browser assistant. Carrier calls use your separately configured Sarvam phone route.",16);
   button(body,"Open voice assistant",()->openBrowser(BASE+"/"));
   label(body,"Phone protection",22);label(body,"Enable notification access to check visible previews on this device. The app flags common banking-code requests and digital-arrest language.",15);
   button(body,"Enable notification checks",()->{if(Build.VERSION.SDK_INT>=33)requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},8);startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS));});

   label(body,"For WhatsApp, share a link to Fraud Shield. Personal WhatsApp call audio stays inside WhatsApp.",14);
  }else if(n==1){label(body,"Check a link",29);input=new EditText(this);input.setSingleLine();input.setInputType(17);input.setHint("https://example.org");body.addView(input);check=button(body,"Inspect destination",()->inspect());result=label(body,"Checked links open only after you choose to continue.",16);}
  else{label(body,"Device reports",29);JSONArray a=reports(this);if(a.length()==0)label(body,"Link checks and notification warnings will appear here.",16);for(int i=0;i<a.length();i++)label(body,a.optString(i),16);}
 }
 static JSONArray reports(Context c){try{return new JSONArray(c.getSharedPreferences("shield",0).getString("reports","[]"));}catch(Exception e){return new JSONArray();}}
 static synchronized void save(Context c,String name,String message){JSONArray a=reports(c),out=new JSONArray();out.put(new java.text.SimpleDateFormat("dd MMM HH:mm",Locale.getDefault()).format(new Date())+"  ·  "+name+"\n"+message);for(int i=0;i<Math.min(79,a.length());i++)out.put(a.optString(i));c.getSharedPreferences("shield",0).edit().putString("reports",out.toString()).apply();}
 void inspect(){String raw=input.getText().toString().trim();if(raw.isEmpty())return;final TextView target=result;check.setEnabled(false);target.setText("Checking…");while(body.getChildCount()>4)body.removeViewAt(4);
 executor.execute(()->{try{HttpURLConnection c=(HttpURLConnection)new URL(BASE+"/api/link").openConnection();c.setConnectTimeout(8000);c.setReadTimeout(12000);c.setRequestMethod("POST");c.setDoOutput(true);c.setRequestProperty("Content-Type","application/json");c.setRequestProperty("ngrok-skip-browser-warning","1");try(OutputStream os=c.getOutputStream()){os.write(new JSONObject().put("url",raw).toString().getBytes("UTF-8"));}JSONObject j;try(Scanner s=new Scanner(c.getResponseCode()==200?c.getInputStream():c.getErrorStream(),"UTF-8").useDelimiter("\\A")){j=new JSONObject(s.next());}finally{c.disconnect();}if(j.has("error"))throw new IOException(j.optString("error"));boolean held=j.getBoolean("blocked");String host=j.getString("host");StringBuilder desc=new StringBuilder(held?"Link held":"Review destination");desc.append("\n").append(j.getString("url"));JSONArray reasons=j.getJSONArray("reasons");for(int i=0;i<reasons.length();i++)desc.append("\n").append(reasons.getString(i));if(j.isNull("feed"))desc.append("\nDomain blocklist unavailable.");else desc.append("\nDomain blocklist checked.");if(j.optBoolean("cleaned"))desc.append("\nTracking parameters removed.");save(this,held?"Link held":"Link checked",host);runOnUiThread(()->{if(isDestroyed()||page!=1||target!=result)return;target.setText(desc);check.setEnabled(true);if(!held)button(body,"Continue to "+host,()->openBrowser(BASE+j.optString("continue")));});}catch(Exception e){runOnUiThread(()->{if(page==1&&target==result){save(this,"Link received","Validation failed. Destination stayed closed.");target.setText("Link received. Validation failed. "+e.getMessage());check.setEnabled(true);}});}});}
 void openBrowser(String url){Intent intent=new Intent(Intent.ACTION_VIEW,Uri.parse(url)).addCategory(Intent.CATEGORY_BROWSABLE);ArrayList<Intent> choices=new ArrayList<>();for(ResolveInfo item:getPackageManager().queryIntentActivities(intent,0)){String pkg=item.activityInfo.packageName;if(!pkg.equals(getPackageName()))choices.add(new Intent(intent).setClassName(pkg,item.activityInfo.name));}if(choices.isEmpty()){Toast.makeText(this,"Install a web browser to continue.",Toast.LENGTH_LONG).show();return;}Intent chooser=Intent.createChooser(choices.remove(0),"Open in browser");chooser.putExtra(Intent.EXTRA_INITIAL_INTENTS,choices.toArray(new Intent[0]));startActivity(chooser);}
 protected void onDestroy(){executor.shutdownNow();super.onDestroy();}
}
