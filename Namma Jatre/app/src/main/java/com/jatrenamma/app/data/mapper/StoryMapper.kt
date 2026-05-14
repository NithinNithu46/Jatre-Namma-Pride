package com.jatrenamma.app.data.mapper

import com.jatrenamma.app.data.remote.dto.StoryDto
import com.jatrenamma.app.domain.model.CulturalStory

fun StoryDto.toDomain(): CulturalStory = CulturalStory(
    id = id,
    title = title,
    content = content,
    imageUrl = imageUrl,
    category = category,
    readTimeMinutes = readTimeMinutes
)
