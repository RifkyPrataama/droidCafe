package com.example.droidcafe

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// Implementasikan AdapterView.OnItemSelectedListener untuk Spinner
class OrderActivity : AppCompatActivity(), AdapterView.OnItemSelectedListener {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        // 1. Inisialisasi Spinner (Tugas Kota)
        val spinner: Spinner = findViewById(R.id.city_spinner)

        // Membuat ArrayAdapter menggunakan array string dan layout spinner default
        ArrayAdapter.createFromResource(
            this,
            R.array.cities_array,
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            // Tentukan layout yang akan digunakan ketika daftar pilihan muncul
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            // Terapkan adapter ke spinner
            spinner.adapter = adapter
        }

        // Tetapkan this (OrderActivity) sebagai listener untuk event item dipilih
        spinner.onItemSelectedListener = this
    }

    // Fungsi untuk Radio Button (dipanggil dari atribut onClick di XML)
    fun onRadioButtonClicked(view: View) {
        // Cek apakah tombol diklik
        val checked = (view as RadioButton).isChecked

        when (view.getId()) {
            R.id.sameday -> if (checked) // Same day service
                displayToast(getString(R.string.same_day_messenger_service))

            R.id.nextday -> if (checked) // Next day delivery
                displayToast(getString(R.string.next_day_ground_delivery))

            R.id.pickup -> if (checked) // Pick up
                displayToast(getString(R.string.pick_up))

            else -> {}
        }
    }

    // Implementasi Metode dari AdapterView.OnItemSelectedListener (Untuk Spinner)
    override fun onItemSelected(parent: AdapterView<*>, view: View?, pos: Int, id: Long) {
        // Dapatkan item yang dipilih
        val selectedItem = parent.getItemAtPosition(pos).toString()
        displayToast("Kota tujuan: $selectedItem")
    }

    override fun onNothingSelected(parent: AdapterView<*>) {

    }

    // Fungsi Display Toast
    private fun displayToast(message: String) {
        Toast.makeText(
            applicationContext, message,
            Toast.LENGTH_SHORT
        ).show()
    }
}