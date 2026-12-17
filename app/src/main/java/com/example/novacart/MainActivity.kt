package com.example.novacart

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import com.example.novacart.ui.theme.NovaCartTheme
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Icon
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.material3.IconButton

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NovaCartTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "NovaCart",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column (
        modifier = modifier
            .fillMaxSize(),
        ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFF3E5F44),
                    shape = RoundedCornerShape(
                        topStart = 24.dp,
                        topEnd = 0.dp,
                        bottomStart = 0.dp,
                        bottomEnd = 0.dp
                    )
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "Welcome to $name!",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text("\uD83D\uDED2")
            }
            Text(
                "Shop smarter.",
                color = Color(0xFFDDD6B9),
                fontSize = 16.sp
            )
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color(0xFFF0F0F0))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(products) {product ->
                ProductCard(product = product)
            }
        }
    }
}

@Composable
fun ProductCard(product: Product) {

    var isFavourite by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Image(
                painter = painterResource(product.image),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp),
                contentScale = ContentScale.Fit,
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

            Text(
                product.name,
                fontSize = 20.sp,
                color = Color(0xFF263238),
                fontWeight = FontWeight.Bold
            )

                IconButton(
                    onClick = {
                        isFavourite = !isFavourite
                    }
                ) {
                    Icon(
                        imageVector = if (isFavourite) {
                            Icons.Filled.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        contentDescription = "Favourite",
                        tint = if (isFavourite) {
                            Color(0xFF3E5F44)
                        } else {
                            Color.Gray
                        }
                    )
                }
        }
            Text(
                product.price,
                color = Color(0xFF263238)
            )

            Text(
                text = if (isFavourite) {
                    "❤\uFE0F Product saved"
                } else {
                    "♡ Save product"
                }
            )
        }
    }

    @Composable
    fun FavouriteButton() {

        var isFavourite by remember {
            mutableStateOf(false)
        }

        Text(
            text = if (isFavourite) "❤️" else "♡"
        )
    }

    @Composable
    fun CounterExample(
        modifier: Modifier = Modifier
    ) {

        var count by remember {
            mutableStateOf(10)
        }

        Column(
            modifier = modifier
        ) {

            Text(
                text = "Count: $count"
            )

            Button(
                onClick = {
                    count++
                }
            ) {
                Text("Increase")
            }
        }
    }

    @Composable
    fun FavouriteExample(
        modifier: Modifier = Modifier
    ) {

        var isFavourite by remember {
            mutableStateOf(false)
        }

        Column(
            modifier = modifier
        ) {

            Text(
                text = if (isFavourite) {
                    "❤️ Product saved"
                } else {
                    "♡ Save product"
                }
            )

            Button(
                onClick = {
                    isFavourite = !isFavourite
                }
            ) {
                Text("Toggle Favourite")
            }
        }
    }

    @Composable
    fun FavoriteButton(
        isFavourite: Boolean,
        onFavouriteClick: () -> Unit
    ) {
        Text(
            text = if (isFavourite) {
                "❤️ Product saved"
            } else {
                "♡ Save product"
            }
        )

        Button(
            onClick = {
                onFavouriteClick()
            }
        ) {
            Text("Toggle Favourite")
        }

    }

    @Composable
    fun ProductScreen() {

        var isFavourite by remember {
            mutableStateOf(false)
        }

        FavoriteButton(
            isFavourite = isFavourite,
            onFavouriteClick = {
                isFavourite = !isFavourite
            }
        )
    }
}

@Preview(showBackground = false)
@Composable
fun GreetingPreview() {
    NovaCartTheme {
        Greeting("NovaCart")
    }
}