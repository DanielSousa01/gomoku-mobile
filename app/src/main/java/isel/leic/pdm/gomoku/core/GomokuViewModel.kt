package isel.leic.pdm.gomoku.core

import androidx.activity.ComponentActivity
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import isel.leic.pdm.gomoku.core.services.AppServices

abstract class GomokuViewModel(private val _services: AppServices) :  ViewModel() {

    companion object{
        @Suppress("UNCHECKED_CAST")
        inline fun <reified T : ViewModel> ComponentActivity.viewModelInit(
            crossinline block: () -> T
        ) = viewModels<T> {
                object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T = block() as T
                }
            }
    }
}