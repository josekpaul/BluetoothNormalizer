# Bluetooth Normalizer

Fixes Bluetooth headphones that clip the first half-second of audio after
silence. Android suspends the A2DP stream when nothing is playing and the
headset powers down its amp; waking both back up drops the start of the next
sound. This app plays a continuous **inaudible 20 Hz tone** (about −54 dBFS)
so the stream never suspends.

## Install

Download the APK from the [latest release](../../releases/latest) and install
it on your phone (you may need to allow installs from your browser or file
manager). Android 8.0+ (API 26).

## Usage

Open the app and flip the switch. A foreground-service notification with a
Stop action appears while it's active. The tone mixes silently underneath real
playback — it never takes audio focus, so music and podcasts are unaffected.

## Caveats

- **Keep media volume above zero** while active — at volume 0 some headsets
  detect silence and doze anyway.
- **Battery**: keeping the Bluetooth stream alive costs some battery on both
  phone and headset. Toggle it off when you don't need it.
- **OEM task killers** (Samsung "sleeping apps", Xiaomi, etc.) may kill even
  foreground services. If the toggle turns itself off, exclude the app from
  battery optimization.
- If your particular headset still sleeps, raise `AMPLITUDE` in
  [ToneGenerator.kt](app/src/main/java/com/jpaul/bluetoothnormalizer/ToneGenerator.kt)
  to 0.005–0.01.

## Building

Standard Gradle Android build (JDK 17+):

```
gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Release builds are signed via an untracked `keystore.properties` at the repo
root (`storeFile` / `storePassword` / `keyAlias` / `keyPassword`).

## License

[MIT](LICENSE)
