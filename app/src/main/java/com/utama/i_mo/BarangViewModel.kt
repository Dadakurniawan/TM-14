package com.utama.i_mo

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class BarangViewModel : ViewModel() {
    private val repository = BarangRepository()

    private val _barangList = MutableLiveData<List<Barang>>()
    val barangList: LiveData<List<Barang>> get() = _barangList

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading

    private val _errorMessage = MutableLiveData<String?>()
    val errorMessage: LiveData<String?> get() = _errorMessage

    fun fetchBarang() {
        _isLoading.value = true
        _errorMessage.value = null
        repository.getBarang { list, error ->
            _isLoading.value = false
            if (error != null) {
                _errorMessage.value = error
            } else {
                _barangList.value = list ?: emptyList()
            }
        }
    }
}
