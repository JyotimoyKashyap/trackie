package com.jyotimoykashyap.trackie.di

import com.jyotimoykashyap.trackie.ui.main.MainViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val uiModule = module {
    viewModel {
        MainViewModel(
            readAllEntriesUseCase = get(),
            saveTimeEntryUseCase = get(),
            deleteTimeEntryUseCase = get()
        )
    }
}