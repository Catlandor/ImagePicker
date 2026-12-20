# ✔️ Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/), and this project
adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

<a id="4.0.0"></a>
# [4.0.0](https://github.com/Catlandor/ImagePicker/releases/tag/4.0.0) - 2026-12-20

## What's Changed
## ⚠️ Breaking Changes
uCrop-n-Edit was updated to v5, which rebuilt the crop screen with Jetpack Compose and looks different.

* Remove any `UCropActivity` declaration from your app's manifest, since the library declares it now.
* Colors can still be customized via `colors.xml` (see [README](https://github.com/Catlandor/ImagePicker#readme)) or via `withUCropOptions`, but:
  * uCrop's old base colors (e.g. `ucrop_color_white`, `ucrop_color_ebony_clay`) no longer exist, so references to them fail to build.
  * `ucrop_color_progress_wheel_line`, the aspect-ratio colors, the rotate-line colors and `ucrop_color_widget_text` have no effect anymore.
* If you use uCrop classes directly, check the [uCrop-n-Edit v5 changes](https://github.com/jens-muenker/uCrop-n-Edit/releases).
### 🧩 Dependencies
* Update Gradle to v9.7.1 by [@renovate](https://github.com/renovate)[bot] in [#129](https://github.com/Catlandor/ImagePicker/pull/129)
* Update dependency com.android.tools.build:gradle to v9.3.2 by [@renovate](https://github.com/renovate)[bot] in [#130](https://github.com/Catlandor/ImagePicker/pull/130)
* Update actions/setup-java action to v6 by [@renovate](https://github.com/renovate)[bot] in [#131](https://github.com/Catlandor/ImagePicker/pull/131)
* Update dependency com.android.tools.build:gradle to v9.4.0 by [@renovate](https://github.com/renovate)[bot] in [#132](https://github.com/Catlandor/ImagePicker/pull/132)
* Update dependency com.android.tools.build:gradle to v9.4.1 by [@renovate](https://github.com/renovate)[bot] in [#133](https://github.com/Catlandor/ImagePicker/pull/133)
* Update dependency java-jdk to v25 by [@renovate](https://github.com/renovate)[bot] in [#134](https://github.com/Catlandor/ImagePicker/pull/134)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#135](https://github.com/Catlandor/ImagePicker/pull/135)
* Update Gradle to v9.8.1 by [@renovate](https://github.com/renovate)[bot] in [#136](https://github.com/Catlandor/ImagePicker/pull/136)
* Update Gradle to v9.8.2 by [@renovate](https://github.com/renovate)[bot] in [#137](https://github.com/Catlandor/ImagePicker/pull/137)
* Update dependency com.android.tools.build:gradle to v9.5.0 by [@renovate](https://github.com/renovate)[bot] in [#138](https://github.com/Catlandor/ImagePicker/pull/138)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#139](https://github.com/Catlandor/ImagePicker/pull/139)
* Update Gradle to v9.9.1 by [@renovate](https://github.com/renovate)[bot] in [#140](https://github.com/Catlandor/ImagePicker/pull/140)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#141](https://github.com/Catlandor/ImagePicker/pull/141)
* Update Gradle to v9.9.3 by [@renovate](https://github.com/renovate)[bot] in [#142](https://github.com/Catlandor/ImagePicker/pull/142)
* Update dependency org.jetbrains.kotlin:kotlin-gradle-plugin to v2.5.0 by [@renovate](https://github.com/renovate)[bot] in [#143](https://github.com/Catlandor/ImagePicker/pull/143)
* Update Gradle to v9.9.4 by [@renovate](https://github.com/renovate)[bot] in [#144](https://github.com/Catlandor/ImagePicker/pull/144)
* Update dependency com.github.jens-muenker:uCrop-n-Edit to v5 by [@renovate](https://github.com/renovate)[bot] in [#145](https://github.com/Catlandor/ImagePicker/pull/145)


**Full Changelog**: https://github.com/Catlandor/ImagePicker/compare/3.0.1...4.0.0

[Changes][4.0.0]


<a id="3.0.1"></a>
# [3.0.1](https://github.com/Catlandor/ImagePicker/releases/tag/3.0.1) - 2026-08-17

## What's Changed
### 🪲 Bug Fixes
* Fix IllegalAccessException crash when restoring UCropOptionsWrapper from Parcel by [@vladyslav-dovhal-quarks-tech](https://github.com/vladyslav-dovhal-quarks-tech) in [#126](https://github.com/Catlandor/ImagePicker/pull/126)
### 🧩 Dependencies
* Update Gradle to v9.3.1 by [@renovate](https://github.com/renovate)[bot] in [#105](https://github.com/Catlandor/ImagePicker/pull/105)
* Update dependency org.jetbrains.kotlin:kotlin-stdlib-jdk8 to v2.3.10 by [@renovate](https://github.com/renovate)[bot] in [#106](https://github.com/Catlandor/ImagePicker/pull/106)
* Update dependency com.android.tools.build:gradle to v9.0.1 by [@renovate](https://github.com/renovate)[bot] in [#107](https://github.com/Catlandor/ImagePicker/pull/107)
* Update actions/upload-artifact action to v7 by [@renovate](https://github.com/renovate)[bot] in [#109](https://github.com/Catlandor/ImagePicker/pull/109)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#110](https://github.com/Catlandor/ImagePicker/pull/110)
* Update dependency androidx.core:core-ktx to v1.18.0 by [@renovate](https://github.com/renovate)[bot] in [#111](https://github.com/Catlandor/ImagePicker/pull/111)
* Update dependency androidx.browser:browser to v1.10.0 by [@renovate](https://github.com/renovate)[bot] in [#113](https://github.com/Catlandor/ImagePicker/pull/113)
* Update gradle/actions action to v6 by [@renovate](https://github.com/renovate)[bot] in [#114](https://github.com/Catlandor/ImagePicker/pull/114)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#115](https://github.com/Catlandor/ImagePicker/pull/115)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#116](https://github.com/Catlandor/ImagePicker/pull/116)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#117](https://github.com/Catlandor/ImagePicker/pull/117)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#118](https://github.com/Catlandor/ImagePicker/pull/118)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#119](https://github.com/Catlandor/ImagePicker/pull/119)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#121](https://github.com/Catlandor/ImagePicker/pull/121)
* Update actions/checkout action to v7 by [@renovate](https://github.com/renovate)[bot] in [#120](https://github.com/Catlandor/ImagePicker/pull/120)
* Update dependency com.android.tools.build:gradle to v9.3.1 by [@renovate](https://github.com/renovate)[bot] in [#122](https://github.com/Catlandor/ImagePicker/pull/122)
* Update Gradle to v9.7.0 by [@renovate](https://github.com/renovate)[bot] in [#124](https://github.com/Catlandor/ImagePicker/pull/124)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#125](https://github.com/Catlandor/ImagePicker/pull/125)
* Update actions/stale action to v11 by [@renovate](https://github.com/renovate)[bot] in [#123](https://github.com/Catlandor/ImagePicker/pull/123)
### 🪅 Other Changes
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#112](https://github.com/Catlandor/ImagePicker/pull/112)
* Bump version to 3.0.1 by [@Catlandor](https://github.com/Catlandor) in [#127](https://github.com/Catlandor/ImagePicker/pull/127)

## New Contributors
* [@vladyslav-dovhal-quarks-tech](https://github.com/vladyslav-dovhal-quarks-tech) made their first contribution in [#126](https://github.com/Catlandor/ImagePicker/pull/126)

**Full Changelog**: https://github.com/Catlandor/ImagePicker/compare/3.0.0...3.0.1

[Changes][3.0.1]


<a id="3.0.0"></a>
# [3.0.0](https://github.com/Catlandor/ImagePicker/releases/tag/3.0.0) - 2026-01-25

## What's Changed
### 👾 Features
* [uCrop-n-Edit](https://github.com/jens-muenker/uCrop-n-Edit) version upgrade, which enables to set a custom color for the background of the progress wheel.

Example:
```
.withUCropOptions { options ->
    options.setWrapperControlsColor(ContextCompat.getColor(this, R.color.purple_500))
}
```
or:
```
<!-- Background color of the progress wheel -->
<color name="ucrop_color_wrapper_controls">@color/purple_500</color>
```
### 📚 Documentation
* Disable Renovate dependency dashboard by [@Catlandor](https://github.com/Catlandor) in [#84](https://github.com/Catlandor/ImagePicker/pull/84)
### 🧩 Dependencies
* Update dependency com.android.tools.build:gradle to v8.12.1 by [@renovate](https://github.com/renovate)[bot] in [#79](https://github.com/Catlandor/ImagePicker/pull/79)
* Adjust Renovate schedule by [@Catlandor](https://github.com/Catlandor) in [#80](https://github.com/Catlandor/ImagePicker/pull/80)
* Update actions/setup-java action to v5 by [@renovate](https://github.com/renovate)[bot] in [#81](https://github.com/Catlandor/ImagePicker/pull/81)
* Update all dependencies by [@renovate](https://github.com/renovate)[bot] in [#83](https://github.com/Catlandor/ImagePicker/pull/83)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#82](https://github.com/Catlandor/ImagePicker/pull/82)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#85](https://github.com/Catlandor/ImagePicker/pull/85)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#86](https://github.com/Catlandor/ImagePicker/pull/86)
* Update gradle/actions action to v5 by [@renovate](https://github.com/renovate)[bot] in [#87](https://github.com/Catlandor/ImagePicker/pull/87)
* Update non-major packages to v2.2.21 by [@renovate](https://github.com/renovate)[bot] in [#88](https://github.com/Catlandor/ImagePicker/pull/88)
* Update actions/upload-artifact action to v5 by [@renovate](https://github.com/renovate)[bot] in [#89](https://github.com/Catlandor/ImagePicker/pull/89)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#90](https://github.com/Catlandor/ImagePicker/pull/90)
* Update mikepenz/action-junit-report action to v6 by [@renovate](https://github.com/renovate)[bot] in [#91](https://github.com/Catlandor/ImagePicker/pull/91)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#92](https://github.com/Catlandor/ImagePicker/pull/92)
* Update actions/checkout action to v6 by [@renovate](https://github.com/renovate)[bot] in [#95](https://github.com/Catlandor/ImagePicker/pull/95)
* Update gradle and lifecycle, increase minSdkVersion from 21 to 23 by [@renovate](https://github.com/renovate)[bot] in [#94](https://github.com/Catlandor/ImagePicker/pull/94)
* Update dependency androidx.exifinterface:exifinterface to v1.4.2 by [@renovate](https://github.com/renovate)[bot] in [#97](https://github.com/Catlandor/ImagePicker/pull/97)
* Update dependency com.android.tools.build:gradle to v8.13.2 by [@renovate](https://github.com/renovate)[bot] in [#98](https://github.com/Catlandor/ImagePicker/pull/98)
* Update actions/upload-artifact action to v6 by [@renovate](https://github.com/renovate)[bot] in [#99](https://github.com/Catlandor/ImagePicker/pull/99)
* Update non-major packages to v2.3.0 by [@renovate](https://github.com/renovate)[bot] in [#100](https://github.com/Catlandor/ImagePicker/pull/100)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#101](https://github.com/Catlandor/ImagePicker/pull/101)
* Update dependency com.android.tools.build:gradle to v9 by [@renovate](https://github.com/renovate)[bot] in [#102](https://github.com/Catlandor/ImagePicker/pull/102)
### 🪅 Other Changes
* Bump version to 3.0.0 by [@Catlandor](https://github.com/Catlandor) in [#103](https://github.com/Catlandor/ImagePicker/pull/103)
=> 3.0.0 as a major version, since the [min. SDK version was raised from 21 to 23](https://github.com/Catlandor/ImagePicker/pull/94)

**Full Changelog**: https://github.com/Catlandor/ImagePicker/compare/2.5.1...3.0.0

[Changes][3.0.0]


<a id="2.5.1"></a>
# [2.5.1](https://github.com/Catlandor/ImagePicker/releases/tag/2.5.1) - 2025-08-16

## What's Changed
### ✨ Improvements
* [#72](https://github.com/Catlandor/ImagePicker/issues/72): Allow ImagePicker companion object for gallery / camera only options by [@Catlandor](https://github.com/Catlandor) in [#75](https://github.com/Catlandor/ImagePicker/pull/75)
### 📚 Documentation
* Update README.md: Remove unnecessary `.crop()` calls by [@Catlandor](https://github.com/Catlandor) in [#33](https://github.com/Catlandor/ImagePicker/pull/33)
### 🧩 Dependencies
* Update reactivecircus/android-emulator-runner digest to v2 by [@Catlandor](https://github.com/Catlandor) in [#35](https://github.com/Catlandor/ImagePicker/pull/35)
* Update dependency androidx.core:core-ktx to v1.16.0 by [@renovate](https://github.com/renovate)[bot] in [#37](https://github.com/Catlandor/ImagePicker/pull/37)
* Update dependency com.android.tools.build:gradle to v8.9.2 by [@renovate](https://github.com/renovate)[bot] in [#38](https://github.com/Catlandor/ImagePicker/pull/38)
* Update dependency androidx.exifinterface:exifinterface to v1.4.1 by [@renovate](https://github.com/renovate)[bot] in [#39](https://github.com/Catlandor/ImagePicker/pull/39)
* Update dependency gradle to v8.14 by [@renovate](https://github.com/renovate)[bot] in [#40](https://github.com/Catlandor/ImagePicker/pull/40)
* Update dependency com.android.tools.build:gradle to v8.10.0 by [@renovate](https://github.com/renovate)[bot] in [#41](https://github.com/Catlandor/ImagePicker/pull/41)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#42](https://github.com/Catlandor/ImagePicker/pull/42)
* Update non-major packages to v2.1.21 by [@renovate](https://github.com/renovate)[bot] in [#43](https://github.com/Catlandor/ImagePicker/pull/43)
* Update plugin com.vanniktech.maven.publish to v0.32.0 by [@renovate](https://github.com/renovate)[bot] in [#44](https://github.com/Catlandor/ImagePicker/pull/44)
* Update dependency com.pinterest.ktlint:ktlint-cli to v1.6.0 by [@renovate](https://github.com/renovate)[bot] in [#45](https://github.com/Catlandor/ImagePicker/pull/45)
* Update dependency androidx.fragment:fragment-ktx to v1.8.7 by [@renovate](https://github.com/renovate)[bot] in [#46](https://github.com/Catlandor/ImagePicker/pull/46)
* Update dependency gradle to v8.14.1 by [@renovate](https://github.com/renovate)[bot] in [#47](https://github.com/Catlandor/ImagePicker/pull/47)
* Update dependency com.android.tools.build:gradle to v8.10.1 by [@renovate](https://github.com/renovate)[bot] in [#49](https://github.com/Catlandor/ImagePicker/pull/49)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#50](https://github.com/Catlandor/ImagePicker/pull/50)
* Update dependency gradle to v8.14.2 by [@renovate](https://github.com/renovate)[bot] in [#51](https://github.com/Catlandor/ImagePicker/pull/51)
* Update plugin com.vanniktech.maven.publish to v0.33.0 by [@renovate](https://github.com/renovate)[bot] in [#52](https://github.com/Catlandor/ImagePicker/pull/52)
* Update dependency org.jetbrains.kotlin:kotlin-gradle-plugin to v2.2.0 by [@renovate](https://github.com/renovate)[bot] in [#53](https://github.com/Catlandor/ImagePicker/pull/53)
* Update dependency org.jetbrains.kotlin:kotlin-stdlib-jdk8 to v2.2.0 by [@renovate](https://github.com/renovate)[bot] in [#54](https://github.com/Catlandor/ImagePicker/pull/54)
* Update dependency com.android.tools.build:gradle to v8.11.0 by [@renovate](https://github.com/renovate)[bot] in [#55](https://github.com/Catlandor/ImagePicker/pull/55)
* Update dependency gradle to v8.14.3 by [@renovate](https://github.com/renovate)[bot] in [#56](https://github.com/Catlandor/ImagePicker/pull/56)
* Update dependency com.android.tools.build:gradle to v8.11.1 by [@renovate](https://github.com/renovate)[bot] in [#58](https://github.com/Catlandor/ImagePicker/pull/58)
* Update plugin com.vanniktech.maven.publish to v0.34.0 by [@renovate](https://github.com/renovate)[bot] in [#59](https://github.com/Catlandor/ImagePicker/pull/59)
* Update dependency com.pinterest.ktlint:ktlint-cli to v1.7.0 by [@renovate](https://github.com/renovate)[bot] in [#60](https://github.com/Catlandor/ImagePicker/pull/60)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#65](https://github.com/Catlandor/ImagePicker/pull/65)
* Update dependency com.pinterest.ktlint:ktlint-cli to v1.7.1 by [@renovate](https://github.com/renovate)[bot] in [#66](https://github.com/Catlandor/ImagePicker/pull/66)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#68](https://github.com/Catlandor/ImagePicker/pull/68)
* Update dependency com.android.tools.build:gradle to v8.12.0 by [@renovate](https://github.com/renovate)[bot] in [#69](https://github.com/Catlandor/ImagePicker/pull/69)
* Update dependency androidx.test:rules to v1.7.0 by [@renovate](https://github.com/renovate)[bot] in [#71](https://github.com/Catlandor/ImagePicker/pull/71)
* Update all dependencies by [@renovate](https://github.com/renovate)[bot] in [#70](https://github.com/Catlandor/ImagePicker/pull/70)
* Update non-major packages by [@renovate](https://github.com/renovate)[bot] in [#73](https://github.com/Catlandor/ImagePicker/pull/73)
* Update non-major packages to v2.2.10 by [@renovate](https://github.com/renovate)[bot] in [#74](https://github.com/Catlandor/ImagePicker/pull/74)
### 🪅 Other Changes
* Add cron job to clean-up stale issues by [@Catlandor](https://github.com/Catlandor) in [#36](https://github.com/Catlandor/ImagePicker/pull/36)
* Temporarily downgrade version of vanniktech due to a known issue by [@Catlandor](https://github.com/Catlandor) in [#61](https://github.com/Catlandor/ImagePicker/pull/61)
* Rename default branch from master to main by [@Catlandor](https://github.com/Catlandor) in [#63](https://github.com/Catlandor/ImagePicker/pull/63)
* Bump version numbers by [@Catlandor](https://github.com/Catlandor) in [#77](https://github.com/Catlandor/ImagePicker/pull/77)


**Full Changelog**: https://github.com/Catlandor/ImagePicker/compare/2.5.0...2.5.1

[Changes][2.5.1]


<a id="2.5.0"></a>
# [2.5.0](https://github.com/Catlandor/ImagePicker/releases/tag/2.5.0) - 2025-03-25

<!-- Release notes generated using configuration in .github/release.yml at master -->

## What's Changed
### 👾 Features
* Enhance ImagePicker options with 'withUCropOptions' by [@Catlandor](https://github.com/Catlandor) in [#31](https://github.com/Catlandor/ImagePicker/pull/31)
### 📚 Documentation
* Update README, add changelog generator by [@Catlandor](https://github.com/Catlandor) in [#23](https://github.com/Catlandor/ImagePicker/pull/23)
* README indention fix by [@Catlandor](https://github.com/Catlandor) in [#24](https://github.com/Catlandor/ImagePicker/pull/24)
* Update README.md: Improve the documentation for uCrop customizations by [@Catlandor](https://github.com/Catlandor) in [#25](https://github.com/Catlandor/ImagePicker/pull/25)
* Replace CHANGELOG.md generator by [@Catlandor](https://github.com/Catlandor) in [#26](https://github.com/Catlandor/ImagePicker/pull/26)
### 🧩 Dependencies
* Update non-major packages to v2.1.20 by [@renovate](https://github.com/renovate) in [#22](https://github.com/Catlandor/ImagePicker/pull/22)
* Update dependency com.android.tools.build:gradle to v8.9.1 by [@renovate](https://github.com/renovate) in [#29](https://github.com/Catlandor/ImagePicker/pull/29)
### 🪅 Other Changes
* Add CODEOWNERS file for the workflow folder by [@Catlandor](https://github.com/Catlandor) in [#30](https://github.com/Catlandor/ImagePicker/pull/30)

## New Contributors
* [@github-actions](https://github.com/github-actions) made their first contribution in [#28](https://github.com/Catlandor/ImagePicker/pull/28)

**Full Changelog**: https://github.com/Catlandor/ImagePicker/compare/2.4.1...2.5.0

[Changes][2.5.0]


<a id="2.4.1"></a>
# [2.4.1](https://github.com/Catlandor/ImagePicker/releases/tag/2.4.1) - 2025-03-19

## Bug Fixes
* Fix 'camera only' scenario without crop option by [@Catlandor](https://github.com/Catlandor) in [#20](https://github.com/Catlandor/ImagePicker/pull/20)

## What's Changed
* Remove unnecessary permissions from test by [@Catlandor](https://github.com/Catlandor) in [#15](https://github.com/Catlandor/ImagePicker/pull/15)
* Update README.md by [@Catlandor](https://github.com/Catlandor) in [#16](https://github.com/Catlandor/ImagePicker/pull/16)
* Update README.md by [@Catlandor](https://github.com/Catlandor) in [#17](https://github.com/Catlandor/ImagePicker/pull/17)
* Fix Ktlint issues by [@Catlandor](https://github.com/Catlandor) in [#18](https://github.com/Catlandor/ImagePicker/pull/18)
* Add test for adding a profile image via gallery (mocked) by [@Catlandor](https://github.com/Catlandor) in [#19](https://github.com/Catlandor/ImagePicker/pull/19)


**Full Changelog**: https://github.com/Catlandor/ImagePicker/compare/2.4.0...2.4.1

[Changes][2.4.1]


<a id="2.4.0"></a>
# [2.4.0](https://github.com/Catlandor/ImagePicker/releases/tag/2.4.0) - 2025-03-16

## New Features
* Replace uCrop library: Full support with Android 15 and with more features by [@Catlandor](https://github.com/Catlandor) in [#11](https://github.com/Catlandor/ImagePicker/pull/11)

## What's Changed
* Update plugin com.vanniktech.maven.publish to v0.31.0 by [@renovate](https://github.com/renovate) in [#13](https://github.com/Catlandor/ImagePicker/pull/13)
* Add test for 'ImageProvider.BOTH' option, refactored sample code by [@Catlandor](https://github.com/Catlandor) in [#12](https://github.com/Catlandor/ImagePicker/pull/12)


**Full Changelog**: https://github.com/Catlandor/ImagePicker/compare/2.3.23...2.4.0

[Changes][2.4.0]


<a id="2.3.23"></a>
# [2.3.23](https://github.com/Catlandor/ImagePicker/releases/tag/2.3.23) - 2025-03-13

## What's Changed
* Create build pipeline, upgrade Gradle 7.3 to 8.9 and more by [@Catlandor](https://github.com/Catlandor) in [#1](https://github.com/Catlandor/ImagePicker/pull/1)
* Configure Renovate by [@renovate](https://github.com/renovate) in [#2](https://github.com/Catlandor/ImagePicker/pull/2)
* Update dependency com.github.yalantis:ucrop to v2.2.10 by [@renovate](https://github.com/renovate) in [#3](https://github.com/Catlandor/ImagePicker/pull/3)
* Update gradle/actions action to v4 by [@renovate](https://github.com/renovate) in [#4](https://github.com/Catlandor/ImagePicker/pull/4)
* Rename repository by [@Catlandor](https://github.com/Catlandor) in [#5](https://github.com/Catlandor/ImagePicker/pull/5)
* Adjust project badges by [@Catlandor](https://github.com/Catlandor) in [#7](https://github.com/Catlandor/ImagePicker/pull/7)
* Release pipeline by [@Catlandor](https://github.com/Catlandor) in [#8](https://github.com/Catlandor/ImagePicker/pull/8)
* Release pipeline by [@Catlandor](https://github.com/Catlandor) in [#9](https://github.com/Catlandor/ImagePicker/pull/9)
* Fix release pipeline to Maven Central by [@Catlandor](https://github.com/Catlandor) in [#10](https://github.com/Catlandor/ImagePicker/pull/10)


**Full Changelog**: https://github.com/Catlandor/ImagePicker/compare/2.3.20...2.3.23

[Changes][2.3.23]


[4.0.0]: https://github.com/Catlandor/ImagePicker/compare/3.0.1...4.0.0
[3.0.1]: https://github.com/Catlandor/ImagePicker/compare/3.0.0...3.0.1
[3.0.0]: https://github.com/Catlandor/ImagePicker/compare/2.5.1...3.0.0
[2.5.1]: https://github.com/Catlandor/ImagePicker/compare/2.5.0...2.5.1
[2.5.0]: https://github.com/Catlandor/ImagePicker/compare/2.4.1...2.5.0
[2.4.1]: https://github.com/Catlandor/ImagePicker/compare/2.4.0...2.4.1
[2.4.0]: https://github.com/Catlandor/ImagePicker/compare/2.3.23...2.4.0
[2.3.23]: https://github.com/Catlandor/ImagePicker/tree/2.3.23

<!-- Generated by https://github.com/rhysd/changelog-from-release v3.9.1 -->
# [2.3.22] - 2022-12-19

* NullPointerException in callback (Special Thanks to [Catlandor](https://github.com/Catlandor))
* Revert back from ACTION_OPEN_DOCUMENT to ACTION_GET_CONTENT

# [2.3.21] - 2022-12-19

* Migrate to Kotlin 1.7.21
* Update internal dependencies
* Fix FileNotFoundException due to not able to take extension (Special Thanks
  to [Catlandor](https://github.com/Catlandor))
* Revert back from ACTION_GET_CONTENT to ACTION_OPEN_DOCUMENT until
  this [issue](https://github.com/Yalantis/uCrop/issues/857) is resolved.
* Fix not getting image size correctly

# [2.3.20] - 2022-09-28

* Fix ktlint issue
* Format internal codes
* Update internal dependencies

# [2.3.19] - 2022-09-20

* Improve dismiss listener
* Update Java version to 11
* Support Android API 33

# [2.3.18] - 2022-09-05

* Fix crash on not setting the setOutputFormat (Special Thanks
  to [Hussein Habibi Juybari](https://github.com/Husseinhj))
* Add Intercept Dialog dismiss event
* Improve how to customize the library in the readme file

# [2.3.17] - 2022-08-23

* Migrate to Kotlin 1.7.10
* Update internal dependencies
* Let user pick multiple files in the gallery mode
* Let user define the output format

# [2.1.16] - 2022-06-22

* Improve document on how to provide both camera and gallery
* List other gallery apps on gallery choose mode
* Handle an exception on creating a new file while trying to crop the image
* Add Russian translation
* Add Italy(italian) translation

# [2.1.15] - 2021-11-16

* Update internal dependencies
* Improve support for front camera
* Target SDK 31

# [2.1.14] - 2021-10-20

* Migrate to Kotlin 1.5.31
* Update internal dependencies
  * Fix an issue if image is corrupted
  * Add Bengali translation
  * Add Dutch translation

# [2.1.13] - 2021-08-06

  * Migrate to Kotlin 1.5.21
  * Update internal dependencies
  * Fix typo in German translation
  * Add French translation

# [2.1.12] - 2021-06-14

  * Add free style crop option - cropFreeStyle()
  * Add Brizilian Portuguese translation
  * Add Russian translation
  * Update internal dependencies

# [2.1.11] - 2021-05-29

  * Migrate to Kotlin 1.5.10
  * Add Uzbekistan translation
  * Remove unused string resources
  * Update internal dependencies

# [2.1.10] - 2021-05-16

  * Fix false-positive file not found issue
  * Fix show image issue
  * Add jvm static annotations
  * Improve readme and the sample app

# [2.1.9] - 2021-05-15

  * Update readme
  * Some minor improvements
  * Add Norwegian translation

# [2.1.8] - 2021-05-11

  * Update readme
  * Migrate to Kotlin 1.5.0
  * Resolve ktlint warnings
  * Move necessary permissions into the library

# [2.1.7] - 2021-05-07

  * Fix permission issue on release mode
  * Remove Java 8 Desugering
  * Disable multidex
  * Update readme

# [2.1.6] - 2021-05-05

  * Fix select image issue on API 29
  * Fix capture image by camera on API 29
  * Use Uri instead of File
  * Enable multidex
  * Update gradle plugin to 4.2.0
  * Update gradle wrapper to 7.0
  * Add Java 8 Desugering
  * Improve readme file

# [2.0.6] - 2021-05-03

  * Update internal dependencies
  * Update demo pictures

# [2.0.5] - 2021-05-01

  * Fix pick the image from a sub-folder in gallery issue
  * FIx pick the image from download folder on Android API 29

# [2.0.4] - 2021-04-30

  * Refactor `CompressionProvider.kt`
  * `fun compress(maxSize: Int): Builder` has been removed
  * Refactor `Image maxResultSize`
  * `AsyncTask` replaced with Coroutines
  * `startActivityForResult` has been removed
  * `InlineActivityResult` dependency has been removed
  * New Android Activity Result API added
  * Add Arabic translation

# [1.8.4] - 2021-04-16

  * Add German translation
  * Add Swedish translation

# [1.8.3] - 2021-04-14

  * Some minor improvements
  * Update Gradle to 7.0
  * Add missing uCrop translation
  * Fix cannot access androidx.lifecycle.HasDefaultViewModelProviderFactory issue
  * Add italian translation

# [1.8.2] - 2021-04-10
  * Internal improvements
  * Use Kotlin v1.4.32
  * Update AGP to 1.4.3
  * Let developer set requestLegacyExternalStorage if needed

# [1.8.1] - 2021-03-17
  * Fixed camera capture not working
  * Decrease target sdk from 30 to 29
  * Rebasing

# [1.8] - 2020-12-22

## Added
  * Added dialog dismiss listener (Special Thanks to [kibotu](https://github.com/kibotu))
  * Added text localization (Special Thanks to [yamin8000](https://github.com/yamin8000) and Jose Bravo)

## Changed
  * Fixed crash issue on missing camera app [#69](https://github.com/Dhaval2404/ImagePicker/issues/69)
  * Fixed issue selecting images from download folder [#86](https://github.com/Dhaval2404/ImagePicker/issues/86)
  * Fixed exif information lost issue [#121](https://github.com/Dhaval2404/ImagePicker/issues/121)
  * Fixed crash issue on large image crop [#122](https://github.com/Dhaval2404/ImagePicker/issues/122)
  * Fixed saving image in cache issue [#127](https://github.com/Dhaval2404/ImagePicker/issues/127)

# [1.7.10] - 2020-11-23

## Changed
  * Update internal libraries
  * Use Kotlin v1.4.20

# [1.7.9] - 2020-11-22

## Changed
  * Add bintray

# [1.7.8] - 2020-11-20

## Changed
  * Increase external crop library version
  * Increase target sdk version
  * Add oval crop feature

# [1.7.7] - 2020-11-18

## Changed
  * Remove extra language
  * Update libraries version

# [1.7.6] - 2020-11-13

## Changed
  * Added front camera

# [1.7.5] - 2020-08-30

## Changed
  * Added Polish text translation [#115](https://github.com/Dhaval2404/ImagePicker/issues/115) (Special Thanks to [MarcelKijanka](https://github.com/MarcelKijanka))
  * Failed to find configured root exception [#116](https://github.com/Dhaval2404/ImagePicker/issues/116)

# [1.7.4] - 2020-08-02

## Changed
  * Fixed PNG image saved as JPG after compress issue [#105](https://github.com/Dhaval2404/ImagePicker/issues/105)

# [1.7.3] - 2020-07-18

## Changed
  * Fixed PNG image saved as JPG after crop issue [#94](https://github.com/Dhaval2404/ImagePicker/issues/94)

# [1.7.2] - 2020-07-14

## Changed
  * Fixed .crop() opening gallery or camera twice [#32](https://github.com/Dhaval2404/ImagePicker/issues/32)
  * Fixed UCropActivity Crash Android 4.4 (KiKat) [#82](https://github.com/Dhaval2404/ImagePicker/issues/82)

# [1.7.1] - 2020-03-26

## Changed
  * Fixed The application could not be installed: INSTALL_FAILED_CONFLICTING_PROVIDER issue [#67](https://github.com/Dhaval2404/ImagePicker/issues/67)

# [1.7] - 2020-03-23

## Changed
  * Added option to limit MIME types while choosing a gallery image (Special Thanks to [Marchuck](https://github.com/Marchuck))
  * Introduced ImageProviderInterceptor, Can be used for analytics (Special Thanks to [Marchuck](https://github.com/Marchuck))
  * Fixed FileProvider of the library clashes with the FileProvider of the app [#51](https://github.com/Dhaval2404/ImagePicker/issues/51) (Special Thanks to [OyaCanli](https://github.com/OyaCanli))
  * Added option to set Storage Directory [#52](https://github.com/Dhaval2404/ImagePicker/issues/52)
  * Fixed NullPointerException in FileUriUtils.getPathFromRemoteUri()  [#61](https://github.com/Dhaval2404/ImagePicker/issues/61) (Special Thanks to [himphen](https://github.com/himphen))

# [1.6] - 2020-01-06

## Changed
  * Improved UI/UX of sample app
  * Removed Bitmap Deprecated Property [#33](https://github.com/Dhaval2404/ImagePicker/issues/33) (Special Thanks to [nauhalf](https://github.com/nauhalf))
  * Camera opens twice when "Don't keep activities" option is ON [#41](https://github.com/Dhaval2404/ImagePicker/issues/41) (Special Thanks to [benji101](https://github.com/benji101))
  * Fixed uCrop Crash Issue [#42](https://github.com/Dhaval2404/ImagePicker/issues/42)

# [1.5] - 2019-10-14

## Added
  * Added Option for Dynamic Crop Ratio. Let User choose aspect ratio [#36](https://github.com/Dhaval2404/ImagePicker/issues/36) (Special Thanks to [Dor-Sloim](https://github.com/Dor-Sloim))

## Changed
  * Fixed app crash issue, due to Camera Permission in manifest [#34](https://github.com/Dhaval2404/ImagePicker/issues/34)

# [1.4] - 2019-09-03

## Changed
  * Optimized Uri to File Conversion (Inspired by [Flutter ImagePicker](https://github.com/flutter/plugins/tree/master/packages/image_picker))
## Removed
  * Removed redundant CAMERA permission [#26](https://github.com/Dhaval2404/ImagePicker/issues/26) (Special Thanks to [PerrchicK](https://github.com/PerrchicK))

# [1.3] - 2019-07-24

## Added
  * Sample app made compatible with Android Kitkat 4.4+ (API 19)

## Changed
  * Fixed Uri to File Conversion issue [#8](https://github.com/Dhaval2404/ImagePicker/issues/8) (Special Thanks to [squeeish](https://github.com/squeeish))

# [1.2] - 2019-05-13

## Added
  * Added Support for Inline Activity Result(Special Thanks to [soareseneves](https://github.com/soareseneves))

## Changed
  * Fixed issue [#6](https://github.com/Dhaval2404/ImagePicker/issues/6)

# [1.1] - 2019-04-02

## Changed
  * Optimized Compression Logic
  * Replace white screen with transparent one.

# [1.0] - 2019-02-11

## Added

* Pick Gallery Image
* Capture Camera Image
* Crop Image(Its based on [uCrop](https://github.com/Yalantis/uCrop))
* Compress Image(Compress image based on resolution and size)
* Handle Runtime Permission for Camera and Storage
* Retrieve Image Result as File, File Path as String or Uri object

[Unreleased]: https://github.com/Drjacky/ImagePicker/compare/v2.3.22...HEAD

[2.3.22]: https://github.com/Drjacky/ImagePicker/compare/v2.1.21...v2.3.22

[2.3.21]: https://github.com/Drjacky/ImagePicker/compare/v2.1.20...v2.3.21

[2.3.20]: https://github.com/Drjacky/ImagePicker/compare/v2.1.19...v2.3.20

[2.3.19]: https://github.com/Drjacky/ImagePicker/compare/v2.1.18...v2.3.19

[2.3.18]: https://github.com/Drjacky/ImagePicker/compare/v2.1.17...v2.3.18

[2.3.17]: https://github.com/Drjacky/ImagePicker/compare/v2.1.16...v2.3.17

[2.1.16]: https://github.com/Drjacky/ImagePicker/compare/v2.1.15...v2.1.16

[2.1.15]: https://github.com/Drjacky/ImagePicker/compare/v2.1.14...v2.1.15

[2.1.14]: https://github.com/Drjacky/ImagePicker/compare/v2.1.13...v2.1.14

[2.1.13]: https://github.com/Drjacky/ImagePicker/compare/v2.1.12...v2.1.13

[2.1.12]: https://github.com/Drjacky/ImagePicker/compare/v2.1.11...v2.1.12

[2.1.11]: https://github.com/Drjacky/ImagePicker/compare/v2.1.10...v2.1.11

[2.1.10]: https://github.com/Drjacky/ImagePicker/compare/v2.1.9...v2.1.10

[2.1.9]: https://github.com/Drjacky/ImagePicker/compare/v2.1.8...v2.1.9

[2.1.8]: https://github.com/Drjacky/ImagePicker/compare/v2.1.7...v2.1.8

[2.1.7]: https://github.com/Drjacky/ImagePicker/compare/v2.1.6...v2.1.7

[2.1.6]: https://github.com/Drjacky/ImagePicker/compare/v2.0.6...v2.1.6
[2.0.6]: https://github.com/Drjacky/ImagePicker/compare/v2.0.5...v2.0.6
[2.0.5]: https://github.com/Drjacky/ImagePicker/compare/v2.0.4...v2.0.5
[2.0.4]: https://github.com/Drjacky/ImagePicker/compare/v1.8.4...v2.0.4
[1.8.4]: https://github.com/Drjacky/ImagePicker/compare/v1.8.3...v1.8.4
[1.8.3]: https://github.com/Drjacky/ImagePicker/compare/v1.8.2...v1.8.3
[1.8.2]: https://github.com/Drjacky/ImagePicker/compare/v1.8.1...v1.8.2
[1.8.1]: https://github.com/Drjacky/ImagePicker/compare/v1.7.10...v1.8.1
[1.7.10]: https://github.com/Drjacky/ImagePicker/compare/v1.7.9...v1.7.10
[1.7.9]: https://github.com/Drjacky/ImagePicker/compare/v1.7.8...v1.7.9
[1.7.8]: https://github.com/Drjacky/ImagePicker/compare/v1.7.7...v1.7.8
[1.7.7]: https://github.com/Drjacky/ImagePicker/compare/v1.7.6...v1.7.7
[1.7.6]: https://github.com/Drjacky/ImagePicker/compare/v1.7.5...v1.7.6
[1.7.5]: https://github.com/Dhaval2404/ImagePicker/compare/v1.7.4...v1.7.5
[1.7.4]: https://github.com/Dhaval2404/ImagePicker/compare/v1.7.3...v1.7.4
[1.7.3]: https://github.com/Dhaval2404/ImagePicker/compare/v1.7.2...v1.7.3
[1.7.2]: https://github.com/Dhaval2404/ImagePicker/compare/v1.7.1...v1.7.2
[1.7.1]: https://github.com/Dhaval2404/ImagePicker/compare/v1.7...v1.7.1
[1.7]: https://github.com/Dhaval2404/ImagePicker/compare/v1.6...v1.7
[1.6]: https://github.com/Dhaval2404/ImagePicker/compare/v1.5...v1.6
[1.5]: https://github.com/Dhaval2404/ImagePicker/compare/v1.4...v1.5
[1.4]: https://github.com/Dhaval2404/ImagePicker/compare/v1.3...v1.4
[1.3]: https://github.com/Dhaval2404/ImagePicker/compare/v1.2...v1.3
[1.2]: https://github.com/Dhaval2404/ImagePicker/compare/v1.1...v1.2
[1.1]: https://github.com/Dhaval2404/ImagePicker/compare/v1.0...v1.1
[1.0]: https://github.com/Dhaval2404/ImagePicker/tree/v1.0

