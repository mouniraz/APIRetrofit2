package com.example.retrofit2project

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofit2project.Network.RetrofitClient
import com.example.retrofit2project.data.ImageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class GalleryViewModel(context: Context) : ViewModel() {

    private val ds = FavoriteDataStore(context)
    private val repo = ImageRepository(RetrofitClient.api, ds)

    private val _images = MutableStateFlow<List<ImageUi>>(emptyList())
    val images = _images.asStateFlow()

    private var currentPage = 1
    private var isLoading = false

    init {
        observeFavorites()
        loadNextPage()
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            repo.favorites.collect { favs ->
                _images.value = _images.value.map {
                    it.copy(isFavorite = it.id in favs)
                }
            }
        }
    }
    fun toggleFavorite(id: String) {
        viewModelScope.launch {
            repo.toggleFavorite(id)
        }
    }

    fun loadNextPage() {
        if (isLoading) return
        isLoading = true

        viewModelScope.launch {
            val favs = repo.favorites.first()  // ✔ importer les favoris AVANT le mapping

            val result = repo.getImages(currentPage)

            val newItems = result.map {
                ImageUi(
                    id = it.id,
                    url = it.download_url,
                    author = it.author,
                    isFavorite = it.id in favs  // ✔ appliquer favoris ici !
                )
            }

            _images.value = _images.value + newItems

            currentPage++
            isLoading = false
        }
    }
}

data class ImageUi(
    val id: String,
    val url: String,
    val author: String,
    val isFavorite: Boolean
)
