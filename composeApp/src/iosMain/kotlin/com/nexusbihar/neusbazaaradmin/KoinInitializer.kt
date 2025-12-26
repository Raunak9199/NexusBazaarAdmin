package com.nexusbihar.neusbazaaradmin

import com.nexusbihar.neusbazaaradmin.di.appModule
import com.nexusbihar.neusbazaaradmin.di.iosModule
import org.koin.core.context.startKoin

fun initKoinIos() {
//    initKoin()
    startKoin {
        modules(
            appModule,
            iosModule
        )
    }
}