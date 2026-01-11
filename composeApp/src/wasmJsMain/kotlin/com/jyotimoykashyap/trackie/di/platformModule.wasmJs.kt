package com.jyotimoykashyap.trackie.di

import com.jyotimoykashyap.trackie.data.platform.FileProcessor
import org.koin.core.module.Module
import org.koin.dsl.module

actual val platformModule: Module = module {
    single { FileProcessor() }
}