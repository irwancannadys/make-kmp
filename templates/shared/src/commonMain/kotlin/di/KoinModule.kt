package {{PACKAGE_NAME}}.di

import {{PACKAGE_NAME}}.repository.SampleRepository
import {{PACKAGE_NAME}}.repository.SampleRepositoryImpl
import {{PACKAGE_NAME}}.domain.*
import {{PACKAGE_NAME}}.network.ApiClient
import {{PACKAGE_NAME}}.network.SampleApiService
import {{PACKAGE_NAME}}.presentation.SampleViewModel
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

val sharedModule = module {
    // Network
    single { ApiClient() }
    single { SampleApiService(get()) }

    // Repositories
    single<SampleRepository> { SampleRepositoryImpl(get()) }

    // Use Cases
    factory { GetSamplesUseCase(get()) }
    factory { GetSampleByIdUseCase(get()) }
    factory { AddSampleUseCase(get()) }
    factory { UpdateSampleUseCase(get()) }
    factory { DeleteSampleUseCase(get()) }

    // ViewModels
    single { SampleViewModel(get(), get(), get()) }
}

fun initKoin(appDeclaration: KoinAppDeclaration = {}) {
    startKoin {
        appDeclaration()
        modules(sharedModule, platformModule())
    }
}

/**
 * Platform-specific module for each platform
 */
expect fun platformModule(): Module
