package com.example.cartshare.features.product.di

import com.example.cartshare.features.product.data.repository.FakeCategoryRepositoryImpl
import com.example.cartshare.features.product.data.repository.FakeMeasurementTypeRepositoryImpl
import com.example.cartshare.features.product.data.repository.FakeProductRepositoryImpl
import com.example.cartshare.features.product.data.repository.MeasurementTypeRepositoryImpl
import com.example.cartshare.features.product.data.repository.ProductRepositoryImpl
import com.example.cartshare.features.product.domain.repository.CategoryRepository
import com.example.cartshare.features.product.domain.repository.MeasurementTypeRepository
import com.example.cartshare.features.product.domain.repository.ProductRepository
import com.example.cartshare.features.product.domain.usecase.CreateProductUseCase
import com.example.cartshare.features.product.domain.usecase.GetAllCategoriesUseCase
import com.example.cartshare.features.product.domain.usecase.GetAllMeasurementTypesUseCase
import com.example.cartshare.features.product.domain.usecase.GetAllProductsUseCase
import com.example.cartshare.features.product.domain.usecase.GetCategoryUseCase
import com.example.cartshare.features.product.domain.usecase.GetMeasurementTypeUseCase
import com.example.cartshare.features.product.domain.usecase.GetProductUseCase
import org.koin.dsl.module

val productModule =
    module {
        single<CategoryRepository> {
            // CategoryRepositoryImpl(get())
            FakeCategoryRepositoryImpl()
        }
        single<MeasurementTypeRepository> {
            // MeasurementTypeRepositoryImpl(get())
            FakeMeasurementTypeRepositoryImpl()
        }
        single<ProductRepository> {
            // ProductRepositoryImpl(get(), get(), get())
            FakeProductRepositoryImpl()
        }
        factory { CreateProductUseCase(get()) }
        factory { GetAllCategoriesUseCase(get()) }
        factory { GetAllMeasurementTypesUseCase(get()) }
        factory { GetAllProductsUseCase(get()) }
        factory { GetCategoryUseCase(get()) }
        factory { GetMeasurementTypeUseCase(get()) }
        factory {
            GetProductUseCase(get())
        }
    }
