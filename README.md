# Fraud Shield | Catch the hook before sharing a banking code

[Play the delivery mission](https://fraudassis.onrender.com/#delivery) · [Compare a routine reminder](https://fraudassis.onrender.com/#reminder) · [Research notebook](https://fraudassis.onrender.com/research)

## The problem we chose
The PromptWars brief distinguishes the approach from the hook. We focus on the hook. Someone expecting a delivery has good reason to listen. When the caller makes delivery conditional on disclosing a banking code, the recipient needs a specific reason to pause while there is still time to protect the code.

## See the decision in two turns
Send the delivery mission's first line. Read the stated purpose. Send the second line and compare the requested action, concern and next step. The original delivery should remain visible even as the assessment changes. Run the library reminder as a comparison where the second turn stays routine. Try your own wording with fictional details. The browser does not automatically hear calls on a personal handset.

## Trace the implementation
- [Browser workspace](public/showcase.html) collects explicit turns, sends bounded history, invalidates stale results and renders the printable brief.
- [Node service](server.js) asks Gemini to distinguish purpose, request, reason and next action. A separate address checker can withhold a continuation. Neither establishes identity.
- [Local contracts](test.mjs) run using npm test on Node 22 without credentials. They cover blocked destinations, single-use continuation, malformed input, empty conversations and public routes. [CI runs](https://github.com/Sameraaryaa/fraudassis/actions).
- [Live evaluation](evaluate.mjs) runs using node evaluate.mjs. It exercises the deployed model, including protective advice versus a direct secret request and retention of the delivery purpose. It uses fictional inputs and consumes API quota. These examples cannot measure accuracy or prevented losses.

## Workspace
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

