package com.example.wishlistapp

import android.content.Context
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack


import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp

@Composable
fun AppBarView(

    title : String,
    onBackNavClicked : () -> Unit={}

){
    val navigationIcon:(@Composable ()->Unit)?=
        {//this defines that this variable will be a nullable function
            //that will hold a composable
            if (!title.contains("WishList")) {
            IconButton(onClick = {
                onBackNavClicked()
            }) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    tint = Color.White,
                    contentDescription = null
                )//this is done
                //so that the arrow adjusts its direction itself whether someone is uding language like arabic
                //which is written from right to left or english which is written from left to right
            }
        }
            else null
    }

    TopAppBar(title={Text(title,color= colorResource( R.color.white)
        ,modifier= Modifier.padding(start=4.dp).heightIn(max = 24.dp))},
        elevation=3.dp,
        backgroundColor = colorResource(R.color.app_bar_color),
        navigationIcon=navigationIcon



    )

}