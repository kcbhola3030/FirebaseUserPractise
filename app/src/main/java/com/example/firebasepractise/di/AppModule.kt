package com.example.firebasepractise.di

import com.example.firebasepractise.data.repository.RepositoryImpl
import com.example.firebasepractise.domain.repository.IRepository
import com.example.firebasepractise.domain.usecases.AddUserUseCase
import com.example.firebasepractise.domain.usecases.DeleteUserUseCase
import com.example.firebasepractise.domain.usecases.EditUserUseCase
import com.example.firebasepractise.domain.usecases.GetUserUseCase
import com.google.firebase.database.FirebaseDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun providesFirebaseDatabase(): FirebaseDatabase{
        return FirebaseDatabase.getInstance()
    }

    @Provides
    @Singleton
    fun provideRepository(database:FirebaseDatabase): IRepository {
        return RepositoryImpl(database)
    }

    @Provides
    @Singleton
    fun providesAddUserUseCase(repository: IRepository): AddUserUseCase{
        return AddUserUseCase(repository)
    }

    @Provides
    @Singleton
    fun providesGetUserUseCase(repository: IRepository): GetUserUseCase{
        return GetUserUseCase(repository)
    }

    @Provides
    @Singleton
    fun providesEditUserUseCase(repository: IRepository): EditUserUseCase{
        return EditUserUseCase(repository)
    }

    @Provides
    @Singleton
    fun providesDeleteUserUseCase(repository: IRepository): DeleteUserUseCase{
        return DeleteUserUseCase(repository)
    }

}