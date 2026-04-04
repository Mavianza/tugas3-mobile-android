package com.example.tugas3

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import android.widget.TextView
class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etNim: EditText
    private lateinit var spinnerProdi: Spinner
    private lateinit var rgJenisKelamin: RadioGroup
    private lateinit var rbLaki: RadioButton
    private lateinit var rbPerempuan: RadioButton
    private lateinit var cbCoding: CheckBox
    private lateinit var cbDesain: CheckBox
    private lateinit var cbFotografi: CheckBox
    private lateinit var btnTampilkan: AppCompatButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNama = findViewById(R.id.etNama)
        etNim = findViewById(R.id.etNim)
        spinnerProdi = findViewById(R.id.spinnerProdi)
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin)
        rbLaki = findViewById(R.id.rbLaki)
        rbPerempuan = findViewById(R.id.rbPerempuan)
        cbCoding = findViewById(R.id.cbCoding)
        cbDesain = findViewById(R.id.cbDesain)
        cbFotografi = findViewById(R.id.cbFotografi)
        btnTampilkan = findViewById(R.id.btnTampilkan)

        setupSpinner()

        btnTampilkan.setOnClickListener {
            if (validasi()) kirimData()
        }
    }

    private fun setupSpinner() {
        val prodiList = listOf(
            "Pilih Program Studi",
            "Teknik Informatika",
            "Sistem Informasi",
            "Teknik Elektro",
            "Teknik Sipil",
            "Teknik Mesin",
            "Manajemen",
            "Pendidikan Matematika",
            "Pendidikan Bahasa Indonesia",
            "Hukum",
            "Sosiologi"
        )

        val adapter = object : ArrayAdapter<String>(
            this,
            android.R.layout.simple_spinner_item,
            prodiList
        ) {
            override fun getView(position: Int, convertView: android.view.View?, parent: android.view.ViewGroup): android.view.View {
                val view = super.getView(position, convertView, parent)
                val tv = view.findViewById<TextView>(android.R.id.text1)
                tv.setTextColor(android.graphics.Color.parseColor("#1A1A1A"))
                tv.textSize = 14f
                return view
            }
        }

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProdi.adapter = adapter
    }

    private fun validasi(): Boolean {
        val nama = etNama.text.toString().trim()
        val nim = etNim.text.toString().trim()

        if (nama.isEmpty()) {
            etNama.error = "Nama tidak boleh kosong"
            etNama.requestFocus()
            return false
        }
        if (nim.isEmpty()) {
            etNim.error = "NIM tidak boleh kosong"
            etNim.requestFocus()
            return false
        }
        if (spinnerProdi.selectedItemPosition == 0) {
            Toast.makeText(this, "Pilih program studi terlebih dahulu", Toast.LENGTH_SHORT).show()
            return false
        }
        if (rgJenisKelamin.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Pilih jenis kelamin terlebih dahulu", Toast.LENGTH_SHORT).show()
            return false
        }
        if (!cbCoding.isChecked && !cbDesain.isChecked && !cbFotografi.isChecked) {
            Toast.makeText(this, "Pilih minimal satu hobi", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun kirimData() {
        val hobi = mutableListOf<String>()
        if (cbCoding.isChecked) hobi.add("Coding")
        if (cbDesain.isChecked) hobi.add("Desain")
        if (cbFotografi.isChecked) hobi.add("Fotografi")

        val userData = UserData(
            nama = etNama.text.toString().trim(),
            nim = etNim.text.toString().trim(),
            prodi = spinnerProdi.selectedItem.toString(),
            jenisKelamin = if (rbLaki.isChecked) "Laki-laki" else "Perempuan",
            hobi = hobi
        )

        val intent = Intent(this, ProfilActivity::class.java)
        intent.putExtra("user_data", userData)
        startActivity(intent)
    }
}