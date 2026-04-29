package com.composeapiintegration.app.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.composeapiintegration.app.R

/**This  file & Function  displays movies detail screen**/
@Composable
fun DisplayMoviesDetails(
    movieId: Int,
    movieName: String,
    releaseDate: String,
    rating: Double,
    genres: String,
    languages: String,
    productionCompanies: String,
    description: String,
    backdropPath: String,
    posterPath: String
) {

    /**This composable is parent contianer for displaying details screen**/
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colors.background)
            .verticalScroll(rememberScrollState())
    ) {
        /*This is Image composable to display main background image*/
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w500" + backdropPath,
            contentDescription = "Background Main",
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp),
            contentScale = ContentScale.Crop,
            placeholder = painterResource(id = R.drawable.androidicon),
            error = painterResource(id = R.drawable.androidicon)
        )
        
        Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-40).dp),
                verticalAlignment = Alignment.Bottom
            ) {
                /**This is Image composable for movie icon**/
                AsyncImage(
                    model = "https://image.tmdb.org/t/p/w500" + posterPath,
                    contentDescription = "Movie Poster",
                    Modifier
                        .size(width = 100.dp, height = 150.dp)
                        .shadow(8.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(MaterialTheme.colors.surface),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(id = R.drawable.movieicon),
                    error = painterResource(id = R.drawable.movieicon)
                )
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column(modifier = Modifier.padding(bottom = 8.dp)) {
                    /**This is Text composable for displaying movie Name text**/
                    Text(
                        text = movieName,
                        style = MaterialTheme.typography.h6,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colors.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.likeicon),
                            contentDescription = "Rating",
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = rating.toString(),
                            style = MaterialTheme.typography.body1,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colors.onSurface
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = releaseDate,
                        style = MaterialTheme.typography.body1,
                        color = MaterialTheme.colors.onSurface
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .padding(horizontal = 16.dp)
                .offset(y = (-20).dp)
        ) {
            DetailItem(label = "Genres :", value = genres)
            DetailItem(label = "Languages :", value = languages)
            DetailItem(label = "Production Companies :", value = productionCompanies)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = description,
                style = MaterialTheme.typography.body2,
                color = Color.Gray,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Row(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.body2,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colors.onSurface
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.body2,
            color = Color.Gray
        )
    }
}
