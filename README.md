# 🔐 CodeVault

A clean, professional Android application for managing and discovering voucher codes from Amazon, Flipkart, and Google Play Store.

## ✨ Features

✅ **Clean White UI** - Professional and minimalist design
✅ **3 Major Platforms** - Amazon, Flipkart, Play Store
✅ **Smooth Animations** - Click animations for better UX
✅ **Random Code Generation** - Voucher codes with 6-digit PINs
✅ **Copy to Clipboard** - Easy code sharing
✅ **Discount Info** - View discount percentages

## 📱 Screenshots

- **HomeScreen**: 3 platform buttons with emojis
- **CodesScreen**: Voucher codes with PIN and discount info
- **Smooth Transitions**: Scale animations on click

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Min SDK**: 24
- **Target SDK**: 34

## 🚀 How to Build

```bash
# Clone the repository
git clone https://github.com/vanshearning/CodeVault.git
cd CodeVault

# Build APK
./gradlew assembleDebug

# APK location
app/build/outputs/apk/debug/app-debug.apk
```

## 📦 Installation

1. Connect your Android device or open an emulator
2. Run: `./gradlew installDebug`
3. Or transfer the APK file and install manually

## 📝 Usage

1. **Open the app** - See 3 platform buttons
2. **Click a platform** - View voucher codes
3. **Click any code** - Copy to clipboard
4. **Back button** - Return to home

## 🎨 Customization

- Change colors in `ui/theme/Theme.kt`
- Modify discount values in `utils/CodeGenerator.kt`
- Update platform names in `ui/screens/HomeScreen.kt`

## 📄 License

MIT License - Free to use and modify

---

**Made with ❤️ by CodeVault**