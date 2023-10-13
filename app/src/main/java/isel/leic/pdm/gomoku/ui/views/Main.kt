@file:OptIn(ExperimentalFoundationApi::class)

package isel.leic.pdm.gomoku.ui.views

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.ui.theme.GomokuTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainView(navigateToBoard: () -> Unit = {}, navigateToOptions: () -> Unit = {}) {
    val pagerState = rememberPagerState(1)

    GomokuTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                NavBar(pagerState)
            }
        ) {
            HorizontalPager(
                pageCount = 3,
                state = pagerState,
                modifier = Modifier.fillMaxSize().padding(it)
            ) { page ->
                when (page) {
                    0 -> LeaderBoardView()
                    1 -> MenuView(navigateToBoard, navigateToOptions)
                    2 -> AboutView()
                }
            }
        }
    }
}

@Composable
fun NavBar(pagerState: PagerState) {
    val pages = listOf("LeaderBoard", "Menu", "About")

    Column(modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.Bottom) {
        val coroutineScope = rememberCoroutineScope()

        TabRow(selectedTabIndex = pagerState.currentPage,
            modifier = Modifier.fillMaxWidth()) {
            pages.forEachIndexed { index, title ->
                Tab(
                    text = {
                        Text(
                            text = title,
                            modifier = Modifier.padding(8.dp)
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
        }
    }
}

@Composable
@Preview(showBackground = true, showSystemUi = true)
fun MainViewPreview() {
    MainView()
}