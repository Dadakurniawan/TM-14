package com.utama.i_mo

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class BarangRepository {
    private val apiService = ApiClient.service

    fun getBarang(callback: (List<Barang>?, String?) -> Unit) {
        apiService.getBarang().enqueue(object : Callback<Barang.Response> {
            override fun onResponse(call: Call<Barang.Response>, response: Response<Barang.Response>) {
                if (response.isSuccessful && response.body()?.success == true) {
                    callback(response.body()?.data, null)
                } else {
                    callback(null, response.body()?.message ?: "Gagal mengambil data")
                }
            }

            override fun onFailure(call: Call<Barang.Response>, t: Throwable) {
                callback(null, t.message)
            }
        })
    }
}
