package com.example.noteslist.presentation.components.composable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.noteslist.R

@Composable
fun NoteInfoTags(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            label,
            style = MaterialTheme.typography.labelSmall,
            color = colorResource(R.color.md_theme_onSurfaceVariant).copy(alpha = 0.9f)
        )
        Text(
            value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.md_theme_onSurface)
        )
    }
}

@Preview(showBackground = true)
@Preview(showBackground = true, uiMode = 32)
@Composable
fun NoteInfoPreview() {
    MaterialTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            NoteInfoTags(
                label = "08.04.26",
                value = "Просмотрено",
            )
        }
    }
}