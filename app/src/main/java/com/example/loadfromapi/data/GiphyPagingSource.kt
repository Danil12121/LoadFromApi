package com.example.loadfromapi.data

import androidx.paging.PagingSource
import androidx.paging.PagingState

class GiphyPagingSource(
    private val api: GiphyApi,
    private val apiKey: String
) : PagingSource<Int, GifData>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, GifData> {
        val position = params.key ?: 0
        return try {
            val response = api.getTrendingGifs(apiKey, params.loadSize, position)
            val nextKey = if (response.data.isEmpty()) null else position + params.loadSize

            LoadResult.Page(
                data = response.data,
                prevKey = if (position == 0) null else position - params.loadSize,
                nextKey = nextKey
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, GifData>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(20)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(20)
        }
    }
}