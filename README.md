# CU-Online Requests (Android app)

A small Android app that opens the CU-Online Revaluation / Supplementary / CIA / Lab request form.
Submissions go to the same Google Sheet and email as the web page.

## Get the APK

GitHub builds it automatically every time something is pushed to `main`.

- Open the **Releases** section of this repo and download `CU-Online-Requests.apk`, or
- open **Actions → Build APK → latest run → Artifacts**.

To build again without changing anything: **Actions → Build APK → Run workflow**.

## Change the form link

Edit `APP_URL` in `app/src/main/java/in/christuniversity/online/request/MainActivity.java`.
Changes to the web page itself don't need a new APK.

## Signing

Builds are signed with `signing/app.keystore`, so each new APK installs over the old one as an update.
Keep this file. If the repo is public, anyone can see this key, so move it into GitHub Secrets
before publishing the app widely (for example on the Play Store).
