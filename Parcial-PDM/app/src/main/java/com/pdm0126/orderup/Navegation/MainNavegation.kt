package com.pdm0126.orderup.Navegation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.pdm0126.orderup.Screens.Menu
import com.pdm0126.orderup.Screens.MiOrden

@Composable
fun MainNavigation() {

    val backStack = rememberNavBackStack(Routes.Menu)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {

            entry<Routes.Menu> {
                Menu(
                    navigateToMiOrden = { productoId ->
                        backStack.add(Routes.MiOrden(productoId))
                    }
                )
            }

            entry<Routes.MiOrden> { route ->
                MiOrden(
                    productoId = route.productoId,
                    navigateToResumen = { _, _ ->
                    },
                    navigateToBack = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}
