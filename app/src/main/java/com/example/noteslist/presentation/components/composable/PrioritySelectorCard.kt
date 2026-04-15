package com.example.noteslist.presentation.components.composable

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.noteslist.R

@Composable
fun PrioritySelectorCard(
    isImportant: Boolean,
    onImportanceChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color =
            if (isImportant) colorResource(R.color.md_theme_primaryContainer)
            else colorResource(R.color.md_theme_surface),
        shape = RoundedCornerShape(20.dp),
        shadowElevation = 2.dp,
        onClick = { onImportanceChange(!isImportant) },
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter =
                        if (isImportant) painterResource(R.drawable.ic_star)
                        else painterResource(R.drawable.ic_star_outline),
                    contentDescription = null,
                    tint = Color.Unspecified,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.label_important_note),
                    fontWeight = FontWeight.SemiBold,
                    color = colorResource(R.color.md_theme_onSurface)
                )
            }
            Switch(
                checked = isImportant,
                onCheckedChange = onImportanceChange,
                colors = SwitchDefaults.colors(
                    checkedTrackColor = colorResource(R.color.md_theme_primary)
                )
            )
        }
    }
}

@Preview(name = "Light - Important", showBackground = true)
@Preview(name = "Dark - Important", showBackground = true, uiMode = 32)
@Composable
fun PreviewPriorityImportant() {
    MaterialTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            PrioritySelectorCard(isImportant = true, onImportanceChange = {})
        }
    }
}

@Preview(name = "Light - Normal", showBackground = true)
@Preview(name = "Dark - Normal", showBackground = true, uiMode = 32)
@Composable
fun PreviewPriorityNormal() {
    MaterialTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            PrioritySelectorCard(isImportant = false, onImportanceChange = {})
        }
    }
}