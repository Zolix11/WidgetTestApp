package com.example.widgettestapp.ui.widgetconfig

import android.graphics.drawable.Icon
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.widgettestapp.data.WidgetConfigDataModel
import org.koin.compose.getKoin
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun WidgetConfigTestScreen(
    widgetId: Int,
    viewModel: WidgetConfigViewModel = getKoin().get { parametersOf(widgetId) }
) {
    val uiState by viewModel.state.collectAsState(
        initial = UiState(
            widgetId = -1,
            configs = emptyList()
        )
    )

    Column(
        modifier = Modifier
            .wrapContentSize()
            .padding(16.dp)
            .background(color = Color.White)
    ) {
        Text(
            text = "Widget ID: ${uiState.widgetId}",
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Render each widget config as a row
        uiState.configs.forEach { (config, isSelected) ->
            EmojiSelectorRow(
                config = config,
                isSelected = isSelected
            ) {
                viewModel.changeValue(it)
            }
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun EmojiSelectorRow(
    config: WidgetConfigDataModel,
    isSelected: Boolean,
    onNewEmojiSelected: (String) -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    val emojis = listOf("👍", "❤️", "😂", "😮", "😢")

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { expanded = !expanded }
            .background(if (isSelected) Color(0xFFD0E8FF) else Color.White),
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "Widget ${config.widgetId}",
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                fontSize = 16.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Selected Emoji: ${config.emoji}", fontSize = 14.sp)

                Spacer(modifier = Modifier.weight(1f))

                Button(
                    onClick = {
                        expanded = !expanded
                    }
                ) {
                    Text("Expand")
                }
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                emojis.forEach { emoji ->
                    DropdownMenuItem(
                        text = {
                            Text(emoji, fontSize = 20.sp)

                        },
                        onClick = {
                            expanded = false
                            onNewEmojiSelected(emoji)
                        })
                }
            }
        }
    }
}
