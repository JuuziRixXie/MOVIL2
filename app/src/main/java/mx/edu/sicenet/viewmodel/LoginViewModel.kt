package mx.edu.sicenet.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import mx.edu.sicenet.data.repository.SicenetRepository

class LoginViewModel : ViewModel() {

    private val repo = SicenetRepository()
    var success = false

    fun login(matricula: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            success = repo.login(matricula, password)
            if (success) onSuccess()
        }
    }

    fun repository() = repo
}
