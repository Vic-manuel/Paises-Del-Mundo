package com.example.paisesdelmundo.model

import com.google.gson.annotations.SerializedName

data class PaisesResponse (
    @SerializedName("data")
    val data: DatosPaises
)