package com.example.Counter.domain.repository

import com.example.Counter.domain.model.Count

interface CountRepository {
    fun increment()
    fun decrement()
    fun getCount(): Count
    fun reset()
}