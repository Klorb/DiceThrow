package edu.temple.dicethrow

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class DieViewModel(currentRoll: MutableLiveData<Int>) : ViewModel() {

    var dieSides: Int = 6

    private val currentRoll: MutableLiveData<Int> = MutableLiveData()



    fun rollDie(){
        currentRoll.value = (Random.nextInt(dieSides) + 1)
    }


    fun getCurrentRoll(): LiveData<Int>{
        return currentRoll
    }
}