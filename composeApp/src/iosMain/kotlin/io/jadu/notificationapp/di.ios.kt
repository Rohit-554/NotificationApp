package io.jadu.notificationapp

import io.jadu.notificationapp.di.initKoin
import io.jadu.notificationapp.notification.LocalNotificationManager
import org.koin.dsl.module

val iosModule = module {
    single { LocalNotificationManager() }
}

fun doInitKoin() {
    initKoin()
}