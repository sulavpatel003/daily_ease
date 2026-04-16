package com.xlabs.dailyease.notes

import com.xlabs.dailyease.R
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText


@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteScreen(
    navController: NavController,
    viewModel: NoteViewModel,
    noteId: Int?
) {
    val todoList by viewModel.noteList.observeAsState(emptyList())
    val existingTodo = todoList.find { it.id == noteId } // find todo if editing

    var titleText by remember { mutableStateOf(existingTodo?.title ?: "") }
    var noteText by remember { mutableStateOf(existingTodo?.note ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(
                    if (noteId == null) "New Note" else "Edit Note", color = CustomDarkBlueText, fontSize = 30.sp,
                    fontWeight = FontWeight.Bold)
                        },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CustomBackgroundColor,
                    titleContentColor = CustomDarkBlueText
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            painter = painterResource(R.drawable.outline_arrow_back_24),
                            contentDescription = "Back",
                            tint = CustomDarkBlueText
                        )
                    }
                },
                actions = {
                    //  Save button
                    if (titleText.isNotEmpty() || noteText.isNotEmpty()) {
                        IconButton(onClick = {
                            if (noteId == null) {
                                viewModel.addTodo(title = titleText, note = noteText)
                            } else {
                                existingTodo?.let {
                                    viewModel.editTodo(
                                        it.copy(title = titleText, note = noteText)
                                    )
                                }
                            }
                            navController.popBackStack()
                        }) {
                            Icon(
                                painter = painterResource(R.drawable.outline_check_24),
                                contentDescription = "Save",
                                tint = CustomDarkBlueText
                            )
                        }
                    }

                    //  Delete button (only in edit mode)
                    existingTodo?.let { todo ->
                        IconButton(onClick = {
                            viewModel.deleteTodo(todo)
                            navController.popBackStack()
                        },

                            ) {
                            Icon(
                                painter = painterResource(R.drawable.outline_delete_24),
                                contentDescription = "Delete",
                                tint = CustomDarkBlueText,
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = titleText,
                onValueChange = { titleText = it },
                label = { Text("Title", fontWeight = FontWeight.Bold, color = CustomDarkBlueText) },
                textStyle = TextStyle(fontWeight = FontWeight.Bold, fontSize = 20.sp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CustomDarkBlueText,
                    unfocusedBorderColor = CustomDarkBlueText,
                ),
            )
            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                value = noteText,
                onValueChange = { noteText = it },
                label = { Text("Note", color = CustomDarkBlueText) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CustomDarkBlueText,
                    unfocusedBorderColor = CustomDarkBlueText,
                ),

            )
        }
    }
}
