package com.example.myapplication

import com.google.gson.annotations.SerializedName

data class RecipeResponse(

    @SerializedName("recipes")
    val recipes: List<Recipe>
)

data class Recipe(

    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("image")
    val image: String,

    @SerializedName("cuisine")
    val cuisine: String,

    @SerializedName("rating")
    val rating: Double,

    @SerializedName("cookTimeMinutes")
    val cookTimeMinutes: Int
)