package com.example.Counter.data.repository

import com.example.Counter.data.datasource.CountDataSource
import com.example.Counter.data.mappers.toDomain
import com.example.Counter.domain.model.Count
import com.example.Counter.domain.repository.CountRepository

class CountRepositoryImpl(
    private val countApi: CountDataSource
) : CountRepository {
    override fun increment() {
        countApi.increment()
    }

    override fun decrement() {
        countApi.decrement()
    }

    override fun getCount(): Count {
        return countApi.getCount().toDomain()
    }

    override fun reset() {
        countApi.reset()
    }

}