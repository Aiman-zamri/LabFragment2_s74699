package com.example.labfragment2

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedViewModel : ViewModel() {
    private val _selected = MutableLiveData<String>()
    val selected: LiveData<String> = _selected

    fun select(item: String){
        _selected.value =item
    }
}