package com.jyotimoykashyap.trackie.di

import com.jyotimoykashyap.trackie.domain.DeleteTimeEntryUseCase
import com.jyotimoykashyap.trackie.domain.ReadAllEntriesUseCase
import com.jyotimoykashyap.trackie.domain.SaveTimeEntryUseCase
import org.koin.dsl.module

val domainModule = module {
    factory { DeleteTimeEntryUseCase(readAllEntriesUseCase = get(), timeLogRepository = get()) }
    factory { ReadAllEntriesUseCase(timeLogRepository = get()) }
    factory { SaveTimeEntryUseCase(readAllEntriesUseCase = get(), timeLogRepository = get()) }
}