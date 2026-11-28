# Lab 8: Xác Thực Firebase (Firebase Authentication)

Ứng dụng Android giao diện cửa hàng bánh Pizza (**PIZZERIA**) tích hợp xác thực người dùng sử dụng **Kotlin**, **Jetpack Compose**, **Navigation Compose** và **Firebase Authentication**.

## Các chức năng chính
- **Điều hướng màn hình (`Screen.kt`, `MainActivity.kt`):** Thiết lập `sealed class Screen` và `Mynavigation()` sử dụng `NavHost` để chuyển đổi giữa 3 màn hình `SignIn`, `SignUp` và `HomeScreen`.
- **Đăng ký tài khoản (`SignUp.kt`):** Tạo tài khoản người dùng mới bằng Email & Password thông qua `FirebaseAuth.createUserWithEmailAndPassword()`.
- **Đăng nhập (`SignIn.kt`):** Xác thực tài khoản người dùng qua `FirebaseAuth.signInWithEmailAndPassword()` và chuyển hướng sang màn hình chính `HomeScreen`.
- **Trang chủ & Đăng xuất (`HomeScreen.kt`):** Giao diện chính **PIZZERIA** kèm nút **SignOut** gọi `FirebaseAuth.signOut()` để đăng xuất và quay về màn hình đăng nhập.

## Cấu trúc mã nguồn chính
- `app/src/main/java/com/example/midterm/Screen.kt`: Sealed class khai báo các route điều hướng (`home`, `signin`, `signup`)
- `app/src/main/java/com/example/midterm/MainActivity.kt`: Khởi tạo `Mynavigation()` và `NavHost`
- `app/src/main/java/com/example/midterm/SignIn.kt`: Giao diện & xử lý đăng nhập Firebase Authentication
- `app/src/main/java/com/example/midterm/SignUp.kt`: Giao diện & xử lý đăng ký tài khoản mới
- `app/src/main/java/com/example/midterm/HomeScreen.kt`: Giao diện trang chủ & xử lý đăng xuất (`SignOut`)
