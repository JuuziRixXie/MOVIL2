package mx.edu.sicenet.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mx.edu.sicenet.viewmodel.LoginViewModel

@Composable
fun LoginScreen(vm: LoginViewModel, onLogin: () -> Unit) {

    var matricula by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        TextField(value = matricula, onValueChange = { matricula = it }, label = {
            Text("Matrícula")
        })

        Spacer(modifier = Modifier.height(8.dp))

        TextField(value = password, onValueChange = { password = it }, label = {
            Text("Contraseña")
        })

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            vm.login(matricula, password, onLogin)
        }) {
            Text("Ingresar")
        }
    }
}
