package com.univ.booksys.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.univ.booksys.data.CategoryDao
import com.univ.booksys.model.Category
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class CategoryViewModel(private val dao: CategoryDao) : ViewModel() {

    val validationState = MutableStateFlow<String?>(null)

    fun updateCategoryParent(targetId: Long, newParentId: Long) {
        viewModelScope.launch {
            if (targetId == newParentId) {
                validationState.value = "Error: Kategori tidak bisa menjadi parent dirinya sendiri!"
                return@launch
            }

            val isCircular = dao.isCircularReference(targetId, newParentId)
            
            if (isCircular > 0) {
                validationState.value = "Error: Terdeteksi Siklus! Parent yang dipilih adalah sub-kategori dari target."
            } else {
                validationState.value = "Sukses: Struktur Kategori Valid."
            }
        }
    }
}
