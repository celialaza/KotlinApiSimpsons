package com.example.ud13p2

import Personaje
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel(private val repository: PersonajeRepository) : ViewModel() {
    private val _personajes = MutableLiveData<List<Personaje>>()
    val personajes: LiveData<List<Personaje>> get() = _personajes

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> get() = _loading

    fun getListaPersonajes() {
        viewModelScope.launch(Dispatchers.IO) {
            _loading.postValue(true)
            try {
                val response = repository.fetchPersonajes()
                _personajes.postValue(response.take(20))
            } catch (e: Exception) {
                Log.e("API_ERROR", e.message.toString())
            } finally {
                _loading.postValue(false)
            }
        }
    }
}