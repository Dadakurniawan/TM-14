package com.utama.i_mo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_barang)
        title = "Detail Barang"

        // Ambil data yang dikirim dari MainActivity (Sekarang semuanya String)
        val id        = intent.getStringExtra("id")
        val nama      = intent.getStringExtra("nama")
        val kategori  = intent.getStringExtra("kategori")
        val harga     = intent.getStringExtra("harga")
        val stok      = intent.getStringExtra("stok")
        val deskripsi = intent.getStringExtra("deskripsi")

        // Tampilkan ke layar
        findViewById<TextView>(R.id.tvId).text        = "ID        : $id"
        findViewById<TextView>(R.id.tvNama).text      = "Nama      : $nama"
        findViewById<TextView>(R.id.tvKategori).text  = "Kategori  : $kategori"
        findViewById<TextView>(R.id.tvHarga).text     = "Harga     : Rp $harga"
        findViewById<TextView>(R.id.tvStok).text      = "Stok      : $stok unit"
        findViewById<TextView>(R.id.tvDeskripsi).text = "Deskripsi : $deskripsi"
    }
}
