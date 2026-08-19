package org.example.project

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun MyWindow(
    model: MyWindowViewModel = viewModel { MyWindowViewModel() },
) {
    val counter = model.counter.collectAsState()
    Column {
        Text(text = "Current count: ${counter.value}")
    }

}