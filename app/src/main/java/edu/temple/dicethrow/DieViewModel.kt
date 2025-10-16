package edu.temple.dicethrow

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class DieViewModel : ViewModel(){
    private var rolledNumber = MutableLiveData<Int>()
    private var dieSides = 6

    fun setSides (sides: Int) {
        if(sides > 0) dieSides = sides
    }

    fun rollDie () {
        rolledNumber.value = Random.nextInt(dieSides) + 1
    }
    fun getRollResult () : LiveData<Int> {
        return rolledNumber
    }
}