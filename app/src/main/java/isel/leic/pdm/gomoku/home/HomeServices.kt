package isel.leic.pdm.gomoku.home

import com.google.common.net.HttpHeaders
import com.google.gson.Gson
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okio.IOException
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine
import isel.leic.pdm.gomoku.core.AppConfig

class HomeServices(
    private val client: OkHttpClient,
    private val gson: Gson

) {
    suspend fun getAbout() {
        val aboutRequest: Request = Request.Builder()
                .url(AppConfig.Uris.ABOUT)
                .addHeader(HttpHeaders.ACCEPT, "application/json")
                .build()

        suspendCoroutine {
            client.newCall(aboutRequest).enqueue(object : Callback {
                    override fun onFailure(call: Call, e: IOException) {
                        it.resumeWithException(TODO())
                    }

                    override fun onResponse(call: Call, response: Response) {
                        val body = response.body
                        if (!response.isSuccessful || body == null)
                            it.resumeWithException(TODO())
                        else {
                            val dto = gson.fromJson(body.string(), TODO())
                            it.resumeWith(Result.success(dto.toJoke()))
                        }
                    }
                )
            }
        }
    }
}