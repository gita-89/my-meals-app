package com.codedhaara.mealsapp.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun TagListItem(modifier: Modifier = Modifier, tag: String) {
    Text(
        text = tag,
        color = Color.White,
        modifier = Modifier
            .padding(end = 8.dp)
            .background(color = Color.DarkGray, shape = RoundedCornerShape(16.dp))
            .border(width = 1.dp, color = Color.Gray, shape = RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}