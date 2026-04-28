package com.pdm0126.orderup.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.pdm0126.orderup.Model.listaProducto

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MiOrden(
    productoId: Int,
    navigateToResumen: (Int, Int) -> Unit,
    navigateToBack: () -> Unit
) {

    val producto = listaProducto.find { it.id == productoId }

    var cantidadInput by remember { mutableStateOf("1") }

    val cantidadInt = cantidadInput.toIntOrNull() ?: 0

    val esError = cantidadInt <= 0 || (producto?.let { cantidadInt > it.cantidad } ?: false)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(text = "Detalle de Compra") },
                navigationIcon = {
                    IconButton(onClick = navigateToBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        producto?.let { item ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {


                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = item.nombre,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Precio Unitario: ${item.precio}",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(8.dp))



                    Spacer(modifier = Modifier.height(24.dp))


                    OutlinedTextField(
                        value = cantidadInput,
                        onValueChange = { newValue ->

                            if (newValue.all { it.isDigit() }) {
                                cantidadInput = newValue
                            }
                        },

                        label = { Text("Cantidad a comprar") },
                        modifier = Modifier.fillMaxWidth(),
                        isError = esError,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        supportingText = {
                            if (esError) {
                                if (cantidadInt > item.cantidad) {
                                    Text(text = "No hay suficiente stock")
                                } else {
                                    Text(text = "Cantidad inválida")
                                }
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(16.dp))


                    Button(
                        onClick = {
                            if (!esError && cantidadInt > 0) {
                                item.cantidad -= cantidadInt
                                navigateToResumen(item.id, cantidadInt)
                            }
                        },
                        enabled = !esError && cantidadInput.isNotEmpty() && item.cantidad > 0,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(text = if (item.cantidad > 0) "Confirmar Compra" else "Agotado")
                    }
                }
            }
        } ?: run {
            Text(
                text = "Producto no encontrado",
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}
