package com.xlabs.dailyease.contactapp.presentation.scr

import android.Manifest
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.navigation.NavHostController
import com.xlabs.dailyease.contactapp.presentation.ContactState
import com.xlabs.dailyease.contactapp.presentation.utils.CompressImage
import com.xlabs.dailyease.contactapp.presentation.utils.CustomTextField
import com.xlabs.dailyease.ui.theme.*
import java.io.InputStream

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditScreen(
    navController: NavHostController,
    state: ContactState,
    onEvent: () -> Unit
) {

    val context = LocalContext.current

    //  IMAGE PICKER
    val pickMedia =
        rememberLauncherForActivityResult(ActivityResultContracts.PickVisualMedia()) { uri ->
            if (uri != null) {

                val inputStream: InputStream? =
                    context.contentResolver.openInputStream(uri)

                val byte = inputStream?.readBytes()
                if (byte != null) {
                    val compressedImage = CompressImage(byte)

                    if (compressedImage.size > 1024 * 1024) {
                        Toast.makeText(context, "Image size is too large", Toast.LENGTH_SHORT).show()
                    } else {
                        state.image.value = compressedImage
                    }
                }
            }
        }

    //  PERMISSION
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            pickMedia.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        } else {
            Toast.makeText(context, "Permission Denied", Toast.LENGTH_SHORT).show()
        }
    }

    fun openGalleryWithPermission() {
        val permission = if (android.os.Build.VERSION.SDK_INT >= 33) {
            Manifest.permission.READ_MEDIA_IMAGES
        } else {
            Manifest.permission.READ_EXTERNAL_STORAGE
        }

        if (ContextCompat.checkSelfPermission(context, permission)
            == PackageManager.PERMISSION_GRANTED
        ) {
            pickMedia.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        } else {
            permissionLauncher.launch(permission)
        }
    }

    //  UI
    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CustomBackgroundColor),
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = CustomBackgroundColor,
                    titleContentColor = CustomDarkBlueText
                ),
                title = {
                    Text("Add Contact", fontSize = 30.sp, fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.ArrowBackIosNew,
                        contentDescription = "Back",
                        tint = CustomDarkBlueText,
                        modifier = Modifier.clickable {
                            navController.navigateUp()
                        }
                    )
                }
            )
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier.background(CustomLightBackground)
        ) {

            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Spacer(modifier = Modifier.height(60.dp))

                val image = state.image.value?.let {
                    BitmapFactory.decodeByteArray(it, 0, it.size)
                }?.asImageBitmap()

                Box(
                    modifier = Modifier.size(150.dp),
                    contentAlignment = Alignment.BottomEnd
                ) {

                    if (image != null) {
                        Image(
                            bitmap = image,
                            contentDescription = "image",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .size(140.dp)
                                .clip(CircleShape)
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Default.Person,
                            contentDescription = "contact image",
                            modifier = Modifier
                                .size(140.dp)
                                .clip(CircleShape)
                                .border(3.dp, CustomDarkBrownText, CircleShape)
                                .padding(24.dp),
                            tint = CustomDarkBrownText
                        )
                    }

                    IconButton(
                        onClick = { openGalleryWithPermission() },
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(CustomBackgroundColor)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add",
                            tint = CustomDarkBlueText
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                CustomTextField(
                    value = state.name.value,
                    onValueChange = { state.name.value = it },
                    label = "Name",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                    leadingIcon = Icons.Default.Person,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                CustomTextField(
                    value = state.phone.value,
                    onValueChange = { input ->
                        val filtered = input.filter { it.isDigit() || it == '+' }
                        if (filtered.count { it == '+' } <= 1) {
                            if (filtered.contains('+')) {
                                if (filtered.startsWith("+")) {
                                    state.phone.value = filtered
                                }
                            } else {
                                state.phone.value = filtered
                            }
                        }
                    },
                    label = "Phone Number",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                    leadingIcon = Icons.Default.Call,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(8.dp))

                CustomTextField(
                    value = state.email.value,
                    onValueChange = { input ->
                        val filtered = input.filter {
                            it.isLetterOrDigit() || it in listOf('@', '.', '_')
                        }
                        state.email.value = filtered
                    },
                    label = "Email",
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    leadingIcon = Icons.Default.Email,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                        val phone = state.phone.value
                        if (phone.length < 10) {
                            Toast.makeText(context, "Invalid Phone Number", Toast.LENGTH_SHORT).show()
                            return@Button
                        }

                        onEvent.invoke()
                        navController.navigateUp()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CustomBackgroundColor,
                        contentColor = CustomDarkBlueText
                    )
                ) {
                    Text("Save", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}