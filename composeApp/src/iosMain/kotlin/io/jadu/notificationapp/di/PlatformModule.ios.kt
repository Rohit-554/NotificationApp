package io.jadu.notificationapp.di

import io.jadu.notificationapp.iosModule
import org.koin.core.module.Module

actual fun platformModule(): Module = iosModule

