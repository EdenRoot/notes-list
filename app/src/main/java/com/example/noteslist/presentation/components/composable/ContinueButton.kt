package com.example.noteslist.presentation.components.composable

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.noteslist.R

@Composable
fun ContinueButton(
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onContinueClick,
        shape = MaterialTheme.shapes.large,
        modifier = modifier
            .padding(top = 16.dp, bottom = 32.dp, start = 16.dp, end = 16.dp)
            .fillMaxWidth()
            .height(56.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = colorResource(R.color.md_theme_primary),
            contentColor = colorResource(R.color.md_theme_onPrimary)
        )
    ) {
        Text(
            stringResource(R.string.continue_button),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.md_theme_onSurface)
        )
    }
}

@Preview(name = "ContinueButton Light", showBackground = true)
@Preview(name = "ContinueButton Dark", showBackground = true, uiMode = 32)
@Composable
fun ContinueButtonPreview() {
    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            ContinueButton(onContinueClick = {})
        }
    }
}