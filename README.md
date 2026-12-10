# Lab 02 – Hello World across Mobile Frameworks

- **Họ tên:** Cao Le Phuc Thinh
- **MSSV:** 24090024
- **Video demo:** <!-- TODO: dán link video -->

Cùng một ứng dụng bộ đếm được xây dựng trên 3 framework. Mỗi app hiển thị "Hello World – [Tên framework]", họ tên, MSSV, bộ đếm bắt đầu từ 0 và 3 nút **−**, **Reset**, **+**. Cả 3 app đều chạy trên máy ảo Android **Medium Phone API 37.0** (Android 17, x86_64).

| Thư mục | Framework | Ngôn ngữ | File chính |
|---|---|---|---|
| [`compose_counter/`](compose_counter) | Jetpack Compose | Kotlin | `app/src/main/java/com/example/compose_counter/MainActivity.kt` |
| [`flutter_counter/`](flutter_counter) | Flutter | Dart | `lib/main.dart` |
| [`rn_counter/`](rn_counter) | React Native (Expo) | JavaScript | `App.js` |

---

## 1. Môi trường cài đặt

**Máy:** Windows 11. Dùng chung Android SDK và emulator cho cả 3 project.

| Thành phần | Phiên bản / Vị trí |
|---|---|
| Android Studio | Cài tại `D:\Mobile` (JDK đi kèm: OpenJDK 25) |
| Android SDK | `C:\Users\ACER\AppData\Local\Android\Sdk`, Platform android-36 và android-37, Build-tools 36.0.0 |
| Android SDK Command-line Tools | latest |
| Android Emulator | 37.3.10 |
| Android SDK Platform-Tools | 37.0.3 |
| NDK (Side by side) | 30.0.16248370 |
| Flutter / Dart | Flutter 3.50.2 (stable), Dart 3.14.2, DevTools 2.61.0. SDK tại `D:\flutter_windows_3.50.2-stable\flutter` |
| Node.js / npm | v24.19.0 / 11.17.0 |
| Expo / React Native | Expo SDK ~58.1.2, React Native 0.88.2, React 19.3.0 |
| IDE | Android Studio (Compose, Flutter), VS Code (React Native) |

### 1.1 Jetpack Compose

1. Dùng lại Android Studio và Android SDK từ Lab 01.
2. **New Project → Phone and large screens → Empty Activity** (template Compose, ngôn ngữ Kotlin).
3. Viết composable `CounterScreen`, quản lý trạng thái bằng `remember { mutableStateOf(0) }`.
4. Gradle build thành công và chạy trên emulator.

**SDK Manager** (Command-line Tools, NDK, Emulator, Platform-Tools đã cài):

![SDK Manager](screenshots/compose-sdk-manager.png)

**Ứng dụng Compose chạy trên emulator:**

![Compose app running](screenshots/compose-app-running.webp)

### 1.2 Flutter

1. Tải `flutter_windows_3.50.2-stable.zip` và giải nén vào `D:\flutter_windows_3.50.2-stable\` (đường dẫn không có dấu cách).
2. Thêm `D:\flutter_windows_3.50.2-stable\flutter\bin` vào biến môi trường **Path** của user.
3. Kiểm tra bằng `flutter --version`.
4. Cài **Android SDK Command-line Tools** trong SDK Manager, rồi chạy `flutter doctor --android-licenses` và chấp nhận tất cả.
5. `flutter doctor -v` báo **No issues found!**
6. `flutter devices` nhận `sdk gphone64 x86 64 • emulator-5554 • android-x64`.
7. Tạo project bằng `flutter create flutter_counter` và cài **NDK** (xem mục 2).
8. Chạy `flutter run -d emulator-5554`, rồi thử Hot Reload bằng phím `r`.

**`flutter --version` và `flutter doctor -v`:**

![flutter --version, flutter doctor -v](screenshots/flutter-version-doctor.webp)

**`flutter devices`:**

```text
PS D:\Mobile Develop> flutter devices
Found 4 connected devices:
  sdk gphone64 x86 64 (mobile) • emulator-5554 • android-x64    • Android 17 (API 37) (emulator)
  Windows (desktop)            • windows       • windows-x64    • Microsoft Windows [Version 10.0.26300.10248]
  Chrome (web)                 • chrome        • web-javascript • Google Chrome 158.0.8127.108
  Edge (web)                   • edge          • web-javascript • Microsoft Edge 153.0.4234.32
```

**Ứng dụng Flutter chạy trên Android emulator:**

![Flutter app on Android](screenshots/flutter-app-android.webp)

**Hot Reload** (`Reloaded 1 of 757 libraries in 364ms`):

![Flutter Hot Reload](screenshots/flutter-hot-reload.png)

### 1.3 React Native (Expo)

1. Node.js LTS và npm đã có sẵn: `node -v` cho v24.19.0, `npm -v` cho 11.17.0.
2. `npx create-expo-app@latest rn_counter --template blank`
3. Mở thư mục bằng VS Code và viết `App.js` dùng `useState()` với `onPress`.
4. `npx expo-doctor` báo **20/20 checks passed. No issues detected!**
5. Chạy `npx expo start` rồi nhấn `a`. Expo tự cài Expo Go lên emulator và mở app.
6. Thử Fast Refresh: sửa `App.js`, nhấn Ctrl+S, app cập nhật ngay.

**`node -v` và `npm -v`:**

![node -v, npm -v](screenshots/rn-node-npm.png)

**`npx expo-doctor`, `npx expo start` và ứng dụng chạy trên emulator qua Expo Go:**

![expo-doctor, expo start, app running](screenshots/rn-expo-doctor-start-app.webp)

**Metro bundler build thành công cho Android:**

![expo start bundled](screenshots/rn-expo-start-bundled.webp)

### Cách chạy lại từng project

```bash
# Jetpack Compose: mở compose_counter/ bằng Android Studio rồi bấm Run

# Flutter
cd flutter_counter
flutter pub get
flutter run -d emulator-5554

# React Native
cd rn_counter
npm install
npx expo start   # nhấn "a" để mở trên Android emulator
```

---

## 2. Lỗi gặp phải và cách khắc phục

| # | Lỗi | Nguyên nhân | Cách khắc phục |
|---|---|---|---|
| 1 | (Lab 01) Project tạo ra là Kotlin + Compose, không giống video (Java + XML) | Template **Empty Activity** mặc định đã là Compose | Chọn template **Empty Views Activity** và Language = Java |
| 2 | (Lab 01) `Directory ... does not contain a Gradle build` | Thư mục project cũ đã bị xoá, chỉ còn `.idea` | Đóng project, xoá thư mục cũ, tạo project mới |
| 3 | (Lab 01) `cannot find symbol class TextView` / `View` | Thiếu `import android.widget.TextView;` và `import android.view.View;` | Thêm import (Alt+Enter), bật Auto Import |
| 4 | (Lab 01) `Component activation exception` khi Run | Emulator vừa khởi động, launcher chưa sẵn sàng | Đợi emulator khởi động xong rồi Run lại |
| 5 | Cảnh báo `Save location should not contain whitespace` | Đường dẫn `D:\Mobile Develop\...` có dấu cách | Đặt Flutter SDK ở đường dẫn không có dấu cách |
| 6 | Flutter: `cmdline-tools component is missing`, `Android license status unknown` | Chưa cài Command-line Tools và chưa chấp nhận license | Cài **Android SDK Command-line Tools (latest)** trong SDK Manager, chạy `flutter doctor --android-licenses` |
| 7 | Cài plugin Flutter trong Android Studio: `Connection reset` | Mạng bị ngắt khi tải từ JetBrains Marketplace | Dùng extension Flutter/Dart trong VS Code, hoặc thử lại sau |
| 8 | `cd D:\...` trong cmd không chuyển ổ | Lệnh `cd` của cmd không đổi ổ đĩa | Dùng `cd /d "D:\..."` hoặc dùng PowerShell |
| 9 | `flutter run` chỉ chạy trên Windows (desktop) | Emulator chưa bật, IDE chọn thiết bị Windows | Bật emulator, chọn `emulator-5554` |
| 10 | `No pubspec.yaml file found` | Chạy `flutter run` ngoài thư mục project | `cd` vào `flutter_counter` trước |
| 11 | `Android sdkmanager did not install NDK 28.2.13676358` | Flutter đòi đúng NDK 28.2, Gradle không tự tải được (sdkmanager đã bị thay bằng Android CLI) | Cài NDK qua SDK Manager (bản 30.0.16248370), đặt `ndkVersion = "30.0.16248370"` trong `flutter_counter/android/app/build.gradle.kts` |
| 12 | `rn_counter` có sẵn repo git riêng | `create-expo-app` tự chạy `git init` | Xoá `rn_counter/.git` trước khi tạo repo chung cho Lab02 |

### Ảnh minh hoạ lỗi

**Lỗi 1: template Empty Activity tạo project Kotlin + Compose.** Cách sửa: chọn **Empty Views Activity**.

![Compose instead of Java](screenshots/err01-compose-instead-of-java.webp)
![Empty Views Activity](screenshots/err01-fix-empty-views-activity.png)

**Lỗi 2: `does not contain a Gradle build`.**

![No Gradle build](screenshots/err02-no-gradle-build.webp)

**Lỗi 3: `cannot find symbol class TextView`.**

![Cannot find TextView](screenshots/err03-cannot-find-textview.webp)

**Lỗi 4: `Component activation exception`.**

![Component activation exception](screenshots/err04-component-activation.webp)

**Lỗi 7: cài plugin Flutter trong Android Studio bị `Connection reset`.**

![Plugin connection reset](screenshots/err07-plugin-connection-reset.png)

**Lỗi 9: `flutter run` chạy trên Windows thay vì Android.**

![Flutter on Windows](screenshots/flutter-app-windows.webp)

**Lỗi 11: thiếu NDK khi build Flutter cho Android.**

```text
Package ndk not found.
Package 28.2.13676358 not found.

FAILURE: Build failed with an exception.

* Where:
Build file 'D:\Mobile Develop\Lab\Lab2\flutter_counter\android\build.gradle.kts' line: 19

* What went wrong:
A problem occurred configuring project ':app'.
> Android sdkmanager did not install NDK 28.2.13676358 into C:\Users\ACER\AppData\Local\Android\sdk.

BUILD FAILED in 3m 28s
Error: Gradle task assembleDebug failed with exit code 1
```

---

## 3. So sánh framework

| Tiêu chí | Android Java (Lab 01) | Jetpack Compose | Flutter | React Native (Expo) |
|---|---|---|---|---|
| **Ngôn ngữ** | Java + XML | Kotlin | Dart | JavaScript / TypeScript |
| **Công cụ** | Android Studio, Android SDK | Android Studio, Android SDK | Flutter SDK, Android Studio / VS Code, Android SDK | Node.js, npm, Expo CLI, VS Code, Expo Go |
| **Độ khó cài đặt** | Dễ: chỉ cần Android Studio | Dễ: dùng lại môi trường Lab 01 | Khó nhất: PATH, cmdline-tools, license, NDK | Trung bình: Node + `npx`, Expo tự cài Expo Go |
| **Cấu trúc dự án** | `java/` (Activity) + `res/layout/*.xml` + Gradle | Chỉ có code Kotlin (`MainActivity.kt`), không có layout XML, + Gradle | `lib/main.dart`, `pubspec.yaml`, thư mục native `android/ ios/ web/ windows/ ...` | `App.js`, `index.js`, `package.json`, `app.json`, `node_modules/` |
| **Thành phần UI** | View: `TextView`, `FloatingActionButton` trong ConstraintLayout | Composable: `Text`, `Button`, `Column`, `Row` | Widget: `Text`, `ElevatedButton`, `Column`, `Row`, `Scaffold` | Component: `View`, `Text`, `Pressable`, `StyleSheet` |
| **Xử lý sự kiện** | `setOnClickListener(...)` (anonymous class, lambda, `implements`, `android:onClick`) | `onClick = { ... }` | `onPressed: () { ... }` | `onPress={() => ...}` |
| **Quản lý trạng thái** | Tự đọc và ghi giá trị vào `TextView` (imperative) | `remember { mutableStateOf(0) }`, UI tự recompose | `StatefulWidget` + `setState()` | Hook `useState()` |
| **Hot Reload / Fast Refresh** | Không có, phải build và cài lại (Apply Changes có giới hạn) | Live Edit / Apply Changes, có giới hạn | Hot Reload (`r`) rất nhanh (~0,4 s), giữ nguyên trạng thái | Fast Refresh khi lưu file, giữ nguyên trạng thái |
| **Nền tảng hỗ trợ** | Android | Android (đa nền tảng qua Compose Multiplatform) | Android, iOS, Web, Windows, macOS, Linux | Android, iOS, Web |
| **Trải nghiệm** | <!-- TODO: cảm nhận của bạn --> | <!-- TODO --> | <!-- TODO --> | <!-- TODO --> |

### Câu hỏi

**1. Framework nào dễ cài đặt nhất và dễ lập trình nhất?**

<!-- TODO: trả lời theo trải nghiệm của bạn. Gợi ý: Compose dễ cài nhất (dùng lại môi trường Lab 01); React Native/Flutter dễ lập trình vì có Hot Reload / Fast Refresh và code UI ngắn gọn. -->

**2. Bạn gặp lỗi gì và đã khắc phục như thế nào?**

Xem chi tiết ở [mục 2](#2-lỗi-gặp-phải-và-cách-khắc-phục). Lỗi tốn thời gian nhất là Flutter không build được cho Android vì thiếu NDK 28.2.13676358. Gradle không tự tải được, nên phải cài NDK thủ công qua SDK Manager và chỉ định `ndkVersion` trong `build.gradle.kts`.

**3. Bạn chọn framework nào cho đồ án cuối kỳ? Vì sao?**

<!-- TODO: lựa chọn của bạn và lý do -->

---

## 4. Thử thách tự chọn

Đã làm 2 thử thách, áp dụng cho cả 3 project:

### 4.1 Ngăn giá trị âm

Bộ đếm không xuống dưới 0. Đang ở 0 mà bấm **−** thì vẫn giữ 0.

| Framework | Code |
|---|---|
| Jetpack Compose | `count = maxOf(0, count - 1)` |
| Flutter | `_count = _count > 0 ? _count - 1 : 0` |
| React Native | `setCount(Math.max(0, count - 1))` |

### 4.2 Nhấn giữ (long-press)

Nhấn giữ nút **+** để tăng 10. Nhấn giữ nút **−** để giảm 10, nhưng không xuống dưới 0.

| Framework | Cách xử lý nhấn giữ |
|---|---|
| Jetpack Compose | `Button` của Material3 không có nhấn giữ, nên tự tạo `CounterButton` bằng `Surface` + `Modifier.combinedClickable(onClick = ..., onLongClick = ...)` |
| Flutter | Thuộc tính `onLongPress` của `ElevatedButton` |
| React Native | Prop `onLongPress` của `Pressable` |
