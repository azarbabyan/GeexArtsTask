package com.arturzarbabyan.geexartstask.ui.screens.colorchooser

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ColorChooserScreen() {
    var selectedColor by rememberSaveable { mutableStateOf("None") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = { selectedColor = "Red" },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("R")
            }

            Button(
                onClick = { selectedColor = "Green" },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
            ) {
                Text("G")
            }

            Button(
                onClick = { selectedColor = "Blue" },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Blue)
            ) {
                Text("B")
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Your color is $selectedColor",
            style = MaterialTheme.typography.headlineSmall
        )
    }
}