package mx.edu.sicenet

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.*
import androidx.navigation.compose.rememberNavController
import mx.edu.sicenet.ui.*
import mx.edu.sicenet.viewmodel.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val nav = rememberNavController()
            val loginVM = LoginViewModel()

            NavHost(navController = nav, startDestination = "login") {

                composable("login") {
                    LoginScreen(loginVM) {
                        nav.navigate("perfil")
                    }
                }

                composable("perfil") {
                    PerfilScreen(
                        PerfilViewModel(loginVM.repository())
                    )
                }
            }
        }
    }
}
