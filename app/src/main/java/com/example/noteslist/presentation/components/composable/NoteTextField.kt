package com.example.noteslist.presentation.components.composable

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.noteslist.R

@Composable
fun NoteTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    isError: Boolean = false,
    errorText: String? = null,
    singleLine: Boolean = false,
    minHeight: Dp = Dp.Unspecified,
    shape: RoundedCornerShape = RoundedCornerShape(16.dp),
    isHeader: Boolean = false,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Surface(
            color = colorResource(R.color.md_theme_surface),
            shape = shape,
            shadowElevation = if (isHeader) 2.dp else 1.dp,
            border =
                if (isError) BorderStroke(1.dp, colorResource(R.color.md_theme_error))
                else null
        ) {
            TextField(
                value = value,
                onValueChange = onValueChange,
                placeholder = {
                    Text(
                        text = placeholder,
                        fontSize = if (isHeader) 24.sp else 14.sp,
                        color = colorResource(R.color.md_theme_onSurfaceVariant).copy(alpha = 0.6f)
                    )
                },
                textStyle = if (isHeader) {
                    MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.md_theme_onSurface)
                    )
                } else {
                    MaterialTheme.typography.bodyLarge.copy(
                        color = colorResource(R.color.md_theme_onSurface)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .then(if (minHeight != Dp.Unspecified) Modifier.heightIn(min = minHeight) else Modifier),
                singleLine = singleLine,
                colors = TextFieldDefaults.colors(
                    focusedTextColor = colorResource(R.color.md_theme_onSurface),
                    unfocusedTextColor = colorResource(R.color.md_theme_onSurface),
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    errorContainerColor = Color.Transparent
                )
            )
        }

        if (isError && errorText != null) {
            Text(
                text = errorText,
                color = colorResource(R.color.md_theme_error),
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}

@Preview(name = "Light - Placeholder", showBackground = true)
@Preview(name = "Dark - Placeholder", showBackground = true, uiMode = 32)
@Composable
fun PlaceholderPreview() {
    MaterialTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            NoteTextField(
                value = "",
                onValueChange = {},
                placeholder = stringResource(R.string.placeholder_title),
                isHeader = true
            )
        }
    }
}

@Preview(name = "Light - Error", showBackground = true)
@Preview(name = "Dark - Error", showBackground = true, uiMode = 32)
@Composable
fun ErrorPreview() {
    MaterialTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            NoteTextField(
                value = "",
                onValueChange = {},
                placeholder = stringResource(R.string.placeholder_title),
                isError = true,
                isHeader = true
            )
        }
    }
}

@Preview(name = "Light - Filled", showBackground = true)
@Preview(name = "Dark - Filled", showBackground = true, uiMode = 32)
@Composable
fun FilledPreview() {
    MaterialTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            NoteTextField(
                value = "Он опять поспал немножко\n" +
                        "И опять взглянул в окошко,\n" +
                        "Увидал большой вокзал,\n" +
                        "Удивился и сказал:\n" +
                        "- Это что за остановка\n" +
                        "Бологое иль Поповка?\n" +
                        "А с платформы говорят:\n" +
                        "- Это город Ленинград.",
                onValueChange = {},
                placeholder = "Начните писать...",
                minHeight = 100.dp
            )
        }
    }
}
