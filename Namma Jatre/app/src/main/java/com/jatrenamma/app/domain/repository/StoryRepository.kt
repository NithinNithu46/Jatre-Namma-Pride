package com.jatrenamma.app.domain.repository

import com.jatrenamma.app.domain.model.CulturalStory
import com.jatrenamma.app.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface StoryRepository {
    fun getStories(): Flow<Resource<List<CulturalStory>>>
    suspend fun getStoryById(id: String): Resource<CulturalStory>
}
