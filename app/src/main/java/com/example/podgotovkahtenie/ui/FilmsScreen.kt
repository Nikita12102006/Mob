package com.example.podgotovkahtenie.ui

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.podgotovkahtenie.data.repository.MovieRepositorylmpl
import com.example.podgotovkahtenie.domain.model.Movie
import kotlinx.coroutines.withContext
import com.example.podgotovkahtenie.R

@Composable
fun FilmsScreen(){

    val repository = remember { MovieRepositorylmpl() }
    var movies by remember { mutableStateOf<List<Movie>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf<String?>(null) }
    var searchQueery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        try {
            movies = repository.getMovies()
        }catch (e: Exception){
            error = "Ошибка считывания данных"
        }finally {
            isLoading = false
        }
    }

    val filtered = movies.filter {
        it.title.startsWith(searchQueery, ignoreCase = true)
    }
    Column(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        ->
        Box(){
            Text("Каталог")
        }
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = searchQueery,
            onValueChange = {searchQueery = it},
            label = {Text("Вход")},
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(12.dp))
        when{
            isLoading->{
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                    CircularProgressIndicator()
                }
            }
            error!=null->{
                Text(text = error!!)
            }
            else->{
                LazyColumn {
                    items(filtered){movies->
                        Row(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                            Image(
                                painter = painterResource(R.drawable.h),
                                contentDescription = null,
                                modifier = Modifier.height(44.dp).width(44.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = "Название: ${movies.title}")
                                Text(text = "Жанр: ${movies.genre}")
                                Text(text = "Страны: ${movies.country}")
                                Text(text = "Режиссер: ${movies.director}")
                                Text(text = "Рейтинг КиноПоиск: ${movies.ratingKinoPoisk}")
                                Text(text = "Рейтинг IMDB: ${movies.ratingIMDB}")
                                Text(text = "Описание: ${movies.description}")
                            }
                        }
                    }
                }
            }

        }
        Divider(
            color = Color.Blue,
            modifier = Modifier.fillMaxWidth().padding(8.dp)
        )
    }
}