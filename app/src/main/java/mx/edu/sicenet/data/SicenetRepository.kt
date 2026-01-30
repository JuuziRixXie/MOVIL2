package mx.edu.sicenet.data.repository

import mx.edu.sicenet.data.network.SoapService

class SicenetRepository {

    private var cookie: String? = null

    fun login(matricula: String, password: String): Boolean {
        cookie = SoapService.login(matricula, password)
        return cookie != null
    }

    fun getPerfil(): String {
        return SoapService.getPerfil(cookie!!)
    }
}
