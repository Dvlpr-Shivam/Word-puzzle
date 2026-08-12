package com.example.wordpuzzlegame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput/*
import androidx.compose.ui.input.pointer.awaitEachGesture
import androidx.compose.ui.input.pointer.awaitFirstDown*/
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.input.pointer.positionChange
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.wordpuzzlegame.ui.LevelSelectViewModel
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.coroutineScope
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.roundToInt
import kotlin.math.sin

private val Navy = Color(0xFF0E172A)
private val Panel = Color(0xFF18243A)
private val Gold = Color(0xFFFFC857)
private val Mint = Color(0xFF62E6C8)
private val TextPrimary = Color(0xFFF6F7FB)
private val TextSecondary = Color(0xFF9BA8BD)

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { WordPuzzleApp() }
    }
}

@Composable
private fun WordPuzzleApp() {
    val navController = rememberNavController()

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Navy
        ) {
            NavHost(
                navController = navController,
                startDestination = "home",
                enterTransition = { fadeIn() + slideInHorizontally { it / 5 } },
                exitTransition = { fadeOut() + slideOutHorizontally { -it / 5 } },
                popEnterTransition = { fadeIn() + slideInHorizontally { -it / 5 } },
                popExitTransition = { fadeOut() + slideOutHorizontally { it / 5 } }
            ) {
                composable("home") { HomeScreen(navController) }
                composable("levels") { LevelSelectScreen(navController) }
                composable( route = "game/{levelId}",
                    arguments = listOf(
                        navArgument("levelId") {
                            type = NavType.IntType
                        }
                    )) { entry ->
                    val id = entry.arguments?.getInt("levelId") ?: 1
                    GameScreen(navController, id)
                }
            }
        }
    }
}

@Composable
private fun HomeScreen(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize()
            .statusBarsPadding().navigationBarsPadding().padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("WORD", fontSize = 50.sp, fontWeight = FontWeight.Black, color = Gold)
        Text("PUZZLE", fontSize = 34.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
        Spacer(Modifier.height(12.dp))
        Text("Swipe. Connect. Solve.", color = TextSecondary, fontSize = 16.sp)
        Spacer(Modifier.height(48.dp))
        Button(
            onClick = { navController.navigate("levels") },
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth().height(58.dp)
        ) {
            Text("PLAY", fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun LevelSelectScreen(
    navController: NavHostController,
    viewModel: LevelSelectViewModel = hiltViewModel()
) {

    val uiState by viewModel.uiState
        .collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(20.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = {
                    navController.popBackStack()
                }
            ) {

                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Back",
                    tint = TextPrimary
                )
            }

            Text(
                text = "Choose Level",
                color = TextPrimary,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(
            modifier = Modifier.height(18.dp)
        )

        Column(
            verticalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            (1..20)
                .chunked(4)
                .forEach { row ->

                    Row(
                        modifier =
                            Modifier.fillMaxWidth(),

                        horizontalArrangement =
                            Arrangement.spacedBy(12.dp)
                    ) {

                        row.forEach { levelId ->

                            val isUnlocked =
                                levelId <= uiState.unlockedLevel

                            val isCompleted =
                                levelId in uiState.completedLevels

                            LevelCard(
                                levelId = levelId,
                                isUnlocked = isUnlocked,
                                isCompleted = isCompleted,
                                onClick = {

                                    if (isUnlocked) {

                                        navController.navigate(
                                            "game/$levelId"
                                        )
                                    }
                                }
                            )
                        }
                    }
                }
        }
    }
}
@Composable
private fun LevelCard(
    levelId: Int,
    isUnlocked: Boolean,
    isCompleted: Boolean,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .width(72.dp)
            .height(72.dp)
            .clickable(
                enabled = isUnlocked,
                onClick = onClick
            ),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor =
                if (isUnlocked)
                    Panel
                else
                    Panel.copy(alpha = 0.35f)
        )
    ) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            when {

                isCompleted -> {

                    Column(
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "✓",
                            color = Mint,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "$levelId",
                            color = TextPrimary,
                            fontSize = 12.sp
                        )
                    }
                }

                isUnlocked -> {

                    Text(
                        text = "$levelId",
                        color = Gold,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                else -> {

                    Text(
                        text = "🔒",
                        fontSize = 22.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun GameScreen(navController: NavHostController, levelId: Int) {
    val vm: com.example.wordpuzzlegame.ui.GameViewModel = hiltViewModel()
    val state by vm.uiState.collectAsStateWithLifecycle()

//    LaunchedEffect(levelId) {
//        vm.loadLevel(levelId)
//    }

    Box(Modifier.fillMaxSize()
        .statusBarsPadding().navigationBarsPadding()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = TextPrimary)
                }
                Column(Modifier.weight(1f)) {
                    Text("LEVEL ${state.levelId}", color = TextPrimary, fontWeight = FontWeight.Bold)
                    Text("Score ${state.score}", color = TextSecondary, fontSize = 13.sp)
                }
                IconButton(onClick = { vm.pause() }) {
                    Icon(Icons.Default.Pause, contentDescription = "Pause", tint = TextPrimary)
                }
            }

            Spacer(Modifier.height(12.dp))

            AnimatedContent(targetState = state.currentWord, label = "currentWord") { word ->
                Text(
                    text = word.ifBlank { " " },
                    color = if (state.isInvalid) Color(0xFFFF7185) else Gold,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            Spacer(Modifier.height(14.dp))
            CrosswordGrid(state.words, Modifier.fillMaxWidth().weight(1f))

            Spacer(Modifier.height(8.dp))

            LetterWheel(
                letters = state.letters,
                selectedIndexes = state.selectedIndexes,
                onStart = vm::beginGesture,
                onMove = vm::moveGesture,
                onEnd = vm::endGesture
            )
        }

        AnimatedVisibility(
            visible = state.isPaused,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut()
        ) {
            PauseOverlay(
                onResume = vm::resume,
                onRestart = vm::resetLevel,
                onExit = { navController.popBackStack() }
            )
        }

        AnimatedVisibility(
            visible = state.isCompleted,
            enter = fadeIn() + scaleIn(),
            exit = fadeOut() + scaleOut()
        ) {
            CompletionOverlay(
                score = state.score,
                onNext = {
                    val next = if (state.levelId < 20) state.levelId + 1 else 1
                    vm.loadLevel(next)
                },
                onLevels = { navController.popBackStack() }
            )
        }
    }
}

@Composable
private fun CrosswordGrid(
    words: List<com.example.wordpuzzlegame.ui.GridWord>,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(Panel)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            words.chunked(2).forEach { pair ->
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    pair.forEach { word ->
                        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            word.word.forEach { ch ->
                                val scale by remember(word.solved) { mutableStateOf(if (word.solved) 1f else 0.94f) }
                                Box(
                                    modifier = Modifier.size(34.dp).scale(scale)
                                        .clip(RoundedCornerShape(7.dp))
                                        .background(if (word.solved) Mint.copy(alpha = 0.22f) else Color(0xFF263550)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        if (word.solved) ch.toString() else "•",
                                        color = if (word.solved) Mint else TextSecondary,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 17.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LetterWheel(
    letters: List<Char>,
    selectedIndexes: List<Int>,
    onStart: (Int) -> Unit,
    onMove: (Int) -> Unit,
    onEnd: () -> Unit
) {
    var size by remember { mutableStateOf(IntSize.Zero) }
    var fingerPosition by remember { mutableStateOf<Offset?>(null) }
    val points = remember(size, letters.size) {
        wheelPoints(size, letters.size)
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(310.dp)
            .onSizeChanged { size = it }
            .pointerInput(letters, points) {
                awaitEachGesture {
                    awaitFirstDown(requireUnconsumed = false)
                    val activeIndexes = mutableListOf<Int>()
                    var active = true

                    while (active) {
                        val event = awaitPointerEvent()
                        val change = event.changes.firstOrNull() ?: break
                        fingerPosition = change.position

                        if (!change.pressed) {
                            active = false
                            break
                        }

                        val hit = nearestPoint(change.position, points, 55f)
                        if (hit != null && !activeIndexes.contains(hit)) {
                            activeIndexes += hit
                            if (activeIndexes.size == 1) {
                                onStart(hit)
                            } else {
                                onMove(hit)
                            }
                        }
                        change.consume()
                    }

                    fingerPosition = null
                    onEnd()
                }
            },
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.Canvas(Modifier.fillMaxSize()) {
            if (points.isEmpty()) return@Canvas

            val selected = selectedIndexes.mapNotNull { points.getOrNull(it) }

            if (selected.size >= 2) {
                val path = Path().apply {
                    moveTo(selected.first().x, selected.first().y)
                    selected.drop(1).forEach { lineTo(it.x, it.y) }
                }
                drawPath(
                    path = path,
                    color = Gold,
                    style = Stroke(width = 10f, cap = StrokeCap.Round)
                )
            }

            if (selected.isNotEmpty() && fingerPosition != null) {
                drawLine(
                    color = Gold.copy(alpha = 0.72f),
                    start = selected.last(),
                    end = fingerPosition!!,
                    strokeWidth = 8f,
                    cap = StrokeCap.Round
                )
            }
            // Paint for letters
            val textPaint = android.graphics.Paint().apply {
                isAntiAlias = true
                textSize = 25.sp.toPx()
                typeface = android.graphics.Typeface.create(
                    android.graphics.Typeface.DEFAULT,
                    android.graphics.Typeface.BOLD
                )
                textAlign = android.graphics.Paint.Align.CENTER
            }

            points.forEachIndexed { index, point ->
                val isSelected = index in selectedIndexes

                drawCircle(
                    color = if (isSelected) Gold else Color(0xFF2B3A55),
                    radius = if (isSelected) 36f else 32f,
                    center = point
                )
                // Letter
                textPaint.color = if (isSelected) {
                    Navy.toArgb()
                } else {
                    TextPrimary.toArgb()
                }

                val letter = letters.getOrNull(index)?.toString() ?: ""

                // Center text vertically
                val fontMetrics = textPaint.fontMetrics
                val textY = point.y -
                        (fontMetrics.ascent + fontMetrics.descent) / 2f

                drawContext.canvas.nativeCanvas.drawText(
                    letter,
                    point.x,
                    textY,
                    textPaint
                )
            }
        }

//        points.forEachIndexed { index, point ->
//            val selected = index in selectedIndexes
//            androidx.compose.foundation.layout.Box(
//                modifier = Modifier
//                    .size(72.dp)
//                    .offset(
//                        x = with(LocalDensity.current) { point.x.toDp() } - 36.dp,
//                        y = with(LocalDensity.current) { point.y.toDp() } - 36.dp
//                    ),
//                contentAlignment = Alignment.Center
//            ) {
//                Text(
//                    letters.getOrNull(index)?.toString() ?: "",
//                    color = if (selected) Navy else TextPrimary,
//                    fontSize = 25.sp,
//                    fontWeight = FontWeight.ExtraBold
//                )
//            }
//        }
        // 2. Letters ABOVE Canvas
//        points.forEachIndexed { index, point ->
//            Box(
//                modifier = Modifier
//                    .size(36.dp)
//                    .offset {
//                        IntOffset(
//                            point.x.roundToInt() - 36.dp.roundToPx(),
//                            point.y.roundToInt() - 36.dp.roundToPx()
//                        )
//                    },
//                contentAlignment = Alignment.Center
//            ) {
//                Text(
//                    text = letters[index].toString(),
//                    color = if (index in selectedIndexes) Navy else TextPrimary,
//                    fontSize = 25.sp,
//                    fontWeight = FontWeight.ExtraBold
//                )
//            }
//        }
    }
}

private fun wheelPoints(size: IntSize, count: Int): List<Offset> {
    if (count == 0 || size.width == 0 || size.height == 0) return emptyList()
    val cx = size.width / 2f
    val cy = size.height / 2f
    val radius = minOf(size.width, size.height) * 0.31f
    return List(count) { i ->
        val angle = -PI / 2 + (2 * PI * i / count)
        Offset(
            x = cx + radius * cos(angle).toFloat(),
            y = cy + radius * sin(angle).toFloat()
        )
    }
}

private fun nearestPoint(position: Offset, points: List<Offset>, threshold: Float): Int? {
    var best: Int? = null
    var bestDistance = threshold
    points.forEachIndexed { index, point ->
        val distance = hypot(
            (position.x - point.x).toDouble(),
            (position.y - point.y).toDouble()
        ).toFloat()
        if (distance <= bestDistance) {
            bestDistance = distance
            best = index
        }
    }
    return best
}

@Composable
private fun PauseOverlay(
    onResume: () -> Unit,
    onRestart: () -> Unit,
    onExit: () -> Unit
) {
    Box(
        Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.72f)),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Panel),
            modifier = Modifier.padding(30.dp).fillMaxWidth()
        ) {
            Column(
                Modifier.padding(26.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("PAUSED", color = Gold, fontSize = 30.sp, fontWeight = FontWeight.Black)
                Spacer(Modifier.height(20.dp))
                Button(onClick = onResume, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Resume")
                }
                Button(onClick = onRestart, modifier = Modifier.fillMaxWidth()) {
                    Icon(Icons.Default.Refresh, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Restart")
                }
                Button(onClick = onExit, modifier = Modifier.fillMaxWidth()) {
                    Text("Exit Level")
                }
            }
        }
    }
}

@Composable
private fun CompletionOverlay(
    score: Int,
    onNext: () -> Unit,
    onLevels: () -> Unit
) {
    Box(
        Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.72f)),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = Panel),
            modifier = Modifier.padding(30.dp).fillMaxWidth()
        ) {
            Column(
                Modifier.padding(26.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("LEVEL COMPLETE!", color = Mint, fontSize = 28.sp, fontWeight = FontWeight.Black)
                Spacer(Modifier.height(8.dp))
                Text("+$score points", color = TextPrimary, fontSize = 20.sp)
                Spacer(Modifier.height(24.dp))
                Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) {
                    Text("Next Level")
                }
                Button(onClick = onLevels, modifier = Modifier.fillMaxWidth()) {
                    Text("Level Select")
                }
            }
        }
    }
}
