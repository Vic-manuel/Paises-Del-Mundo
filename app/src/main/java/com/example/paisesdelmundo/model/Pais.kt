package com.example.paisesdelmundo.model

import com.google.gson.annotations.SerializedName

data class Pais (
    @SerializedName("names")
    val names: Nombre,

    @SerializedName("population")
    val population: Long,

    @SerializedName("flag")
    val flag: Bandera
)