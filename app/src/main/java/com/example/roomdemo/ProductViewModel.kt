package com.example.roomdemo

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ProductViewModel(app: Application) : AndroidViewModel(app) {

    private val repository: ProductRepository
    val allProducts: androidx.lifecycle.LiveData<List<Product>>

    init {
        val dao = ProductRoomDatabase.getInstance(app).productDao()
        repository = ProductRepository(dao)
        allProducts = repository.allProducts
    }

    fun addProduct(name: String, qty: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insert(Product(name, qty))
        }
    }

    fun deleteProduct(name: String) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.delete(name)
        }
    }

    fun findProduct(name: String, callback: (List<Product>) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            callback(repository.find(name))
        }
    }

    object Factory : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return ProductViewModel(Application()) as T
        }
    }
}