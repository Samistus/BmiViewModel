package com.example.bmiviewmodel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bmiviewmodel.ui.theme.BmiViewModelTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            BmiViewModelTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    BmiScreen()
                }
            }
        }
    }
}

@Composable
fun BmiScreen(vm: BmiViewModel = viewModel()) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Bmi calculator",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = vm.height.value,
            onValueChange = vm::onHeightChange,
            label = { Text("Height") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = vm.weight.value,
            onValueChange = vm::onWeightChange,
            label = { Text("Weight") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(Modifier.height(24.dp))

        if (vm.bmi.isNotEmpty()) {
            Text(
                text = "Your bmi is ${vm.bmi}",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}
