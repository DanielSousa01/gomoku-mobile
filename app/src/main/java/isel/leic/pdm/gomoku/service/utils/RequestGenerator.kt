package isel.leic.pdm.gomoku.service.utils

import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.ProblemModel
import isel.leic.pdm.gomoku.service.utils.RequestMethod.DELETE
import isel.leic.pdm.gomoku.service.utils.RequestMethod.GET
import okhttp3.Call
import okhttp3.Callback
import okhttp3.Headers.Companion.toHeaders
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import okhttp3.ResponseBody
import java.io.IOException
import java.lang.reflect.Type
import kotlin.coroutines.Continuation
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class RequestGenerator(
    private val gson: Gson,
    private val client: OkHttpClient
) {

    /**
     * Generates a request with the given parameters
     *
     * @param url the url to which the request will be made
     * @param method the request method (GET, POST, PUT, DELETE) default is GET
     * @param queryMap the query parameters default is empty
     * @param headersMap the request headers default is BASE_HEADERS (accept and content-type)
     * @param bodyMap the request body default is empty
     *
     * @return the generated request
     */
    fun generateRequest(
        url: String,
        method: RequestMethod = GET,
        queryMap: Map<String, String> = emptyMap(),
        headersMap: Map<String, String> = emptyMap(),
        bodyMap: Map<String, Any> = emptyMap()
    ): Request {
        val query = queryMap.toQuery()

        val body = if (method == GET || method == DELETE) null else bodyMap.toBody()

        val headers = (BASE_HEADERS + headersMap).toHeaders()

        return Request.Builder()
            .url(url + query)
            .method(method.method, body)
            .headers(headers)
            .build()
    }

    //  TODO: check response type nullability
    suspend fun <T> fetchRequest(request: Request, responseType: Type? = null): T =
        suspendCoroutine { continuation ->
            client.newCall(request).enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) {
                    continuation.resumeWithException(e)
                }

                override fun onResponse(call: Call, response: Response) {
                    val body = response.body
                    if (!response.isSuccessful || body == null) {
                        if (body != null)
                            continuation.processJsonResponse(
                                gson,
                                body,
                                ServicesError.NoServerConnection
                            )
                        else continuation.resumeWith(Result.failure(ServicesError.UnknownError))
                    } else {
                        val responseTypeNotNull = checkNotNull(responseType) {
                            "Response type must be provided"
                        }
                        val dto: HttpResponse<T> =
                            gson.fromJson(body.string(), responseTypeNotNull)
                        continuation.resumeWith(Result.success(dto.details))
                    }
                }
            })
        }


    private fun Map<String, String>.toQuery() =
        if (this.isEmpty()) {
            ""
        } else {
            val queryBuilder = StringBuilder("?")
            this.forEach { (key, value) ->
                if (value.isNotBlank()) {
                    queryBuilder.append("$key=$value&")
                }
            }
            queryBuilder.toString()
        }

    private fun Map<String, Any>.toBody(): RequestBody {
        val jsonBody = gson.toJson(this)
        return jsonBody.toRequestBody("application/json".toMediaType())
    }


    private fun <T> Continuation<T>.processJsonResponse(
        gson: Gson,
        body: ResponseBody,
        error: Throwable = ServicesError.NoServerConnection
    ) {
        try {
            val dto = gson.fromJson(body.string(), ProblemModel::class.java)
            this.resumeWith(Result.failure(dto))
        } catch (e: JsonSyntaxException) {
            this.resumeWith(Result.failure(error))
        }
    }

    companion object {
        private val BASE_HEADERS: Map<String, String> = mapOf(
            "accept" to "application/json",
            "Content-Type" to "application/json"
        )
    }
}