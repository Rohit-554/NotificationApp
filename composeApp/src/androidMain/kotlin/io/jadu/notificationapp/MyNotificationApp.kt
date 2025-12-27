package io.jadu.notificationapp

import android.app.Application
import io.jadu.notificationapp.di.initKoin
import io.jadu.notificationapp.notification.PlatformActivityProvider

class MyNotificationApp : Application() {
    override fun onCreate() {
        super.onCreate()
        registerActivityLifecycleCallbacks(PlatformActivityProvider)
        initKoin(this)
    }
}