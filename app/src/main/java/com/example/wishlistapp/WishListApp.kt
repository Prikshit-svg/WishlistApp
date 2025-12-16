package com.example.wishlistapp

import android.app.Application

class WishListApp: Application() {
    override fun onCreate() {
        super.onCreate()
        Graph.provide(this)//it says that all the database and stuff must be set-up in
    // context of the wishlist app
        }
    }
