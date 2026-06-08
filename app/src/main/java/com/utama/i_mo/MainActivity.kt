package com.utama.i_mo

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val viewModel: BarangViewModel by viewModels()
    private lateinit var adapter: BarangAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        title = "Daftar Barang MVVM"

        val rv = findViewById<RecyclerView>(R.id.rv)
        val pb = findViewById<ProgressBar>(R.id.pb)

        rv.layoutManager = LinearLayoutManager(this)
        rv.addItemDecoration(DividerItemDecoration(this, DividerItemDecoration.VERTICAL))

        adapter = BarangAdapter(emptyList()) { barang ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("id",        barang.id)
            intent.putExtra("nama",      barang.namaBarang)
            intent.putExtra("kategori",  barang.kategori)
            intent.putExtra("harga",     barang.harga)
            intent.putExtra("stok",      barang.stok)
            intent.putExtra("deskripsi", barang.deskripsi)
            startActivity(intent)
        }
        rv.adapter = adapter

        // Observe ViewModel
        viewModel.barangList.observe(this) { list ->
            adapter.updateData(list)
            if (list.isEmpty()) {
                Toast.makeText(this, "Data barang kosong", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            pb.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.errorMessage.observe(this) { error ->
            error?.let {
                Toast.makeText(this, "Error: $it", Toast.LENGTH_LONG).show()
            }
        }

        // Fetch data
        viewModel.fetchBarang()
    }

    // Adapter sebagai inner class
    class BarangAdapter(
        private var list: List<Barang>,
        private val onClick: (Barang) -> Unit
    ) : RecyclerView.Adapter<BarangAdapter.ViewHolder>() {

        fun updateData(newList: List<Barang>) {
            list = newList
            notifyDataSetChanged()
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
            ViewHolder(
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_barang, parent, false)
            )

        override fun getItemCount() = list.size

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val b = list[position]
            holder.tvNama.text = b.namaBarang
            holder.tvKategori.text = b.kategori
            holder.tvHarga.text = "Rp ${b.harga}"
            holder.itemView.setOnClickListener { onClick(b) }
        }

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvNama: TextView = view.findViewById(R.id.tvNama)
            val tvKategori: TextView = view.findViewById(R.id.tvKategori)
            val tvHarga: TextView = view.findViewById(R.id.tvHarga)
        }
    }
}
