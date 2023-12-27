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

        private val userDetailsHttpResponseType =
            object : TypeToken<HttpResponse<UserDetailsModel>>() {}.type

        private val emptyHttpResponseType =
            object : TypeToken<HttpResponse<Any?>>() {}.type
    }

    suspend fun signUp(username: String, password: String): SignUpModel {
        val request = requestGenerator.generateRequest(
            url = Uris.Users.SIGNUP,
            method = RequestMethod.POST,
            bodyMap = mapOf("name" to username, "password" to password)
        )

        val response: HttpResponse<SignUpModel> =
            requestGenerator.fetchRequest(request, signUpHttpResponseType)
        return response.details
    }

    suspend fun login(username: String, password: String): LoginModel {
        val request = requestGenerator.generateRequest(
            url = Uris.Users.LOGIN,
            method = RequestMethod.POST,
            bodyMap = mapOf("name" to username, "password" to password)
        )

        val response: HttpResponse<LoginModel> =
            requestGenerator.fetchRequest(request, loginHttpResponseType)
        return response.details
    }

    suspend fun logout(token: String): String {

        val request = requestGenerator.generateRequest(
            url = Uris.Users.LOGOUT,
            method = RequestMethod.POST,
            headersMap = mapOf(
                "Authorization" to token
            ),
        )
        val response: HttpResponse<Any?> =
            requestGenerator.fetchRequest(request, emptyHttpResponseType)

        return response.message
    }

    //  TODO: check return type in empty response
    suspend fun validateToken(token: String): String {

        val request = requestGenerator.generateRequest(
            url = Uris.Users.VALIDATE_TOKEN,
            headersMap = mapOf(
                "Authorization" to "Bearer $token"
            ),
        )

//      TODO: CHECK THIS
        val response: HttpResponse<Any?> =
            requestGenerator.fetchRequest(request, emptyHttpResponseType)
        return response.message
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
        val response: HttpResponse<UserDetailsModel> =
            requestGenerator.fetchRequest(request, userDetailsHttpResponseType)
        return response.details
    }
}