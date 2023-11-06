package isel.leic.pdm.gomoku.core.ui.components.navBar

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch


@OptIn(ExperimentalFoundationApi::class)
@Composable
internal fun NavTab(
    title: String,
    icons: List<ImageVector>,
    index: Int,
    pages: List<String>,
    pagerState: PagerState,
    coroutineScope: CoroutineScope
) {
    Tab(
        text = {
            Text(
                modifier = Modifier.padding(8.dp),
                text = title,
                color = Color.White
            )
        },
        icon = {
            Icon(
                imageVector = icons[index],
                contentDescription = pages[index],
                tint =
                if (pagerState.currentPage == index)
                    MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.secondary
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