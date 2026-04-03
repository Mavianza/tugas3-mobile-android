package com.example.tugas3

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class MainActivity : AppCompatActivity() {

    lateinit var etNama: EditText
    lateinit var etNim: EditText
    lateinit var spinnerProdi: Spinner
    lateinit var rgJenisKelamin: RadioGroup
    lateinit var rbLaki: RadioButton
    lateinit var rbPerempuan: RadioButton
    lateinit var cbCoding: CheckBox
    lateinit var cbDesain: CheckBox
    lateinit var cbFotografi: CheckBox
    lateinit var btnTampilkan: AppCompatButton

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

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            prodiList
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProdi.adapter = adapter

        btnTampilkan.setOnClickListener {
            if (validasi()) {
                kirimData()
            }
        }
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
        val nama = etNama.text.toString().trim()
        val nim = etNim.text.toString().trim()
        val prodi = spinnerProdi.selectedItem.toString()
        val jenisKelamin = if (rbLaki.isChecked) "Laki-laki" else "Perempuan"

        val hobi = mutableListOf<String>()
        if (cbCoding.isChecked) hobi.add("Coding")
        if (cbDesain.isChecked) hobi.add("Desain")
        if (cbFotografi.isChecked) hobi.add("Fotografi")

        val userData = UserData(
            nama = nama,
            nim = nim,
            prodi = prodi,
            jenisKelamin = jenisKelamin,
            hobi = hobi
        )

        val intent = Intent(this, ProfilActivity::class.java)
        intent.putExtra("user_data", userData)
        startActivity(intent)
    }
}