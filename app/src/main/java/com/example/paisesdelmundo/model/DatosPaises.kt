package com.example.paisesdelmundo.model

import com.google.gson.annotations.SerializedName

data class DatosPaises (
    @SerializedName("objects")
    val objects: List<Pais>,

    @SerializedName("meta")
    val meta: Meta
)