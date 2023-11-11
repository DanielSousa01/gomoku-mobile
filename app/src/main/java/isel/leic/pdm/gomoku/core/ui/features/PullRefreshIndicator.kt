package isel.leic.pdm.gomoku.core.ui.features

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun PullRefreshIndicator(
    modifier: Modifier = Modifier,
    onRefresh : () -> Unit = {},
    content : @Composable () -> Unit
){
    val isRefreshing: StateFlow<Boolean> = MutableStateFlow(false).asStateFlow()

    val refreshing by isRefreshing.collectAsStateWithLifecycle()

    val pullRefreshState = rememberPullRefreshState(refreshing, { onRefresh() })

    Box(
        modifier
            .fillMaxSize()
            .pullRefresh(pullRefreshState)
           .verticalScroll(rememberScrollState()),
        contentAlignment = Alignment.Center
    ) {
        content()
        PullRefreshIndicator(
            refreshing = refreshing,
            state = pullRefreshState,
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}

@Preview
@Composable
fun PullRefreshPreview(){
    GomokuTheme {
        PullRefreshIndicator(onRefresh = {}) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(20.dp)
                    .background(MaterialTheme.colorScheme.background)
            ) {

            }
        }
    }
}