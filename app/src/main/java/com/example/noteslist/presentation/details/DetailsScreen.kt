package com.example.noteslist.presentation.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
import java.time.format.DateTimeFormatter

@Composable
fun DetailsScreen(
    uiState: DetailsUiState,
    onTitleChanged: (String) -> Unit,
    onTextNoteChanged: (String) -> Unit,
    onImportantChanged: (Boolean) -> Unit,
    onSaveButtonClick: (onSuccess: () -> Unit) -> Unit,
    onDeleteButtonClick: () -> Unit,
    navigateToHomeScreen: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            DetailsTopAppBar(
                isEditMode = (uiState as? DetailsUiState.Content)?.isEditMode ?: false,
                onBackClick = navigateToHomeScreen,
                onSaveClick = { onSaveButtonClick { navigateToHomeScreen() } }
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
                isEditMode = uiState.isEditMode,
                onTitleChanged = onTitleChanged,
                onTextNoteChanged = onTextNoteChanged,
                paddingValues = paddingValues,
                localDate = uiState.localDate,
                isRead = uiState.isRead,
                onImportantChanged = onImportantChanged,
                onDeleteNote = onDeleteButtonClick,
                modifier = modifier
            )
        }
    }
}

@Composable
private fun DetailsContent(
    title: String,
    textNote: String,
    localDate: LocalDateTime?,
    isRead: Boolean,
    isImportant: Boolean,
    isTitleError: Boolean,
    isEditMode: Boolean,
    onTitleChanged: (String) -> Unit,
    onTextNoteChanged: (String) -> Unit,
    onImportantChanged: (Boolean) -> Unit,
    onDeleteNote: () -> Unit,
    paddingValues: PaddingValues = PaddingValues(0.dp),
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .padding(paddingValues)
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
                    value = localDate?.format(DateTimeFormatter.ofPattern("dd.MM.yy")) ?: "--"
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
            isError = isTitleError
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

@Preview(showBackground = true, name = "DetailsScreen Dark", uiMode = 32)
@Preview(showBackground = true, name = "DetailsScreen Light")
@Composable
fun DetailsScreenPreview() {
    MaterialTheme {
        val mockState = DetailsUiState.Content(
            title = "Заголовок заметки",
            textNote = "1. Первая строчка напдись текст\n2. Вторая строчка напдись текст\n3. Третья строчка напдись текст",
            isImportant = true,
            id = 0,
            isEditMode = true
        )

        DetailsScreen(
            uiState = mockState,
            onTitleChanged = {},
            onTextNoteChanged = {},
            onImportantChanged = {},
            onSaveButtonClick = {},
            onDeleteButtonClick = {},
            navigateToHomeScreen = {},
        )
    }
}