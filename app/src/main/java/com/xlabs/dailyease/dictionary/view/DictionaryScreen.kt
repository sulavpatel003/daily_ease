package com.xlabs.dailyease.dictionary.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xlabs.dailyease.dictionary.viewmodel.DictionaryViewModel
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.material3.LocalTextStyle
import com.xlabs.dailyease.ui.theme.CustomAmberLight
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomDarkBrownText
import com.xlabs.dailyease.ui.theme.CustomLightBackground
import com.xlabs.dailyease.ui.theme.CustomPeach
import com.xlabs.dailyease.ui.theme.CustomSoftPeach

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DictionaryScreen(viewModel: DictionaryViewModel) {

    var searchWord by remember { mutableStateOf("") }
    val wordResult = viewModel.wordData
    val isLoading = viewModel.isLoading

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "My Dictionary",
                        color = CustomDarkBrownText,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CustomBackgroundColor
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues)
        ) {
            Column(modifier = Modifier.fillMaxWidth()
                .background(CustomBackgroundColor).padding(16.dp)
            ) {
                OutlinedTextField(
                    value = searchWord,
                    onValueChange = {
                        searchWord = it
                        viewModel.searchWord(it)   // auto search
                    },
                    placeholder = {
                        Text("Search a word", color = CustomDarkBlueText, fontSize = 18.sp)
                    },
                    shape = RoundedCornerShape(26.dp),
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = LocalTextStyle.current.copy(color = CustomDarkBlueText, fontSize = 18.sp),

                    keyboardOptions = KeyboardOptions.Default.copy(
                        imeAction = ImeAction.Search   // ENTER button becomes Search
                    ),

                    keyboardActions = KeyboardActions(
                        onSearch = {
                            viewModel.searchWord(searchWord)  // ENTER triggers search
                        }
                    ),

                    trailingIcon = {
                        IconButton(onClick = {
                            viewModel.searchWord(searchWord)
                        }) {
                            Icon(Icons.Default.Search, contentDescription = null, tint = CustomDarkBlueText)
                        }
                    }
                )

            }
            Column(modifier = Modifier.fillMaxSize()
                .background(color = CustomLightBackground)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
            ) {


                //  LOADING STATE
                if (isLoading) {
                    Text(
                        text = "Searching...",
                        color = CustomDarkBrownText,
                        fontSize = 20.sp
                    )
                }

                //  SUCCESS STATE
                else if (wordResult != null) {

                    val wordMeaning = wordResult.meanings.first()

                    RoundedCard(backgroundColor = CustomAmberLight) {
                        Text(
                            text = wordResult.word,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = CustomDarkBlueText
                        )
                        Spacer(modifier = Modifier.height(6.dp))

                        Row {
                            Text(
                                text = wordResult.phonetic ?: "",
                                color = CustomDarkBlueText,
                                fontSize = 15.sp
                            )
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(
                                text = wordMeaning.partOfSpeech,
                                color = CustomDarkBlueText,
                                fontSize = 18.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = wordMeaning.definitions.first().definition,
                            fontSize = 16.sp,
                            color = Color.Black
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    val synonymsAvailable = !wordMeaning.synonyms.isNullOrEmpty()
                    val antonymsAvailable = !wordMeaning.antonyms.isNullOrEmpty()

                    if (synonymsAvailable || antonymsAvailable) {
                        RoundedCard(backgroundColor = CustomPeach) {
                            if (synonymsAvailable) {
                                Text("Synonyms", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = CustomDarkBlueText)
                                Text(wordMeaning.synonyms.joinToString(), color = CustomDarkBlueText)
                                Spacer(modifier = Modifier.height(8.dp))
                            }
                            if (antonymsAvailable) {
                                Text("Antonyms", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = CustomDarkBlueText )
                                Text(wordMeaning.antonyms.joinToString(), color = CustomDarkBlueText)
                            }
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    val wordExample = wordMeaning.definitions.firstOrNull()?.example

                    if (!wordExample.isNullOrBlank()) {
                        RoundedCard(backgroundColor = CustomSoftPeach) {
                            Text("Example", fontWeight = FontWeight.Bold,fontSize = 18.sp, color = CustomDarkBlueText)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "\"$wordExample\"",
                                fontStyle = FontStyle.Italic,
                                color = CustomDarkBlueText
                            )
                        }
                    }
                }

                //  NOT FOUND STATE
                else if (searchWord.isNotBlank()) {
                    RoundedCard(backgroundColor = CustomAmberLight) {
                        Text(
                            text = "This word is not in dictionary",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = CustomDarkBlueText
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RoundedCard(backgroundColor: Color, content: @Composable ColumnScope.() -> Unit) {
    Card(shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(modifier = Modifier.padding(20.dp),
            content = content)
    }
}