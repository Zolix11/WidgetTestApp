package com.example.widgettestapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import com.example.widgettestapp.ui.theme.WidgetTestAppTheme

class MainActivity : ComponentActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {
            WidgetTestAppTheme {
                Text("Sima activity")
            }
        }

    }
}