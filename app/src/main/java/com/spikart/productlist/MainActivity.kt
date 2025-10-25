package com.spikart.productlist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.spikart.productlist.data.ProductRepository
import com.spikart.productlist.domain.Product
import com.spikart.productlist.presentation.components.ProductItem
import com.spikart.productlist.presentation.theme.ProductListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProductListTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    extracted(innerPadding)
                    val products = ProductRepository.getProducts()

                }
            }
        }
    }

    @Composable
    private fun extracted(innerPadding: PaddingValues) {
        Greeting(
            name = "Android",
            modifier = Modifier.padding(innerPadding)
        )
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProductListTheme {
        Greeting("Android")
    }
}