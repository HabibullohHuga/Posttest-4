package com.huga.post4139.data

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.huga.post4139.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var repository: DataRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inisialisasi Database dan Repository
        val db = AppDatabase.getDatabase(this)
        repository = DataRepository(db.dataWargaDao())

        // Batasi input
        binding.etNik.filters = arrayOf(android.text.InputFilter.LengthFilter(16))
        binding.etRt.filters = arrayOf(android.text.InputFilter.LengthFilter(1))
        binding.etRw.filters = arrayOf(android.text.InputFilter.LengthFilter(1))


        val statusList = arrayOf("Sudah Menikah", "Belum Menikah", "Cerai")
        val adapterStatus = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusList)
        adapterStatus.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spStatus.adapter = adapterStatus


        binding.btnSimpan.setOnClickListener {
            simpanData()
        }


        binding.btnReset.setOnClickListener {
            resetData()
        }
    }

    private fun simpanData() {
        val nama = binding.etNama.text.toString()
        val nik = binding.etNik.text.toString()
        val kota = binding.etKota.text.toString()
        val kecamatan = binding.etKecamatan.text.toString()
        val kelurahan = binding.etKelurahan.text.toString()
        val rt = binding.etRt.text.toString()
        val rw = binding.etRw.text.toString()

        val jenisKelamin = when {
            binding.rbLaki.isChecked -> "Laki-laki"
            binding.rbPerempuan.isChecked -> "Perempuan"
            else -> ""
        }

        val status = binding.spStatus.selectedItem.toString()


        if (nama.isEmpty() || nik.isEmpty() || kota.isEmpty() || kecamatan.isEmpty()
            || kelurahan.isEmpty() || rt.isEmpty() || rw.isEmpty() || jenisKelamin.isEmpty()
        ) {
            Toast.makeText(this, "Semua data wajib diisi!", Toast.LENGTH_SHORT).show()
            return
        }


        val dataBaru = DataWarga(
            nama = nama,
            nik = nik,
            kota = kota,
            kecamatan = kecamatan,
            kelurahan = kelurahan,
            rt = rt,
            rw = rw,
            jenisKelamin = jenisKelamin,
            status = status
        )

        lifecycleScope.launch {
            repository.insert(dataBaru)
            tampilkanData()
            Toast.makeText(this@MainActivity, "Data berhasil disimpan ke database!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun tampilkanData() {
        lifecycleScope.launch {
            repository.getAll().collect { data ->
                val tampil = StringBuilder("Daftar Warga Negara:\n")

                data.forEach {
                    tampil.append("${it.nama} (${it.jenisKelamin}) - ${it.status}\n")
                    tampil.append("NIK: ${it.nik}\n")
                    tampil.append("Alamat: RT ${it.rt} / RW ${it.rw}, ${it.kelurahan}, ${it.kecamatan}, ${it.kota}\n\n")
                }

                binding.tvOutput.text = tampil.toString()
            }
        }
    }


    private fun resetData() {
        lifecycleScope.launch {
            repository.deleteAll()
            binding.tvOutput.text = "Daftar Warga Negara:"
        }

        binding.etNama.text.clear()
        binding.etNik.text.clear()
        binding.etKota.text.clear()
        binding.etKecamatan.text.clear()
        binding.etKelurahan.text.clear()
        binding.etRt.text.clear()
        binding.etRw.text.clear()
        binding.rgJK.clearCheck()
        binding.spStatus.setSelection(0)

        Toast.makeText(this, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
    }
}
