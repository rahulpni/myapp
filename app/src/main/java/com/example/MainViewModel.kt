package com.example

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.UserAddress
import com.example.data.UserAddressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(private val repository: UserAddressRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Composed state: reactively filters addresses as search query changes
    val addressesState: StateFlow<List<UserAddress>> = _searchQuery
        .combine(repository.allAddresses) { query, allList ->
            if (query.isBlank()) {
                allList
            } else {
                allList.filter {
                    it.name.contains(query, ignoreCase = true) ||
                    it.address.contains(query, ignoreCase = true)
                }
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Form fields & editing states
    private val _editingAddress = MutableStateFlow<UserAddress?>(null)
    val editingAddress: StateFlow<UserAddress?> = _editingAddress.asStateFlow()

    private val _nameInput = MutableStateFlow("")
    val nameInput: StateFlow<String> = _nameInput.asStateFlow()

    private val _addressInput = MutableStateFlow("")
    val addressInput: StateFlow<String> = _addressInput.asStateFlow()

    private val _showFormSheet = MutableStateFlow(false)
    val showFormSheet: StateFlow<Boolean> = _showFormSheet.asStateFlow()

    // Form validation states
    private val _nameError = MutableStateFlow<String?>(null)
    val nameError: StateFlow<String?> = _nameError.asStateFlow()

    private val _addressError = MutableStateFlow<String?>(null)
    val addressError: StateFlow<String?> = _addressError.asStateFlow()

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun updateNameInput(name: String) {
        _nameInput.value = name
        if (name.isNotBlank()) {
            _nameError.value = null
        }
    }

    fun updateAddressInput(address: String) {
        _addressInput.value = address
        if (address.isNotBlank()) {
            _addressError.value = null
        }
    }

    fun openAddForm() {
        _editingAddress.value = null
        _nameInput.value = ""
        _addressInput.value = ""
        _nameError.value = null
        _addressError.value = null
        _showFormSheet.value = true
    }

    fun openEditForm(userAddress: UserAddress) {
        _editingAddress.value = userAddress
        _nameInput.value = userAddress.name
        _addressInput.value = userAddress.address
        _nameError.value = null
        _addressError.value = null
        _showFormSheet.value = true
    }

    fun closeForm() {
        _showFormSheet.value = false
        _editingAddress.value = null
        _nameInput.value = ""
        _addressInput.value = ""
        _nameError.value = null
        _addressError.value = null
    }

    fun saveAddress(): Boolean {
        val name = _nameInput.value.trim()
        val address = _addressInput.value.trim()

        var hasError = false
        if (name.isBlank()) {
            _nameError.value = "Name cannot be empty"
            hasError = true
        }
        if (address.isBlank()) {
            _addressError.value = "Address cannot be empty"
            hasError = true
        }

        if (hasError) return false

        viewModelScope.launch {
            val currentEditing = _editingAddress.value
            if (currentEditing != null) {
                // Update
                val updated = currentEditing.copy(
                    name = name,
                    address = address,
                    timestamp = System.currentTimeMillis() // Touch timestamp to move to top
                )
                repository.update(updated)
            } else {
                // Insert
                val newAddress = UserAddress(name = name, address = address)
                repository.insert(newAddress)
            }
            closeForm()
        }
        return true
    }

    fun deleteAddress(userAddress: UserAddress) {
        viewModelScope.launch {
            repository.delete(userAddress)
        }
    }

    // Factory to instantiate ViewModel with repository
    class Factory(private val repository: UserAddressRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MainViewModel::class.java)) {
                return MainViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
