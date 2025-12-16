package com.example.wishlistapp

import android.content.Context
import androidx.room.Room
import com.example.wishlistapp.data.WishDataBase
import com.example.wishlistapp.data.WishRepository

object Graph {
    lateinit var dataBase : WishDataBase//This property will hold the single instance of your
    // app's database. It needs to be initialized somewhere, typically in your Application class's
    // onCreate() method, because creating a database instance usually requires Context.


    val wishRepository by lazy { //it is used to ensure that the repository is initialized when
        // it is needed so that it is not initialized unnecessarily especially when the app is in the
        // background or is just opened
        WishRepository(dataBase.wishDao())

    }
    fun provide(context : Context){
        dataBase= Room.databaseBuilder(context, WishDataBase::class.java,"wishlist.db").build()
        //here class.java is used because Room is a Java Library (Primarily): Although Room has excellent
    // Kotlin support with coroutines, KTX extensions, etc., its core is implemented in Java.
    // Many Java libraries that use reflection (like Room does to generate code for your database)
    // expect to work with Java's java.lang.Class objects.
    }

}