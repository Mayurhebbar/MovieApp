package com.example.paginglibrary2.presentation.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.paginglibrary2.utils.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Toolbar(
    screen: Screen,
    onClicked: () -> Unit
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = if (screen == Screen.Home) "Movie List Page" else "Movie Detail Page",
                style = TextStyle(
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )
            )
        },
        navigationIcon = {
            if (screen == Screen.Detail) {
                IconButton(
                    onClick = onClicked
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Default.ArrowBack,
                        contentDescription = "back button"
                    )
                }
            }
        }
    )
}