package com.example.hw4.model

import android.content.Context
import com.example.hw4.R
import com.example.hw4.util.FIRST_MOVIE_ID

data class Movie(
    val id: Int,
    val title: String,
    val date: String
)

fun getMovies(context: Context): List<Movie> {

    val titles = context.resources.getStringArray(
        R.array.movie_titles
    )

    val dates = context.resources.getStringArray(
        R.array.movie_dates
    )

    return titles.mapIndexed { index, title ->
        Movie(
            id = index + FIRST_MOVIE_ID,
            title = title,
            date = dates[index]
        )
    }
}