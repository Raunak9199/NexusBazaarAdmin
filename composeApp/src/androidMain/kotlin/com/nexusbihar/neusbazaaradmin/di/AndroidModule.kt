package com.nexusbihar.neusbazaaradmin.di

import com.nexusbihar.neusbazaaradmin.data.local.db.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val androidModule = module {
    single { DatabaseDriverFactory(androidContext()) }
}
