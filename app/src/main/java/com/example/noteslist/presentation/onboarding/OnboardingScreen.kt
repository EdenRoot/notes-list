package com.example.noteslist.presentation.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.noteslist.R
import com.example.noteslist.presentation.components.composable.ContinueButton
import com.example.noteslist.presentation.components.composable.onboarding.ScrollingTagsRow
import com.example.noteslist.presentation.onboarding.OnboardingSampleData.row1
import com.example.noteslist.presentation.onboarding.OnboardingSampleData.row2
import com.example.noteslist.presentation.onboarding.OnboardingSampleData.row3
import com.example.noteslist.presentation.onboarding.OnboardingSampleData.row4
import com.example.noteslist.presentation.onboarding.OnboardingSampleData.row5

private val rows = listOf(row1, row2, row3, row4, row5)

@Composable
fun OnboardingScreen(
    onContinueClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        Box(modifier = modifier.fillMaxSize()) {
            OnboardingContent(
                rows = rows,
                modifier = Modifier.align(Alignment.Center)
            )
            ContinueButton(
                onContinueClick = onContinueClick,
                modifier = Modifier.align(Alignment.BottomCenter)
            )
        }
    }
}

@Composable
fun OnboardingContent(
    rows: List<List<TagItem>>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = stringResource(R.string.onboarding_welcome_title),
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
            color = colorResource(R.color.md_theme_onSurface),
            modifier = Modifier.padding(bottom = 24.dp)
        )
        rows.forEachIndexed { index, row ->
            val reverse = index % 2 == 1
            ScrollingTagsRow(list = row, reverse = reverse)
        }
    }
}

@Preview(name = "Onboarding Screen Light", showBackground = true)
@Preview(name = "Onboarding Screen Dark", showBackground = true, uiMode = 32)
@Composable
fun WelcomeScreenPreview() {
    MaterialTheme {
        OnboardingScreen(
            onContinueClick = {}
        )
    }
}

@Preview(name = "OnboardingContent Light", showBackground = true)
@Preview(name = "OnboardingContent Dark", showBackground = true, uiMode = 32)
@Composable
fun OnboardingContentPreview() {
    val sampleDataRows = listOf(
        listOf(
            TagItem(R.string.error_empty_field, false),
            TagItem(R.string.error_empty_field, true)
        ),
        listOf(
            TagItem(R.string.error_empty_field, true),
            TagItem(R.string.error_empty_field, false)
        ),
        listOf(
            TagItem(R.string.error_empty_field, false),
            TagItem(R.string.error_empty_field, true)
        ),
        listOf(
            TagItem(R.string.error_empty_field, true),
            TagItem(R.string.error_empty_field, false)
        ),
        listOf(
            TagItem(R.string.error_empty_field, false),
            TagItem(R.string.error_empty_field, true)
        )
    )

    MaterialTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, bottom = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            OnboardingContent(rows = sampleDataRows)
        }
    }
}
