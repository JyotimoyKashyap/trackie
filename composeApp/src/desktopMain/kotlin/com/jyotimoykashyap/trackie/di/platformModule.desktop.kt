package com.jyotimoykashyap.trackie.di

import com.jyotimoykashyap.trackie.data.platform.FileProcessor
import org.koin.dsl.module

actual val platformModule = module {
    single { FileProcessor() }
}