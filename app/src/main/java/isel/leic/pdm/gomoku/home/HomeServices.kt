package isel.leic.pdm.gomoku.home

import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.core.AppConfig
import isel.leic.pdm.gomoku.core.services.ServicesError
import isel.leic.pdm.gomoku.core.services.processJsonResponse
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.ProblemModel
import isel.leic.pdm.gomoku.domain.home.about.AboutModel
import isel.leic.pdm.gomoku.domain.home.leaderboard.LeaderboardModel
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okio.IOException
import kotlin.coroutines.Continuation
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class HomeServices(
    private val gson: Gson,
    private val client: OkHttpClient,
) {
    companion object{
        private val leaderboardHttpResponseType =
            object : TypeToken<HttpResponse<LeaderboardModel>>() {}.type

        private val aboutHttpResponseType =
            object : TypeToken<HttpResponse<AboutModel>>() {}.type
    }

    private val aboutRequest: Request = Request.Builder()
        .url(AppConfig.Uris.Misc.ABOUT)
        .addHeader("accept", "application/json")
        .build()

    private val leaderboardRequest: Request = Request.Builder()
        .url(AppConfig.Uris.Misc.LEADERBOARD)
        .addHeader("accept", "application/json")
        .build()

    suspend fun getAbout(): AboutModel = suspendCoroutine {
            client.newCall(aboutRequest).enqueue(object : Callback {

                override fun onFailure(call: Call, e: IOException) {
                    it.resumeWithException(e)
                }

                override fun onResponse(call: Call, response: Response) {
                    val body = response.body

                    if (!response.isSuccessful || body == null) {
                        if (body != null)
                            it.processJsonResponse(gson, body, ServicesError.NoServerConnection)
                        else
                            it.resumeWith(Result.failure(ServicesError.UnknownError))
                    } else {
                        val dto: HttpResponse<AboutModel> =
                            gson.fromJson(body.string(), aboutHttpResponseType)
                        it.resumeWith(Result.success(dto.details))
                    }
                }
            })
    }

    suspend fun getLeaderboard(): LeaderboardModel = suspendCoroutine {
        client.newCall(leaderboardRequest).enqueue(object : Callback {

            override fun onFailure(call: Call, e: IOException) {
                it.resumeWithException(e)
            }

            override fun onResponse(call: Call, response: Response) {
                val body = response.body

                if (!response.isSuccessful || body == null) {
                    if (body != null)
                        it.processJsonResponse(gson, body, ServicesError.NoServerConnection)
                    else
                        it.resumeWith(Result.failure(ServicesError.UnknownError))
                } else {
                    val dto: HttpResponse<LeaderboardModel> =
                        gson.fromJson(body.string(), leaderboardHttpResponseType)
                    it.resumeWith(Result.success(dto.details))
                }
            }
        })
    }
}





