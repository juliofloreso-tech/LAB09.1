package com.example.myapplication

import retrofit2.http.GET

interface RecipeApiService {

    @GET("recipes")
    suspend fun getRecipes(): RecipeResponse
}