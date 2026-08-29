package com.example.labcomp.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ResourceCard(
    resource: Resource,
    onRequest: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(text = "Nombre: ${resource.name}")
        Text(text = "Categoria: ${resource.category}")
        Text(text = "Prestador: ${resource.lender}")

        if (resource.isAvailable) {
            Text(text = "Disponible")
        } else {
            Text(text = "No disponible")
        }

        if (resource.note != null) {
            Text(text = "Nota: ${resource.note}")
        }

        Button(
            onClick = onRequest,
            enabled = resource.isAvailable
        ) {
            Text(text = "Solicitar")
        }

        HorizontalDivider()

        Spacer(modifier = Modifier.height(5.dp))
    }
}