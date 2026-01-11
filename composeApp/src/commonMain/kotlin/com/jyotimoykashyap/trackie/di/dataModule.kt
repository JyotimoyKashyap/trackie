package com.jyotimoykashyap.trackie.di

import com.jyotimoykashyap.trackie.data.TimeLogRepositoryImpl
import com.jyotimoykashyap.trackie.domain.TimeLogRepository
import org.koin.dsl.module

val dataModule = module {

    single<TimeLogRepository> {
        TimeLogRepositoryImpl(fileProcessor = get())
    }
}