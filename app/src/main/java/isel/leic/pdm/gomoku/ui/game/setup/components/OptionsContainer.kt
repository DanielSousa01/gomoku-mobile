package isel.leic.pdm.gomoku.ui.game.setup.components

//@Composable
//fun OptionsContainer(
//    modifier: Modifier = Modifier,
//    options: GameRules?
//) {
//    LazyVerticalGrid(
//        modifier = modifier,
//        columns = GridCells.Adaptive(minSize = 128.dp),
//        horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
//        verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.Top)
//    ) {
//        options?.let {
//            item {
//                OptionItem(option = GameOption("Variants", options.variants), image = R.drawable.cog)
//            }
//            item {
//                OptionItem(option = GameOption("Openings", options.openings), image = R.drawable.cog)
//            }
//            item {
//                OptionItem(option = GameOption("BoardSize", options.boardSizes), image = R.drawable.cog)
//            }
//            item {
//                OptionItem(option = GameOption("TimeLimit", options.timeLimits), image = R.drawable.cog)
//            }
//        }
//    }
//}
//
//@Preview
//@Composable
//fun OptionsContainerPreview() {
//    GomokuTheme {
//        OptionsContainer(
//            options = GameRules(
//                variants = listOf("1", "2", "3"),
//                openings = listOf("1", "2", "3"),
//                boardSizes = listOf(1, 2, 3),
//                timeLimits = listOf(1, 2, 3)
//            )
//        )
//
//    }
//}
