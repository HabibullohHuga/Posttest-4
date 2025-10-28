package com.huga.post4139.data

import kotlinx.coroutines.flow.Flow

class DataRepository(private val dao: DataWargaDao) {

    suspend fun insert(warga: DataWarga) {
        dao.insertData(warga)
    }

    fun getAll(): Flow<List<DataWarga>> = dao.getAllData()

    fun deleteAll() {
        dao.deleteAll()
    }
}
