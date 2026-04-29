package com.example.noteslist.presentation.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.noteslist.R
import com.example.noteslist.presentation.components.composable.DeleteNoteButton
import com.example.noteslist.presentation.components.composable.DetailsTopAppBar
import com.example.noteslist.presentation.components.composable.NoteInfoTags
import com.example.noteslist.presentation.components.composable.NoteTextField
import com.example.noteslist.presentation.components.composable.PrioritySelectorCard
import java.time.LocalDateTime

@Composable
fun DetailsScreen(
    uiState: DetailsUiState,
    onTitleChanged: (String) -> Unit,
    onTextNoteChanged: (String) -> Unit,
    onImportantChanged: (Boolean) -> Unit,
    onSaveButtonClick: () -> Unit,
    onDeleteButtonClick: () -> Unit,
    navigateToHomeScreen: () -> Unit,
    closeDetailsScreen: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            DetailsTopAppBar(
                isEditMode =  if (uiState is DetailsUiState.Content) uiState.isEditMode else null,
                onBackClick = navigateToHomeScreen,
                onSaveClick = {
                    onSaveButtonClick()
                    if (uiState is DetailsUiState.Content) {
                        if (uiState.title.isNotBlank() && !uiState.isTitleTooLongError) {
                            closeDetailsScreen()
                        }
                    }
                }
            )
        },
        modifier = Modifier
    ) { paddingValues ->
        when (uiState) {
            is DetailsUiState.Content -> DetailsContent(
                title = uiState.title,
                textNote = uiState.textNote,
                isImportant = uiState.isImportant,
                isTitleError = uiState.isTitleError,
                isTitleTooLongError = uiState.isTitleTooLongError,
                isEditMode = uiState.isEditMode,
                onTitleChanged = onTitleChanged,
                onTextNoteChanged = onTextNoteChanged,
                date = uiState.date,
                isRead = uiState.isRead,
                onImportantChanged = onImportantChanged,
                onDeleteNote = {
                    onDeleteButtonClick()
                    closeDetailsScreen()
                },
                modifier = modifier.padding(paddingValues)
            )
            is DetailsUiState.Loading -> DetailsLoading(modifier = modifier.padding(paddingValues))
        }
    }
}

@Composable
private fun DetailsContent(
    title: String,
    textNote: String,
    date: String,
    isRead: Boolean,
    isImportant: Boolean,
    isTitleError: Boolean,
    isTitleTooLongError: Boolean,
    isEditMode: Boolean,
    onTitleChanged: (String) -> Unit,
    onTextNoteChanged: (String) -> Unit,
    onImportantChanged: (Boolean) -> Unit,
    onDeleteNote: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        if (isEditMode) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                NoteInfoTags(
                    label = stringResource(R.string.label_created),
                    value = date
                )
                NoteInfoTags(
                    label = stringResource(R.string.label_status),
                    value =
                        if (isRead) stringResource(R.string.status_read)
                        else stringResource(R.string.status_unread)
                )
            }
        }

        PrioritySelectorCard(
            isImportant = isImportant,
            onImportanceChange = onImportantChanged
        )

        NoteTextField(
            value = title,
            onValueChange = onTitleChanged,
            placeholder = stringResource(R.string.placeholder_title),
            isHeader = true,
            singleLine = true,
            isError = isTitleError || isTitleTooLongError,
            errorText = when {
                isTitleTooLongError -> stringResource(R.string.error_long_title)
                isTitleError -> stringResource(R.string.error_empty_field)
                else -> null
            }
        )

        NoteTextField(
            value = textNote,
            onValueChange = onTextNoteChanged,
            placeholder = stringResource(R.string.placeholder_note_text),
            isHeader = false,
            singleLine = false,
            minHeight = 300.dp,
            shape = RoundedCornerShape(24.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (isEditMode) {
            DeleteNoteButton(
                onDeleteClick = onDeleteNote
            )
        }
    }
}

@Composable
private fun DetailsLoading(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = colorResource(R.color.md_theme_primary)
        )
    }
}

@Preview(showBackground = true, name = "DetailsScreen Dark", uiMode = 32)
@Preview(showBackground = true, name = "DetailsScreen Light")
@Composable
private fun DetailsScreenPreview() {
    MaterialTheme {
        val sampleState = DetailsUiState.Content(
            title = "Заголовок заметки",
            textNote = "1. Первая строчка напдись текст\n2. Вторая строчка напдись текст\n3. Третья строчка напдись текст",
            isImportant = true,
            id = 0,
            isEditMode = true,
            isRead = true,
            date = "13.3.7",
            localDate = LocalDateTime.of(2025, 1, 1, 12, 0, 0),
            isTitleError = false
        )

        DetailsScreen(
            uiState = sampleState,
            onTitleChanged = {},
            onTextNoteChanged = {},
            onImportantChanged = {},
            onSaveButtonClick = {},
            onDeleteButtonClick = {},
            navigateToHomeScreen = {},
            closeDetailsScreen = {},
        )
    }
}

@Preview(showBackground = true, name = "DetailsLoading Dark", uiMode = 32)
@Preview(showBackground = true, name = "DetailsLoading Light")
@Composable
private fun DetailsLoadingPreview() {
    val sampleState = DetailsUiState.Loading

    MaterialTheme {
        DetailsScreen(
            uiState = sampleState,
            onTitleChanged = {},
            onTextNoteChanged = {},
            onImportantChanged = {},
            onSaveButtonClick = {},
            onDeleteButtonClick = {},
            navigateToHomeScreen = {},
            closeDetailsScreen = {},
        )
    }
}