package com.example.photoapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.StateFlow
import com.example.photoapp.data.repository.PexelsRepository
import com.example.photoapp.domain.model.Photo
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn


class PexelsViewModel (private val repo: PexelsRepository) : ViewModel() {

  val photos: StateFlow<List<Photo>> = repo.getPhotos()
    .stateIn(viewModelScope,
      SharingStarted.WhileSubscribed(6000),
      emptyList())

  init {
    refresh()
  }

  fun refresh(){
    viewModelScope.launch {
      repo.refreshCurated(page = 1, perPage = 40)
    }
  }
}
