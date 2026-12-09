package com.example.retailbanking.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.retailbanking.presentation.home.HomeScreen
import com.example.retailbanking.presentation.home.ProfileScreen
import com.example.retailbanking.presentation.home.HomeViewModel
import com.example.retailbanking.presentation.login.LoginScreen
import com.example.retailbanking.presentation.login.LoginViewModel
import com.example.retailbanking.presentation.splash.SplashScreen

private object Routes {
    const val Splash = "splash"
    const val Login = "login"
    const val Home = "home"
    const val Payments = "payments"
    const val Cards = "cards"
    const val Profile = "profile"
}

@Composable
fun BankingNavHost(innerPadding: PaddingValues) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            SplashScreen {
                navController.navigate(Routes.Login) {
                    popUpTo(Routes.Splash) { inclusive = true }
                }
            }
        }
        composable(Routes.Login) {
            val viewModel: LoginViewModel = hiltViewModel()
            val state by viewModel.uiState.collectAsStateWithLifecycle()
            LaunchedEffect(state.isLoggedIn) {
                if (state.isLoggedIn) {
                    navController.navigate(Routes.Home) {
                        popUpTo(Routes.Login) { inclusive = true }
                    }
                }
            }
            LoginScreen(
                state = state,
                onUsername = viewModel::onUsernameChanged,
                onPassword = viewModel::onPasswordChanged,
                onLogin = viewModel::login
            )
        }
        composable(Routes.Home) {
            BankingShell(navController, selected = Routes.Home) {
                val vm: HomeViewModel = hiltViewModel()
                val state by vm.uiState.collectAsStateWithLifecycle()
                HomeScreen(state, vm::refresh)
            }
        }
        composable(Routes.Payments) {
            BankingShell(navController, selected = Routes.Payments) {
                PlaceholderScreen("Payments", "Payment features can be added here.")
            }
        }
        composable(Routes.Cards) {
            BankingShell(navController, selected = Routes.Cards) {
                PlaceholderScreen("Cards", "Your debit and credit cards will appear here.")
            }
        }
        composable(Routes.Profile) {
            BankingShell(navController, selected = Routes.Profile) {
                val vm: HomeViewModel = hiltViewModel()
                val state by vm.uiState.collectAsStateWithLifecycle()
                ProfileScreen(state.customer?.name, state.customer?.username, state.customer?.email) {
                    navController.navigate(Routes.Login) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }
        }
    }
}

@Composable
private fun BankingShell(
    navController: androidx.navigation.NavHostController,
    selected: String,
    content: @Composable () -> Unit
) {
    val items = listOf(
        Triple(Routes.Home, "Home", Icons.Default.Home),
        Triple(Routes.Payments, "Payments", Icons.Default.Send),
        Triple(Routes.Cards, "Cards", Icons.Default.CreditCard),
        Triple(Routes.Profile, "Profile", Icons.Default.Person)
    )
    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEach { (route, label, icon) ->
                    NavigationBarItem(
                        selected = selected == route,
                        onClick = {
                            navController.navigate(route) {
                                popUpTo(Routes.Home) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) }
                    )
                }
            }
        }
    ) { padding ->
        Box(Modifier.fillMaxSize().padding(padding)) { content() }
    }
}


@Composable
private fun PlaceholderScreen(title: String, description: String) {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

