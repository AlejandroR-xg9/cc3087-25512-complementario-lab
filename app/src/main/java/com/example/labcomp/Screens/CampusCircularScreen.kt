package com.example.labcomp.Screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun CampusCircularScreen(
    modifier: Modifier = Modifier
) {
    var resources by remember {
        mutableStateOf(Resources)
    }

    var selectedCategory by remember {
        mutableStateOf("Todas")
    }

    var availableOnly by remember {
        mutableStateOf(false)
    }

    val categories = listOf("Todas") +
            resources
                .map { resource ->
                    resource.category
                }
                .distinct()

    val filteredResources = resources.filter { resource ->
        val sameCategory =
            selectedCategory == "Todas" ||
                    resource.category == selectedCategory

        val available =
            !availableOnly || resource.isAvailable

        sameCategory && available
    }

    CampusCircularContent(
        resources = filteredResources,
        categories = categories,
        selectedCategory = selectedCategory,
        availableOnly = availableOnly,
        modifier = modifier,
        onCategorySelected = { category ->
            selectedCategory = category
        },
        onAvailableOnlyChanged = { value ->
            availableOnly = value
        },
        onRequestResource = { resourceId ->
            resources = resources.map { resource ->
                if (resource.id == resourceId) {
                    resource.copy(
                        isAvailable = false,
                        note = "Recurso solicitado"
                    )
                } else {
                    resource
                }
            }
        }
    )
}
//patata