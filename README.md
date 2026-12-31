# CROSSPOST WARRIOR

Native Android starter project for a local-first, batch-approved video cross-posting workflow.

**Target device:** Samsung Galaxy A52 (8 GB RAM), Android 14  
**Stack:** Kotlin, Jetpack Compose, Material 3, Room, WorkManager, Media3 Transformer  
**Autonomy:** Batch mode. The user selects destinations and approves each batch. AI optimization is advisory; it never publishes without approval.

## Important implementation status

This repository is a buildable foundation, not a claim that platform publishing is already live. You must configure developer apps, OAuth credentials, platform permissions and app reviews. Platform adapters currently expose explicit integration boundaries; they do not pretend to upload until implemented and tested against real accounts.

- Local video selection and library persistence are implemented.
- Batch approval and durable work scheduling foundation are implemented.
- Platform upload adapters are intentionally marked as not configured.
- AI metadata optimization is an interface with a safe local baseline; connect a model/service only after deciding how it will run.
- No social-page scraping, DRM bypass, or removal of other creators' attribution marks.

## Open in Android Studio

1. Download and extract the ZIP.
2. Open the `CROSSPOST-WARRIOR` folder in Android Studio.
3. Let Gradle sync. Use JDK 17 and Android SDK 35.
4. Run unit tests: `./gradlew test`.
5. Run on your Galaxy A52 with USB debugging enabled.

If Gradle sync fails, update Android Studio/Android Gradle Plugin as prompted. This source project has not been built on your phone yet.

## Upload to GitHub manually

1. Open `https://github.com/majestiquepurses-cell/crosspost-warrior123`.
2. If you want the code private, change repository visibility to **Private** in GitHub Settings → General → Danger Zone before uploading.
3. Choose **Add file → Upload files**.
4. Extract this ZIP first, then drag the contents of the `CROSSPOST-WARRIOR` folder (including `.github`, `app`, `gradle`, and root files) into GitHub's upload area. Do not upload only the ZIP if you want GitHub to show the source files.
5. Commit to `main`.

## Product workflow

1. Import a local video using Android's file picker.
2. Review the library item and rights/permission status.
3. Prepare a batch and choose destinations.
4. Review metadata and approve the batch.
5. The queue schedules destination-specific jobs. Upload adapters remain disabled until credentials and API implementations are configured.
6. Review per-platform status and retry only failed destinations.

## Platform integration requirements

- **YouTube:** YouTube Data API `videos.insert`, OAuth 2.0, resumable upload, upload status verification.
- **Facebook Pages/Reels:** Graph API, Page access token and approved Page permissions. Personal-profile publishing is not assumed.
- **TikTok:** Content Posting API. Direct Post requires appropriate scopes/product approval; upload-to-inbox/draft is a fallback and is not a public post.
- Never hardcode client secrets or refresh tokens in the APK. Use Android Keystore-backed storage for user tokens; confidential client secrets belong on a trusted backend where required.

## Safety and reliability requirements before production

- Add rights confirmation and retain source/permission evidence.
- Implement OAuth refresh/revocation and secure token handling.
- Implement resumable uploads, idempotency, duplicate protection and status polling.
- Test interruptions, low storage, codec failures, network loss, token expiry and device thermal/memory behavior on the A52.
- For any URL intake backend, accept only authorized direct HTTPS media URLs and implement DNS-rebinding-safe SSRF defenses, egress restrictions, authentication, quotas, expiry and deletion. Do not scrape social pages.
