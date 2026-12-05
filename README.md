# Fraud Shield
[Screening workspace](https://fraudassis.onrender.com/)

Choose Message, Call notes or Link. Remove confidential information, enter the situation and select Review. Print the resulting report or clear it. Editing the input invalidates the report. No score or verdict appears before analysis.

Node sends text to Gemini for a qualitative assessment, explanation and next step. Company names may be looked up online. Link inspection checks address patterns and available domain data. It cannot verify page content, redirect chains or identity. Call notes are entered manually. The voice assistant is separate from carrier calls.

## Run and deploy
Use Node 22.16. Create a private .env containing GEMINI_API_KEY and run npm start. Visit http://localhost:4317. For Render, import this repository as a Blueprint using render.yaml and enter GEMINI_API_KEY in the service settings. Check message and link review on the resulting URL. Keep paid calling disabled for public judging. Add spending limits before sharing publicly.

## Separate owner integrations
Sarvam outbound testing requires TEST_TOKEN, TEST_DEST, SAMVAAD_API_KEY, SARVAM_ORG, SARVAM_WORKSPACE, SARVAM_AGENT, SARVAM_CONNECTION and SARVAM_NUMBER. Check the configured agent version (5) before enabling paid calls. The separate public inbound Sarvam deployment (version 9) lists +91 80 6426 5537. Assignment verified through provider configuration. The APK cannot converse over personal WhatsApp or SIM calls.
The optional Python 3 mail_reports.py --watch worker needs Sarvam configuration, MAIL_PASSWORD in .env and MAIL_FROM and MAIL_TO in the process environment. It polls ended records, writes private files in data/mail and uses separate English keyword rules for email guidance. Run privately with persistent storage. The public Blueprint does not start this worker.


[Research and evaluation notebook](https://fraudassis.onrender.com/research). Select Challenge Arya for fictional multi-turn screening. Run node evaluate.mjs for live smoke checks.

## Observed release checks
On 5 December 2026 the six authored API cases passed against Render. In Chrome at 390 × 844 with reduced motion requested, the deployed challenge changed from Informational for a parcel delivery to High concern for a banking code request. Four chat messages rendered, PDF generation returned bytes, the document width stayed at 390 pixels, and the notebook opened. These are functional checks. No accuracy estimate or human usability study is available.

## Full papers hosted by their publishers
- [Alice in Warningland (PDF)](https://www.usenix.org/system/files/conference/usenixsecurity13/sec13-paper_akhawe.pdf)
- [Phishpedia (PDF)](https://www.usenix.org/system/files/sec21-lin.pdf)
- [Towards Understanding Sycophancy in Language Models (PDF)](https://arxiv.org/pdf/2310.13548)
