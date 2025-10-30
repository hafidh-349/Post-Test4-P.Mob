package com.sam.p4_349

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.sam.p4_349.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var db: DatabaseWarga
    private lateinit var wargaDao: WargaDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DatabaseWarga.getDatabase(applicationContext)
        wargaDao = db.wargaDao()

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, DetailActivity::class.java))
        }

        wargaDao.getAllWarga().observe(this, Observer { list ->
            val namaList = list.map { it.nama }
            binding.lvWarga.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, namaList)

            binding.lvWarga.setOnItemClickListener { _, _, position, _ ->
                val detailIntent = Intent(this, DetailActivity::class.java)
                detailIntent.putExtra("warga_id", list[position].id)
                startActivity(detailIntent)
            }
        })
    }
}
