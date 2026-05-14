package com.jatrenamma.app.domain.model

data class CulturalStory(
    val id: String = "",
    val title: String = "",
    val content: String = "",
    val imageUrl: String = "",
    val category: String = "",
    val readTimeMinutes: Int = 3
)
