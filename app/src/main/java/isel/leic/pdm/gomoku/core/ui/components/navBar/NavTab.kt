package isel.leic.pdm.gomoku.core.ui.components.navBar

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun NavTab(
    icon : Int,
    index: Int,
    pages: List<String>,
    pagerState: PagerState,
    coroutineScope: CoroutineScope
) {
    Tab(
        icon = {
            Icon(
                modifier = Modifier.size(if(pagerState.currentPage == index) 50.dp else 30.dp),
                painter = painterResource(id = icon),
                contentDescription = pages[index],
                tint = Color.Unspecified
            )
        },
        selected = pagerState.currentPage == index,
        onClick = {
            coroutineScope.launch {
                pagerState.animateScrollToPage(index)
            }
        }
    )
}