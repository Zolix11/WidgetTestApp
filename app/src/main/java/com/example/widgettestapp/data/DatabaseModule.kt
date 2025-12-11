package com.example.widgettestapp.data

import android.content.Context
import androidx.room.Room
import com.example.widgettestapp.widget.worker.EmojiWorker
import org.koin.androidx.workmanager.dsl.worker
import org.koin.dsl.module

fun dataBaseModule(context : Context) = module{
    includes(
        module {
            single {
                Room.databaseBuilder<WidgetDatabase>(context, "widgetdb").build()
            }
        },
        module {
            single<WidgetDao> {
                get<WidgetDatabase>().widgetDao()
            }
        }
    )
}

fun repositoryModule() = module {
    single<WidgetConfigRepository>{
        WidgetConfigRepositoryImpl(get())
    }
}
