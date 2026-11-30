package com.example.roomdemo

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [(Product::class)], //подключение сущности товара
    version = 1, //задаем первую структуру базы
    exportSchema = false)
abstract class ProductRoomDatabase: RoomDatabase() {

    abstract fun productDao(): ProductDao //предоставление доступа к операциям с товарами

    companion object{
        private var INSTANCE: ProductRoomDatabase?=null //хранит экземпляр базы для повторного использования

        fun getInstance(context: Context): ProductRoomDatabase{
            synchronized(this){ //защищает создание экземпляра от одновременных вызовов из разных потоков
                var instance = INSTANCE

                if (instance == null){
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        ProductRoomDatabase::class.java,
                        "product_database")
                        .fallbackToDestructiveMigration(dropAllTables = true)
                        .build()

                    INSTANCE = instance
                }
                return instance
            }
        }

    }
}