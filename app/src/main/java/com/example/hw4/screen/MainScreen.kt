package com.example.hw4.screen

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import com.example.hw4.R
import com.example.hw4.model.Movie
import com.example.hw4.model.SortType
import com.example.hw4.model.getMovies
import com.example.hw4.screen.bottomsheet.OnboardingBottomSheet
import com.example.hw4.screen.bottomsheet.SortBottomSheet
import com.example.hw4.ui.theme.*
import com.example.hw4.util.KEY_ONBOARDING_COMPLETED
import com.example.hw4.util.KEY_SORT_TYPE
import com.example.hw4.util.PREFS_NAME

@Composable
fun MainScreen() {

    val context = LocalContext.current

    val movies = remember(context) {
        getMovies(context)
    }

    val sharedPreferences = context.getSharedPreferences(
        PREFS_NAME,
        Context.MODE_PRIVATE
    )

    var showOnboarding by remember {
        mutableStateOf(
            !sharedPreferences.getBoolean(
                KEY_ONBOARDING_COMPLETED,
                false
            )
        )
    }

    var showSortSheet by remember {
        mutableStateOf(false)
    }

    var selectedSort by remember {
        mutableStateOf(
            SortType.valueOf(
                sharedPreferences.getString(
                    KEY_SORT_TYPE,
                    SortType.ALPHABET.name
                ) ?: SortType.ALPHABET.name
            )
        )
    }

    val sortedMovies = remember(movies, selectedSort) {
        when (selectedSort) {
            SortType.ALPHABET -> movies.sortedBy { it.title }
            SortType.ID -> movies.sortedBy { it.id }
            SortType.DATE -> movies.sortedByDescending { it.date }
        }
    }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    showSortSheet = true
                }
            ) {
                Text(stringResource(R.string.sort))
            }
        }
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = spacingLarge),
            verticalArrangement = Arrangement.spacedBy(
                movieItemSpacing
            ),
            contentPadding = PaddingValues(
                top = spacingLarge,
                bottom = movieListBottomPadding
            )
        ) {
            item {
                Text(
                    text = stringResource(R.string.my_movies),
                    fontSize = textSizeScreenTitle
                )
            }

            items(
                items = sortedMovies,
                key = { it.id }
            ) { movie ->
                MovieItem(movie)
            }
        }
    }

    if (showOnboarding) {
        OnboardingBottomSheet(
            onFinish = {
                sharedPreferences.edit()
                    .putBoolean(KEY_ONBOARDING_COMPLETED, true)
                    .apply()

                showOnboarding = false
            }
        )
    }

    if (showSortSheet) {
        SortBottomSheet(
            selectedSort = selectedSort,

            onSortSelected = { sortType ->
                selectedSort = sortType

                sharedPreferences.edit()
                    .putString(KEY_SORT_TYPE, sortType.name)
                    .apply()

                showSortSheet = false
            },

            onDismiss = {
                showSortSheet = false
            }
        )
    }
}

@Composable
fun MovieItem(movie: Movie) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(spacingLarge),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(
                    R.string.movie_id,
                    movie.id
                ),
                fontSize = textSizeMedium
            )

            Spacer(
                modifier = Modifier.width(movieInfoSpacing)
            )

            Column {
                Text(
                    text = movie.title,
                    fontSize = movieTitleSize
                )

                Spacer(
                    modifier = Modifier.height(spacingExtraSmall)
                )

                Text(
                    text = stringResource(
                        R.string.movie_date,
                        movie.date
                    ),
                    fontSize = textSizeSmall
                )
            }
        }
    }
}