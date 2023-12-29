package isel.leic.pdm.gomoku.infrastructure

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import isel.leic.pdm.gomoku.core.SessionInfoRepository
import isel.leic.pdm.gomoku.domain.game.GamePlayerInfo
import isel.leic.pdm.gomoku.domain.game.Player
import isel.leic.pdm.gomoku.domain.user.UserInfo
import kotlinx.coroutines.flow.first

private const val USER_INFO_KEY = "user_name"
private const val USER_ID_KEY = "user_id"
private const val USER_ACCESS_TOKEN = "user_access_token"
private const val GAME_ID_KEY = "game_id"
private const val GAME_SIDE_KEY = "game_side"

//TODO: maybe change later to SessionDataStore
class SessionInfoDataStore(
    private val dataStore: DataStore<Preferences>,
) : SessionInfoRepository {

    private val userInfoKey = stringPreferencesKey(USER_INFO_KEY)
    private val userIdKey = intPreferencesKey(USER_ID_KEY)
    private val userAccessTokenKey = stringPreferencesKey(USER_ACCESS_TOKEN)

    private val gameIdKey = stringPreferencesKey(GAME_ID_KEY)
    private val gameSideKey = stringPreferencesKey(GAME_SIDE_KEY)

//  USER

    //  TODO: check if we store the username and who to achieve that
    /**
     * Gets the user info from the data store.
     * @return the user info if it exists, otherwise returns null.
     */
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

    /**
     * Sets the user info in the data store.
     * @param userInfo the user info to be stored.
     */
    override suspend fun setUserInfo(userInfo: UserInfo) {
        dataStore.edit { preferences ->
            preferences[userIdKey] = userInfo.id
            preferences[userInfoKey] = userInfo.username
            preferences[userAccessTokenKey] = userInfo.accessToken
        }
    }

    /**
     * Clears the user info from the data store.
     */
    override suspend fun clearUserInfo() {
        dataStore.edit { preferences ->
            preferences.remove(userIdKey)
            preferences.remove(userInfoKey)
            preferences.remove(userAccessTokenKey)
        }
    }

//  GAME

    /**
     * Gets the game info from the data store.
     * @return the game info if it exists, otherwise returns null.
     */
    override suspend fun getGameInfo(): GamePlayerInfo? {
        val preferences = dataStore.data.first()

        val gameId = preferences[gameIdKey]
        val gameSide = preferences[gameSideKey]

        return if (gameId != null) {
            GamePlayerInfo(
                id = gameId,
                side = Player.fromChar(gameSide?.first())
            )
        } else {
            null
        }
    }

    /**
     * Sets the game Id in the data store.
     * @param gameId the game id to be stored.
     */
    override suspend fun setGameId(gameId: String) {
        dataStore.edit { preferences ->
            preferences[gameIdKey] = gameId
        }
    }

    /**
     * Sets the game side in the data store.
     * @param gameSide the game side to be stored.
     */
    override suspend fun setGameSide(gameSide: Player) {
        dataStore.edit { preferences ->
            preferences[gameSideKey] = gameSide.pc.toString()
        }
    }

    /**
     * Clears the game info from the data store.
     */
    override suspend fun clearGameInfo() {
        dataStore.edit { preferences ->
            preferences.remove(gameIdKey)
            preferences.remove(gameSideKey)
        }
    }
}