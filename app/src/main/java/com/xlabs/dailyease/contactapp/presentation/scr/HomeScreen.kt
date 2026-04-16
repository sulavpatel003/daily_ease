package com.xlabs.dailyease.contactapp.presentation.scr

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Sort
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.xlabs.dailyease.contactapp.presentation.ContactState
import com.xlabs.dailyease.contactapp.presentation.ContactViewModel
import androidx.core.net.toUri
import com.xlabs.dailyease.ui.theme.CustomAmberLight
import com.xlabs.dailyease.ui.theme.CustomBackgroundColor
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText
import com.xlabs.dailyease.ui.theme.CustomLightBackground
import com.xlabs.dailyease.ui.theme.CustomLightPink
import com.xlabs.dailyease.ui.theme.CustomOrange


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavHostController,
    viewModel: ContactViewModel = hiltViewModel(),
    state: ContactState
) {


    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier.fillMaxWidth().
                background(
//                    Brush.horizontalGradient(
//                        colors = listOf(
//                            Color.Blue.copy(alpha = 0.5f),
//                            Color.Yellow.copy(alpha = 0.4f),
//                        )
//                    )
                    color = CustomBackgroundColor
                ),
                colors = TopAppBarDefaults.topAppBarColors(
//                    containerColor = MaterialTheme.colorScheme.primaryContainer,
//                    titleContentColor = MaterialTheme.colorScheme.primary,
                    containerColor = CustomBackgroundColor,
                    titleContentColor = CustomDarkBlueText


                ),
                title = { Text("Contact", fontSize = 30.sp, fontWeight = FontWeight.Bold) },
                actions = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Sort,
                        contentDescription = "Sort",
                        tint = CustomDarkBlueText,
                        modifier = Modifier.clickable {
                            viewModel.changeIsSorted()
                        }
                    )
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate("add_edit")
                },
                containerColor = CustomBackgroundColor,
                contentColor = CustomDarkBlueText
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add",
                    tint = CustomDarkBlueText
                )
            }
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(color = CustomLightBackground)
        ) {
            LazyColumn {
                items(state.contacts) { contact ->
//                    val  bitmap = BitmapFactory.decodeByteArray(contact.image, 0 ,
//                        contact.image?.size ?: 0)
                    val bitmap = contact.image?.let {
                        BitmapFactory.decodeByteArray(it, 0, it.size)
                    }?.asImageBitmap()

                    cantactCard(
                        viewModel = viewModel,
                        name = contact.name,
                        phone = contact.phone,
                        email = contact.email,
                        imageByteArray = contact.image,
                        image = bitmap,
                        dateOfCreation = contact.dateOfCreation,
                        id = contact.id,
                        state = state,
                        navController = navController
                    )


                }
            }
        }

    }


}


@Composable
fun cantactCard(
    name: String,
    phone: String,
    email: String,
    imageByteArray: ByteArray?,
    image: ImageBitmap?,
    dateOfCreation: Long,
    id: Int,
    viewModel: ContactViewModel = hiltViewModel(),
    state: ContactState,
    navController: NavHostController
) {
    val context = LocalContext.current

    // Launcher to request CALL_PHONE permission
    val callPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            if (isGranted) {
                // Permission granted → make the call
                val intent = Intent(Intent.ACTION_CALL)
                intent.data = "tel:$phone".toUri()
                context.startActivity(intent)
            } else {
                // Permission denied → show a toast
                Toast.makeText(context, "Call permission denied", Toast.LENGTH_SHORT).show()
            }
        }
    )

//    val context = LocalContext.current


    Card(
        onClick = {
            state.id.value = id
            state.name.value = name
            state.phone.value = phone
            state.email.value = email
            state.image.value = imageByteArray
            navController.navigate("add_edit")
        },
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
            .clip(shape = RoundedCornerShape(12.dp))
            .background(
                color = CustomAmberLight
            ),
//        colors = CardDefaults.cardColors(containerColor = Color.Yellow.copy(alpha = 0.4f))
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
        ) {
            if (image != null) {
                Image(
                    bitmap = image,
                    contentDescription = "image",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(64.dp)
                        .clip(shape = CircleShape)
                )
            } else {

                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "image",
                    modifier = Modifier
                        .size(64.dp)
                        .clip(shape = CircleShape)
                        .background(color = CustomLightPink)
                        .padding(16.dp),
                    tint = CustomBackgroundColor
                )
            }

            Spacer(modifier = Modifier.width(12.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = CustomDarkBlueText
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = phone,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = CustomDarkBlueText
                )


                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = email,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = CustomDarkBlueText
                )
            }
            Spacer(modifier = Modifier.width(12.dp))

            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                IconButton(
                    onClick = {
                        state.id.value = id
                        state.name.value = name
                        state.phone.value = phone
                        state.email.value = email
                        state.image.value = imageByteArray
                        state.dateOfCreation.value = dateOfCreation
                        viewModel.deleteContact()
                    }
                ) {

                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = CustomOrange
                    )
                }
                IconButton(
                    onClick = {
//                        val intent = Intent(Intent.ACTION_CALL)
//                        intent.data = "tel:$phone".toUri()
//                        context.startActivity(intent)
                        when {
                            ContextCompat.checkSelfPermission(context, Manifest.permission.CALL_PHONE) == PackageManager.PERMISSION_GRANTED -> {
                                // Already granted
                                val intent = Intent(Intent.ACTION_CALL)
                                intent.data = "tel:$phone".toUri()
                                context.startActivity(intent)
                            }
                            else -> {
                                // Request permission
                                callPermissionLauncher.launch(Manifest.permission.CALL_PHONE)
                            }
                        }

                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = "Call",
                        tint = CustomDarkBlueText
                    )

                }


            }


        }
    }

}

