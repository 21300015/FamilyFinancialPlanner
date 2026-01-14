# Setup Instructions

## Quick Start Guide

Follow these steps to set up the Family Financial Planner project:

### 1. Open Project in Android Studio

1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to the project folder
4. Click "OK"

### 2. Configure Local Properties

1. Copy `local.properties.example` to `local.properties`
2. Open `local.properties`
3. Add your configuration:
   ```
   GOOGLE_SHEETS_SPREADSHEET_ID=your_sheet_id_here
   GOOGLE_DRIVE_FOLDER_ID=your_drive_folder_id_here
   ```

### 3. Sync Gradle

1. Click "Sync Now" when prompted
2. Wait for Gradle sync to complete
3. Resolve any dependency issues if they occur

### 4. Set Up Google Cloud Project

1. Go to [Google Cloud Console](https://console.cloud.google.com/)
2. Create a new project or select existing
3. Enable APIs:
   - Google Sheets API v4
   - Google Drive API v3
   - Google Sign-In API
4. Create OAuth 2.0 credentials (Android)
5. Configure OAuth consent screen

### 5. Create Google Sheets Template

1. Create a new Google Sheet
2. Create all 11 sheets as specified in PROJECT_PLAN.md
3. Share the sheet with both users' Google accounts
4. Copy the Sheet ID from the URL
5. Add Sheet ID to `local.properties`

### 6. Create Google Drive Folder

1. Create a folder in Google Drive for invoices
2. Share the folder with both users' Google accounts
3. Copy the Folder ID from the URL
4. Add Folder ID to `local.properties`

### 7. Build and Run

1. Connect an Android device or start an emulator
2. Click "Run" button or press Shift+F10
3. The app should install and launch

## Next Steps

1. Implement authentication (Google Sign-In)
2. Set up Google Sheets API integration
3. Create data models
4. Implement repository pattern
5. Build UI screens

Refer to `IMPLEMENTATION_GUIDE.md` for detailed step-by-step instructions.

## Troubleshooting

### Gradle Sync Failed
- Check internet connection
- Verify Gradle version compatibility
- Invalidate caches: File > Invalidate Caches / Restart

### Build Errors
- Clean project: Build > Clean Project
- Rebuild project: Build > Rebuild Project
- Check Android SDK version compatibility

### API Errors
- Verify API keys in `local.properties`
- Check Google Cloud Console API enablement
- Verify OAuth credentials configuration

