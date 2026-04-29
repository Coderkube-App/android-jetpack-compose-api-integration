package com.composeapiintegration.app.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import com.composeapiintegration.app.core.constants.AppConstants
import com.composeapiintegration.app.domain.entities.MovieDetailEntity

@Composable
fun MovieDetailScreen(movie: MovieDetailEntity) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colors.background)
            .verticalScroll(rememberScrollState())
    ) {
        AsyncImage(
            model = AppConstants.IMAGE_BASE_URL + movie.backdropPath,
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
                AsyncImage(
                    model = AppConstants.IMAGE_BASE_URL + movie.posterPath,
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
                    Text(
                        text = movie.title,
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
                            text = movie.voteAverage.toString(),
                            style = MaterialTheme.typography.body1,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colors.onSurface
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = movie.releaseDate,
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
            DetailItem(label = "Genres :", value = movie.genres.joinToString(", "))
            DetailItem(label = "Languages :", value = movie.languages.joinToString(", "))
            DetailItem(label = "Production Companies :", value = movie.productionCompanies.joinToString(", "))
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = movie.overview,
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
