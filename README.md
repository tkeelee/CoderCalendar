# 程序员老黄历 - CoderCalendar

这是一个基于最新安卓开发规范的应用程序，使用WebView加载"程序员老黄历"页面。

## 项目结构

- `app/src/main/java/com/tkee/codercalendar/` - 存放Java源代码
- `app/src/main/res/` - 存放资源文件（布局、字符串等）
- `app/src/main/assets/` - 存放Web资源文件
- `app/src/main/AndroidManifest.xml` - 应用清单文件

## 功能特点

- 使用WebView加载本地HTML页面
- 支持JavaScript执行
- 自动将assets中的文件复制到应用私有存储空间

## 构建步骤

### 方法1：使用本地Gradle

1. 确保已安装JDK 11+
2. 切换到项目根目录：`cd CoderCalendar`
3. 运行构建命令：`./gradlew assembleDebug`
4. 构建成功后，APK文件位于：`app/build/outputs/apk/debug/app-debug.apk`

### 方法2：使用Android Studio

1. 打开Android Studio
2. 选择"Open an Existing Project"
3. 选择CoderCalendar目录
4. 等待Gradle同步完成
5. 点击"Run"按钮或使用快捷键`Shift+F10`运行应用

## 注意事项

- 应用要求Android API级别24+（Android 7.0及以上）
- 请确保授予应用网络访问权限（仅用于JavaScript执行，不会访问外部网络）
