package io.jadu.notificationapp.di

import android.app.Application
import io.jadu.notificationapp.notification.LocalNotificationManager
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

val androidModule = module {
    single { LocalNotificationManager(androidContext()) }
}

actual fun platformModule(): Module = androidModule

fun initKoin(application: Application) {
    initKoin { koinApplication ->
        koinApplication.apply {
            androidContext(application)
        }
    }
}