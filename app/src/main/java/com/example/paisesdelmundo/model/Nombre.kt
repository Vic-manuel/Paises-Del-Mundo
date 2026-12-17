package com.example.paisesdelmundo.model

import com.google.gson.annotations.SerializedName

data class Nombre (
    @SerializedName("common")
    val common: String
)