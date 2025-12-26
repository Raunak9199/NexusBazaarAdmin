package com.nexusbihar.neusbazaaradmin

import android.app.Application
import com.nexusbihar.neusbazaaradmin.di.androidModule
import com.nexusbihar.neusbazaaradmin.di.appModule
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.FirebaseOptions
import dev.gitlive.firebase.auth.auth
import dev.gitlive.firebase.firestore.firestore
import dev.gitlive.firebase.initialize
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class NexusBazaarApp : Application() {

    override fun onCreate() {
        super.onCreate()

        // 🔥 INITIALIZE FIREBASE FIRST
        Firebase.initialize(
            context = this,
            options = FirebaseOptions(
                apiKey = "AIzaSyCCH0dvzNcdf1MjBle8Gy6doXxePXhLNJ4",
                projectId = "nexus-bazaar",
                applicationId = "com.nexusbihar.neusbazaaradmin",
                storageBucket = "nexus-bazaar.firebasestorage.app"
            )
        )
        println("Auth: ${Firebase.auth}")
        println("Firestore: ${Firebase.firestore}")

        // 🔥 THEN start Koin
        startKoin {
            androidContext(this@NexusBazaarApp)
            modules(appModule, androidModule)
        }
    }
}
