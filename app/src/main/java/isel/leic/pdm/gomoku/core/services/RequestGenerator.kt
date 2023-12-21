package isel.leic.pdm.gomoku.core.services

import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.ProblemModel
import okhttp3.*
import java.io.IOException
import java.lang.reflect.Type
import kotlin.coroutines.Continuation
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class RequestGenerator private constructor(
    private val gson: Gson,
    private val client: OkHttpClient
) {

    class RequestBuilder(
        private val gson: Gson,
        private val client: OkHttpClient,
        private var url: String,
        private var method: RequestMethod = RequestMethod.GET
    ) {
        private var queryMap: Map<String, String> = emptyMap()
        private var headersMap: Map<String, String> = emptyMap()
        private var bodyMap: Map<String, String> = emptyMap()

        fun setUrl(url: String): RequestBuilder {
            this.url = url
            return this
        }

        fun setMethod(method: RequestMethod): RequestBuilder {
            this.method = method
            return this
        }

        fun setQueryMap(queryMap: Map<String, String>): RequestBuilder {
            this.queryMap = queryMap
            return this
        }

        fun setHeadersMap(headersMap: Map<String, String>): RequestBuilder {
            this.headersMap = headersMap
            return this
        }

        fun setBodyMap(bodyMap: Map<String, String>): RequestBuilder {
            this.bodyMap = bodyMap
            return this
        }

        fun build(): Request {
            val query = queryMap.toQuery()
            val body = bodyMap.toBody()
            val headers = headersMap.toHeaders()

            return Request.Builder()
                .url(url + query)
                .method(method.method, body)
                .headers(headers)
                .build()
        }
    }

    companion object {
        fun builder(gson: Gson, client: OkHttpClient): RequestBuilder {
            return RequestBuilder(gson, client, "")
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

        private fun Map<String, String>.toBody() =
            if (this.isNotEmpty()) {
                val formBodyBuilder = FormBody.Builder()
                this.forEach { (key, value) ->
                    formBodyBuilder.add(key, value)
                }
                formBodyBuilder.build()
            } else {
                null
            }




    }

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
}
