package com.example.customComposeLayout.benchmark

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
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
fun DetailsScreen(text: String) {
    val context = LocalContext.current
    var inputValue by remember { mutableStateOf("") }

    Scaffold(
        modifier = Modifier
            .systemBarsPadding()
            .fillMaxSize()
            .semantics() {
                testTagsAsResourceId = true
            }

    ) { padding ->

        Column(modifier = Modifier.padding(padding)) {
            Text(modifier = Modifier.padding(padding), text = text)

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth().testTag("OutlinedTextField"),
                value = inputValue,
                onValueChange = { inputValue = it },
                label = { Text("Label") }
            )
        }


    }

}