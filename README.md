# Quran AI Guide

An Android starter app for daily Quran recitation and reflection prompts.

The current app includes an offline prompt set and a clear safety boundary: prompts
support reflection and do not replace qualified scholarly guidance.

## Open in Android Studio

1. Open the `quran-ai-guide` folder as an Android project.
2. Let Gradle download the configured Android dependencies.
3. Run the `app` configuration on an emulator or device.

## Recommended AI integration

For a production AI guide, add a server-side endpoint rather than embedding an
provider API key in the app. The endpoint should:

- accept a selected verse or topic;
- return a verse reference, concise explanation, reflection question, and sources;
- reject requests for definitive rulings or personal fatwas;
- redirect sensitive questions to qualified scholars;
- log only the minimum data needed for safety and abuse monitoring.
