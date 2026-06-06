package com.example.weatherapplication.ui.component

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapplication.R

@Composable
fun TopSection(city: String) {
    Row(
        modifier = Modifier
            .padding(16.dp, 24.dp)
//            .clickable(
//                //  TODO: Add search screen navigation
//                Toast.makeText(LocalContext.current, "Go to search screen", Toast.LENGTH_SHORT)
//            )
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_map),
            contentDescription = "Map Icon",
            tint = Color.White
        )
        Spacer(modifier = Modifier.width(18.dp))
        Text(
            text = city,
            fontSize = 24.sp,
            color = Color.White
        )
        Spacer(modifier = Modifier.width(18.dp))
        Icon(
            painter = painterResource(R.drawable.ic_drop_down),
            contentDescription = "Map Icon",
            tint = Color.White
        )
    }

}