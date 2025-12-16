package com.example.wishlistapp.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "wish-table")//this will create a table in the database which will store the wish
// which will have the property of this class class as columns of the table
data class Wish(
    @PrimaryKey(true)//here id is set to primary key which will be automatically
    // incremented for each new wish(or row)
    val id:Long=0L,
    @ColumnInfo("wish-title")//this will create a column in the table with the name "wish-title" and
    // store the title of wishes in that column
    val title:String="",
    @ColumnInfo("wish-desc")//this will create a column in the table with the name "wish-description" and
    // store the description of wishes in that column
    val description : String=""
)

object DummyWish
    {
    val wishList=listOf<Wish>(Wish(
        title="Google watch 2",
        description = "An Android watch"
    )
        ,Wish(

    title = "Pixel Fold 2",
    description = "The next generation foldable phone from Google, hopefully with a better inner screen crease and a dedicated stylus slot."
    ),
    Wish(

    title = "Sony WH-1000XM6 Headphones",
    description = "Anticipating even better noise cancellation, longer battery life, and maybe some new smart features from Sony's flagship headphones."
    ),
    Wish(

    title = "Framework Laptop 16 - GPU Module",
    description = "A swappable dedicated GPU module for the Framework Laptop 16 to boost gaming and creative workload performance."
    ),
    Wish(

    title = "Apple Vision Pro (Gen 2 or Lite)",
    description = "Hoping for a lighter, more affordable version of Apple's spatial computer, or a second gen with improved field of view."
    ),
    Wish(
    title = "Nintendo Switch 2",
    description = "The long-awaited successor to the Nintendo Switch, with enhanced graphics, backward compatibility, and innovative Joy-Con features."
    ))
}
