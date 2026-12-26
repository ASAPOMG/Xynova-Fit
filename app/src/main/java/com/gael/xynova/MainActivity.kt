package com.gael.xynova

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.gael.xynova.navigation.AppNavigation
import com.gael.xynova.ui.theme.XynovaTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {

            XynovaTheme {

                AppNavigation()

            }

        }

    }

}