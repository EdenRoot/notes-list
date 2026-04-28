package com.example.noteslist.presentation.components.composable.onboarding

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.noteslist.R

@Composable
fun TagCard(
    text: String,
    isImportant: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(50),
        modifier = modifier
            .padding(3.dp)
            .height(40.dp)
            .wrapContentWidth()
            .graphicsLayer { rotationZ = if (isImportant) -15f else 0f }
            .then(Modifier),
        elevation = CardDefaults.cardElevation(if (isImportant) 12.dp else 4.dp),
        colors = CardDefaults.cardColors(
            containerColor =
                if (isImportant) colorResource(R.color.md_theme_primary)
                else colorResource(R.color.md_theme_surfaceVariant),
            contentColor =
                if (isImportant) colorResource(R.color.md_theme_onPrimary)
                else colorResource(R.color.md_theme_onSurface)
        )
    ) {
        Box(
            modifier = Modifier
                .padding(horizontal = 12.dp)
                .fillMaxHeight(),
            contentAlignment = Alignment.Center
        ) {
            Row {
                if (isImportant) {
                    Icon(
                        painter =painterResource(R.drawable.ic_star),
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(12.dp).align(Alignment.CenterVertically)
                    )
                }
                Text(
                    text = text,
                    color = colorResource(R.color.md_theme_onBackground),
                    fontSize = 12.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Preview(name = "TagCard Light", showBackground = true)
@Preview(name = "TagCard Dark", showBackground = true, uiMode = 32)
@Composable
fun TagCardHighlightedPreview() {
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            TagCard(
                text = "Текст текст",
                isImportant = true
            )
        }
    }
}

@Preview(name = "TagCard Light", showBackground = true)
@Preview(name = "TagCard Dark", showBackground = true, uiMode = 32)
@Composable
fun TagCardNormalPreview() {
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            TagCard(
                text = "Текст текст",
                isImportant = false
            )
        }
    }
}