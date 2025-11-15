package com.terabyte.databindingexample

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel: ViewModel() {
    private val _liveDataCounter = MutableLiveData<Int>(0)
    val liveDataCounter: LiveData<Int> = _liveDataCounter

    private val _liveDataMessage = MutableLiveData<String>("Press the button!")
    val liveDataMessage: LiveData<String> = _liveDataMessage

    fun resetCounter() {
        _liveDataCounter.value = 0
        updateMessage()
    }

    fun incrementCounter() {
        _liveDataCounter.value = (_liveDataCounter.value ?: 0) + 1
        updateMessage()
    }

    fun updateMessage() {
        val count = _liveDataCounter.value ?: 0

        _liveDataMessage.value = when {
            count == 0 -> {
                "It is time to count clicks."
            }
            count < 5 -> {
                "You clicked $count times"
            }
            count < 10 -> {
                "Awesome! you clicked $count times!"
            }
            else -> {
                "You are the best clicker in the world. You clicked $count times."
            }
        }
    }
}