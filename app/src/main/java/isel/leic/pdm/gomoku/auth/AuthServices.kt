package isel.leic.pdm.gomoku.auth

import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.core.AppConfig
import isel.leic.pdm.gomoku.core.AppConfig.Uris.setId
import isel.leic.pdm.gomoku.core.services.RequestGenerator
import isel.leic.pdm.gomoku.core.services.RequestMethod
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.auth.LoginModel
import isel.leic.pdm.gomoku.domain.auth.SignUpModel
import isel.leic.pdm.gomoku.domain.auth.UserDetailsModel

class AuthServices(
    private val requestGenerator: RequestGenerator
) {
    companion object {
        private val signUpHttpResponseType =
            object : TypeToken<HttpResponse<SignUpModel>>() {}.type

        private val loginHttpResponseType =
            object : TypeToken<HttpResponse<LoginModel>>() {}.type

        private val getUserDetailsResponseType =
            object : TypeToken<HttpResponse<UserDetailsModel>>() {}.type
    }

    suspend fun signUp(username: String, password: String): SignUpModel {
        val request = requestGenerator.generateRequest(
            url = AppConfig.Uris.Users.SIGNUP,
            method = RequestMethod.POST,
            headersMap = mapOf("accept" to "application/json"),
            bodyMap = mapOf("name" to username, "password" to password)
        )

        return requestGenerator.fetchRequest(request, signUpHttpResponseType)
    }

    suspend fun login(username: String, password: String): LoginModel {

        val request = requestGenerator.generateRequest(
            url = AppConfig.Uris.Users.LOGIN,
            method = RequestMethod.POST,
            headersMap = mapOf("accept" to "application/json"),
            bodyMap = mapOf("name" to username, "password" to password)
        )

        return requestGenerator.fetchRequest(request, loginHttpResponseType)
    }

    suspend fun logout(token: String) {

        val request = requestGenerator.generateRequest(
            url = AppConfig.Uris.Users.LOGOUT,
            method = RequestMethod.POST,
            headersMap = mapOf(
                "accept" to "application/json",
                "Authorization" to "Bearer $token"
            ),
        )
//      TODO: CHECK THIS
        return requestGenerator.fetchRequest(request)
    }

    //  TODO: check return type in empty response
    suspend fun validateToken(token: String): Boolean {

        val request = requestGenerator.generateRequest(
            url = AppConfig.Uris.Users.VALIDATE_TOKEN,
            headersMap = mapOf(
                "accept" to "application/json",
                "Authorization" to "Bearer $token"
            ),
        )

//      TODO: CHECK THIS
        return requestGenerator.fetchRequest(request)
    }

    suspend fun getUserDetails(id: Int, skip: Int?, limit: Int?): UserDetailsModel {

        val request = requestGenerator.generateRequest(
            url = AppConfig.Uris.Users.GET_USER_DETAILS.setId(id),
            headersMap = mapOf("accept" to "application/json"),
            queryMap = mapOf(
                "skip" to (skip?.toString() ?: ""),
                "limit" to (limit?.toString() ?: "")
            )
        )

        return requestGenerator.fetchRequest(request, getUserDetailsResponseType)
    }
}