package com.example.roomdemo

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products") //объявление сущности для таблицы products
class Product {

    @PrimaryKey(autoGenerate = true) //первичный ключ, генерация автоматом
    @ColumnInfo(name = "productId") //присваивание имя столбца
    var id: Int = 0

    @ColumnInfo(name = "productName")
    var productName: String = ""
    var quantity: Int = 0

    constructor()

    constructor(productname: String, quantity: Int){
        this.productName = productname
        this.quantity = quantity
    }
}