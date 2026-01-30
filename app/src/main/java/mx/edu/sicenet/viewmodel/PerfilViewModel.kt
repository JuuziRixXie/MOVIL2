package mx.edu.sicenet.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mx.edu.sicenet.data.repository.SicenetRepository

class PerfilViewModel(private val repo: SicenetRepository) : ViewModel() {

    var perfil: String = ""

    fun cargarPerfil() {
        viewModelScope.launch(Dispatchers.IO) {
            perfil = repo.getPerfil()
        }
    }
}
