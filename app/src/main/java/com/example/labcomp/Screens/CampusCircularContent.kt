package com.example.labcomp.Screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.labcomp.ui.theme.LabCompTheme

@Composable
fun CampusCircularContent(
    resources: List<Resource>,
    categories: List<String>,
    selectedCategory: String,
    availableOnly: Boolean,
    onCategorySelected: (String) -> Unit,
    onAvailableOnlyChanged: (Boolean) -> Unit,
    onRequestResource: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        Text(text = "Campus Circular")
        Text(text = "Recursos del campus")

        Spacer(modifier = Modifier.height(10.dp))

        Text(text = "Cantidad de recursos: ${resources.size}")

        Spacer(modifier = Modifier.height(5.dp))

        Text(text = "Categorías:")

        Row {
            categories.forEach { category ->
                Button(
                    onClick = { onCategorySelected(category) },
                    enabled = category != selectedCategory,
                    modifier = Modifier.padding(vertical = 2.dp)
                ) {
                    Text(text = category)
                }
            }
        }

        Spacer(modifier = Modifier.height(5.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Mostrar solo disponibles",
                modifier = Modifier.weight(1f)
            )

            Switch(
                checked = availableOnly,
                onCheckedChange = onAvailableOnlyChanged
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        if (resources.isEmpty()) {
            Text(text = "No hay recursos")
        } else {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                resources.forEach { resource ->
                    ResourceCard(
                        resource = resource,
                        onRequest = {
                            onRequestResource(resource.id)
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CampusCircularPreview() {
    LabCompTheme {
        CampusCircularContent(
            resources = Resources,
            categories = listOf(
                "Todas",
                "Ropa",
                "Tecnología",
                "Útiles"
            ),
            selectedCategory = "Todas",
            availableOnly = false,
            onCategorySelected = {},
            onAvailableOnlyChanged = {},
            onRequestResource = {}
        )
    }
}
//Prueba