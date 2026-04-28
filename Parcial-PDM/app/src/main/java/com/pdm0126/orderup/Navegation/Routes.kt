package com.pdm0126.orderup.Navegation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Routes() : NavKey{

    @Serializable
    data object Menu : Routes()

    @Serializable
    data class MiOrden(val productoId: Int) : Routes()
}