package com.example.retrofit2project

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GalleryScreen(viewModel: GalleryViewModel) {

    val images by viewModel.images.collectAsState()

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(6.dp)
    ) {

        itemsIndexed(images) { index, img ->

            ImageCard(
                item = img,
                onFavorite = { viewModel.toggleFavorite(img.id) }
            )

            // Auto-pagination
            if (index == images.lastIndex) {
                LaunchedEffect(Unit) {
                    viewModel.loadNextPage()
                }
            }
        }
    }
}
