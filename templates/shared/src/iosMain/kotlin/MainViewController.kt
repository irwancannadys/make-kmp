package {{PACKAGE_NAME}}

import androidx.compose.ui.window.ComposeUIViewController
import {{PACKAGE_NAME}}.di.initKoin

fun MainViewController() = ComposeUIViewController {
    App()
}

fun initKoinIos() {
    initKoin()
}
