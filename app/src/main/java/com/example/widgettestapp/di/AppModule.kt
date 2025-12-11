package com.example.widgettestapp.di

import android.content.Context
import com.example.widgettestapp.data.dataBaseModule
import com.example.widgettestapp.data.repositoryModule
import com.example.widgettestapp.ui.widgetconfig.WidgetConfigViewModel
import com.example.widgettestapp.widget.worker.EmojiWorker
import org.koin.androidx.workmanager.dsl.workerOf
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module


fun workerModule() = module {
    // Define your worker with its dependencies
    workerOf(::EmojiWorker)
}

fun appModule(context: Context) = module {
    includes(
        dataBaseModule(context),
        repositoryModule(),
        viewModelModule(),
        workerModule()
    )
}

fun viewModelModule() = module {

    viewModel { (widgetId: Int) ->
        WidgetConfigViewModel(
            get(),
            widgetId = widgetId,
            get(),
        )
    }
}