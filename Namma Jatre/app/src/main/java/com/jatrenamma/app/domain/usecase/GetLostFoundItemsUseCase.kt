package com.jatrenamma.app.domain.usecase

import com.jatrenamma.app.domain.model.LostFoundItem
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.repository.LostFoundRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetLostFoundItemsUseCase @Inject constructor(
    private val repository: LostFoundRepository
) {
    operator fun invoke(): Flow<Resource<List<LostFoundItem>>> = repository.getLostFoundItems()
}
