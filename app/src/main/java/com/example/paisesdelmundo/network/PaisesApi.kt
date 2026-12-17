package com.example.paisesdelmundo.network

import com.example.paisesdelmundo.model.PaisesResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface PaisesApi {

    @GET("countries/v5")
    suspend fun obtenerPaises(
        @Query("limit") limit: Int = 100,
        @Query("offset") offset: Int = 0
    ): PaisesResponse
}