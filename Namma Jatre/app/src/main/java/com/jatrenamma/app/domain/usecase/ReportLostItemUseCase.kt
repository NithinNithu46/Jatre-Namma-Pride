package com.jatrenamma.app.domain.usecase

import android.net.Uri
import com.jatrenamma.app.domain.model.LostFoundItem
import com.jatrenamma.app.domain.model.Resource
import com.jatrenamma.app.domain.repository.LostFoundRepository
import javax.inject.Inject

class ReportLostItemUseCase @Inject constructor(
    private val repository: LostFoundRepository
) {
    suspend operator fun invoke(item: LostFoundItem, imageUri: Uri?): Resource<Unit> =
        repository.reportLostItem(item, imageUri)
}
