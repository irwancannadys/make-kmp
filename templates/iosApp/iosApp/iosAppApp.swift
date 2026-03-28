import SwiftUI
import shared

@main
struct iosAppApp: App {
    init() {
        MainViewControllerKt.doInitKoinIos()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
