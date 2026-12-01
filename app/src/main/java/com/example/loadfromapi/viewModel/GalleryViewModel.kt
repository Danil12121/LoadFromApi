package com.example.loadfromapi.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import com.example.loadfromapi.BuildConfig
import com.example.loadfromapi.data.GiphyPagingSource
import com.example.loadfromapi.data.RetrofitClient

class GalleryViewModel : ViewModel() {
    private val api = RetrofitClient.api
    private val apiKey = BuildConfig.GIPHY_API_KEY

    val pagingDataFlow = Pager(
        config = PagingConfig(pageSize = 20, enablePlaceholders = false)
    ) {
        GiphyPagingSource(api, apiKey)
    }.flow.cachedIn(viewModelScope)
}