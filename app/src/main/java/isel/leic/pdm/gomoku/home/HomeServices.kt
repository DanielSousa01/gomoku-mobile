package isel.leic.pdm.gomoku.home

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.core.AppConfig
import isel.leic.pdm.gomoku.domain.ProblemModel
import isel.leic.pdm.gomoku.domain.home.LeaderboardModel
import isel.leic.pdm.gomoku.domain.home.about.AboutModel
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okio.IOException
import kotlin.coroutines.resumeWithException
import kotlin.coroutines.suspendCoroutine

class HomeServices(
    private val gson: Gson,
    private val client: OkHttpClient,
) {
    private val aboutRequest: Request = Request.Builder()
        .url(AppConfig.Uris.Misc.ABOUT)
        .addHeader("accept", "application/json")
        .build()

    private val leaderboardRequest: Request = Request.Builder()
        .url(AppConfig.Uris.Misc.LEADERBOARD)
        .addHeader("accept", "application/json")
        .build()

    suspend fun fetchAbout(): AboutModel = suspendCoroutine {
            client.newCall(aboutRequest).enqueue(object : Callback {
                    override fun onFailure(call: Call, e: IOException) {
                        it.resumeWithException(e)
                    }

                    override fun onResponse(call: Call, response: Response) {
                        val body = response.body
                        if (!response.isSuccessful || body == null) {
                            it.resumeWith(Result.success(AboutModel("", emptyList())))
                        } else {
                            val problemModelType =
                                object : TypeToken<ProblemModel<AboutModel>>() {}.type
                            val dto: ProblemModel<AboutModel> =
                                gson.fromJson(body.string(), problemModelType)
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
                if (!response.isSuccessful || body == null)
                    it.resumeWith(Result.success(LeaderboardModel(emptyList())))
                else {
                    val problemModelType =
                        object : TypeToken<ProblemModel<LeaderboardModel>>() {}.type
                    val dto: ProblemModel<LeaderboardModel> =
                        gson.fromJson(body.string(), problemModelType)
                    it.resumeWith(Result.success(dto.details))
                }
            }
        })
    }
}