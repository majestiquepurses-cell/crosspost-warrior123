# Implementation status and next engineering steps

## Included in this source starter
- Native Android app entry point and Compose dashboard.
- Room entity/DAO/database for a local video library.
- Explicit platform publishing interface and safe NOT_CONFIGURED adapters.
- Advisory metadata optimizer interface and offline baseline.
- GitHub Actions workflow for unit tests and debug APK artifact.
- Basic unit test for independent destination states.

## Still required before calling this production-ready
1. Wire the Android Storage Access Framework picker to the ViewModel and persist URI read permission (`takePersistableUriPermission`) for selected documents.
2. Add Room migrations and schema export configuration.
3. Add Media3 Transformer pipeline with input validation, output location, codec/rotation/aspect-ratio tests and progress reporting.
4. Add batch entities and DAO tables, approval UI, WorkManager workers, unique work/idempotency keys, retry/backoff and per-destination status persistence.
5. Implement YouTube, Facebook Page/Reels and TikTok adapters using official API documentation and actual OAuth scopes. Verify remote IDs and status.
6. Add secure OAuth flow and Keystore-backed token storage; do not put app secrets in source.
7. Add rights/permission capture UI and audit history.
8. Add metadata editing and preview before batch approval.
9. Add analytics import and clearly distinguish observed performance from AI hypotheses.
10. Run device tests on the Galaxy A52, including low storage, app process death, network interruption, thermal and memory pressure.

## Known starter limitations
- The local picker button is a placeholder pending activity-result wiring.
- No upload is performed by any adapter.
- No AI model is bundled.
- No production OAuth flow, backend, analytics connector or URL downloader is included.
- The dependency versions are pinned for reproducibility but must be resolved and built in Android Studio/CI before release.
