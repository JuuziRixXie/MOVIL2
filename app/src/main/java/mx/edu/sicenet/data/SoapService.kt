package mx.edu.sicenet.data.network

import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.RequestBody.Companion.toRequestBody

object SoapService {

    private const val URL =
        "https://sicenet.surguanajuato.tecnm.mx/ws/wsalumnos.asmx"

    fun login(matricula: String, password: String): String? {

        val client = OkHttpClient()

        val body = """
        <soap:Envelope xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xmlns:xsd="http://www.w3.org/2001/XMLSchema"
          xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
          <soap:Body>
            <accesoLogin xmlns="http://tempuri.org/">
              <strMatricula>$matricula</strMatricula>
              <strContrasenia>$password</strContrasenia>
              <tipoUsuario>ALUMNO</tipoUsuario>
            </accesoLogin>
          </soap:Body>
        </soap:Envelope>
        """.trimIndent()

        val request = Request.Builder()
            .url(URL)
            .post(body.toRequestBody("text/xml; charset=utf-8".toMediaType()))
            .addHeader("SOAPAction", "http://tempuri.org/accesoLogin")
            .build()

        val response = client.newCall(request).execute()

        return response.headers("Set-Cookie").firstOrNull()
    }

    fun getPerfil(cookie: String): String {

        val client = OkHttpClient()

        val body = """
        <soap:Envelope xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xmlns:xsd="http://www.w3.org/2001/XMLSchema"
          xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
          <soap:Body>
            <getAlumnoAcademicoWithLineamiento xmlns="http://tempuri.org/" />
          </soap:Body>
        </soap:Envelope>
        """.trimIndent()

        val request = Request.Builder()
            .url(URL)
            .post(body.toRequestBody("text/xml; charset=utf-8".toMediaType()))
            .addHeader("SOAPAction", "http://tempuri.org/getAlumnoAcademicoWithLineamiento")
            .addHeader("Cookie", cookie)
            .build()

        return client.newCall(request).execute().body!!.string()
    }
}
