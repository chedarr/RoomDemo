package com.example.roomdemo

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ProductDao {

    @Insert
    fun insertProduct(product:Product) //добавление товара

    @Query("SELECT * FROM products WHERE productName = :name")
    fun findProduct(name: String): List<Product> //поиск по названию

    @Query("DELETE FROM products WHERE productName = :name")
    fun deleteProduct(name: String) //удаление по названию

    @Query("SELECT * FROM products")
    fun getAllProducts(): LiveData<List<Product>> //список всех товаров
}