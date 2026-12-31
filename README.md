# Quran AI Guide

An Android starter app for daily Quran recitation and reflection prompts.

The current app includes an offline prompt set and a clear safety boundary: prompts
support reflection and do not replace qualified scholarly guidance.

## Open in Android Studio

1. Install Android Studio.
2. Clone the project:

   ```bash
   git clone https://github.com/shaiksabeer056/AI-QURAN.git
   ```

3. Open the cloned `AI-QURAN` folder in Android Studio.
4. Wait for Gradle sync and dependencies to finish.
5. Start an Android emulator or connect an Android phone with USB debugging.
6. Click **Run**. The app opens with **Daily Quran Reflection**.
7. Tap **Next reflection** to cycle through the prompts.

No API key or internet connection is required. The app currently provides
reflection prompts, not an AI chat or fatwa service.

## Recommended AI integration

For a production AI guide, add a server-side endpoint rather than embedding an
provider API key in the app. The endpoint should:

- accept a selected verse or topic;
- return a verse reference, concise explanation, reflection question, and sources;
- reject requests for definitive rulings or personal fatwas;
- redirect sensitive questions to qualified scholars;
- log only the minimum data needed for safety and abuse monitoring.
