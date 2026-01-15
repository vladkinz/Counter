package com.example.Counter.data.mappers

import com.example.Counter.data.model.CountDto
import com.example.Counter.domain.model.Count
import com.example.Counter.domain.model.TypeOfOperations

fun CountDto.toDomain() = Count(
    count = count.orDefault(),
    countOfIncrement = countOfIncrement.orDefault(),
    countOfDecrement = countOfDecrement.orDefault(),
    typeOfOperation = TypeOfOperations.toTypeOfOperations(typeOfOperation)
)

fun Int?.orDefault() = this ?: 0