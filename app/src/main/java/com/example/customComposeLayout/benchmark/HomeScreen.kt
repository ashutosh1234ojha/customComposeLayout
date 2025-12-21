package com.example.customComposeLayout.benchmark

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.testTagsAsResourceId
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlin.text.contains

@OptIn(ExperimentalComposeUiApi::class)
@Composable
fun HomeScreen(navController: NavHostController) {
    val context = LocalContext.current

    Scaffold(
        modifier = Modifier
            .systemBarsPadding()
            .fillMaxSize()
            .semantics(){
                testTagsAsResourceId=true
            }

    ) {padding->
        val list = remember { mutableStateListOf<String>() }

//                    Column {


        LazyColumn(modifier = Modifier.testTag("item_list")) {
            item {
                Button(onClick = {
                    list.add("Element ${list.size + 1}")
                }) {
                    Text("Click to add elements")
                }
            }
            items(list.size) {
                Text(
                    modifier = Modifier.padding(10.dp).clickable(){
                        navController.navigate(route = "Details" + "?text=${list[it]}")

                    },
                    text = list[it],
                    fontSize = 20.sp
                )
            }
//                        }
        }

    }

}