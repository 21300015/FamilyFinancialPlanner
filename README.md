# Family Financial Planner

A collaborative Android app for couples to track their family finances using Google Sheets as the database backend.

## Features

- **Dual User System**: Both husband and wife can access the same financial data
- **Income/Expense Tracking**: Track regular and non-regular income, various spending types
- **Children Spending**: Dedicated tracking for children daily and monthly expenses
- **Recurring Bills**: Manage and track recurring bills with notifications
- **Invoice Management**: Capture receipts from camera, upload PDFs/images
- **AI Analysis**: Intelligent financial insights and recommendations
- **Forecasting**: Predict financial situation based on upcoming bills
- **Notifications**: Past due and incoming bill reminders

## Tech Stack

- **Language**: Kotlin
- **Architecture**: MVVM with Clean Architecture
- **Database**: Google Sheets API + Room (offline cache)
- **Storage**: Google Drive API (for invoices)
- **Dependency Injection**: Hilt
- **UI**: Material Design Components
- **Charts**: MPAndroidChart
- **Camera**: CameraX
- **OCR**: ML Kit Text Recognition

## Setup Instructions

### 1. Prerequisites

- Android Studio (latest stable version)
- Android SDK (API Level 24+)
- Google Cloud Project with APIs enabled

### 2. Configuration

1. Copy `local.properties.example` to `local.properties`
2. Fill in your Google Sheets and Drive IDs:
   ```
   GOOGLE_SHEETS_SPREADSHEET_ID=your_sheet_id
   GOOGLE_DRIVE_FOLDER_ID=your_folder_id
   ```

3. Create Google Sheets template with all 11 sheets (see PROJECT_PLAN.md)

4. Set up OAuth 2.0 credentials in Google Cloud Console

### 3. Build

```bash
./gradlew build
```

### 4. Run

```bash
./gradlew installDebug
```

## Project Structure

```
app/src/main/java/com/familyfinancial/
├── data/
│   ├── local/          # Room Database
│   ├── remote/         # Google Sheets/Drive API
│   ├── repository/     # Repository implementations
│   └── invoice/        # Invoice management
├── domain/
│   ├── model/          # Data models
│   └── usecase/        # Business logic
├── ui/
│   ├── dashboard/
│   ├── transactions/
│   ├── categories/
│   ├── recurringbills/
│   ├── forecast/
│   ├── children/
│   ├── invoices/
│   ├── reports/
│   ├── aianalysis/
│   ├── notifications/
│   └── settings/
├── ai/                 # AI/ML components
├── camera/             # Camera functionality
├── ocr/                # OCR processing
└── di/                 # Dependency Injection
```

## Documentation

- **PROJECT_PLAN.md**: Comprehensive project plan with all features
- **IMPLEMENTATION_GUIDE.md**: Step-by-step implementation guide
- **QUICK_START_CHECKLIST.txt**: Development checklist
- **PROJECT_SUMMARY.txt**: Project overview and goals

## Development Phases

1. **Phase 1** (Week 1-2): Foundation - Setup, authentication, basic structure
2. **Phase 2** (Week 3-4): Core features - API integration, CRUD operations
3. **Phase 3** (Week 5-6): UI development - All screens and navigation
4. **Phase 4** (Week 7-8): Advanced features - OCR, AI analysis, reports
5. **Phase 5** (Week 9-10): Testing and polish
6. **Phase 6** (Week 11-12): Deployment

## License

[Add your license here]

## Contributing

[Add contribution guidelines here]

