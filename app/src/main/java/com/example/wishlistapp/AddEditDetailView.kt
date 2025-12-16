package com.example.wishlistapp

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.ButtonDefaults

import androidx.compose.material.TextFieldDefaults


import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.test.espresso.base.Default
import com.example.wishlistapp.data.Wish
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

@Composable
fun AddEditDetailView(
    id:Long,
    navController: NavController,
    viewModel: WishViewModel
){
    val snackMessage= remember{mutableStateOf("")}
    val scope= rememberCoroutineScope()//we will use this scope to run suspend funtions(or we can
    // say asynchronous functions)
    val scaffoldState= rememberScaffoldState()//this is to ensure that everything present
    // in the scaffold is in the desired  order once the UI is updated
    if (id!=0L) {
        val wish=viewModel.getAWishById(id).collectAsState(initial = Wish(0L,"",""))
                 viewModel.wishTitleState=wish.value.title
                viewModel.wishDescriptionState=wish.value.description

    }else{
        viewModel.wishTitleState=""
        viewModel.wishDescriptionState=""
    }
    Scaffold(
        scaffoldState = scaffoldState,
        topBar = {AppBarView(title =
            if(id==0L) stringResource(R.string.add_wish)
            else stringResource(R.string.update_wish)

        ){navController.navigateUp()//this will be passed in the lambda function BackNavClicked
        }}) {
        val context = LocalContext.current
        Column(modifier = Modifier
            .padding(it)
            .wrapContentSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
            ) {
            Spacer(modifier=Modifier.height(10.dp))
            WishTextField(
                label= "Title",
                value=viewModel.wishTitleState,
                onValueChanged = {it:String ->
                    viewModel.onWishTitleChange(it)//here we are changing the value of the
                    // title to whatever the user enters
                }
            )
            Spacer(modifier=Modifier.height(10.dp))
            WishTextField(
                label= "Description",
                value=viewModel.wishDescriptionState,
                onValueChanged = {it:String ->
                    viewModel.onWishDescriptionChange(it)//here we are changing the value of the
                    // description to whatever the user enters
                }
            )
            Button(onClick={
                if (viewModel.wishTitleState.isNotEmpty()&&viewModel.wishDescriptionState.isNotEmpty()){
                    if(id!=0L){
                        //update a wish
                        viewModel.updateWish(
                            Wish(
                                id=id,
                                viewModel.wishTitleState,
                                viewModel.wishDescriptionState
                            )
                        )
                    }
                    else{
                        //add a wish
                        viewModel.addWish(
                            Wish(
                                title = viewModel.wishTitleState.trim(),
                                description = viewModel.wishDescriptionState.trim()
                            )
                        )
                        snackMessage.value="Wish has been created"
                    }

                }
                else if(viewModel.wishTitleState.isNotEmpty()&&viewModel.wishDescriptionState.isEmpty()){

                    Toast.makeText(context,"Please enter a description",Toast.LENGTH_SHORT).show()
                }
                else{
                    //Enter fields for the wish to be created
                    snackMessage.value="Enter fields for the wish to be created"
                }
                scope.launch{
                    scaffoldState.snackbarHostState.showSnackbar(snackMessage.value)//search it up later for info about it
                    navController.navigateUp()


                }
            }, shape = RoundedCornerShape(4.dp),
                colors = ButtonColors(Color.LightGray,Color.Black,Color.Cyan, disabledContentColor = Color.Transparent)

            ) {
                Text(
                    if(id==0L) stringResource(R.string.add_wish)
                    else stringResource(R.string.update_wish),
                    style = TextStyle(fontSize = 18.sp)
                )
            }
        }
    }
}


@Composable
fun WishTextField(
    label:String,
    value:String,
    onValueChanged:(String)->Unit
){
    OutlinedTextField(value = value,onValueChange=onValueChanged,
        label={Text(label,color=Color.Black)},
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions=KeyboardOptions(keyboardType = KeyboardType.Text)//it shows which type of keyboard to use
        , colors= TextFieldDefaults.outlinedTextFieldColors(
            //using predefined colors
            focusedBorderColor=Color.Black,
            //using colors in res.values.colors.xml
            unfocusedBorderColor= colorResource(R.color.black),
            textColor = colorResource(R.color.black),
            cursorColor = colorResource(R.color.black),
            focusedLabelColor = colorResource(R.color.black),
            unfocusedLabelColor = colorResource(R.color.black)
        )
        )
}

