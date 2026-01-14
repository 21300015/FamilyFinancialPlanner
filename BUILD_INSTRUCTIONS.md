# Build Instructions

## Option 1: Build Using Android Studio (Recommended)

1. **Open Project in Android Studio**
   - Launch Android Studio
   - Select "Open" or "Open an Existing Project"
   - Navigate to the project folder
   - Click "OK"

2. **Sync Gradle**
   - Android Studio will automatically detect the project
   - Click "Sync Now" when prompted
   - Wait for Gradle sync to complete (this will download the Gradle wrapper JAR automatically)

3. **Build Project**
   - Go to `Build` menu → `Make Project` (or press `Ctrl+F9`)
   - Or click the "Build" button in the toolbar
   - Wait for build to complete

4. **Run Project**
   - Connect an Android device or start an emulator
   - Click the "Run" button (green play icon) or press `Shift+F10`
   - The app will build and install on your device/emulator

## Option 2: Build Using Command Line

### Prerequisites
- Java JDK 17 or higher installed
- JAVA_HOME environment variable set

### Steps

1. **Initialize Gradle Wrapper** (if not already done)
   ```bash
   # If you have Gradle installed globally
   gradle wrapper
   
   # Or download Gradle wrapper manually
   # The wrapper JAR will be downloaded on first build
   ```

2. **Build the Project**
   ```bash
   # Windows
   gradlew.bat build
   
   # Linux/Mac
   ./gradlew build
   ```

3. **Install on Device**
   ```bash
   # Windows
   gradlew.bat installDebug
   
   # Linux/Mac
   ./gradlew installDebug
   ```

## Troubleshooting

### Issue: Gradle Wrapper JAR Missing
**Solution:** 
- Open the project in Android Studio - it will automatically download the wrapper
- Or run `gradle wrapper` if you have Gradle installed globally

### Issue: Build Fails with "SDK not found"
**Solution:**
- Open Android Studio
- Go to `File` → `Project Structure` → `SDK Location`
- Set Android SDK location
- Sync project again

### Issue: Dependencies Not Found
**Solution:**
- Check internet connection
- Go to `File` → `Invalidate Caches / Restart`
- Select "Invalidate and Restart"
- Sync project again

### Issue: local.properties Missing
**Solution:**
- Copy `local.properties.example` to `local.properties`
- Add your Google Sheets and Drive IDs (optional for initial build)
- The build will work without these, but API features won't function

## First Time Setup Checklist

- [ ] Open project in Android Studio
- [ ] Wait for Gradle sync to complete
- [ ] Resolve any dependency issues
- [ ] Create `local.properties` file (optional for initial build)
- [ ] Build project successfully
- [ ] Run on device/emulator

## Build Variants

- **Debug**: Development build with debugging enabled
- **Release**: Production build (requires signing configuration)

To switch build variants in Android Studio:
1. Go to `Build` → `Select Build Variant`
2. Choose `debug` or `release`

## Next Steps After Successful Build

1. Set up Google Cloud Project (see SETUP_INSTRUCTIONS.md)
2. Configure OAuth credentials
3. Create Google Sheets template
4. Start implementing features (see IMPLEMENTATION_GUIDE.md)

