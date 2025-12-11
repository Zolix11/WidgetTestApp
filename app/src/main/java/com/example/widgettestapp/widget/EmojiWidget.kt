package com.example.widgettestapp.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.CircularProgressIndicator
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.currentState
import androidx.glance.layout.Alignment
import androidx.glance.layout.Row
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.padding
import androidx.glance.text.Text

class EmojiWidget : GlanceAppWidget(){

    override val stateDefinition = EmojiWidgetStateDefinition

    override suspend fun provideGlance(
        context: Context,
        id: GlanceId
    ) {
        provideContent {
            val state = currentState<EmojiWidgetState>()
            MyContent(state)
        }
    }


    @Composable
    private fun MyContent(state : EmojiWidgetState){
        when(state){
            is EmojiWidgetState.Default -> Text(state.emoji)
            EmojiWidgetState.Loading -> CircularProgressIndicator()
            is EmojiWidgetState.HasConfig -> HasRealContent(state)
        }

    }

    @Composable fun HasRealContent(state: EmojiWidgetState.HasConfig){
        Row(
            modifier = GlanceModifier.fillMaxSize().background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(text = state.widgetConfigDataModel.widgetId.toString(), modifier = GlanceModifier.padding(12.dp))
            Text(text = state.widgetConfigDataModel.emoji, modifier = GlanceModifier.padding(12.dp))
        }
    }
}