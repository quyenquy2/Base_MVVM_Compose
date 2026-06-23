# Baseline Profile Commands

This README documents the working flow to generate a Baseline Profile for the `dev` flavor in this project.

## 1. Prerequisites

- Open the project at `D:\Tapbi_Project\tapbi_samplejetpackcompose_vn.tapbi.sample_compose`
- Connect a real Android device and enable USB debugging
- Make sure the device is visible in `adb devices`

Quick check:

```powershell
& 'C:\Users\Admin\AppData\Local\Android\Sdk\platform-tools\adb.exe' devices
```

## 2. Generate Baseline Profile for the dev app

Run from the project root:

```powershell
.\gradlew.bat :app:generateBaselineProfile
```

This command currently:

- runs the profile collection flow from the `baselineprofile` module
- collects the profile for the `dev` flavor
- copies the latest result into `app/src/main/generated/baselineProfiles`

## 3. Generated output files

After the command finishes, check these files:

- `D:\Tapbi_Project\tapbi_samplejetpackcompose_vn.tapbi.sample_compose\app\src\main\generated\baselineProfiles\baseline-prof.txt`
- `D:\Tapbi_Project\tapbi_samplejetpackcompose_vn.tapbi.sample_compose\app\src\main\generated\baselineProfiles\startup-prof.txt`

Quick command to verify update time:

```powershell
Get-Item `
  app\src\main\generated\baselineProfiles\baseline-prof.txt, `
  app\src\main\generated\baselineProfiles\startup-prof.txt |
Format-List FullName,Length,LastWriteTime
```

## 4. Raw collection output

The raw output from profile collection is usually stored under:

```text
baselineprofile\build\outputs\connected_android_test_additional_output\devNonMinifiedRelease\connected\<device>\
```

Example:

```text
D:\Tapbi_Project\tapbi_samplejetpackcompose_vn.tapbi.sample_compose\baselineprofile\build\outputs\connected_android_test_additional_output\devNonMinifiedRelease\connected\Pixel 7 - 16\
```

That folder usually contains:

- `BaselineProfileGenerator_generate-startup-prof.txt`
- `BaselineProfileGenerator_generate-startup-prof-<timestamp>.txt`
- `additionaltestoutput.benchmark.message_*.txt`

## 5. Run collection directly from the baselineprofile module

If you want to run only the dev collection task:

```powershell
.\gradlew.bat :baselineprofile:collectDevNonMinifiedReleaseBaselineProfile
```

## 6. Troubleshooting

If `:app:generateBaselineProfile` fails with a file lock error similar to:

```text
utp.0.log: The process cannot access the file because it is being used by another process
```

stop existing Gradle daemons and run the command again:

```powershell
.\gradlew.bat --stop
.\gradlew.bat :app:generateBaselineProfile
```

## 7. Current project notes

- The baseline profile flow is configured for the `dev` flavor only
- Running the app normally does not regenerate `baseline-prof.txt`
- The generated files under `app/src/main/generated/baselineProfiles` are expected to change after each successful collection
