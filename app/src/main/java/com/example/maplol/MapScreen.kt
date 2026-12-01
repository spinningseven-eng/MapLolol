package com.example.maplol

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun MapScreen() {
    val context = LocalContext.current
    val controller = remember { TriangleController(context) }
    var query by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding()
            .padding(8.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Адрес") },
                singleLine = true,
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = { controller.search(query) },
                modifier = Modifier.padding(start = 8.dp)
            ) { Text("Найти") }
            Button(
                onClick = { controller.clearAll() },
                modifier = Modifier.padding(start = 8.dp)
            ) { Text("Очистить") }
        }

        Text(
            text = "Поставьте 3 маркера — появится треугольник",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(vertical = 8.dp)
        )

        controller.perimeter?.let {
            Text(
                text = "Периметр: ${it.toInt()} м",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.secondary
            )
        }

        AndroidView(
            factory = { controller.mapView },
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 8.dp)
        )
    }
}