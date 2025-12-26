import SwiftUI
import shared
import ComposeApp

@main
struct iOSApp: App {

    init() {
//         KoinInitKt.initKoin()
           KoinInitializerKt.initKoinIos()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
