package com.pdm0126.orderup.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pdm0126.orderup.Model.Modelo
import com.pdm0126.orderup.Model.listaProducto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Menu(
    navigateToMiOrden : (Int) -> Unit
){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "Pupuseria UCA") }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(listaProducto) { itemMenu ->
                Modelo(
                    nombre = itemMenu.nombre,
                    precio = itemMenu.precio,
                    url = itemMenu.imagenUrl,
                    onClick = { navigateToMiOrden(itemMenu.id) }
                )
            }
        }
    }
}
