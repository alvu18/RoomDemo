package com.example.roomdemo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.roomdemo.Product
import com.example.roomdemo.ProductViewModel

@Composable
fun ScreenSetup(modifier: Modifier = Modifier) {
    MainScreen(modifier)
}

@Composable
fun MainScreen(modifier: Modifier) {
    var name by remember { mutableStateOf("") }
    var qty by remember { mutableStateOf("") }
    var searchResult by remember { mutableStateOf<List<Product>>(emptyList()) }
    val viewModel: ProductViewModel = viewModel()

    Column(modifier.padding(16.dp)) {

        OutlinedTextField(
            value = name, onValueChange = { name = it },
            label = { Text("Название") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = qty, onValueChange = { qty = it },
            label = { Text("Количество") },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
        )

        Row(modifier.padding(top = 8.dp)) {
            Button(onClick = {
                if (qty.isNotEmpty()) viewModel.addProduct(name, qty.toInt())
            }) {
                Text("Добавить")
            }

            Spacer(Modifier.width(10.dp))

            Button(onClick = {
                viewModel.deleteProduct(name)
            }) {
                Text("Удалить")
            }
        }

        Spacer(Modifier.height(20.dp))

        Button(onClick = {
            viewModel.findProduct(name) { result ->
                searchResult = result
            }
        }) {
            Text("Найти")
        }

        searchResult.forEach {
            Text("Найдено: ${it.productName} — ${it.quantity}")
        }

        Spacer(Modifier.height(20.dp))

        Text("Все товары:", style = MaterialTheme.typography.titleLarge)

        val allProducts by viewModel.allProducts.observeAsState(emptyList())

        LazyColumn {
            items(allProducts) { product ->
                Text("${product.productName}: ${product.quantity}")
            }
        }
    }

}