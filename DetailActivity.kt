package com.sam.p4_349

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.sam.p4_349.databinding.ActivityDetailBinding
import kotlin.concurrent.thread

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private lateinit var db: DatabaseWarga
    private lateinit var dao: WargaDao
    private var wargaId: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DatabaseWarga.getDatabase(applicationContext)
        dao = db.wargaDao()

        val adapter = ArrayAdapter.createFromResource(this, R.array.status_pernikahan, android.R.layout.simple_spinner_item)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spStatus.adapter = adapter

        wargaId = intent.getIntExtra("warga_id", -1).takeIf { it != -1 }

        wargaId?.let { id ->
            dao.getWargaById(id).observe(this, Observer { warga ->
                binding.etNama.setText(warga.nama)
                binding.etNIK.setText(warga.nik)
                binding.etKabupaten.setText(warga.kabupaten)
                binding.etKecamatan.setText(warga.kecamatan)
                binding.etDesa.setText(warga.desa)
                binding.etRT.setText(warga.rt)
                binding.etRW.setText(warga.rw)
                if (warga.gender == "Laki-laki") binding.rbLaki.isChecked = true else binding.rbPerempuan.isChecked = true
                val pos = adapter.getPosition(warga.status)
                binding.spStatus.setSelection(pos)
            })
        }

        binding.btnSimpan.setOnClickListener {
            val nama = binding.etNama.text.toString()
            val nik = binding.etNIK.text.toString()
            val kab = binding.etKabupaten.text.toString()
            val kec = binding.etKecamatan.text.toString()
            val desa = binding.etDesa.text.toString()
            val rt = binding.etRT.text.toString()
            val rw = binding.etRW.text.toString()
            val gender = if (binding.rbLaki.isChecked) "Laki-laki" else "Perempuan"
            val status = binding.spStatus.selectedItem.toString()

            if (nama.isEmpty() || nik.isEmpty()) {
                Toast.makeText(this, "Isi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            thread {
                if (wargaId == null) {
                    dao.insert(Warga(0, nama, nik, kab, kec, desa, rt, rw, gender, status))
                } else {
                    dao.update(Warga(wargaId!!, nama, nik, kab, kec, desa, rt, rw, gender, status))
                }
                runOnUiThread {
                    Toast.makeText(this, "Data tersimpan!", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }

        binding.btnDelete.setOnClickListener {
            wargaId?.let { id ->
                thread {
                    dao.delete(Warga(id, "", "", "", "", "", "", "", "", ""))
                    runOnUiThread {
                        Toast.makeText(this, "Data dihapus!", Toast.LENGTH_SHORT).show()
                        finish()
                    }
                }
            }
        }
    }
}
