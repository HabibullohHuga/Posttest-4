package com.huga.post4139.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "data_warga")
data class DataWarga(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nama: String,
    val nik: String,
    val kota: String,
    val kecamatan: String,
    val kelurahan: String,
    val rt: String,
    val rw: String,
    val jenisKelamin: String,
    val status: String
)
