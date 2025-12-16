package com.example.roomdemo

import androidx.lifecycle.LiveData

class ProductRepository(private val dao: ProductDao) {

    val allProducts: LiveData<List<Product>> = dao.getAllProducts()

    fun insert(product: Product) = dao.insertProduct(product)

    fun delete(name: String) = dao.deleteProduct(name)

    fun find(name: String): List<Product> = dao.findProduct(name)
}