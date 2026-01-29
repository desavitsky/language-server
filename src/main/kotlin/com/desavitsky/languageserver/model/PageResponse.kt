package com.desavitsky.languageserver.model

data class PageResponse(
    val totalItems: Long,
    val totalPages: Int,
    val currentPage: Int,
    val items: List<Any>
)
