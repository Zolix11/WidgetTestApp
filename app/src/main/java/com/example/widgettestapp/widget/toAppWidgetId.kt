package com.example.widgettestapp.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidgetManager

fun GlanceId.toAppWidgetId(context: Context): Int {
    val manager = GlanceAppWidgetManager(context)
    return manager.getAppWidgetId(this)
}