package com.jatrenamma.app.domain.repository

import android.net.Uri
import com.jatrenamma.app.domain.model.LostFoundItem
import com.jatrenamma.app.domain.model.Resource
import kotlinx.coroutines.flow.Flow

interface LostFoundRepository {
    fun getLostFoundItems(): Flow<Resource<List<LostFoundItem>>>
    suspend fun reportLostItem(item: LostFoundItem, imageUri: Uri?): Resource<Unit>
    suspend fun markAsResolved(itemId: String): Resource<Unit>
}
