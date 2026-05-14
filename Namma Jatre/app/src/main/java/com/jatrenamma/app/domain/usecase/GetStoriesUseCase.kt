package com.jatrenamma.app.domain.usecase

import com.jatrenamma.app.domain.model.CulturalStory
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.repository.StoryRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetStoriesUseCase @Inject constructor(
    private val repository: StoryRepository
) {
    operator fun invoke(): Flow<Resource<List<CulturalStory>>> = repository.getStories()
}
