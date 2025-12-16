package com.example.wishlistapp

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

@Composable
fun Navigation(viewModel : WishViewModel= viewModel()
               ,navController : NavHostController = rememberNavController()){
    NavHost(
        navController=navController,
        startDestination = Screen.homeScreen.route
    ){
        composable(Screen.homeScreen.route){
            HomeView(navController,viewModel)
        }
        composable(Screen.AddScreen.route+"/{id}",//here we are taking the id as a parameter which we received from the HomeView
            // and passing it to the AddEditDetailView
            arguments=listOf(// This parameter of the composable function is used to formally define the arguments that this destination
                // expects, along with their types and any default values.
                navArgument("id"){//This function constructs a NamedNavArgument, which describes an expected argument(here "id")
                    type= NavType.LongType//indicates that the value passed for id will be parsed and treated as a Long
                    defaultValue=0L
                    nullable=false//This specifies that the id argument cannot be null
                }
            )
        )
        {entry->

            val id=if (entry!=null) entry.arguments!!.getLong("id") else 0L//here we are unpacking
            // the arguments passed to this composable
            //the if condition is used just to double check and make sure that the id is not null although
            // it should be non null because of the the default values of the arguments
            AddEditDetailView(id=id,navController,viewModel)
        }
    }
}