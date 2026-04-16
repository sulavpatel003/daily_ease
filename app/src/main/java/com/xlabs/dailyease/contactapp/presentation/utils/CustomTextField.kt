package com.xlabs.dailyease.contactapp.presentation.utils

import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.VisualTransformation
import com.xlabs.dailyease.ui.theme.CustomDarkBlueText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomTextField (
    value : String,
    onValueChange : (String) -> Unit,
    label : String,
    modifier: Modifier = Modifier,
    singleLine : Boolean = true,
    leadingIcon : ImageVector?= null,
//    leadingIcon : Painter,
    visualTransformation : VisualTransformation = VisualTransformation.None,
    keyboardOptions : KeyboardOptions = KeyboardOptions.Default,
    ){


     OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
//        label = Text(text = label),
        modifier = modifier,

        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = CustomDarkBlueText,
            unfocusedTextColor = CustomDarkBlueText,
            focusedBorderColor = CustomDarkBlueText,
            unfocusedBorderColor = CustomDarkBlueText,
            cursorColor = CustomDarkBlueText,
            focusedLabelColor = CustomDarkBlueText,
            focusedPlaceholderColor = CustomDarkBlueText,
            focusedLeadingIconColor = CustomDarkBlueText,
            disabledLeadingIconColor = CustomDarkBlueText,
        ),

        singleLine = singleLine,
        leadingIcon = leadingIcon?.let { icon ->
            {
                Icon(imageVector = icon, contentDescription = "icon")
            }
        },

        visualTransformation = visualTransformation,
        keyboardOptions = keyboardOptions,

        )

}