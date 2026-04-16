package com.xlabs.dailyease.notes

import com.xlabs.dailyease.R
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomDarkBrownText
import com.xlabs.dailyease.ui.theme.CustomLightBackground
import java.text.SimpleDateFormat
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NoteListPage(navController: NavController, viewModel: NoteViewModel) {

    val todoList by viewModel.noteList.observeAsState()
    var searchText by remember {
        mutableStateOf("")
    }
    val keyboardController = LocalSoftwareKeyboardController.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "NOTES",
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CustomBackgroundColor,
                    titleContentColor = CustomDarkBlueText
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("note")
                },
                containerColor = CustomBackgroundColor,
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Todo",
                    tint = CustomDarkBlueText)
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .padding(innerPadding)



        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()


                    .background(CustomBackgroundColor),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.width(10.dp))
                OutlinedTextField(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(50),
                    value = searchText,
                    onValueChange = {
                        searchText = it
                    },
                    label = {
                        Text("Search" , color =  CustomDarkBlueText)
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CustomDarkBlueText,
                        unfocusedBorderColor = CustomDarkBlueText,
                    ),
                )
                Spacer(modifier = Modifier.width(10.dp))
                Button(
                    modifier = Modifier.size(50.dp),
                    onClick = {
                        keyboardController?.hide()
                    },
                    shape = RoundedCornerShape(100),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CustomDarkBlueText
                    ),
                    contentPadding = PaddingValues(8.dp),
                    elevation = ButtonDefaults.buttonElevation(
                        defaultElevation = 0.dp
                    ),

                    ) {
                    Icon(
                        painter = painterResource(R.drawable.outline_search_24),
                        contentDescription = "search",
                        tint = Color.White,

                        )
                }
                Spacer(modifier = Modifier.width(10.dp))
//            Spacer(modifier = Modifier.height(10.dp))

            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CustomBackgroundColor)
                    .padding(8.dp)
            ) {
                Spacer(modifier = Modifier.height(1.dp))
            }
//            Spacer(modifier = Modifier.height(10.dp))


            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CustomLightBackground)
                    .padding(8.dp)
            ) {
                Spacer(modifier = Modifier.height(10.dp))


                // 🔎 Filtered list
                val filteredList = if (searchText.isEmpty()) {
                    todoList
                } else {
                    todoList?.filter { todo ->
                        todo.title.contains(searchText, ignoreCase = true) ||
                                todo.note.contains(searchText, ignoreCase = true)
                    }
                }

                if (filteredList?.isEmpty() == true) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No items yet",
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    filteredList?.let {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            modifier = Modifier
                                .fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            content = {
                                items(filteredList) { item ->
                                    TodoItem(
                                        item = item,
                                        onClick = { navController.navigate("note/${item.id}") })
                                }
                            }
                        )
                    }
                }
            }
        }
        }
    }



@Composable
fun TodoItem(item : Note, onClick : ()-> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
            .clip(RoundedCornerShape(16.dp))
            .border(
                width = 2.dp,
                color = CustomDarkBlueText,
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically

    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            if (item.title.isNotBlank()) {
                Text(
                    text = item.title,
                    fontSize = 20.sp,
                    fontWeight = Bold
                )
            }
            if (item.note.isNotBlank()) {
                Text(
                    text = item.note
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = SimpleDateFormat(
                    "HH:mm:aa, dd/MM/yyyy",
                    Locale.ENGLISH
                ).format(item.createdAt),
                fontSize = 12.sp,
                color = CustomDarkBrownText
            )
        }
    }
}