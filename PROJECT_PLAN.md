# Family Financial Planner - Android App Development Plan

## 📋 Project Overview

**App Name:** Family Financial Planner  
**Platform:** Android (Native)  
**Database:** Google Sheets (Cloud-based)  
**Target Users:** Husband and Wife (Dual-user system)

### Core Concept

A collaborative financial tracking app where both spouses can access and view the same financial data from their individual Android devices. The app provides synchronized access to a shared Google Sheets database, allowing real-time financial tracking and transparency.

---

## 🎯 Key Features

### 1. **Dual User System**

- Separate login for Husband and Wife
- Both users access the same Google Sheets database
- Role-based access (both have view access, configurable permissions)

### 2. **Financial Tracking**

- Income tracking
  - Regular income (Salary, Regular Income)
  - Non-regular income (One-time, bonuses, gifts, etc.)
- Expense tracking
  - Spending types: Monthly, 3-month, 1-year, Upcoming ending bills
  - Category management (Food, Utilities, Entertainment, etc.)
  - Budget setting and monitoring
  - Transaction history
  - Monthly/Yearly summaries
- Upcoming Bills Management
  - Regular bills tracking (monthly subscriptions, utilities, etc.)
  - Upcoming spend forecasting
  - Bill reminders and notifications
    - Past due bill notifications (bills that are overdue)
    - Incoming bill notifications (upcoming bills before due date)
    - Customizable reminder timing (1 day, 3 days, 1 week before due)
    - Push notifications and in-app notifications
    - Notification preferences per bill
  - Recurring bill management
- Children Spending Tracking
  - Daily spending for children (meals, snacks, minimarket, pocket money, etc.)
  - Monthly regular spending for children (school fees, diapers, formula milk, etc.)
  - Per-child expense tracking (if multiple children)
  - Children-specific categories (School, Diapers, Formula, Daily Meals, etc.)
  - Monthly budget allocation for children expenses
- Invoice/Receipt Management
  - Capture receipt/invoice from camera
  - Upload PDF documents
  - Upload image files (JPG, PNG)
  - Attach invoices to transactions
  - View and manage uploaded invoices
  - OCR (Optical Character Recognition) for automatic data extraction (optional)
  - Invoice storage in Google Drive or local storage

### 3. **Google Sheets Integration**

- Real-time sync with Google Sheets
- Automatic backup to cloud
- Offline mode with sync when online
- Multiple sheets for different data types

### 4. **User Interface**

- Enhanced Dashboard
  - Financial overview with data mining capabilities
  - Comprehensive reporting and analysis
  - Forecast of upcoming bills
  - Financial situation forecast
  - Interactive charts and visualizations
- Transaction entry forms
  - Income entry (Regular/Non-regular)
  - Expense entry with spending type selection
- Category-wise spending analysis
- Charts and visualizations
- Monthly/Yearly reports

### 5. **AI Analysis for Financial Situation**

- Intelligent spending pattern analysis
- Personalized financial insights and recommendations
- Anomaly detection (unusual spending patterns)
- Budget optimization suggestions
- Financial health score calculation
- Predictive analytics for future expenses
- Smart categorization of transactions
- Spending trend predictions
- Personalized savings recommendations
- Risk assessment and alerts

---

## 🏗️ Architecture

### High-Level Architecture

```
┌─────────────────┐         ┌─────────────────┐
│  Husband's App  │         │   Wife's App    │
│   (Android)     │         │   (Android)     │
└────────┬────────┘         └────────┬────────┘
         │                            │
         │    Google Sheets API       │
         └────────────┬───────────────┘
                      │
         ┌────────────▼────────────┐
         │   Google Sheets (DB)    │
         │  - Users Sheet          │
         │  - Transactions Sheet   │
         │  - Categories Sheet     │
         │  - Budget Sheet         │
         │  - Recurring Bills Sheet│
         │  - Upcoming Spend Sheet │
         │  - Children Sheet       │
         │  - Children Budget Sheet│
         │  - Invoices/Receipts    │
         │  - Notifications/Reminders│
         │  - Settings Sheet       │
         └─────────────────────────┘
         │
         ┌────────────▼────────────┐
         │   Google Drive Storage  │
         │  - Invoice/Receipt Files│
         │  - Thumbnails           │
         └─────────────────────────┘
         │
         ┌────────────▼────────────┐
         │   Android Notification  │
         │   System (WorkManager)  │
         │  - Past Due Alerts      │
         │  - Incoming Bill Reminders│
         │  - Forecast Warnings    │
         │  - Budget Alerts        │
         └─────────────────────────┘
```

### Component Architecture

- **Presentation Layer:** Activities/Fragments (MVVM pattern)
- **Business Logic Layer:** ViewModels, Use Cases
- **Data Layer:** Repository Pattern, Google Sheets API Client
- **Authentication:** Google Sign-In or Custom Auth
- **AI/ML Layer:** TensorFlow Lite models or Cloud AI API integration for financial analysis

---

## 🛠️ Tech Stack

### Core Technologies

- **Language:** Kotlin (recommended) or Java
- **Framework:** Android SDK (API Level 24+)
- **Architecture:** MVVM (Model-View-ViewModel)
- **UI:** Jetpack Compose (modern) or XML Layouts
- **Dependency Injection:** Hilt or Koin
- **Async Operations:** Coroutines + Flow
- **Networking:** Retrofit + OkHttp
- **Google Sheets API:** Google Sheets API v4
- **Authentication:** Google Sign-In API or Firebase Auth
- **Local Storage:** Room Database (for offline caching)
- **Charts:** MPAndroidChart or Jetpack Compose Charts
- **AI/ML:** TensorFlow Lite, ML Kit, or Cloud AI APIs (OpenAI, Google Gemini)
- **Camera & Image Processing:** CameraX, Glide/Coil for image loading
- **File Management:** Google Drive API, Document Picker, File Picker
- **OCR:** ML Kit Text Recognition or Google Cloud Vision API
- **Notifications:** WorkManager, Notification Channels, AlarmManager

### Libraries & Dependencies

```gradle
// Core Android
implementation 'androidx.core:core-ktx:1.12.0'
implementation 'androidx.appcompat:appcompat:1.6.1'
implementation 'com.google.android.material:material:1.11.0'

// Architecture Components
implementation 'androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0'
implementation 'androidx.lifecycle:lifecycle-livedata-ktx:2.7.0'
implementation 'androidx.navigation:navigation-fragment-ktx:2.7.6'

// Google Sheets API
implementation 'com.google.api-client:google-api-client-android:2.2.0'
implementation 'com.google.apis:google-api-services-sheets:v4-rev20220927-2.0.0'
implementation 'com.google.auth:google-auth-library-oauth2-http:1.19.0'

// Authentication
implementation 'com.google.android.gms:play-services-auth:20.7.0'

// Networking
implementation 'com.squareup.retrofit2:retrofit:2.9.0'
implementation 'com.squareup.okhttp3:okhttp:4.12.0'

// Coroutines
implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3'

// Dependency Injection
implementation 'com.google.dagger:hilt-android:2.48'
kapt 'com.google.dagger:hilt-compiler:2.48'

// Local Database (for offline caching)
implementation 'androidx.room:room-runtime:2.6.1'
implementation 'androidx.room:room-ktx:2.6.1'
kapt 'androidx.room:room-compiler:2.6.1'

// Charts
implementation 'com.github.PhilJay:MPAndroidChart:v3.1.0'

// AI/ML Libraries
// Option 1: TensorFlow Lite (On-device ML)
implementation 'org.tensorflow:tensorflow-lite:2.14.0'
implementation 'org.tensorflow:tensorflow-lite-support:0.4.4'

// Option 2: ML Kit (Google)
implementation 'com.google.mlkit:text-recognition:16.0.0'

// Option 3: Cloud AI APIs (OpenAI, Google Gemini)
// For OpenAI API
implementation 'com.squareup.retrofit2:retrofit:2.9.0'
implementation 'com.squareup.retrofit2:converter-gson:2.9.0'

// For Google Gemini API
implementation 'com.google.ai.client.generativeai:generativeai:0.2.2'

// Camera & Image Processing
implementation 'androidx.camera:camera-core:1.3.1'
implementation 'androidx.camera:camera-camera2:1.3.1'
implementation 'androidx.camera:camera-lifecycle:1.3.1'
implementation 'androidx.camera:camera-view:1.3.1'
implementation 'com.github.bumptech.glide:glide:4.16.0'
kapt 'com.github.bumptech.glide:compiler:4.16.0'

// File Picker & Document Picker
implementation 'androidx.activity:activity-ktx:1.8.2'
implementation 'androidx.documentfile:documentfile:1.0.1'

// Google Drive API
implementation 'com.google.apis:google-api-services-drive:v3-rev20220815-2.0.0'
implementation 'com.google.api-client:google-api-client-android:2.2.0'

// PDF Processing
implementation 'com.tom-roush:pdfbox-android:2.0.27.0'

// Image Compression
implementation 'id.zelory:compressor:3.0.1'

// OCR (ML Kit Text Recognition)
implementation 'com.google.mlkit:text-recognition:16.0.1'

// Notifications & Background Tasks
implementation 'androidx.work:work-runtime-ktx:2.9.0'
implementation 'androidx.core:core-ktx:1.12.0' // For NotificationManager
```

---

## 📊 Database Design (Google Sheets Structure)

### Sheet 1: **Users**

| UserID | Email             | Name | Role    | CreatedDate | LastLogin  |
| ------ | ----------------- | ---- | ------- | ----------- | ---------- |
| U001   | husband@email.com | John | Husband | 2024-01-01  | 2024-01-15 |
| U002   | wife@email.com    | Jane | Wife    | 2024-01-01  | 2024-01-15 |

### Sheet 2: **Transactions**

| TransactionID | UserID | Date       | Type    | Category | Amount  | Description    | IncomeType  | SpendingType | IsChildrenExpense | ChildID | InvoiceID | CreatedBy | Timestamp        |
| ------------- | ------ | ---------- | ------- | -------- | ------- | -------------- | ----------- | ------------ | ----------------- | ------- | --------- | --------- | ---------------- |
| T001          | U001   | 2024-01-15 | Expense | Food     | 50.00   | Groceries      | -           | Monthly      | No                | -       | INV001    | U001      | 2024-01-15 10:30 |
| T002          | U002   | 2024-01-15 | Income  | Salary   | 3000.00 | Monthly Salary | Regular     | -            | No                | -       | -         | U002      | 2024-01-15 11:00 |
| T003          | U001   | 2024-01-20 | Income  | Bonus    | 500.00  | Year-end Bonus | Non-Regular | -            | No                | -       | -         | U001      | 2024-01-20 14:00 |
| T004          | U001   | 2024-01-15 | Expense | School   | 250000  | School Fee     | -           | Monthly      | Yes               | CH001   | INV002    | U001      | 2024-01-15 09:00 |
| T005          | U001   | 2024-01-15 | Expense | Daily    | 50000   | Daily Meals    | -           | Daily        | Yes               | CH001   | -         | U001      | 2024-01-15 12:00 |

**Field Descriptions:**

- **IncomeType:** Regular (Salary, Regular Income) or Non-Regular (One-time, bonuses, etc.)
- **SpendingType:** Monthly, 3-Month, 1-Year, Upcoming Ending Bill, Daily
- **IsChildrenExpense:** Yes/No - Indicates if expense is for children
- **ChildID:** Reference to Children sheet (if expense is for specific child, otherwise "-")
- **InvoiceID:** Reference to Invoices sheet (if invoice/receipt is attached, otherwise "-")

### Sheet 3: **Categories**

| CategoryID | CategoryName | Type    | BudgetLimit | ColorCode | IsChildrenCategory |
| ---------- | ------------ | ------- | ----------- | --------- | ------------------ |
| C001       | Food         | Expense | 500.00      | #FF5722   | No                 |
| C002       | Utilities    | Expense | 200.00      | #2196F3   | No                 |
| C003       | Salary       | Income  | 0.00        | #4CAF50   | No                 |
| C004       | School       | Expense | 500.00      | #9C27B0   | Yes                |
| C005       | Diapers      | Expense | 321.00      | #FF9800   | Yes                |
| C006       | Formula Milk | Expense | 566.00      | #E91E63   | Yes                |
| C007       | Daily        | Expense | 9250.00     | #00BCD4   | Yes                |
| C008       | Groceries    | Expense | 2500.00     | #FF5722   | No                 |
| C009       | Electricity  | Expense | 1500.00     | #2196F3   | No                 |
| C010       | Loan         | Expense | 4700.00     | #F44336   | No                 |

**Field Descriptions:**

- **IsChildrenCategory:** Yes/No - Indicates if category is primarily for children expenses

**Example Categories (Based on Real Household Data):**

**Household Expenses:**

- Electricity (Token)
- Loan (BFI)
- Cable TV/Wifi
- Orbit Mifi
- Mineral Water (Aqua)
- Groceries
- Data Packages
- Pulsa (Phone Credit)
- Gas (Pink 9kg)
- Mall/Healing expenses
- Subscriptions (YouTube Premium, Netflix, Google One, Disney+ Hotstar)

**Children Expenses:**

- School Fee (Monthly)
- POMG TK (School-related)
- Diapers (Mamypoko XXL)
- Formula Milk (Nutrilon 4 Vanilla)
- Daily (Meals, snacks, minimarket, etc.)

### Sheet 4: **Budgets**

| BudgetID | CategoryID | Month | Year | BudgetAmount | SpentAmount | UserID |
| -------- | ---------- | ----- | ---- | ------------ | ----------- | ------ |
| B001     | C001       | 1     | 2024 | 500.00       | 350.00      | U001   |

### Sheet 5: **Recurring Bills**

| BillID | UserID | BillName       | Category      | Amount | Frequency | StartDate  | EndDate    | NextDueDate | IsActive | AutoPay | ReminderDays | NotificationEnabled | Notes           |
| ------ | ------ | -------------- | ------------- | ------ | --------- | ---------- | ---------- | ----------- | -------- | ------- | ------------ | ------------------- | --------------- |
| BILL01 | U001   | Netflix        | Entertainment | 15.99  | Monthly   | 2024-01-01 | -          | 2024-02-01  | Yes      | Yes     | 3            | Yes                 | Auto-renewal    |
| BILL02 | U001   | Electricity    | Utilities     | 120.00 | Monthly   | 2024-01-01 | -          | 2024-02-05  | Yes      | No      | 7            | Yes                 | Pay at store    |
| BILL03 | U002   | Gym Membership | Health        | 50.00  | Monthly   | 2024-01-01 | 2024-12-31 | 2024-02-01  | Yes      | Yes     | 1            | Yes                 | Ending Dec 2024 |

**Field Descriptions:**

- **Frequency:** Monthly, Quarterly (3-Month), Yearly (1-Year)
- **EndDate:** For bills with end dates (e.g., subscriptions ending)
- **NextDueDate:** Calculated based on frequency and last payment
- **IsActive:** Whether the bill is currently active
- **AutoPay:** Whether payment is automated
- **ReminderDays:** Number of days before due date to send reminder (e.g., 3 = 3 days before)
- **NotificationEnabled:** Yes/No - Whether notifications are enabled for this bill

### Sheet 6: **Upcoming Spend Forecast**

| ForecastID | UserID | Category  | ExpectedAmount | ExpectedDate | SpendingType | Confidence | Notes             |
| ---------- | ------ | --------- | -------------- | ------------ | ------------ | ---------- | ----------------- |
| F001       | U001   | Utilities | 120.00         | 2024-02-05   | Monthly      | High       | Based on history  |
| F002       | U002   | Insurance | 500.00         | 2024-03-15   | 3-Month      | Medium     | Quarterly payment |
| F003       | U001   | Vacation  | 2000.00        | 2024-06-01   | 1-Year       | Low        | Planned trip      |

**Field Descriptions:**

- **SpendingType:** Monthly, 3-Month, 1-Year, Upcoming Ending Bill
- **Confidence:** High, Medium, Low (based on historical data and patterns)

### Sheet 7: **Children**

| ChildID | UserID | ChildName | DateOfBirth | Gender | SchoolName | Grade | IsActive | CreatedDate | Notes        |
| ------- | ------ | --------- | ----------- | ------ | ---------- | ----- | -------- | ----------- | ------------ |
| CH001   | U001   | Alice     | 2018-05-15  | Female | ABC School | TK    | Yes      | 2024-01-01  | First child  |
| CH002   | U001   | Bob       | 2020-03-20  | Male   | XYZ School | -     | Yes      | 2024-01-01  | Second child |

**Field Descriptions:**

- **ChildID:** Unique identifier for each child
- **IsActive:** Whether child is currently being tracked
- **Notes:** Additional information about the child

### Sheet 8: **Children Monthly Budget**

| BudgetID | ChildID | Month | Year | Category     | BudgetAmount | SpentAmount | RemainingAmount | Notes              |
| -------- | ------- | ----- | ---- | ------------ | ------------ | ----------- | --------------- | ------------------ |
| CB001    | CH001   | 1     | 2024 | School       | 250000       | 250000      | 0               | Monthly school fee |
| CB002    | CH001   | 1     | 2024 | Daily        | 9250000      | 8500000     | 750000          | Daily expenses     |
| CB003    | CH002   | 1     | 2024 | Diapers      | 321000       | 321000      | 0               | Monthly diapers    |
| CB004    | CH002   | 1     | 2024 | Formula Milk | 566000       | 566000      | 0               | Monthly formula    |

**Field Descriptions:**

- **BudgetAmount:** Allocated budget for the category
- **SpentAmount:** Amount spent so far in the month
- **RemainingAmount:** Remaining budget (BudgetAmount - SpentAmount)

### Sheet 9: **Invoices/Receipts**

| InvoiceID | TransactionID | UserID | FileName       | FileType | FileSize | StorageLocation  | StorageType  | UploadDate | OCRProcessed | OCRData | ThumbnailURL  | Notes           |
| --------- | ------------- | ------ | -------------- | -------- | -------- | ---------------- | ------------ | ---------- | ------------ | ------- | ------------- | --------------- |
| INV001    | T001          | U001   | receipt1.jpg   | Image    | 245KB    | /invoices/INV001 | Google Drive | 2024-01-15 | Yes          | JSON    | /thumb/INV001 | Grocery receipt |
| INV002    | T004          | U001   | school_fee.pdf | PDF      | 512KB    | /invoices/INV002 | Google Drive | 2024-01-15 | No           | -       | /thumb/INV002 | School fee bill |

**Field Descriptions:**

- **InvoiceID:** Unique identifier for each invoice/receipt
- **TransactionID:** Reference to Transactions sheet
- **FileType:** Image (JPG, PNG) or PDF
- **FileSize:** Size in KB or MB
- **StorageLocation:** Path/URL where file is stored
- **StorageType:** Google Drive, Local Storage, or Cloud Storage
- **OCRProcessed:** Yes/No - Whether OCR has been applied to extract data
- **OCRData:** Extracted data in JSON format (amount, date, merchant, etc.)
- **ThumbnailURL:** URL/path to thumbnail image for quick preview

### Sheet 10: **Notifications/Reminders**

| NotificationID | BillID | UserID | NotificationType | ReminderDays | NotificationDate | Status  | Message                      | CreatedDate |
| -------------- | ------ | ------ | ---------------- | ------------ | ---------------- | ------- | ---------------------------- | ----------- |
| NOTIF001       | BILL01 | U001   | Incoming         | 3            | 2024-01-29       | Pending | Netflix bill due in 3 days   | 2024-01-26  |
| NOTIF002       | BILL02 | U001   | Past Due         | 0            | 2024-02-05       | Sent    | Electricity bill is overdue  | 2024-02-05  |
| NOTIF003       | BILL03 | U002   | Incoming         | 7            | 2024-01-25       | Sent    | Gym membership due in 7 days | 2024-01-18  |

**Field Descriptions:**

- **NotificationType:** Incoming (upcoming bill), Past Due (overdue bill), Forecast Alert
- **ReminderDays:** Number of days before due date to send reminder (0 = on due date, negative = past due)
- **Status:** Pending, Sent, Read, Dismissed
- **Message:** Notification message content

### Sheet 11: **Settings**

| SettingID | Key                   | Value      | Description                   |
| --------- | --------------------- | ---------- | ----------------------------- |
| S001      | Currency              | USD        | Default Currency              |
| S002      | DateFormat            | MM/DD/YYYY | Date Format                   |
| S003      | NotificationEnabled   | Yes        | Enable/Disable notifications  |
| S004      | DefaultReminderDays   | 3          | Default days before bill due  |
| S005      | PastDueAlertEnabled   | Yes        | Alert for past due bills      |
| S006      | ForecastAlertEnabled  | Yes        | Alert for forecast warnings   |
| S007      | NotificationSound     | Default    | Notification sound preference |
| S008      | NotificationVibration | Yes        | Vibration on notifications    |

---

## 🔐 Authentication & Authorization

### Authentication Flow

1. **Initial Setup:**

   - User opens app for the first time
   - Chooses role: "Husband" or "Wife"
   - Authenticates with Google Account
   - App verifies access to shared Google Sheet
   - User credentials stored locally (encrypted)

2. **Subsequent Logins:**
   - Biometric authentication (optional)
   - Auto-login with stored credentials
   - Refresh Google Sheets API token

### Authorization Model

- **Both users:** Read access to all data
- **Both users:** Write access to transactions (can add/edit own transactions)
- **Configurable:** Option to restrict editing of other user's transactions
- **Admin role:** One user can be designated as admin for settings

---

## 📱 UI/UX Design

### Main Screens

1. **Splash Screen**

   - App logo
   - Loading indicator
   - Check for internet connectivity

2. **Login Screen**

   - Google Sign-In button
   - Role selection (Husband/Wife)
   - Remember me option

3. **Enhanced Dashboard** (Data Mining, Reporting, Analysis, Forecast)

   - Financial Overview Cards
     - Total Income (current month) - Regular vs Non-Regular breakdown
     - Total Expenses (current month)
     - Balance (Income - Expenses)
     - Financial Health Score
   - Data Mining & Analysis
     - Spending pattern analysis by category
     - Income trend analysis
     - Comparative analysis (month-over-month, year-over-year)
     - Top spending categories with percentages
   - Reporting Section
     - Quick financial reports
     - Custom date range reports
     - Category-wise breakdown reports
     - Income vs Expense comparison
   - Forecast Section
     - Upcoming bills forecast (next 30 days, 90 days, 1 year)
     - Financial situation forecast
     - Projected balance based on upcoming bills
     - Spending predictions by category
   - Visualizations
     - Monthly trend charts
     - Pie charts for category distribution
     - Bar charts for income/expense comparison
     - Line charts for trend analysis
   - Children Spending Summary Card
     - Total children expenses (current month)
     - Daily vs Monthly breakdown
     - Per-child spending summary
     - Top children expense categories
   - Quick Actions
     - Add Income button
     - Add Expense button
     - Add Children Expense button
     - View Upcoming Bills
     - View Reports
     - View Children Spending

4. **Transactions List**

   - Filter by: Date range, Category, Type
   - Sort by: Date, Amount
   - Search functionality
   - Swipe actions: Edit, Delete
   - Invoice indicator icon (shows if transaction has attached invoice)
   - Quick view invoice from list

5. **Add/Edit Transaction**

   - Date picker
   - Type selector (Income/Expense)
   - **For Income:**
     - Income Type selector (Regular/Non-Regular)
     - Regular Income types: Salary, Regular Income
     - Non-Regular Income types: Bonus, Gift, One-time, Other
   - **For Expense:**
     - Spending Type selector (Monthly, 3-Month, 1-Year, Upcoming Ending Bill, Daily)
     - End date picker (for "Upcoming Ending Bill" type)
     - **Children Expense Toggle:**
       - Checkbox: "Is this expense for children?"
       - If checked, show:
         - Child selector (dropdown with list of children)
         - Children-specific categories filter
   - Category dropdown (filtered by children categories if children expense is selected)
   - Amount input
   - Description field
   - **Invoice/Receipt Upload Section:**
     - Attach invoice/receipt button
     - Upload options:
       - Capture from camera
       - Upload from gallery
       - Upload PDF document
       - Upload image file (JPG, PNG)
     - Preview attached invoice/receipt
     - Remove invoice option
     - OCR processing indicator (if enabled)
   - Recurring option toggle (for expenses)
   - Save/Cancel buttons

6. **Categories Management**

   - List of categories
   - Add/Edit/Delete categories
   - Set budget limits
   - Color coding

7. **Reports & Analytics**

   - Monthly summary
   - Category-wise breakdown
   - Pie charts, Bar charts
   - Export to PDF/CSV

8. **Upcoming Bills & Recurring Bills Screen**

   - List of all recurring bills
   - **Past Due Bills Section:**
     - List of overdue bills (highlighted in red)
     - Days overdue indicator
     - Quick action to mark as paid
   - **Incoming Bills Section:**
     - Upcoming bills (next 7, 30, 90 days)
     - Days until due indicator
     - Notification status (sent/pending)
   - Bill details:
     - Bill name and category
     - Amount and frequency
     - Next due date
     - End date (if applicable)
     - Auto-pay status
     - Notification settings
   - Add/Edit/Delete recurring bills
   - Mark bill as paid
   - **Notification Management:**
     - Enable/disable notifications per bill
     - Set reminder days (1, 3, 7 days before due)
     - View notification history
     - Test notification
   - Filter by: Active/Inactive, Frequency, Category, Past Due, Incoming
   - Forecast view showing upcoming spend

9. **Upcoming Spend Forecast Screen**

   - Forecast of upcoming expenses
   - Spending type breakdown (Monthly, 3-Month, 1-Year, Ending Bills)
   - Expected dates and amounts
   - Confidence levels (High, Medium, Low)
   - Financial situation forecast
     - Projected balance after upcoming bills
     - Cash flow projection
     - Warning alerts for potential shortfalls
   - Visual timeline of upcoming expenses
   - Filter by spending type and date range

10. **AI Analysis Screen**

- Financial health score display
- Key insights and recommendations
- Spending pattern analysis
- Anomaly alerts and notifications
- Budget optimization suggestions
- Predictive spending forecasts
- Interactive chat with AI assistant (optional)
- Personalized financial tips
- Trend analysis visualization
- Forecast of financial situation based on upcoming bills

11. **Children Management Screen**

- List of all children
- Add/Edit/Delete children profiles
- Child information:
  - Name, Date of Birth, Gender
  - School name and grade
  - Profile photo (optional)
- Per-child spending summary
- Per-child monthly budget allocation
- Quick access to child-specific expenses

12. **Children Spending Screen**

- Overview
  - Total children spending (daily + monthly)
  - Monthly children budget vs actual
  - Spending breakdown by child
  - Spending breakdown by category
- Daily Spending Tab
  - List of daily expenses for children
  - Filter by child, date range, category
  - Daily spending trends
  - Quick add daily expense
- Monthly Regular Spending Tab
  - List of monthly regular expenses (school fees, diapers, formula, etc.)
  - Filter by child, category
  - Monthly spending trends
  - Budget tracking per category
- Children Budget Management
  - Set monthly budget per child
  - Set budget per category per child
  - Budget vs actual comparison
  - Budget alerts and warnings
- Reports
  - Per-child spending reports
  - Category-wise children spending
  - Monthly/Yearly children expense summary
  - Export children spending data

13. **Invoice/Receipt Management Screen**

- List of all uploaded invoices/receipts
- Filter by:
  - Transaction type (Income/Expense)
  - Date range
  - File type (Image/PDF)
  - Category
- Invoice details view:
  - Thumbnail preview
  - File information (name, size, upload date)
  - Associated transaction details
  - View full invoice/receipt
  - Download invoice
  - Delete invoice
- Upload new invoice (standalone)
- Bulk operations:
  - Delete multiple invoices
  - Export invoices
- OCR results view (if OCR is enabled)
- Search invoices by merchant name, amount, date

14. **Notification Center**

- List of all notifications
- **Notification Types:**
  - Past Due Bills (overdue bills)
  - Incoming Bills (upcoming bills)
  - Forecast Alerts (financial warnings)
  - Budget Alerts (budget exceeded)
- Filter by type, date, status
- Mark as read/unread
- Dismiss notifications
- Notification preferences:
  - Enable/disable notification types
  - Default reminder days
  - Notification sound and vibration
  - Quiet hours settings
- Notification history

15. **Settings**

- User profile
- Currency settings
- Sync settings
- **Notification Settings:**
  - Enable/disable all notifications
  - Default reminder days (1, 3, 7 days before due)
  - Past due alerts (enable/disable)
  - Forecast alerts (enable/disable)
  - Budget alerts (enable/disable)
  - Notification sound preferences
  - Vibration settings
  - Quiet hours (do not disturb time)
- Invoice storage settings (Google Drive, Local)
- OCR settings (enable/disable)
- Logout

---

## 🔄 Data Synchronization Strategy

### Sync Mechanism

1. **Real-time Sync:**

   - When user adds/edits transaction → Immediately sync to Google Sheets
   - Background sync every 5 minutes when app is active

2. **Offline Support:**

   - Store transactions locally in Room Database
   - Queue sync operations when offline
   - Auto-sync when connection restored

3. **Conflict Resolution:**

   - Last-write-wins strategy
   - Timestamp-based conflict detection
   - Notify user if conflict detected

4. **Data Refresh:**
   - Pull latest data on app launch
   - Pull-to-refresh gesture
   - Background sync service

---

## 📈 Forecast & Analysis Logic

### Financial Situation Forecast Calculation

1. **Upcoming Bills Calculation:**

   - Aggregate all active recurring bills
   - Calculate next due dates based on frequency
   - Sum amounts for upcoming periods (7, 30, 90 days, 1 year)
   - Consider end dates for bills that are expiring

2. **Spending Type Analysis:**

   - **Monthly:** Regular monthly expenses (rent, utilities, subscriptions)
   - **3-Month:** Quarterly expenses (insurance, maintenance)
   - **1-Year:** Annual expenses (taxes, annual subscriptions)
   - **Upcoming Ending Bill:** Bills with known end dates

3. **Financial Situation Forecast:**

   - Current balance calculation
   - Projected income (regular income based on history)
   - Projected expenses (based on spending patterns and upcoming bills)
   - Cash flow projection = (Projected Income - Projected Expenses)
   - Warning alerts when projected balance < threshold

4. **Confidence Levels:**

   - **High:** Based on recurring bills with fixed amounts and dates
   - **Medium:** Based on historical averages with some variance
   - **Low:** Estimated based on trends or user input

5. **Children Spending Forecast:**

   - Project daily spending based on historical averages
   - Project monthly regular spending (school fees, diapers, formula, etc.)
   - Calculate per-child spending projections
   - Include children expenses in overall financial forecast
   - Budget vs actual tracking for children expenses

6. **Data Mining for Dashboard:**
   - Analyze spending patterns by category over time
   - Identify trends and anomalies
   - Compare income types (Regular vs Non-Regular)
   - Calculate spending ratios and percentages
   - Generate insights from historical data
   - Analyze children spending patterns (daily vs monthly trends)
   - Compare children expenses across different children
   - Identify cost-saving opportunities for children expenses

---

## 🚀 Implementation Phases

### Phase 1: Foundation (Week 1-2)

- [ ] Project setup (Android Studio, Git repository)
- [ ] Configure Google Cloud Project
- [ ] Set up Google Sheets API credentials
- [ ] Create Google Sheets template
- [ ] Implement authentication (Google Sign-In)
- [ ] Basic UI structure (Navigation, Activities/Fragments)

### Phase 2: Core Features (Week 3-4)

- [ ] Google Sheets API integration
- [ ] Read/Write operations to Sheets
- [ ] Transaction CRUD operations
  - [ ] Income entry with type (Regular/Non-Regular)
  - [ ] Expense entry with spending type (Monthly, 3-Month, 1-Year, Upcoming Ending Bill, Daily)
  - [ ] Children expense flag and child selection
- [ ] Category management
  - [ ] Children-specific categories (School, Diapers, Formula Milk, Daily, etc.)
- [ ] Children Management
  - [ ] Children profile CRUD operations
  - [ ] Children data model and storage
- [ ] Children Spending Tracking
  - [ ] Daily spending tracking for children
  - [ ] Monthly regular spending tracking (school fees, diapers, formula, etc.)
  - [ ] Per-child expense tracking
  - [ ] Children budget allocation and tracking
- [ ] Recurring Bills management
  - [ ] Create/Edit/Delete recurring bills
  - [ ] Bill frequency management
  - [ ] Next due date calculation
  - [ ] End date tracking
- [ ] Upcoming Spend Forecast
  - [ ] Forecast generation logic
  - [ ] Spending type categorization
  - [ ] Financial situation forecast calculation
  - [ ] Children spending forecast (daily and monthly projections)
- [ ] Invoice/Receipt Upload System
  - [ ] Google Drive API integration for file storage
  - [ ] Camera integration (CameraX) for capturing receipts
  - [ ] File picker for PDF and image selection
  - [ ] Image compression and optimization
  - [ ] Invoice metadata storage in Google Sheets
  - [ ] Thumbnail generation for quick preview
- [ ] Notification System Foundation
  - [ ] WorkManager setup
  - [ ] Notification channels configuration
  - [ ] Notification scheduling logic
  - [ ] Past due bill detection
  - [ ] Incoming bill calculation
- [ ] Local database (Room) for offline support
- [ ] Data synchronization logic

### Phase 3: UI Development (Week 5-6)

- [ ] Enhanced Dashboard screen
  - [ ] Financial overview cards (Income breakdown by type)
  - [ ] Data mining and analysis widgets
  - [ ] Reporting section
  - [ ] Forecast section (upcoming bills, financial situation)
  - [ ] Interactive charts and visualizations
- [ ] Transaction list screen
- [ ] Add/Edit transaction screen
  - [ ] Income type selector (Regular/Non-Regular)
  - [ ] Spending type selector (Monthly, 3-Month, 1-Year, Upcoming Ending Bill, Daily)
  - [ ] Children expense toggle and child selector
  - [ ] Invoice/receipt upload interface
    - [ ] Camera capture button
    - [ ] File picker for PDF/images
    - [ ] Invoice preview
    - [ ] Remove invoice option
- [ ] Children Management screen
  - [ ] List of children
  - [ ] Add/Edit/Delete children profiles
  - [ ] Per-child spending summary
- [ ] Children Spending screen
  - [ ] Daily spending tab
  - [ ] Monthly regular spending tab
  - [ ] Children budget management
  - [ ] Per-child reports
- [ ] Recurring Bills screen
  - [ ] List of recurring bills
  - [ ] Past due bills section (highlighted)
  - [ ] Incoming bills view (next 7, 30, 90 days)
  - [ ] Add/Edit/Delete bills
  - [ ] Notification settings per bill
  - [ ] Set reminder days
  - [ ] Mark bill as paid
- [ ] Upcoming Spend Forecast screen
  - [ ] Forecast visualization
  - [ ] Financial situation forecast
  - [ ] Timeline view
- [ ] Invoice/Receipt Management screen
  - [ ] List of uploaded invoices
  - [ ] Invoice preview and viewer
  - [ ] Filter and search functionality
  - [ ] Download and delete options
- [ ] Notification Center screen
  - [ ] List of all notifications
  - [ ] Filter by type (Past Due, Incoming, Forecast, Budget)
  - [ ] Mark as read/unread
  - [ ] Dismiss notifications
  - [ ] Notification preferences
- [ ] Category management screen
- [ ] Settings screen
  - [ ] Notification settings section
- [ ] Navigation between screens

### Phase 4: Advanced Features (Week 7-8)

- [ ] Advanced charts and visualizations
  - [ ] Income type breakdown charts
  - [ ] Spending type distribution charts
  - [ ] Forecast visualization charts
- [ ] Comprehensive reports and analytics
  - [ ] Income reports (Regular vs Non-Regular)
  - [ ] Spending reports by type
  - [ ] Recurring bills reports
  - [ ] Forecast reports
  - [ ] Children spending reports (daily, monthly, per-child, category-wise)
- [ ] Budget tracking
  - [ ] Budget vs Actual with spending types
  - [ ] Budget forecasting
- [ ] Search and filter functionality
  - [ ] Filter by income type
  - [ ] Filter by spending type
  - [ ] Filter by bill frequency
  - [ ] Filter by children expenses
  - [ ] Filter by child
  - [ ] Filter by children category
- [ ] Export functionality
  - [ ] Export reports to PDF/CSV
  - [ ] Export forecast data
- [ ] Push notifications (optional)
  - [ ] Upcoming bill reminders
  - [ ] Forecast alerts
- [ ] Invoice OCR (Optical Character Recognition)
  - [ ] ML Kit Text Recognition integration
  - [ ] Automatic data extraction from receipts/invoices
  - [ ] Extract amount, date, merchant name, items
  - [ ] Auto-fill transaction form from OCR data
  - [ ] OCR accuracy validation and manual correction
  - [ ] Batch OCR processing for multiple invoices
- [ ] AI Analysis integration
  - [ ] Set up AI/ML service (TensorFlow Lite or Cloud API)
  - [ ] Implement spending pattern analysis algorithm
  - [ ] Financial health score calculation
  - [ ] Anomaly detection system
  - [ ] Budget optimization recommendations
  - [ ] Predictive analytics for expenses
  - [ ] Forecast accuracy improvement using AI
  - [ ] AI Analysis UI screen
  - [ ] Smart transaction categorization

### Phase 5: Testing & Polish (Week 9-10)

- [ ] Unit tests
- [ ] Integration tests
- [ ] UI/UX testing
- [ ] Performance optimization
- [ ] Bug fixes
- [ ] Security audit

### Phase 6: Deployment (Week 11-12)

- [ ] Beta testing with real users
- [ ] Google Play Store preparation
- [ ] App signing and release build
- [ ] Store listing (screenshots, description)
- [ ] Launch and monitoring

---

## 🔒 Security Considerations

1. **API Credentials:**

   - Store Google Sheets API credentials securely
   - Use OAuth 2.0 for authentication
   - Never hardcode credentials in code

2. **Data Privacy:**

   - Encrypt sensitive data locally
   - Use HTTPS for all API calls
   - Implement proper session management

3. **Access Control:**
   - Verify user permissions before operations
   - Implement rate limiting
   - Log security events

---

## 📝 Google Sheets API Setup

### Prerequisites

1. Create Google Cloud Project
2. Enable Google Sheets API
3. Enable Google Drive API (for invoice/receipt storage)
4. Create OAuth 2.0 credentials
5. Create shared Google Sheet
6. Create Google Drive folder for invoices/receipts
7. Share sheet and folder with both users' Google accounts
8. Get Sheet ID from URL
9. Get Drive Folder ID

### API Permissions Required

- `https://www.googleapis.com/auth/spreadsheets` (Read/Write access)
- `https://www.googleapis.com/auth/drive.file` (Read/Write access to files created by app)
- `https://www.googleapis.com/auth/drive` (Full access to Google Drive - optional, for advanced features)

### Sample API Endpoints

- **Read:** `GET https://sheets.googleapis.com/v4/spreadsheets/{spreadsheetId}/values/{range}`
- **Write:** `POST https://sheets.googleapis.com/v4/spreadsheets/{spreadsheetId}/values/{range}:append`
- **Update:** `PUT https://sheets.googleapis.com/v4/spreadsheets/{spreadsheetId}/values/{range}`

---

## 🧪 Testing Strategy

### Unit Tests

- ViewModel logic
- Repository methods
- Data transformation utilities

### Integration Tests

- Google Sheets API integration
- Database operations
- Sync mechanism

### UI Tests

- User flows
- Screen navigation
- Form validations

---

## 📦 Project Structure

```
FamilyFinancialPlanner/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/familyfinancial/
│   │   │   │   ├── data/
│   │   │   │   │   ├── local/          # Room Database
│   │   │   │   │   ├── remote/         # Google Sheets API, Google Drive API
│   │   │   │   │   └── repository/     # Repository implementations
│   │   │   │   │   └── invoice/        # Invoice storage and management
│   │   │   │   ├── domain/
│   │   │   │   │   ├── model/          # Data models
│   │   │   │   │   └── usecase/        # Business logic
│   │   │   │   ├── ui/
│   │   │   │   │   ├── dashboard/       # Enhanced dashboard with data mining
│   │   │   │   │   ├── transactions/    # Transaction list & add/edit
│   │   │   │   │   ├── categories/      # Category management
│   │   │   │   │   ├── recurringbills/  # Recurring bills management
│   │   │   │   │   ├── forecast/        # Upcoming spend forecast
│   │   │   │   │   ├── children/        # Children management & spending
│   │   │   │   │   │   ├── management/  # Children profile management
│   │   │   │   │   │   └── spending/    # Children spending tracking
│   │   │   │   │   ├── invoices/        # Invoice/receipt management
│   │   │   │   │   ├── reports/         # Reports and analytics
│   │   │   │   │   ├── aianalysis/      # AI Analysis screen
│   │   │   │   │   └── settings/        # Settings screen
│   │   │   │   ├── ai/                  # AI/ML components
│   │   │   │   │   ├── analyzer/        # Financial analysis logic
│   │   │   │   │   ├── models/          # ML models (if using TensorFlow Lite)
│   │   │   │   │   └── service/         # AI service integration
│   │   │   │   ├── camera/              # Camera functionality
│   │   │   │   │   ├── capture/         # Camera capture logic
│   │   │   │   │   └── preview/         # Image preview
│   │   │   │   ├── ocr/                 # OCR functionality
│   │   │   │   │   ├── processor/       # OCR processing logic
│   │   │   │   │   └── extractor/       # Data extraction from OCR
│   │   │   │   └── di/                  # Dependency Injection
│   │   │   └── res/                    # Resources
│   │   └── test/                       # Unit tests
│   └── build.gradle
├── build.gradle
└── settings.gradle
```

---

## 🎨 Design Guidelines

### Color Scheme

- Primary: Blue (#2196F3) - Trust, Stability
- Secondary: Green (#4CAF50) - Income, Positive
- Accent: Red (#F44336) - Expenses, Alert
- Background: Light Gray (#F5F5F5)

### Typography

- Headings: Roboto Bold
- Body: Roboto Regular
- Numbers: Roboto Mono (for financial data)

### Icons

- Material Design Icons
- Custom icons for categories

---

## 📈 Success Metrics

1. **Performance:**

   - App launch time < 2 seconds
   - Sync time < 5 seconds
   - Smooth scrolling (60 FPS)

2. **Reliability:**

   - 99% sync success rate
   - Zero data loss
   - Offline functionality works

3. **User Experience:**
   - Intuitive navigation
   - Clear financial insights
   - Easy transaction entry

---

## 🔮 Future Enhancements

1. **Multi-currency support**
2. **Recurring transactions**
3. **Bill reminders**
4. **Financial goals tracking**
5. **Receipt scanning (OCR)**
6. **Bank account integration**
7. **Family member accounts (kids)**
8. **Dark mode**
9. **Widget for home screen**
10. **Backup to Google Drive**

---

## 📚 Resources & Documentation

- [Android Developer Guide](https://developer.android.com/)
- [Google Sheets API Documentation](https://developers.google.com/sheets/api)
- [Kotlin Documentation](https://kotlinlang.org/docs/home.html)
- [Material Design Guidelines](https://material.io/design)

---

## ✅ Next Steps

1. **Review and approve this plan**
2. **Set up development environment**
3. **Create Google Cloud Project and enable APIs**
4. **Create Google Sheets template**
5. **Initialize Android project**
6. **Start Phase 1 implementation**

---

**Document Version:** 1.0  
**Last Updated:** January 2024  
**Status:** Draft - Ready for Review
