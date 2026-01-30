package mx.edu.sicenet.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import mx.edu.sicenet.viewmodel.PerfilViewModel

@Composable
fun PerfilScreen(vm: PerfilViewModel) {

    LaunchedEffect(Unit) {
        vm.cargarPerfil()
    }

    Column(Modifier.padding(16.dp)) {
        Text("Perfil Académico", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Text(vm.perfil)
    }
}
