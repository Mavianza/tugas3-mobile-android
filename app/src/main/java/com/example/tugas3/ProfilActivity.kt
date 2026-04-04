package com.example.tugas3

import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat

class ProfilActivity : AppCompatActivity() {

    private lateinit var tvAvatar: TextView
    private lateinit var tvNamaProfil: TextView
    private lateinit var tvNimProfil: TextView
    private lateinit var tvProdi: TextView
    private lateinit var tvJenisKelamin: TextView
    private lateinit var layoutHobi: LinearLayout
    private lateinit var btnKembali: AppCompatButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        tvAvatar = findViewById(R.id.tvAvatar)
        tvNamaProfil = findViewById(R.id.tvNamaProfil)
        tvNimProfil = findViewById(R.id.tvNimProfil)
        tvProdi = findViewById(R.id.tvProdi)
        tvJenisKelamin = findViewById(R.id.tvJenisKelamin)
        layoutHobi = findViewById(R.id.layoutHobi)
        btnKembali = findViewById(R.id.btnKembali)

        val userData = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("user_data", UserData::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("user_data")
        }

        userData?.let { tampilkanData(it) }

        btnKembali.setOnClickListener { finish() }
    }

    private fun tampilkanData(data: UserData) {
        tvAvatar.text = data.nama.first().uppercase()
        tvNamaProfil.text = data.nama
        tvNimProfil.text = data.nim
        tvProdi.text = data.prodi
        tvJenisKelamin.text = data.jenisKelamin
        tampilkanChipHobi(data.hobi)
    }

    private fun tampilkanChipHobi(hobi: List<String>) {
        hobi.forEach { item ->
            val chip = TextView(this)
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 12, 0)
            chip.layoutParams = params
            chip.text = item
            chip.textSize = 13f
            chip.setTextColor(0xFF7C4DFF.toInt())
            chip.background = ContextCompat.getDrawable(this, R.drawable.bg_chip)
            chip.setPadding(32, 16, 32, 16)
            chip.gravity = Gravity.CENTER
            layoutHobi.addView(chip)
        }
    }
}