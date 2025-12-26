package com.nexusbihar.neusbazaaradmin.di

import com.nexusbihar.neusbazaaradmin.data.local.db.DatabaseDriverFactory
import org.koin.dsl.module

val iosModule = module {
    single { DatabaseDriverFactory() }
}