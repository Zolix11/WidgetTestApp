package com.example.widgettestapp.widget.config

import android.appwidget.AppWidgetManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.widgettestapp.di.appModule
import com.example.widgettestapp.ui.theme.WidgetTestAppTheme
import com.example.widgettestapp.ui.widgetconfig.WidgetConfigTestScreen
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.workmanager.koin.workManagerFactory
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin

class EmojiWidgetConfigActivity : ComponentActivity(){

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val appWidgetId = intent.getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID)

        if (appWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID) {
            // Handle error if the widget ID is not valid (e.g., user canceled widget addition)
            finish()
            return
        }

        if (GlobalContext.getOrNull() == null) {
            startKoin {
                androidContext(this@EmojiWidgetConfigActivity)
                workManagerFactory()
                modules(appModule(this@EmojiWidgetConfigActivity))
            }
        }

        setContent {
            WidgetTestAppTheme {
                WidgetConfigTestScreen(appWidgetId)
            }
        }
    }
}
