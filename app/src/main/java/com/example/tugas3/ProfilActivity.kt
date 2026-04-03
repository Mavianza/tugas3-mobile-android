package com.example.tugas3

import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.appcompat.widget.AppCompatButton

class ProfilActivity : AppCompatActivity() {

    lateinit var tvAvatar: TextView
    lateinit var tvNamaProfil: TextView
    lateinit var tvNimProfil: TextView
    lateinit var tvProdi: TextView
    lateinit var tvJenisKelamin: TextView
    lateinit var layoutHobi: LinearLayout
    lateinit var btnKembali: AppCompatButton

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

        userData?.let {
            // Avatar inisial
            tvAvatar.text = it.nama.first().uppercase()

            tvNamaProfil.text = it.nama
            tvNimProfil.text = it.nim
            tvProdi.text = it.prodi
            tvJenisKelamin.text = it.jenisKelamin

            // Chip hobi
            it.hobi.forEach { hobi ->
                val chip = TextView(this)
                val params = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                )
                params.setMargins(0, 0, 12, 0)
                chip.layoutParams = params
                chip.text = hobi
                chip.textSize = 13f
                chip.setTextColor(ContextCompat.getColor(this, android.R.color.white))
                chip.background = ContextCompat.getDrawable(this, R.drawable.bg_chip)
                chip.setPadding(32, 16, 32, 16)
                chip.gravity = Gravity.CENTER

                // Warna chip ungu solid
                val drawable = ContextCompat.getDrawable(this, R.drawable.bg_chip)
                chip.background = drawable
                chip.setTextColor(0xFF7C4DFF.toInt())

                layoutHobi.addView(chip)
            }
        }

        btnKembali.setOnClickListener {
            finish()
        }
    }
}