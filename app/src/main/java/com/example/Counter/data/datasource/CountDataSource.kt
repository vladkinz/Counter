package com.example.Counter.data.datasource

import com.example.Counter.data.model.CountDto

class CountDataSource {

    private var count = 0
    private var countOfIncrement = 0
    private var countOfDecrement = 0
    private var typeOfOperation = 0

    fun increment(){
        count++
        countOfIncrement = 1
    }

    fun decrement(){
        count--
        countOfDecrement++
        typeOfOperation = 2
    }

    fun reset(){
        count = 0
        typeOfOperation = 3
    }

    fun getCount() = CountDto(
        count = count,
        countOfDecrement = countOfDecrement,
        countOfIncrement = countOfIncrement,
        typeOfOperation = typeOfOperation,
    )
}