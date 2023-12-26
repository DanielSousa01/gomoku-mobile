package isel.leic.pdm.gomoku.infrastructure

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import isel.leic.pdm.gomoku.domain.user.UserInfo
import isel.leic.pdm.gomoku.domain.user.UserInfoRepository
import kotlinx.coroutines.flow.first

private const val USER_INFO_KEY = "user_name"
private const val USER_ID_KEY = "user_id"
private const val USER_ACCESS_TOKEN = "user_access_token"

//TODO: maybe change later to SessionDataStore
class UserInfoDataStore(
    private val dataStore: DataStore<Preferences>,
) : UserInfoRepository {

    private val userInfoKey = stringPreferencesKey(USER_INFO_KEY)
    private val userIdKey = intPreferencesKey(USER_ID_KEY)
    private val userAccessTokenKey = stringPreferencesKey(USER_ACCESS_TOKEN)

    //  TODO: check if we store the username and who to achieve that
    override suspend fun getUserInfo(): UserInfo? {
        val preferences = dataStore.data.first()

        val userId = preferences[userIdKey]
        val username = preferences[userInfoKey]
        val accessToken = preferences[userAccessTokenKey]

        return if (userId != null && username != null && accessToken != null) {
            UserInfo(
                id = userId,
                username = username,
                accessToken = accessToken
            )
        } else {
            null
        }
    }

    override suspend fun setUserInfo(userInfo: UserInfo) {
        dataStore.edit { preferences ->
            preferences[userIdKey] = userInfo.id
            preferences[userInfoKey] = userInfo.username
            preferences[userAccessTokenKey] = userInfo.accessToken
        }
    }

    override suspend fun clearUserInfo() {
        dataStore.edit { preferences ->
            preferences.remove(userIdKey)
            preferences.remove(userInfoKey)
            preferences.remove(userAccessTokenKey)
        }
    }
}