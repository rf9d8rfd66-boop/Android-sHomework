package com.example.hw4.screen.bottomsheet

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.hw4.R
import com.example.hw4.model.SortType
import com.example.hw4.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SortBottomSheet(
    selectedSort: SortType,
    onSortSelected: (SortType) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(spacingLarge)
        ) {
            Text(
                text = stringResource(R.string.sort),
                fontSize = textSizeTitle
            )

            Spacer(
                modifier = Modifier.height(spacingLarge)
            )

            SortType.entries.forEach { sortType ->

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            onSortSelected(sortType)
                        }
                        .padding(vertical = spacingLarge),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(
                        selected = selectedSort == sortType,
                        onClick = null
                    )

                    Spacer(
                        modifier = Modifier.width(spacingMedium)
                    )

                    Text(
                        text = stringResource(sortType.title),
                        fontSize = textSizeLarge
                    )
                }
            }
        }
    }
}