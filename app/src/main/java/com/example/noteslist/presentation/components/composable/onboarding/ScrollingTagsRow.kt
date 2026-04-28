package com.example.noteslist.presentation.components.composable.onboarding

import androidx.compose.foundation.MutatePriority
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.noteslist.R
import com.example.noteslist.presentation.onboarding.TagItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.yield

private const val DELAY_BETWEEN_SCROLL_MS = 16L
private const val SCROLL_DX = 1f
private const val REPEAT_TIMES = 40

@Composable
fun ScrollingTagsRow(
    list: List<TagItem>,
    reverse: Boolean = false,
    modifier: Modifier = Modifier
) {
    if (list.isEmpty()) return

    val repeated = remember(list) {
        List(REPEAT_TIMES) { list }.flatten()
    }

    val initialIndex = (REPEAT_TIMES / 2) * list.size

    val lazyListState = rememberLazyListState(initialFirstVisibleItemIndex = initialIndex)

    LazyRow(
        state = lazyListState,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy((-13).dp),
        modifier = modifier.fillMaxWidth()
    ) {
        itemsIndexed(repeated, key = { index, _ ->
            index
        }) { _, tag ->
            TagCard(text = stringResource(tag.text), isImportant = tag.isImportant)
            Spacer(modifier = Modifier.width(10.dp))
        }
    }

    LaunchedEffect(lazyListState, reverse) {
        lazyListState.scrollToItem(initialIndex)

        while (isActive) {
            if (!lazyListState.isScrollInProgress) {

                lazyListState.scroll(MutatePriority.Default) {
                    scrollBy(if (reverse) SCROLL_DX else -SCROLL_DX)
                }
                val firstVisible = lazyListState.firstVisibleItemIndex
                val totalSize = repeated.size
                val threshold = list.size * 2
                if (firstVisible < threshold || firstVisible > totalSize - threshold) {
                    val relative = firstVisible % list.size
                    val newIndex = initialIndex + relative
                    lazyListState.scrollToItem(newIndex, lazyListState.firstVisibleItemScrollOffset)
                    yield()
                }
            }
            delay(DELAY_BETWEEN_SCROLL_MS)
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
            ScrollingTagsRowOld(list = mockRows)
        }
    }
}