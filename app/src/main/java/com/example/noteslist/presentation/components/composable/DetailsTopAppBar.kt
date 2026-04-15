package com.example.noteslist.presentation.components.composable

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.noteslist.R

@Composable
fun DetailsTopAppBar(
    isEditMode: Boolean?,
    onBackClick: () -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        modifier = modifier,
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = colorResource(R.color.md_theme_surface).copy(alpha = 0.8f)
        ),
        windowInsets = WindowInsets(),
        title = {
            Text(
                text = when (isEditMode) {
                    true -> stringResource(R.string.title_edit_note)
                    false -> stringResource(R.string.title_new_note)
                    null -> stringResource(R.string.title_loading_note)
                },
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = colorResource(R.color.md_theme_onSurface),
                textAlign = TextAlign.Start
            )
        },
        navigationIcon = {
            IconButton(
                onClick = onBackClick
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.cd_navigate_back),
                    tint = colorResource(R.color.md_theme_onSurface)
                )
            }
        },
        actions = {
            if (isEditMode != null) {
                Button(
                    onClick = onSaveClick,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(R.color.md_theme_primary)
                    ),
                    contentPadding = PaddingValues(horizontal = 12.dp)
                ) {
                    Text(
                        text =
                            if (!isEditMode) stringResource(R.string.action_add)
                            else stringResource(R.string.action_save),
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.md_theme_onSurface)
                    )
                    Spacer(Modifier.width(8.dp))
                    Icon(
                        painter = painterResource(id =
                            if (isEditMode) R.drawable.ic_save_diskette
                            else R.drawable.ic_save_pencil
                        ),
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    )
}

@Preview(name = "Light - New Note", showBackground = true)
@Preview(name = "Dark - New Note", showBackground = true, uiMode = 32)
@Composable
fun TopAppBarNewPreview() {
    MaterialTheme {
        Surface {
            DetailsTopAppBar(
                isEditMode = false,
                onBackClick = {},
                onSaveClick = {}
            )
        }
    }
}

@Preview(name = "Light - Edit Mode", showBackground = true)
@Preview(name = "Dark - Edit Mode", showBackground = true, uiMode = 32)
@Composable
fun TopAppBarEditPreview() {
    MaterialTheme {
        Surface {
            DetailsTopAppBar(
                isEditMode = true,
                onBackClick = {},
                onSaveClick = {}
            )
        }
    }
}

@Preview(name = "Light - Edit Mode", showBackground = true)
@Preview(name = "Dark - Edit Mode", showBackground = true, uiMode = 32)
@Composable
fun TopAppBarLoadingPreview() {
    MaterialTheme {
        Surface {
            DetailsTopAppBar(
                isEditMode = null,
                onBackClick = {},
                onSaveClick = {}
            )
        }
    }
}