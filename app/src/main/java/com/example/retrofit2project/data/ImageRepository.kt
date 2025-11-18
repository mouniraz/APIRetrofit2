package com.example.retrofit2project.data

import com.example.retrofit2project.FavoriteDataStore
import com.example.retrofit2project.Network.PicsumApi

class ImageRepository(
    private val api: PicsumApi,
    private val ds: FavoriteDataStore
) {
    val favorites = ds.favoritesFlow

    suspend fun getImages(page: Int): List<PicsumImage> =
        api.getImages(page)

    suspend fun toggleFavorite(id: String) =
        ds.toggleFavorite(id)
}
