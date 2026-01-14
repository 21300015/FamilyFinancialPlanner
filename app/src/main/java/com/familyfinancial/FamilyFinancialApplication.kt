package com.familyfinancial

import android.app.Application
// import dagger.hilt.android.HiltAndroidApp

// @HiltAndroidApp - Temporarily disabled, will enable after fixing KAPT
class FamilyFinancialApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
        // Initialize any app-wide components here
    }
}

