package com.composeapiintegration.app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Divider
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.composeapiintegration.app.R
import com.composeapiintegration.app.model.MovieList

/**This  file & Function  displays movies screen**/


@Composable
fun MovieList(movieList: List<MovieList.Result>, navController: NavController) {
    /**This Composable creates a lists of multiple movieitems**/
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colors.background)
    ) {
        items(movieList) { movie ->
            ShowMovies(movie, navController)
            Divider(
                color = Color.LightGray.copy(alpha = 0.5f),
                thickness = 0.5.dp,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}


/**This Function displays movies screen and it is container for all movies composables**/
@Composable
fun ShowMovies(movies: MovieList.Result, navController: NavController) {

    /**This composable is used to create a card container for items**/
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                navController.navigate("detail_screen/${movies.id}/${movies.releaseDate}/${movies.originalTitle}")
            }
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            /**This is Image composable for movie image**/
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w500" + movies.backdropPath,
                contentDescription = "Movie Image",
                modifier = Modifier
                    .size(width = 100.dp, height = 150.dp)
                    .clip(RoundedCornerShape(4.dp)),
                contentScale = ContentScale.Crop,
                placeholder = painterResource(id = R.drawable.androidicon),
                error = painterResource(id = R.drawable.androidicon)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                /**This is Text composable for displaying movies title text**/
                Text(
                    text = movies.originalTitle,
                    style = MaterialTheme.typography.h6,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colors.onSurface,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                
                /**This is Text composable for displaying releasedate text**/
                Text(
                    text = movies.releaseDate,
                    style = MaterialTheme.typography.body1,
                    color = MaterialTheme.colors.onSurface,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    /**This is Image composable for like icon**/
                    Image(
                        painter = painterResource(id = R.drawable.likeicon),
                        contentDescription = "Like Icon",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    /**This is Text composable for displaying rating text**/
                    Text(
                        text = movies.voteAverage.toString(),
                        style = MaterialTheme.typography.body2,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colors.onSurface
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))

        /**This is Text composable for displaying description text **/
        Text(
            text = movies.overview,
            style = MaterialTheme.typography.body2,
            color = Color.Gray,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.fillMaxWidth()
        )
    }
}