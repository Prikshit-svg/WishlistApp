package com.example.wishlistapp.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Wish::class],//this will contain an array of wishes which will be stored in the database
    //and these wishes will be of type Wish Class
    version=1,
    exportSchema = false
)
abstract class WishDataBase: RoomDatabase()
{
    abstract fun wishDao():WishDao//this function will give us the access to the different functions
//present in the WishDao class
}