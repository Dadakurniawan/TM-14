package com.utama.i_mo

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

object ApiClient {
    // Ganti IP sesuai kondisi:
    // Emulator -> http://10.0.2.2/imo_api/
    // HP Fisik -> http://192.168.100.220/imo_api/
    private const val BASE_URL = "http://192.168.100.220/imo_api/"

    interface ApiService {
        @GET("barang.php")
        fun getBarang(): Call<Barang.Response>

        @GET("barang.php")
        fun getBarangDetail(@Query("id") id: String): Call<Barang.Response>
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val service: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}
