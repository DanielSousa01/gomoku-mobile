package isel.leic.pdm.gomoku.core.services

import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import com.google.gson.reflect.TypeToken
import isel.leic.pdm.gomoku.domain.HttpResponse
import isel.leic.pdm.gomoku.domain.ProblemModel
import okhttp3.Response
import okhttp3.ResponseBody
import java.lang.reflect.Type
import kotlin.coroutines.Continuation

// TODO: 2021-05-12 - Fix this please I don't know what I'm doing and I'm scared - João Silva
// TODO: 2021-05-12 - I'm scared too - João Silva
// TODO: 2021-05-12 - Don't worry, I'm here to help - João Silva
// TODO: 2021-05-12 - I'm going to sleep, good luck - João Silva
fun<T> Continuation<T?>.processResponse(
    response: Response,
    gson: Gson,
    httpResponseType: Type,
    acceptEmptyResponse: Boolean = false
){
    val body = response.body

    if (!response.isSuccessful) { // received error from server
        if (body != null)
            processJsonResponse(gson, body)
        else
            this.resumeWith(Result.failure(ServicesError.UnknownError))
    } else {
        if (body == null) {
            this.resumeWith(
                if (acceptEmptyResponse) Result.success(null)
                else Result.failure(ServicesError.UnknownError)
            )
        } else {
            val dto: HttpResponse<T> = gson.fromJson(body.string(), httpResponseType)
            this.resumeWith(Result.success(dto.details))
        }
    }
}



/*private */fun<T> Continuation<T>.processJsonResponse(
    gson : Gson,
    body : ResponseBody,
    error : Throwable = ServicesError.NoServerConnection
) {
    try {
        val dto = gson.fromJson(body.string(), ProblemModel::class.java)
        this.resumeWith(Result.failure(dto))
    } catch (e: JsonSyntaxException) {
        this.resumeWith(Result.failure(ServicesError.NoServerConnection))
    }
}