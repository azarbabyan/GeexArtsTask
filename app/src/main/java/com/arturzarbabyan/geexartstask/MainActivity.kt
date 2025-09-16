package com.arturzarbabyan.geexartstask

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.arturzarbabyan.geexartstask.ui.screens.colorchooser.ColorChooserScreen
import com.arturzarbabyan.geexartstask.ui.screens.colorchooserwithvm.ColorChooserScreenWithVM
import com.arturzarbabyan.geexartstask.ui.theme.GeexArtsTaskTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GeexArtsTaskTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(Modifier.padding(innerPadding)) {
                        //one line fix with replacing remember to rememberSaveable
                        //ColorChooserScreen()
                        //better fix with ViewModel
                        ColorChooserScreenWithVM()
                    }
                }
            }
        }
    }
}
