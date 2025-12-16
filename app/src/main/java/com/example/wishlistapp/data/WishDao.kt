package com.example.wishlistapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
abstract class WishDao {
    @Insert(onConflict = OnConflictStrategy.Companion.IGNORE)
    abstract fun addWish(wishEntity : Wish)//this function will take care of inserting something
    // into the the table


    //Loads all the wishes from the wish table
    @Query("Select * from `wish-table`")
    abstract  fun getAllWishes(): Flow<List<Wish>>
    /*
    Using Flow allows for asynchronous and reactive programming. Instead of returning a static list,
    this function can emit updates whenever the list of wishes changes — perfect for things like:
    ->Observing a database for changes
    ->Streaming data from a network
    ->Updating UI reactively in Android apps
     */
    @Update
    abstract suspend fun updateWish(wishEntity: Wish)

    @Delete
    abstract suspend fun deleteWish(wishEntity: Wish)

    @Query("Select * from `wish-table` where id=:id")
    abstract fun getAWishById(id:Long):Flow<Wish>
}