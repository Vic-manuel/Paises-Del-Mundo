package com.example.paisesdelmundo.network

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.paisesdelmundo.BuildConfig

object RetrofitClient {

    // URL base del API
    private val BASE_URL = "https://api.restcountries.com/"

    // Cliente HTTP con autenticación
    private val clienteHttp = OkHttpClient.Builder()
        .addInterceptor { chain ->

            val peticion = chain.request()
                .newBuilder()
                .addHeader(
                    "Authorization",
                    "Bearer ${BuildConfig.REST_COUNTRIES_API_KEY}"
                )
                .build()

            chain.proceed(peticion)
        }
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(clienteHttp)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: PaisesApi = retrofit.create(PaisesApi::class.java)
}