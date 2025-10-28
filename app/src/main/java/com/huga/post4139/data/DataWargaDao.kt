package com.huga.post4139.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DataWargaDao {

    @Insert
    suspend fun insertData(warga: DataWarga): Long

    @Query("SELECT * FROM data_warga")
    fun getAllData(): Flow<List<DataWarga>>

    @Query("DELETE FROM data_warga")
    fun deleteAll()
}
