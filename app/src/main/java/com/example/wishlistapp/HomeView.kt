package com.example.wishlistapp

import android.widget.Toast
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.Card
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.FractionalThreshold
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.rememberDismissState


import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment

import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.wishlistapp.data.DummyWish
import com.example.wishlistapp.data.Wish

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun HomeView(
    navController : NavController,
    viewModel : WishViewModel
){
    val context= LocalContext.current
    Scaffold(

        topBar ={ Modifier.padding(horizontal = 5.dp)
            AppBarView("Wish list",
            {
                Toast.makeText(context,"Back button clicked",Toast.LENGTH_SHORT).show()
            })

        },//this property comes after the top bar property in the order(in scaffold order matters)
        floatingActionButton={
            FloatingActionButton(
                modifier =Modifier.padding(all=16.dp),
                contentColor = Color.White,
                backgroundColor = Color.Black,
                onClick = {
                    navController.navigate(Screen.AddScreen.route+"/0")
                    //add navigation to navigate to the AddScreen

                }
            ) {
                Icon(
                imageVector = Icons.Filled.Add,
                    modifier = Modifier.size(38.dp),
                    contentDescription = null
                    )
            }
        }
    ){
        val wishList=viewModel.getAllWishes.collectAsState(listOf())
        LazyColumn (modifier = Modifier.padding(it).fillMaxSize()){
            items(wishList.value, key ={wish -> wish.id}){
                wish->
                val dismissState= rememberDismissState(
                    confirmStateChange = {
                        if (it== DismissValue.DismissedToStart||it==DismissValue.DismissedToEnd){
                            viewModel.deleteWish(wish)
                        }
                        true
                    }
                )
                SwipeToDismiss(state = dismissState,
                    background = {
                        val color by animateColorAsState(
                            if (dismissState.dismissDirection== DismissDirection.EndToStart) Color.Red
                            else Color.Transparent,
                            label = ""

                        )
                        val alignment=Alignment.Center
                        Box(Modifier.fillMaxSize().background(color).padding(horizontal=20.dp),
                            contentAlignment = alignment){
                            Icon(Icons.Default.Delete, contentDescription = "Delete icon",
                                tint=Color.White)
                        }
                    },
                    directions = setOf(DismissDirection.EndToStart,DismissDirection.StartToEnd),
                    dismissThresholds ={ FractionalThreshold(0.3f)},
                    dismissContent = {
                        WishItem(wish, {
                            val id=wish.id
                            navController.navigate(Screen.AddScreen.route+"/$id")//we are passing the id of the wish to the AddScreen
                        })
                    }
                )

            }
        }
    }

}
@Composable
fun WishItem(wish: Wish, onClick:()-> Unit){
    Card(modifier= Modifier.fillMaxWidth().padding(top = 8.dp, start = 8.dp, end = 8.dp).
    clickable {
        onClick()
    },
        elevation = 10.dp,//sets the distance of components present on the card from the boundaries of the card
        backgroundColor = Color.White//sets the background color of the card
        ) {
        Column(modifier = Modifier.padding(4.dp)) {
            Text(
                text = wish.title,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = wish.description,
                fontWeight = FontWeight.ExtraLight
            )
        }
    }
}
