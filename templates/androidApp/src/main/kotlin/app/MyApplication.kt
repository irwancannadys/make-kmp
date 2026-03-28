package {{PACKAGE_NAME}}.android.app

import android.app.Application
import {{PACKAGE_NAME}}.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        // Initialize Koin
        initKoin {
            androidLogger()
            androidContext(this@MyApplication)
            modules(appModule)
        }
    }
}
