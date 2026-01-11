package com.jyotimoykashyap.trackie

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.jyotimoykashyap.trackie.di.dataModule
import com.jyotimoykashyap.trackie.di.domainModule
import com.jyotimoykashyap.trackie.di.platformModule
import com.jyotimoykashyap.trackie.di.uiModule
import com.jyotimoykashyap.trackie.ui.main.MainScreen
import org.koin.compose.KoinApplication

@Composable
fun App(
    modifier: Modifier = Modifier
) {

    KoinApplication(application = {
        modules(
            dataModule,
            platformModule,
            domainModule,
            uiModule
        )

    }) {
        MaterialTheme {
            MainScreen()
        }
    }

}