package com.sam.p4_349

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface WargaDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(warga: Warga)

    @Update
    fun update(warga: Warga)

    @Delete
    fun delete(warga: Warga)

    @Query("SELECT * FROM barang ORDER BY id ASC")
    fun getAllBarang() : LiveData<List<Warga>>

    @Query("SELECT * FROM barang WHERE id = :barangId")
    fun getBarangById(barangId: Int ) : Warga
}