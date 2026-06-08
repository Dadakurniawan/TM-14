package com.utama.i_mo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Barang {

    @SerializedName("id")
    public String id;

    @SerializedName("nama_barang")
    public String namaBarang;

    @SerializedName("kategori")
    public String kategori;

    @SerializedName("stok")
    public String stok;

    @SerializedName("harga")
    public String harga;

    @SerializedName("deskripsi")
    public String deskripsi;

    public static class Response {
        @SerializedName("success")
        public boolean success;

        @SerializedName("message")
        public String message;

        @SerializedName("data")
        public List<Barang> data;
    }
}
