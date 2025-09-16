package com.arturzarbabyan.geexartstask.ui.screens.colorchooserwithvm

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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel


@Composable
fun ColorChooserScreenWithVM(
    viewModel: ColorChooserViewModel = viewModel()
) {

    val selectedColor = viewModel.selectedColor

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
                onClick = { viewModel.select("Red") },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
            ) {
                Text("R")
            }

            Button(
                onClick = { viewModel.select("Green") },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
            ) {
                Text("G")
            }

            Button(
                onClick = { viewModel.select("Blue") },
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