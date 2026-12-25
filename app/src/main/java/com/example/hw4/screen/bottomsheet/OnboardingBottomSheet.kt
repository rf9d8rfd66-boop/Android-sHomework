package com.example.hw4.screen.bottomsheet

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.hw4.R
import com.example.hw4.data.onboardingPages
import com.example.hw4.ui.theme.*
import com.example.hw4.util.ANIMATION_DURATION
import com.example.hw4.util.FIRST_PAGE_INDEX

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingBottomSheet(
    onFinish: () -> Unit
) {
    var currentPage by remember {
        mutableStateOf(FIRST_PAGE_INDEX)
    }

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true,
        confirmValueChange = { it != SheetValue.Hidden }
    )

    ModalBottomSheet(
        onDismissRequest = {},
        sheetState = sheetState,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            AnimatedContent(
                targetState = currentPage,
                transitionSpec = {
                    val direction = if (targetState > initialState) {
                        AnimatedContentTransitionScope.SlideDirection.Left
                    } else {
                        AnimatedContentTransitionScope.SlideDirection.Right
                    }

                    slideIntoContainer(
                        towards = direction,
                        animationSpec = tween(ANIMATION_DURATION)
                    ) togetherWith slideOutOfContainer(
                        towards = direction,
                        animationSpec = tween(ANIMATION_DURATION)
                    )
                }
            ) { pageIndex ->

                val page = onboardingPages[pageIndex]

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = page.image),
                        contentDescription = stringResource(page.title),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = spacingLarge)
                            .height(onboardingImageHeight),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(
                        modifier = Modifier.height(spacingExtraLarge)
                    )

                    Text(
                        text = stringResource(page.title),
                        fontSize = textSizeTitle,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(
                            horizontal = spacingLarge
                        )
                    )

                    Spacer(
                        modifier = Modifier.height(spacingMedium)
                    )

                    Text(
                        text = stringResource(page.description),
                        fontSize = textSizeMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(
                            horizontal = spacingExtraLarge
                        )
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(spacingExtraLarge)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(
                    spacingSmall
                )
            ) {
                repeat(onboardingPages.size) { index ->
                    Box(
                        modifier = Modifier
                            .size(indicatorSize)
                            .background(
                                color = if (index == currentPage) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outlineVariant
                                },
                                shape = CircleShape
                            )
                    )
                }
            }

            Spacer(
                modifier = Modifier.height(spacingExtraLarge)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(spacingLarge),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                OutlinedButton(
                    onClick = {
                        currentPage--
                    },
                    enabled = currentPage > FIRST_PAGE_INDEX
                ) {
                    Text(
                        stringResource(R.string.back)
                    )
                }

                Button(
                    onClick = {
                        if (currentPage == onboardingPages.lastIndex) {
                            onFinish()
                        } else {
                            currentPage++
                        }
                    }
                ) {
                    Text(
                        stringResource(
                            if (currentPage == onboardingPages.lastIndex) {
                                R.string.finish
                            } else {
                                R.string.next
                            }
                        )
                    )
                }
            }
        }
    }
}