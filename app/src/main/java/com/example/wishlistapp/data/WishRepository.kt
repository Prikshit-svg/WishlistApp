package com.example.wishlistapp.data

import kotlinx.coroutines.flow.Flow

//repository is a class that abstracts access to multiple data sources
//this repository will be used to access the database and the view model will access the database
// through this repository
//this is done to ensure that the viewModel dosen't need to care about the source of the data
class WishRepository(private val wishDao : WishDao) {
    suspend fun addAWish(wish : Wish){
        wishDao.addWish(wish)
    }
    fun getWishes(): Flow<List<Wish>> =wishDao.getAllWishes()//it means whenever the function is called
    //it will execute the code on right hand side and return the result

    fun getAWishById(id:Long): Flow<Wish>{
        return wishDao.getAWishById(id)
    }
    suspend fun updateAWish(wish: Wish){
        wishDao.updateWish(wish)
    }
    suspend fun deleteAWish(wish: Wish){
        wishDao.deleteWish(wish)

    }
}