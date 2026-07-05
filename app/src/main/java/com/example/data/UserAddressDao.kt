package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface UserAddressDao {
    @Query("SELECT * FROM user_addresses ORDER BY timestamp DESC")
    fun getAll(): Flow<List<UserAddress>>

    @Query("SELECT * FROM user_addresses WHERE name LIKE :searchQuery OR address LIKE :searchQuery ORDER BY timestamp DESC")
    fun search(searchQuery: String): Flow<List<UserAddress>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(userAddress: UserAddress)

    @Update
    suspend fun update(userAddress: UserAddress)

    @Delete
    suspend fun delete(userAddress: UserAddress)

    @Query("DELETE FROM user_addresses WHERE id = :id")
    suspend fun deleteById(id: Int)
}
