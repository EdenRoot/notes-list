package com.example.noteslist.presentation.components.composable.onboarding

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.noteslist.R
import com.example.noteslist.presentation.onboarding.TagItem
import kotlinx.coroutines.isActive

private const val SCROLL_DX = 1f
private const val REPEAT_TIMES = Int.MAX_VALUE

@Composable
fun ScrollingTagsRow(
    list: List<TagItem>,
    reverse: Boolean = false,
    modifier: Modifier = Modifier
) {
    if (list.isEmpty()) return

    val startIndex = remember(list) {
        val mid = REPEAT_TIMES / 2
        mid - (mid % list.size)
    }

    val state = rememberLazyListState(
        initialFirstVisibleItemIndex = startIndex
    )

    LazyRow(
        state = state,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy((-13).dp),
        modifier = modifier.fillMaxWidth()
    ) {
        items(
            count = REPEAT_TIMES,
            key = { index -> index }
        ) { index ->
            val tag = list[index % list.size]
            TagCard(text = stringResource(tag.text), isImportant = tag.isImportant)
            Spacer(modifier = Modifier.width(10.dp))
        }
    }

    LaunchedEffect(reverse) {
        while (isActive) {
            withFrameNanos {}

            if (!state.isScrollInProgress) {
                state.scroll {
                    scrollBy(if (reverse) SCROLL_DX else -SCROLL_DX)
                }
            }
        }
    }
}

@Preview(name = "ContinueButton Light", showBackground = true)
@Preview(name = "ContinueButton Dark", showBackground = true, uiMode = 32)
@Composable
fun WelcomeRowPreview() {
    MaterialTheme {
        val mockRows = listOf(
            TagItem(R.string.placeholder_title, isImportant = false),
            TagItem(R.string.placeholder_title, isImportant = true)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp, bottom = 16.dp),
            contentAlignment = Alignment.Center
        ) {
            ScrollingTagsRow(list = mockRows)
        }
    }
}