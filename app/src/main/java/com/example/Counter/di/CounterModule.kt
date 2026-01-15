package com.example.Counter.di

import com.example.Counter.data.datasource.CountDataSource
import com.example.Counter.data.repository.CountRepositoryImpl
import com.example.Counter.domain.repository.CountRepository
import com.example.Counter.domain.usecase.DecrementUseCase
import com.example.Counter.domain.usecase.GetCountUseCase
import com.example.Counter.domain.usecase.IncrementUseCase
import com.example.Counter.domain.usecase.ResetUseCase
import com.example.Counter.presentation.count.CountViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val appModule: List<Module> get() = listOf(dataModule, domainModule, presentationModule)

val dataModule = module {
    single { CountDataSource() }
    single<CountRepository> { CountRepositoryImpl(countApi = get()) }

}
val domainModule = module {
    factory { IncrementUseCase(repository = get()) }
    factory { DecrementUseCase(repository = get()) }
    factory { ResetUseCase(repository = get()) }
    factory { GetCountUseCase(repository = get()) }

}
val presentationModule = module {
    viewModel {
        CountViewModel(
            incrementUseCase = get(),
            decrementUseCase = get(),
            resetUseCase = get(),
            getCountUseCase = get()
        )
    }

}