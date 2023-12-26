package isel.leic.pdm.gomoku.core

import android.os.Bundle
import androidx.activity.ComponentActivity
import isel.leic.pdm.gomoku.core.AppViewModel.Companion.viewModelInit
import isel.leic.pdm.gomoku.domain.user.UserInfoRepository
import isel.leic.pdm.gomoku.service.AppServices

open class AppActivity : ComponentActivity() {

    protected val dependenciesContainer by lazy {
        (application as DependenciesContainer)
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(android.view.Window.FEATURE_NO_TITLE)
        requestWindowFeature(android.view.Window.FEATURE_ACTION_BAR)
    }


    protected inline fun <reified T : AppViewModel> buildViewModel(
        crossinline constructor: (
            battleshipsService: AppServices,
            userInfoRepository: UserInfoRepository
        ) -> T
    ) = viewModelInit {
        constructor(dependenciesContainer.services, dependenciesContainer.userInfoRepository)
    }

}