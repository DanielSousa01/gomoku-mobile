package isel.leic.pdm.gomoku.game.setup.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import isel.leic.pdm.gomoku.core.model.GameOption
import isel.leic.pdm.gomoku.core.ui.theme.GomokuTheme
import isel.leic.pdm.gomoku.game.setup.GameSetupViewModel

@Composable
fun SessionView(
    gameOptions: List<GameOption>,
    onSearch : () -> Unit = {},
) {
    Box(modifier = Modifier.fillMaxSize()
        .background(color = MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center){
        SessionSetupContainer(gameOptions)
    }
}

@Composable
fun SessionSetupContainer(gameOptions : List<GameOption>){
    Column(modifier = Modifier
        .fillMaxWidth(0.8f)
        .fillMaxHeight(0.8f)
        .background(color = MaterialTheme.colorScheme.surface)
        .border(1.dp, color = MaterialTheme.colorScheme.onSurface)
        .padding(horizontal = 25.dp)
    ){
        Row(modifier = Modifier.fillMaxWidth().weight(0.2f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ){
            Icon(imageVector = Icons.Rounded.Close, contentDescription = "Close",)
        }
        LazyHorizontalGrid(
            modifier = Modifier
                .fillMaxWidth(0.8f)
                .fillMaxHeight(0.8f)
            ,
            rows = GridCells.FixedSize(30.dp)){
            items(gameOptions.size){

                //GameOptionView(sessionViewModel.gameOptions[it])
            }
        }
    }
}








@Preview
@Composable
fun SessionViewPreview() {
    val mockViewModel = GameSetupViewModel()
    GomokuTheme {
        SessionView(mockViewModel.gameOptions)
    }
}