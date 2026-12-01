package com.example.loadfromapi.data

data class GiphyResponse(val data: List<GifData>)
data class GifData(val id: String, val images: GifImages)
data class GifImages(val fixed_width: ImageInfo)
data class ImageInfo(val url: String, val width: String, val height: String)