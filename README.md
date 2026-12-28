# Khel Nagar

Learning games for class 2 children. The whole app is one page: `app/src/main/assets/index.html`.

The finished APK comes from the GitHub build below.

## Build the APK on GitHub

1. Make a new repository on GitHub. Private is best.
2. Upload everything in this folder, including the `.github` folder. The files must sit at the top of the repository, not inside another folder.
3. Open the **Actions** tab and choose **Build APK**. It starts by itself after the upload; if not, press **Run workflow**.
4. When it shows a green tick, open that run and download **KhelNagar-apk** at the bottom. Unzip it to get `KhelNagar.apk`.

If **Build APK** is not in the Actions tab, the `.github` folder was not uploaded. Choose **Add file > Create new file**, name it `.github/workflows/build-apk.yml`, and paste in the text of that file from this folder.

## Add the update key (do this before sharing the app)

Without it, a new version cannot install over the old one, and removing the old one erases the child's progress.

In the repository open **Settings > Secrets and variables > Actions > New repository secret** and add two secrets. Both values are in `Khel-Nagar-update-key.zip`:

- `KEYSTORE_BASE64`: all the text in `KEYSTORE_BASE64.txt`
- `KEYSTORE_PASSWORD`: the password in `password.txt`

Never upload the key files themselves to the repository.

## Android Studio

Choose **Open**, pick this folder, then **Build > Generate App Bundles or APKs > Generate APKs**.

## New versions

Change `index.html`, then add 1 to `versionCode` in `app/build.gradle`.
