package isel.leic.pdm.gomoku.service

import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.core.AppConfig.Uris
import isel.leic.pdm.gomoku.core.AppConfig.Uris.setId
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.auth.LoginModel
import isel.leic.pdm.gomoku.domain.auth.SignUpModel
import isel.leic.pdm.gomoku.domain.user.UserDetailsModel
import isel.leic.pdm.gomoku.service.utils.RequestGenerator
import isel.leic.pdm.gomoku.service.utils.RequestMethod

class UserServices(
    private val requestGenerator: RequestGenerator
) {
    companion object {
        private val signUpHttpResponseType =
            object : TypeToken<HttpResponse<SignUpModel>>() {}.type

        private val loginHttpResponseType =
            object : TypeToken<HttpResponse<LoginModel>>() {}.type
    }

    suspend fun signUp(username: String, password: String): SignUpModel {
        val request = requestGenerator.generateRequest(
            url = Uris.Users.SIGNUP,
            method = RequestMethod.POST,
            bodyMap = mapOf("name" to username, "password" to password)
        )

        return requestGenerator.fetchRequest(request, signUpHttpResponseType)
    }

    suspend fun login(username: String, password: String): LoginModel {
        val request = requestGenerator.generateRequest(
            url = Uris.Users.LOGIN,
            method = RequestMethod.POST,
            bodyMap = mapOf("name" to username, "password" to password)
        )

        return requestGenerator.fetchRequest(request, loginHttpResponseType)
    }

    suspend fun logout(token: String) {

        val request = requestGenerator.generateRequest(
            url = Uris.Users.LOGOUT,
            method = RequestMethod.POST,
            headersMap = mapOf(
                "Authorization" to token
            ),
        )
//      TODO: CHECK THIS
        return requestGenerator.fetchRequest(request)
    }

    //  TODO: check return type in empty response
    suspend fun validateToken(token: String): Boolean {

        val request = requestGenerator.generateRequest(
            url = Uris.Users.VALIDATE_TOKEN,
            headersMap = mapOf(
                "Authorization" to "Bearer $token"
            ),
        )

//      TODO: CHECK THIS
        return requestGenerator.fetchRequest(request)
    }

    //  TODO: check
    suspend fun getUserDetails(id: Int, skip: Int?, limit: Int?): UserDetailsModel {
        val uri = Uris.Users.GET_USER_DETAILS.setId(id.toString())
        val queryMap = mutableMapOf<String, String>()
        skip?.let { queryMap["skip"] = it.toString() }
        limit?.let { queryMap["limit"] = it.toString() }

        val request = requestGenerator.generateRequest(
            url = uri,
            queryMap = queryMap
        )

        return requestGenerator.fetchRequest(request)
    }
}