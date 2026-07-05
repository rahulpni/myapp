package com.example.data

import kotlinx.coroutines.flow.Flow

class UserAddressRepository(private val dao: UserAddressDao) {
    val allAddresses: Flow<List<UserAddress>> = dao.getAll()

    fun searchAddresses(query: String): Flow<List<UserAddress>> {
        return dao.search("%$query%")
    }

    suspend fun insert(userAddress: UserAddress) {
        dao.insert(userAddress)
    }

    suspend fun update(userAddress: UserAddress) {
        dao.update(userAddress)
    }

    suspend fun delete(userAddress: UserAddress) {
        dao.delete(userAddress)
    }

    suspend fun deleteById(id: Int) {
        dao.deleteById(id)
    }
}
