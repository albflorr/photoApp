package com.example.photoapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import com.example.photoapp.data.repository.PexelsRepository
import com.example.photoapp.domain.model.Photo


class PexelsViewModel (private val repo: PexelsRepository) : ViewModel() {
  private val _photos = MutableStateFlow<List<Photo>>(emptyList())
  val photos: StateFlow<List<Photo>> = _photos

  fun loadCurated() {
    viewModelScope.launch {
      val result = repo.fetchCurated(page = 1, perPage = 30)
      if (result.isFailure) {
        // error
        val exception = result.exceptionOrNull()
      } else {
        // éxito
        val response = result.getOrNull()
        _photos.value = response?.photos ?: emptyList()
      }
    }
  }
}
