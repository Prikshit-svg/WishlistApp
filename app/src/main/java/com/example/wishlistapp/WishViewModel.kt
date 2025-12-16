package com.example.wishlistapp

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.wishlistapp.data.Wish
import com.example.wishlistapp.data.WishRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class WishViewModel(
    private val wishRepository : WishRepository= Graph.wishRepository//now we wil be able to use all
// the functions of graph object
): ViewModel() {
    var wishTitleState by mutableStateOf("")
    var wishDescriptionState by mutableStateOf("")

    fun onWishTitleChange(newString:String){
        wishTitleState=newString
    }
    fun onWishDescriptionChange(newString:String){
        wishDescriptionState=newString

    }
    lateinit var getAllWishes: Flow<List<Wish>>
    /*
    lateinit (Late Initialization): This modifier is used with var properties that are non-null by type
    (like Flow<List<Wish>> here, which doesn't have a ? making it nullable) but will not be initialized
    in the constructor.

    •It's a promise to the Kotlin compiler that you will initialize this property before you access it for the first time.

    •If you try to access a lateinit variable before it has been initialized, your program will throw an
    UninitializedPropertyAccessException at runtime.•It's often used when the initialization of the property
     depends on something that isn't available at the time of object construction (e.g., dependency
     injection, or setup that happens in a lifecycle method like init or onCreate).
     */
    init {
        viewModelScope.launch {
            getAllWishes=wishRepository.getWishes()
        }

    }
    fun addWish(wish: Wish){
        viewModelScope.launch(Dispatchers.IO) {//here we are optimizing the launch by assigning a dispatcher to it
            //A dispatcher determines which thread or threads the corresponding coroutine should use for its execution.
            //here we are using IO which is optimized to perform I/O operations using minimum resources
            // without blocking main thread.
            wishRepository.addAWish(wish)
        }
    }
    fun deleteWish(wish: Wish){
        viewModelScope.launch(Dispatchers.IO) {
            wishRepository.deleteAWish(wish)
        }
    }
    fun updateWish(wish: Wish){
        viewModelScope.launch(Dispatchers.IO) {
            wishRepository.updateAWish(wish)

        }
    }
    fun getAWishById(id: Long):Flow<Wish> = wishRepository.getAWishById(id)
}