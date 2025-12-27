package io.jadu.notificationapp.di

import io.jadu.notificationapp.notification.NotificationViewModel
import org.koin.core.Koin
import org.koin.core.KoinApplication
import org.koin.core.context.startKoin
import org.koin.dsl.module

private var koinRef: Koin? = null
fun initKoin(config : (KoinApplication) -> Unit = {}) {
    if(koinRef == null) {
        val app = startKoin {
            config(this)
            modules(appModule, platformModule())
        }
        koinRef = app.koin
    }
}

val appModule = module {
    single { NotificationViewModel(get()) }
}