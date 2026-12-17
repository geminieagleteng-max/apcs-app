package com.apcs.study.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.automirrored.outlined.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircleOutline
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Draw
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Shuffle
import androidx.compose.material.icons.outlined.TableChart
import androidx.compose.material.icons.outlined.Undo
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.apcs.study.data.HeaderData
import com.apcs.study.data.QuickRefTab
import com.apcs.study.model.ApcsQuestion
import com.apcs.study.model.Difficulty
import com.apcs.study.model.HeaderCategory
import com.apcs.study.model.HeaderEntry
import com.apcs.study.model.HeaderFunction
import com.apcs.study.model.HeaderQuizMode
import com.apcs.study.model.QuizTopic
import com.apcs.study.ui.theme.ApcsColors
import com.apcs.study.ui.theme.CppHighlighter
import com.apcs.study.ui.theme.LocalIsDarkTheme
import kotlinx.coroutines.delay

@Composable
fun ApcsScreen(viewModel: ApcsViewModel) {
    val state by viewModel.uiState.collectAsState()
    var showSplash by remember { mutableStateOf(true) }
    val clipboard = LocalClipboardManager.current

    fun copyText(text: String, label: String) {
        clipboard.setText(AnnotatedString(text))
        viewModel.showMessage("已複製 $label")
    }

    LaunchedEffect(state.statusMessage) {
        if (state.statusMessage != null) {
            delay(2200)
            viewModel.clearMessage()
        }
    }

    Scaffold(
        containerColor = ApcsColors.PaperBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(innerPadding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            ApcsHeader(
                correctCount = state.correctIds.size,
                totalCount = state.allQuestions.size,
                isDarkMode = state.isDarkMode,
                onToggleDarkMode = viewModel::toggleDarkMode
            )
            Spacer(modifier = Modifier.height(10.dp))

            ApcsTabSwitcher(
                selectedTab = state.activeTab,
                headerCount = state.allHeaders.size,
                wrongCount = state.wrongIds.size,
                onSelect = viewModel::selectTab
            )

            state.statusMessage?.let { msg ->
                Spacer(modifier = Modifier.height(8.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ApcsColors.MujiRedSoft, RoundedCornerShape(3.dp))
                        .padding(horizontal = 12.dp, vertical = 7.dp)
                ) {
                    Text(text = msg, color = ApcsColors.MujiRed, fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            when (state.activeTab) {
                0 -> HeadersTab(
                    state = state,
                    onQueryChange = viewModel::setHeaderQuery,
                    onCategoryChange = viewModel::setHeaderCategory,
                    onToggleBookmarkedOnly = viewModel::toggleBookmarkedOnly,
                    onToggleBookmark = viewModel::toggleBookmark,
                    onOpenDetail = viewModel::openHeaderDetail,
                    onCopyStarter = { copyText(HeaderData.IO_SPEEDUP_SNIPPET, "C++ 起手式模板") }
                )
                1 -> HeaderQuizTab(
                    state = state,
                    onModeChange = viewModel::setHeaderQuizMode,
                    onSelectAnswer = viewModel::selectHeaderQuizAnswer,
                    onNext = viewModel::nextHeaderQuizQuestion,
                    onReset = viewModel::resetHeaderQuizStats,
                    onOpenHeader = viewModel::openHeaderById
                )
                else -> QuizTab(
                    state = state,
                    onTopicChange = viewModel::setQuizTopic,
                    onToggleWrongOnly = viewModel::toggleWrongOnly,
                    onSelectAnswer = viewModel::selectAnswer,
                    onRetry = viewModel::retryCurrentQuestion,
                    onPrev = viewModel::goPrevQuestion,
                    onNext = viewModel::goNextQuestion,
                    onRandom = viewModel::goRandomQuestion,
                    onJumpTo = viewModel::jumpToQuestion,
                    onReset = viewModel::resetQuizProgress
                )
            }
        }
    }

    state.selectedHeader?.let { entry ->
        HeaderDetailScreen(
            entry = entry,
            isBookmarked = entry.id in state.bookmarkedIds,
            statusMessage = state.statusMessage,
            onToggleBookmark = { viewModel.toggleBookmark(entry.id) },
            onCopyInclude = { copyText("#include ${entry.name}", "#include ${entry.name}") },
            onCopyExample = { copyText(entry.exampleCode, "${entry.name} 完整範例") },
            onCopySnippet = { code, label -> copyText(code, label) },
            onDismiss = viewModel::closeHeaderDetail
        )
    }

    AnimatedVisibility(
        visible = showSplash,
        exit = fadeOut(animationSpec = tween(360))
    ) {
        ApcsSplashOverlay(onFinished = { showSplash = false })
    }
}

@Composable
private fun ApcsSplashOverlay(onFinished: () -> Unit) {
    val borderProgress = remember { Animatable(0f) }
    val contentAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        borderProgress.animateTo(1f, tween(420, easing = FastOutSlowInEasing))
        contentAlpha.animateTo(1f, tween(300))
        delay(450)
        onFinished()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ApcsColors.PaperBg),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(modifier = Modifier.size(72.dp), contentAlignment = Alignment.Center) {
                val mujiRed = ApcsColors.MujiRed
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val r = 12.dp.toPx()
                    drawRoundRect(
                        color = mujiRed.copy(alpha = borderProgress.value),
                        cornerRadius = CornerRadius(r, r),
                        style = Stroke(width = 2.5.dp.toPx())
                    )
                }
                Text(
                    text = "程",
                    color = ApcsColors.MujiRed,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.alpha(contentAlpha.value)
                )
            }
            Spacer(modifier = Modifier.height(18.dp))
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.alpha(contentAlpha.value)
            ) {
                Text(
                    text = "程題",
                    color = ApcsColors.InkPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Medium,
                    letterSpacing = 4.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "APCS  ·  標頭速查與觀念演練",
                    color = ApcsColors.InkMuted,
                    fontSize = 11.sp,
                    letterSpacing = 1.4.sp
                )
            }
        }
    }
}

@Composable
private fun ApcsHeader(
    correctCount: Int,
    totalCount: Int,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .border(1.5.dp, ApcsColors.MujiRed, RoundedCornerShape(6.dp))
                    .background(ApcsColors.PaperBg, RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "程",
                    color = ApcsColors.MujiRed,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "程題",
                color = ApcsColors.InkPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "APCS",
                color = ApcsColors.InkMuted,
                fontSize = 10.sp,
                letterSpacing = 1.5.sp
            )
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .background(ApcsColors.SoftSurface, RoundedCornerShape(3.dp))
                    .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(3.dp))
                    .clickable { onToggleDarkMode() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isDarkMode) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                    contentDescription = if (isDarkMode) "切換淺色模式" else "切換夜間模式",
                    tint = ApcsColors.InkSecondary,
                    modifier = Modifier.size(15.dp)
                )
            }
            Box(
                modifier = Modifier
                    .background(
                        if (correctCount == totalCount && totalCount > 0) ApcsColors.SuccessGreenSoft else ApcsColors.SoftSurface,
                        RoundedCornerShape(3.dp)
                    )
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "精熟 $correctCount / $totalCount",
                    color = if (correctCount == totalCount && totalCount > 0) ApcsColors.SuccessGreen else ApcsColors.InkSecondary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
private fun ApcsTabSwitcher(
    selectedTab: Int,
    headerCount: Int,
    wrongCount: Int,
    onSelect: (Int) -> Unit
) {
    val tabs = listOf(
        "標頭速查 ($headerCount)",
        "標頭測驗",
        if (wrongCount > 0) "觀念 (錯 $wrongCount)" else "觀念刷題"
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(2.dp))
            .background(ApcsColors.CardBg, RoundedCornerShape(2.dp))
    ) {
        tabs.forEachIndexed { idx, label ->
            val selected = selectedTab == idx
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(40.dp)
                    .background(if (selected) ApcsColors.PaperBg else ApcsColors.CardBg)
                    .clickable { onSelect(idx) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = label,
                    color = if (selected) ApcsColors.MujiRed else ApcsColors.InkSecondary,
                    fontSize = 12.sp,
                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal
                )
                if (selected) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .fillMaxWidth()
                            .height(2.dp)
                            .background(ApcsColors.MujiRed)
                    )
                }
            }
            if (idx < tabs.lastIndex) {
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(40.dp)
                        .background(ApcsColors.Hairline)
                )
            }
        }
    }
}

@Composable
private fun HeadersTab(
    state: ApcsUiState,
    onQueryChange: (String) -> Unit,
    onCategoryChange: (HeaderCategory?) -> Unit,
    onToggleBookmarkedOnly: () -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenDetail: (HeaderEntry) -> Unit,
    onCopyStarter: () -> Unit
) {
    val chipColors = FilterChipDefaults.filterChipColors(
        selectedContainerColor = ApcsColors.MujiRedSoft,
        selectedLabelColor = ApcsColors.MujiRed
    )
    var showQuickRef by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = state.headerQuery,
            onValueChange = onQueryChange,
            placeholder = { Text("搜尋標頭檔、函式或用途（如 sort、BFS）…", fontSize = 13.sp) },
            leadingIcon = {
                Icon(Icons.Outlined.Search, contentDescription = null, tint = ApcsColors.InkMuted)
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            FilterChip(
                selected = state.headerCategory == null && !state.bookmarkedOnly,
                onClick = { onCategoryChange(null) },
                label = { Text("全部", fontSize = 11.sp) },
                colors = chipColors
            )
            FilterChip(
                selected = state.bookmarkedOnly,
                onClick = onToggleBookmarkedOnly,
                label = { Text("已收藏 (${state.bookmarkedIds.size})", fontSize = 11.sp) },
                colors = chipColors
            )
            HeaderCategory.entries.forEach { cat ->
                FilterChip(
                    selected = state.headerCategory == cat && !state.bookmarkedOnly,
                    onClick = { onCategoryChange(if (state.headerCategory == cat) null else cat) },
                    label = { Text(cat.label, fontSize = 11.sp) },
                    colors = chipColors
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

        val list = state.filteredHeaders
        if (list.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(
                    text = if (state.bookmarkedOnly) "尚未收藏任何標頭檔" else "找不到符合條件的標頭檔",
                    color = ApcsColors.InkMuted,
                    fontSize = 14.sp
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                if (state.headerQuery.isBlank() && state.headerCategory == null && !state.bookmarkedOnly) {
                    item(key = "starter_banner") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(ApcsColors.SoftSurface, RoundedCornerShape(4.dp))
                                    .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(4.dp))
                                    .clickable { onCopyStarter() }
                                    .padding(horizontal = 11.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "考場起手式",
                                        color = ApcsColors.InkPrimary,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Text(
                                        text = "複製 IO 加速",
                                        color = ApcsColors.InkMuted,
                                        fontSize = 10.sp
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Outlined.ContentCopy,
                                    contentDescription = "複製",
                                    tint = ApcsColors.MujiRed,
                                    modifier = Modifier.size(15.dp)
                                )
                            }
                            Row(
                                modifier = Modifier
                                    .weight(1f)
                                    .background(ApcsColors.SoftSurface, RoundedCornerShape(4.dp))
                                    .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(4.dp))
                                    .clickable { showQuickRef = true }
                                    .padding(horizontal = 11.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "考場速查小抄",
                                        color = ApcsColors.InkPrimary,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                    Text(
                                        text = "ASCII / 型別 / N 上限",
                                        color = ApcsColors.InkMuted,
                                        fontSize = 10.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Outlined.TableChart,
                                    contentDescription = "速查小抄",
                                    tint = ApcsColors.MujiRed,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }
                    }
                }
                items(list, key = { it.id }) { entry ->
                    HeaderRowCard(
                        entry = entry,
                        isBookmarked = entry.id in state.bookmarkedIds,
                        onToggleBookmark = { onToggleBookmark(entry.id) },
                        onClick = { onOpenDetail(entry) }
                    )
                }
            }
        }
    }
    if (showQuickRef) {
        QuickRefDialog(onDismiss = { showQuickRef = false })
    }
}

@Composable
private fun HeaderRowCard(
    entry: HeaderEntry,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(ApcsColors.CardBg, RoundedCornerShape(4.dp))
            .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(4.dp))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = entry.name,
                    color = ApcsColors.InkPrimary,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Monospace
                )
                FrequencyTag(frequency = entry.frequency)
                Text(
                    text = entry.category.label,
                    color = ApcsColors.InkMuted,
                    fontSize = 10.sp
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = entry.summary,
                color = ApcsColors.InkSecondary,
                fontSize = 12.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                lineHeight = 18.sp
            )
        }
        IconButton(onClick = onToggleBookmark, modifier = Modifier.size(34.dp)) {
            Icon(
                imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                contentDescription = "收藏",
                tint = if (isBookmarked) ApcsColors.MujiRed else ApcsColors.InkMuted,
                modifier = Modifier.size(19.dp)
            )
        }
    }
}

@Composable
private fun FrequencyTag(frequency: String) {
    val isMust = frequency == "必背"
    Box(
        modifier = Modifier
            .background(
                if (isMust) ApcsColors.MujiRedSoft else ApcsColors.SoftSurface,
                RoundedCornerShape(2.dp)
            )
            .padding(horizontal = 5.dp, vertical = 1.dp)
    ) {
        Text(
            text = frequency,
            color = if (isMust) ApcsColors.MujiRed else ApcsColors.InkSecondary,
            fontSize = 10.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun HeaderDetailScreen(
    entry: HeaderEntry,
    isBookmarked: Boolean,
    statusMessage: String?,
    onToggleBookmark: () -> Unit,
    onCopyInclude: () -> Unit,
    onCopyExample: () -> Unit,
    onCopySnippet: (String, String) -> Unit,
    onDismiss: () -> Unit
) {
    var selectedFnIndex by remember(entry.id) { mutableStateOf<Int?>(null) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ApcsColors.PaperBg)
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ApcsColors.CardBg)
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "返回",
                        tint = ApcsColors.InkPrimary
                    )
                }
                Text(
                    text = entry.name,
                    color = ApcsColors.InkPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = FontFamily.Monospace,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                FrequencyTag(frequency = entry.frequency)
                Spacer(modifier = Modifier.width(4.dp))
                IconButton(onClick = onToggleBookmark) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "收藏",
                        tint = if (isBookmarked) ApcsColors.MujiRed else ApcsColors.InkMuted
                    )
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(ApcsColors.Hairline)
            )
            statusMessage?.let { msg ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ApcsColors.MujiRedSoft)
                        .padding(horizontal = 18.dp, vertical = 7.dp)
                ) {
                    Text(text = msg, color = ApcsColors.MujiRed, fontSize = 12.sp)
                }
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Summary & Exam Tip
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ApcsColors.CardBg, RoundedCornerShape(4.dp))
                        .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(4.dp))
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "用途簡介 · ${entry.category.label}",
                            color = ApcsColors.MujiRed,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        TextButton(
                            onClick = onCopyInclude,
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                        ) {
                            Icon(
                                Icons.Outlined.ContentCopy,
                                contentDescription = null,
                                tint = ApcsColors.InkSecondary,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("複製 #include", color = ApcsColors.InkSecondary, fontSize = 11.sp)
                        }
                    }
                    Text(
                        text = entry.summary,
                        color = ApcsColors.InkPrimary,
                        fontSize = 14.sp,
                        lineHeight = 22.sp
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(ApcsColors.MujiRedSoft, RoundedCornerShape(3.dp))
                            .padding(10.dp)
                    ) {
                        Text(
                            text = "考場提醒：${entry.examTip}",
                            color = ApcsColors.MujiRed,
                            fontSize = 12.sp,
                            lineHeight = 19.sp
                        )
                    }
                }

                // Functions list
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ApcsColors.CardBg, RoundedCornerShape(4.dp))
                        .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(4.dp))
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "常用語法",
                            color = ApcsColors.MujiRed,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "點擊查看格式與範例",
                            color = ApcsColors.InkMuted,
                            fontSize = 10.sp
                        )
                    }
                    entry.functions.forEachIndexed { idx, fn ->
                        if (idx > 0) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(ApcsColors.Hairline)
                            )
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedFnIndex = idx }
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = fn.signature,
                                        color = ApcsColors.InkPrimary,
                                        fontSize = 13.sp,
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (fn.complexity != "—") {
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Box(
                                            modifier = Modifier
                                                .background(ApcsColors.SoftSurface, RoundedCornerShape(2.dp))
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = fn.complexity,
                                                color = ApcsColors.InkSecondary,
                                                fontSize = 10.sp,
                                                fontFamily = FontFamily.Monospace
                                            )
                                        }
                                    }
                                }
                                Text(
                                    text = fn.description,
                                    color = ApcsColors.InkSecondary,
                                    fontSize = 12.sp,
                                    lineHeight = 18.sp
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Outlined.KeyboardArrowRight,
                                contentDescription = "查看詳情",
                                tint = ApcsColors.InkMuted,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                // Example code
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ApcsColors.CardBg, RoundedCornerShape(4.dp))
                        .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(4.dp))
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "完整組合範例",
                            color = ApcsColors.MujiRed,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                        TextButton(
                            onClick = onCopyExample,
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                        ) {
                            Icon(
                                Icons.Outlined.ContentCopy,
                                contentDescription = null,
                                tint = ApcsColors.MujiRed,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("複製程式碼", color = ApcsColors.MujiRed, fontSize = 11.sp)
                        }
                    }
                    CodeBlock(code = entry.exampleCode)
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    selectedFnIndex?.let { idx ->
        val fn = entry.functions.getOrNull(idx)
        if (fn != null) {
            FunctionDetailDialog(
                headerName = entry.name,
                fn = fn,
                index = idx,
                total = entry.functions.size,
                onPrev = { if (idx > 0) selectedFnIndex = idx - 1 },
                onNext = {
                    if (idx < entry.functions.lastIndex) {
                        selectedFnIndex = idx + 1
                    } else {
                        selectedFnIndex = null
                    }
                },
                onCopy = { code, label -> onCopySnippet(code, label) },
                onDismiss = { selectedFnIndex = null }
            )
        }
    }
}

@Composable
private fun FunctionDetailDialog(
    headerName: String,
    fn: HeaderFunction,
    index: Int,
    total: Int,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onCopy: (String, String) -> Unit,
    onDismiss: () -> Unit
) {
    var copiedLabel by remember(fn.signature) { mutableStateOf<String?>(null) }
    LaunchedEffect(copiedLabel) {
        if (copiedLabel != null) {
            delay(1600)
            copiedLabel = null
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .background(ApcsColors.PaperBg, RoundedCornerShape(6.dp))
                .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(6.dp))
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (total > 1) "$headerName · ${index + 1} / $total" else headerName,
                            color = ApcsColors.InkMuted,
                            fontSize = 11.sp,
                            fontFamily = FontFamily.Monospace
                        )
                        if (fn.complexity != "—") {
                            Box(
                                modifier = Modifier
                                    .background(ApcsColors.SoftSurface, RoundedCornerShape(2.dp))
                                    .padding(horizontal = 6.dp, vertical = 1.dp)
                            ) {
                                Text(
                                    text = fn.complexity,
                                    color = ApcsColors.InkSecondary,
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }
                    }
                    Text(
                        text = fn.signature,
                        color = ApcsColors.InkPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Monospace
                    )
                }
                IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
                    Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = "關閉",
                        tint = ApcsColors.InkMuted,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }

            Text(
                text = fn.description,
                color = ApcsColors.InkSecondary,
                fontSize = 13.sp,
                lineHeight = 20.sp
            )

            copiedLabel?.let { msg ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ApcsColors.SuccessGreenSoft, RoundedCornerShape(3.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Text(text = msg, color = ApcsColors.SuccessGreen, fontSize = 11.sp)
                }
            }

            if (fn.usageFormat.isNotBlank()) {
                Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .background(ApcsColors.MujiRedSoft, RoundedCornerShape(2.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "格式",
                                color = ApcsColors.MujiRed,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        TextButton(
                            onClick = {
                                onCopy(fn.usageFormat, "${fn.signature} 格式")
                                copiedLabel = "已複製格式"
                            },
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                        ) {
                            Icon(
                                Icons.Outlined.ContentCopy,
                                contentDescription = null,
                                tint = ApcsColors.InkSecondary,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("複製格式", color = ApcsColors.InkSecondary, fontSize = 11.sp)
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(ApcsColors.CardBg, RoundedCornerShape(3.dp))
                            .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(3.dp))
                            .horizontalScroll(rememberScrollState())
                            .padding(12.dp)
                    ) {
                        Text(
                            text = fn.usageFormat,
                            color = ApcsColors.InkPrimary,
                            fontSize = 12.5.sp,
                            lineHeight = 19.sp,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }

            if (fn.usageExample.isNotBlank()) {
                Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .background(ApcsColors.SoftSurface, RoundedCornerShape(2.dp))
                                .border(0.5.dp, ApcsColors.Hairline, RoundedCornerShape(2.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = "範例",
                                color = ApcsColors.InkPrimary,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        TextButton(
                            onClick = {
                                onCopy(fn.usageExample, "${fn.signature} 範例")
                                copiedLabel = "已複製範例"
                            },
                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                        ) {
                            Icon(
                                Icons.Outlined.ContentCopy,
                                contentDescription = null,
                                tint = ApcsColors.MujiRed,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("複製範例", color = ApcsColors.MujiRed, fontSize = 11.sp)
                        }
                    }
                    CodeBlock(code = fn.usageExample)
                }
            }

            Spacer(modifier = Modifier.height(2.dp))
            if (total > 1) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onPrev,
                        enabled = index > 0,
                        shape = RoundedCornerShape(3.dp),
                        border = BorderStroke(
                            1.dp,
                            if (index > 0) ApcsColors.Hairline else ApcsColors.Hairline.copy(alpha = 0.4f)
                        ),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = "上一個",
                            color = if (index > 0) ApcsColors.InkPrimary else ApcsColors.InkMuted,
                            fontSize = 13.sp
                        )
                    }
                    Button(
                        onClick = onNext,
                        colors = ButtonDefaults.buttonColors(containerColor = ApcsColors.MujiRed),
                        shape = RoundedCornerShape(3.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = if (index < total - 1) "下一個" else "關閉",
                            color = Color.White,
                            fontSize = 13.sp
                        )
                    }
                }
            } else {
                Button(
                    onClick = onDismiss,
                    colors = ButtonDefaults.buttonColors(containerColor = ApcsColors.MujiRed),
                    shape = RoundedCornerShape(3.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("關閉", color = Color.White, fontSize = 13.sp)
                }
            }
        }
    }
}

@Composable
private fun CodeBlock(code: String) {
    val isDark = LocalIsDarkTheme.current
    val highlighted = remember(code, isDark) { CppHighlighter.highlight(code, isDark) }
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(ApcsColors.CodeBg, RoundedCornerShape(3.dp))
            .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(3.dp))
            .horizontalScroll(rememberScrollState())
            .padding(12.dp)
    ) {
        Text(
            text = highlighted,
            color = ApcsColors.InkPrimary,
            fontSize = 12.sp,
            lineHeight = 19.sp,
            fontFamily = FontFamily.Monospace
        )
    }
}

@Composable
private fun QuizTab(
    state: ApcsUiState,
    onTopicChange: (QuizTopic?) -> Unit,
    onToggleWrongOnly: () -> Unit,
    onSelectAnswer: (Int) -> Unit,
    onRetry: () -> Unit,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    onRandom: () -> Unit,
    onJumpTo: (String) -> Unit,
    onReset: () -> Unit
) {
    var showAnswerSheet by remember { mutableStateOf(false) }
    var showScratchpad by remember { mutableStateOf(false) }
    val chipColors = FilterChipDefaults.filterChipColors(
        selectedContainerColor = ApcsColors.MujiRedSoft,
        selectedLabelColor = ApcsColors.MujiRed
    )

    Column(modifier = Modifier.fillMaxSize()) {
        // Stats row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(ApcsColors.CardBg, RoundedCornerShape(3.dp))
                .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(3.dp))
                .padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            val acc = if (state.attemptedCount == 0) 0 else (state.correctIds.size * 100 / state.attemptedCount)
            Text(
                text = "答對 ${state.correctIds.size}  ·  錯題 ${state.wrongIds.size}  ·  正確率 $acc%",
                color = ApcsColors.InkSecondary,
                fontSize = 11.sp
            )
            if (state.attemptedCount > 0) {
                TextButton(
                    onClick = onReset,
                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                ) {
                    Text("重設", color = ApcsColors.InkMuted, fontSize = 11.sp)
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))

        // Topic chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            FilterChip(
                selected = state.quizTopic == null && !state.wrongOnly,
                onClick = { onTopicChange(null) },
                label = { Text("全部", fontSize = 11.sp) },
                colors = chipColors
            )
            FilterChip(
                selected = state.wrongOnly,
                onClick = onToggleWrongOnly,
                label = { Text("只刷錯題 (${state.wrongIds.size})", fontSize = 11.sp) },
                colors = chipColors
            )
            QuizTopic.entries.forEach { topic ->
                FilterChip(
                    selected = state.quizTopic == topic && !state.wrongOnly,
                    onClick = { onTopicChange(if (state.quizTopic == topic) null else topic) },
                    label = { Text(topic.label, fontSize = 11.sp) },
                    colors = chipColors
                )
            }
        }
        Spacer(modifier = Modifier.height(8.dp))

        val question = state.currentQuestion
        val total = state.filteredQuestions.size
        if (question == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Outlined.CheckCircleOutline,
                        contentDescription = null,
                        tint = ApcsColors.SuccessGreen,
                        modifier = Modifier.size(44.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (state.wrongOnly) "目前沒有待訂正錯題！" else "此分類尚無題目",
                        color = ApcsColors.InkPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                    if (state.wrongOnly) {
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedButton(
                            onClick = { onTopicChange(null) },
                            shape = RoundedCornerShape(3.dp),
                            border = BorderStroke(1.dp, ApcsColors.MujiRed)
                        ) {
                            Text("回到全部題目", color = ApcsColors.MujiRed, fontSize = 12.sp)
                        }
                    }
                }
            }
            return
        }

        val selected = state.selectedOptionIndex
        val answered = selected != null
        val labels = listOf("A", "B", "C", "D")

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Question meta row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .background(ApcsColors.CardBg, RoundedCornerShape(3.dp))
                            .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(3.dp))
                            .clickable(enabled = total > 0) { showAnswerSheet = true }
                            .padding(horizontal = 8.dp, vertical = 3.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.GridView,
                            contentDescription = "答題卡",
                            tint = ApcsColors.MujiRed,
                            modifier = Modifier.size(13.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (state.currentQuestionIndex >= 0) {
                                "${state.currentQuestionIndex + 1} / $total"
                            } else {
                                "已訂正"
                            },
                            color = ApcsColors.InkPrimary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Box(
                        modifier = Modifier
                            .background(ApcsColors.MujiRedSoft, RoundedCornerShape(2.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(question.topic.label, color = ApcsColors.MujiRed, fontSize = 10.sp)
                    }
                    val (diffBg, diffFg) = when (question.difficulty) {
                        Difficulty.BASIC -> ApcsColors.SoftSurface to ApcsColors.InkSecondary
                        Difficulty.MEDIUM -> ApcsColors.AmberSoft to ApcsColors.AmberText
                        Difficulty.HARD -> ApcsColors.MujiRedSoft to ApcsColors.MujiRed
                    }
                    Box(
                        modifier = Modifier
                            .background(diffBg, RoundedCornerShape(2.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(question.difficulty.label, color = diffFg, fontSize = 10.sp)
                    }
                }
                when (question.id) {
                    in state.correctIds -> Text("曾答對", color = ApcsColors.SuccessGreen, fontSize = 11.sp)
                    in state.wrongIds -> Text("待訂正", color = ApcsColors.MujiRed, fontSize = 11.sp)
                }
            }

            // Question prompt + code
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ApcsColors.CardBg, RoundedCornerShape(4.dp))
                    .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(4.dp))
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = question.prompt,
                    color = ApcsColors.InkPrimary,
                    fontSize = 14.sp,
                    lineHeight = 22.sp
                )
                question.code?.let { code ->
                    CodeBlock(code = code)
                }
            }

            // Options
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                question.options.forEachIndexed { idx, optText ->
                    val isCorrectOpt = idx == question.answerIndex
                    val isPicked = idx == selected
                    val bgColor = when {
                        !answered -> ApcsColors.CardBg
                        isCorrectOpt -> ApcsColors.SuccessGreenSoft
                        isPicked -> ApcsColors.MujiRedSoft
                        else -> ApcsColors.CardBg
                    }
                    val borderColor = when {
                        !answered -> ApcsColors.Hairline
                        isCorrectOpt -> ApcsColors.SuccessGreen
                        isPicked -> ApcsColors.MujiRed
                        else -> ApcsColors.Hairline
                    }
                    val textColor = when {
                        !answered -> ApcsColors.InkPrimary
                        isCorrectOpt -> ApcsColors.SuccessGreen
                        isPicked -> ApcsColors.MujiRed
                        else -> ApcsColors.InkSecondary
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(bgColor, RoundedCornerShape(4.dp))
                            .border(1.dp, borderColor, RoundedCornerShape(4.dp))
                            .clickable(enabled = !answered) { onSelectAnswer(idx) }
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "(${labels.getOrElse(idx) { "${idx + 1}" }})",
                            color = textColor,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = FontFamily.Monospace
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = optText,
                            color = textColor,
                            fontSize = 14.sp,
                            fontFamily = FontFamily.Monospace,
                            modifier = Modifier.weight(1f)
                        )
                        if (answered && isCorrectOpt) {
                            Text("正確", color = ApcsColors.SuccessGreen, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        } else if (answered && isPicked) {
                            Text("你的答案", color = ApcsColors.MujiRed, fontSize = 11.sp)
                        }
                    }
                }
            }

            // Explanation
            if (answered) {
                val isRight = selected == question.answerIndex
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (isRight) ApcsColors.SuccessGreenSoft else ApcsColors.MujiRedSoft,
                            RoundedCornerShape(4.dp)
                        )
                        .border(
                            1.dp,
                            if (isRight) ApcsColors.SuccessGreen.copy(alpha = 0.3f) else ApcsColors.MujiRed.copy(alpha = 0.3f),
                            RoundedCornerShape(4.dp)
                        )
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = if (isRight) "答對了！詳解" else "答錯了，正確答案為 (${labels[question.answerIndex]}) · 詳解",
                        color = if (isRight) ApcsColors.SuccessGreen else ApcsColors.MujiRed,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = question.explanation,
                        color = ApcsColors.InkPrimary,
                        fontSize = 13.sp,
                        lineHeight = 21.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
        }

        // Docked collapsible scratchpad (auto-clears on question change, zero scroll conflict)
        AnimatedVisibility(
            visible = showScratchpad,
            enter = expandVertically(),
            exit = shrinkVertically()
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Spacer(modifier = Modifier.height(8.dp))
                ScratchpadPanel(questionKey = question.id)
            }
        }

        // Bottom navigation bar
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = onPrev,
                shape = RoundedCornerShape(3.dp),
                border = BorderStroke(1.dp, ApcsColors.Hairline),
                modifier = Modifier.weight(1f)
            ) {
                Text("上一題", color = ApcsColors.InkPrimary, fontSize = 13.sp)
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(
                        if (showScratchpad) ApcsColors.MujiRedSoft else ApcsColors.CardBg,
                        RoundedCornerShape(3.dp)
                    )
                    .border(
                        1.dp,
                        if (showScratchpad) ApcsColors.MujiRed else ApcsColors.Hairline,
                        RoundedCornerShape(3.dp)
                    )
                    .clickable { showScratchpad = !showScratchpad },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Draw,
                    contentDescription = "手寫草稿紙",
                    tint = if (showScratchpad) ApcsColors.MujiRed else ApcsColors.InkSecondary,
                    modifier = Modifier.size(18.dp)
                )
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(ApcsColors.CardBg, RoundedCornerShape(3.dp))
                    .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(3.dp))
                    .clickable { onRandom() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Shuffle,
                    contentDescription = "隨機一題",
                    tint = ApcsColors.InkSecondary,
                    modifier = Modifier.size(18.dp)
                )
            }
            if (answered && (total == 1 && state.currentQuestionIndex >= 0)) {
                Button(
                    onClick = onRetry,
                    colors = ButtonDefaults.buttonColors(containerColor = ApcsColors.MujiRed),
                    shape = RoundedCornerShape(3.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("再測一次", color = Color.White, fontSize = 13.sp)
                }
            } else {
                Button(
                    onClick = onNext,
                    colors = ButtonDefaults.buttonColors(containerColor = ApcsColors.MujiRed),
                    shape = RoundedCornerShape(3.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (total == 0) "完成" else "下一題", color = Color.White, fontSize = 13.sp)
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        if (showAnswerSheet && total > 0) {
            AnswerSheetDialog(
                questions = state.filteredQuestions,
                currentId = question.id,
                correctIds = state.correctIds,
                wrongIds = state.wrongIds,
                onSelect = { id ->
                    onJumpTo(id)
                    showAnswerSheet = false
                },
                onDismiss = { showAnswerSheet = false }
            )
        }
    }
}

@Composable
private fun AnswerSheetDialog(
    questions: List<ApcsQuestion>,
    currentId: String,
    correctIds: Set<String>,
    wrongIds: Set<String>,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit
) {
    val rows = questions.withIndex().toList().chunked(5)
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = ApcsColors.CardBg,
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "答題卡（共 ${questions.size} 題）",
                    color = ApcsColors.InkPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LegendDot(color = ApcsColors.SuccessGreenSoft, border = ApcsColors.SuccessGreen, label = "答對")
                    LegendDot(color = ApcsColors.MujiRedSoft, border = ApcsColors.MujiRed, label = "待訂正")
                    LegendDot(color = ApcsColors.PaperBg, border = ApcsColors.Hairline, label = "未作")
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rows.forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowItems.forEach { (idx, q) ->
                            val isCurrent = q.id == currentId
                            val isCorrect = q.id in correctIds
                            val isWrong = q.id in wrongIds
                            val bg = when {
                                isCorrect -> ApcsColors.SuccessGreenSoft
                                isWrong -> ApcsColors.MujiRedSoft
                                else -> ApcsColors.PaperBg
                            }
                            val fg = when {
                                isCorrect -> ApcsColors.SuccessGreen
                                isWrong -> ApcsColors.MujiRed
                                else -> ApcsColors.InkPrimary
                            }
                            val borderColor = when {
                                isCurrent -> ApcsColors.MujiRed
                                isCorrect -> ApcsColors.SuccessGreen.copy(alpha = 0.45f)
                                isWrong -> ApcsColors.MujiRed.copy(alpha = 0.45f)
                                else -> ApcsColors.Hairline
                            }
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(42.dp)
                                    .background(bg, RoundedCornerShape(4.dp))
                                    .border(if (isCurrent) 2.dp else 1.dp, borderColor, RoundedCornerShape(4.dp))
                                    .clickable { onSelect(q.id) },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${idx + 1}",
                                    color = fg,
                                    fontSize = 13.sp,
                                    fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Medium,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }
                        repeat(5 - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text("關閉", color = ApcsColors.MujiRed)
            }
        }
    )
}

@Composable
private fun LegendDot(color: Color, border: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color, RoundedCornerShape(2.dp))
                .border(1.dp, border, RoundedCornerShape(2.dp))
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(text = label, color = ApcsColors.InkSecondary, fontSize = 11.sp)
    }
}

@Composable
private fun HeaderQuizTab(
    state: ApcsUiState,
    onModeChange: (HeaderQuizMode) -> Unit,
    onSelectAnswer: (Int) -> Unit,
    onNext: () -> Unit,
    onReset: () -> Unit,
    onOpenHeader: (String) -> Unit
) {
    val chipColors = FilterChipDefaults.filterChipColors(
        selectedContainerColor = ApcsColors.MujiRedSoft,
        selectedLabelColor = ApcsColors.MujiRed
    )
    val q = state.headerQuizQuestion
    val selected = state.headerQuizSelected
    val answered = selected != null
    val labels = listOf("A", "B", "C", "D")

    Column(modifier = Modifier.fillMaxSize()) {
        // Stats row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(ApcsColors.CardBg, RoundedCornerShape(3.dp))
                .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(3.dp))
                .padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "連勝 ${state.headerQuizStreak}  ·  答對 ${state.headerQuizCorrect} / ${state.headerQuizTotal}",
                color = if (state.headerQuizStreak >= 3) ApcsColors.MujiRed else ApcsColors.InkSecondary,
                fontSize = 11.sp,
                fontWeight = if (state.headerQuizStreak >= 3) FontWeight.Medium else FontWeight.Normal
            )
            if (state.headerQuizTotal > 0) {
                TextButton(
                    onClick = onReset,
                    contentPadding = PaddingValues(horizontal = 6.dp, vertical = 0.dp)
                ) {
                    Text("重設", color = ApcsColors.InkMuted, fontSize = 11.sp)
                }
            }
        }
        Spacer(modifier = Modifier.height(6.dp))

        // Mode chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            HeaderQuizMode.entries.forEach { mode ->
                FilterChip(
                    selected = state.headerQuizMode == mode,
                    onClick = { onModeChange(mode) },
                    label = { Text(mode.label, fontSize = 11.sp) },
                    colors = chipColors
                )
            }
        }
        Spacer(modifier = Modifier.height(10.dp))

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Question card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ApcsColors.CardBg, RoundedCornerShape(4.dp))
                    .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(4.dp))
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .background(ApcsColors.MujiRedSoft, RoundedCornerShape(2.dp))
                        .padding(horizontal = 6.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = q.modeLabel,
                        color = ApcsColors.MujiRed,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                Text(
                    text = q.prompt,
                    color = ApcsColors.InkSecondary,
                    fontSize = 13.sp
                )
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(ApcsColors.CodeBg, RoundedCornerShape(3.dp))
                        .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(3.dp))
                        .padding(horizontal = 14.dp, vertical = 14.dp)
                ) {
                    if (q.isHighlightMonospace) {
                        val isDark = LocalIsDarkTheme.current
                        val highlighted = remember(q.highlightText, isDark) {
                            CppHighlighter.highlight(q.highlightText, isDark)
                        }
                        Text(
                            text = highlighted,
                            color = ApcsColors.InkPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = FontFamily.Monospace
                        )
                    } else {
                        Text(
                            text = q.highlightText,
                            color = ApcsColors.InkPrimary,
                            fontSize = 15.sp,
                            lineHeight = 23.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
                q.subHint?.let { hint ->
                    Text(
                        text = hint,
                        color = ApcsColors.InkMuted,
                        fontSize = 12.sp,
                        lineHeight = 18.sp
                    )
                }
            }

            // Options
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                q.options.forEachIndexed { idx, optText ->
                    val isCorrectOpt = idx == q.answerIndex
                    val isPicked = idx == selected
                    val bgColor = when {
                        !answered -> ApcsColors.CardBg
                        isCorrectOpt -> ApcsColors.SuccessGreenSoft
                        isPicked -> ApcsColors.MujiRedSoft
                        else -> ApcsColors.CardBg
                    }
                    val borderColor = when {
                        !answered -> ApcsColors.Hairline
                        isCorrectOpt -> ApcsColors.SuccessGreen
                        isPicked -> ApcsColors.MujiRed
                        else -> ApcsColors.Hairline
                    }
                    val textColor = when {
                        !answered -> ApcsColors.InkPrimary
                        isCorrectOpt -> ApcsColors.SuccessGreen
                        isPicked -> ApcsColors.MujiRed
                        else -> ApcsColors.InkSecondary
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(bgColor, RoundedCornerShape(4.dp))
                            .border(1.dp, borderColor, RoundedCornerShape(4.dp))
                            .clickable(enabled = !answered) { onSelectAnswer(idx) }
                            .padding(horizontal = 14.dp, vertical = 13.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "(${labels.getOrElse(idx) { "${idx + 1}" }})",
                            color = textColor,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = FontFamily.Monospace
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = optText,
                            color = textColor,
                            fontSize = 14.sp,
                            fontFamily = FontFamily.Monospace,
                            modifier = Modifier.weight(1f)
                        )
                        if (answered && isCorrectOpt) {
                            Text("正確", color = ApcsColors.SuccessGreen, fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                        } else if (answered && isPicked) {
                            Text("你的答案", color = ApcsColors.MujiRed, fontSize = 11.sp)
                        }
                    }
                }
            }

            // Explanation + jump to header detail
            if (answered) {
                val isRight = selected == q.answerIndex
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            if (isRight) ApcsColors.SuccessGreenSoft else ApcsColors.MujiRedSoft,
                            RoundedCornerShape(4.dp)
                        )
                        .border(
                            1.dp,
                            if (isRight) ApcsColors.SuccessGreen.copy(alpha = 0.3f) else ApcsColors.MujiRed.copy(alpha = 0.3f),
                            RoundedCornerShape(4.dp)
                        )
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (isRight) "答對了！解析" else "答錯了，正確答案為 (${labels[q.answerIndex]})",
                        color = if (isRight) ApcsColors.SuccessGreen else ApcsColors.MujiRed,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = q.explanation,
                        color = ApcsColors.InkPrimary,
                        fontSize = 12.5.sp,
                        lineHeight = 20.sp
                    )
                    OutlinedButton(
                        onClick = { onOpenHeader(q.relatedHeaderId) },
                        shape = RoundedCornerShape(3.dp),
                        border = BorderStroke(1.dp, ApcsColors.Hairline),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.MenuBook,
                            contentDescription = null,
                            tint = ApcsColors.MujiRed,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("查看完整標頭檔說明", color = ApcsColors.MujiRed, fontSize = 12.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
        }

        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onNext,
            colors = ButtonDefaults.buttonColors(
                containerColor = if (answered) ApcsColors.MujiRed else ApcsColors.InkPrimary
            ),
            shape = RoundedCornerShape(3.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp)
        ) {
            Text(
                text = if (answered) "下一題" else "略過，換一題",
                color = if (answered) Color.White else ApcsColors.PaperBg,
                fontSize = 13.sp
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun ScratchpadPanel(questionKey: String) {
    val strokes = remember(questionKey) { mutableStateListOf<Pair<Boolean, List<Offset>>>() }
    var activeStroke by remember(questionKey) { mutableStateOf<List<Offset>>(emptyList()) }
    var useRedInk by remember { mutableStateOf(false) }

    val primaryInk = ApcsColors.InkPrimary
    val redInk = ApcsColors.MujiRed
    val dotColor = ApcsColors.Hairline

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(ApcsColors.CardBg, RoundedCornerShape(4.dp))
            .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(4.dp))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(ApcsColors.SoftSurface)
                .padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "草稿紙 · 切題自動清空",
                color = ApcsColors.InkMuted,
                fontSize = 10.sp
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .background(primaryInk, RoundedCornerShape(9.dp))
                        .border(
                            if (!useRedInk) 2.dp else 1.dp,
                            if (!useRedInk) ApcsColors.MujiRed else ApcsColors.Hairline,
                            RoundedCornerShape(9.dp)
                        )
                        .clickable { useRedInk = false }
                )
                Box(
                    modifier = Modifier
                        .size(18.dp)
                        .background(redInk, RoundedCornerShape(9.dp))
                        .border(
                            if (useRedInk) 2.dp else 1.dp,
                            if (useRedInk) primaryInk else ApcsColors.Hairline,
                            RoundedCornerShape(9.dp)
                        )
                        .clickable { useRedInk = true }
                )
                Spacer(modifier = Modifier.width(2.dp))
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clickable(enabled = strokes.isNotEmpty()) {
                            if (strokes.isNotEmpty()) strokes.removeAt(strokes.lastIndex)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Undo,
                        contentDescription = "復原",
                        tint = if (strokes.isNotEmpty()) ApcsColors.InkSecondary else ApcsColors.InkMuted.copy(alpha = 0.4f),
                        modifier = Modifier.size(16.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clickable(enabled = strokes.isNotEmpty()) {
                            strokes.clear()
                            activeStroke = emptyList()
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Outlined.DeleteOutline,
                        contentDescription = "清空",
                        tint = if (strokes.isNotEmpty()) ApcsColors.InkSecondary else ApcsColors.InkMuted.copy(alpha = 0.4f),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(175.dp)
                .clipToBounds()
                .background(ApcsColors.CodeBg)
                .pointerInput(questionKey) {
                    detectDragGestures(
                        onDragStart = { offset ->
                            activeStroke = listOf(offset)
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            activeStroke = activeStroke + change.position
                        },
                        onDragEnd = {
                            if (activeStroke.isNotEmpty()) {
                                strokes.add(useRedInk to activeStroke)
                                activeStroke = emptyList()
                            }
                        },
                        onDragCancel = {
                            activeStroke = emptyList()
                        }
                    )
                }
        ) {
            // Subtle MUJI dot grid
            val stepPx = 18.dp.toPx()
            val dotRadius = 1.dp.toPx()
            var y = stepPx
            while (y < size.height) {
                var x = stepPx
                while (x < size.width) {
                    drawCircle(color = dotColor, radius = dotRadius, center = Offset(x, y))
                    x += stepPx
                }
                y += stepPx
            }

            val strokeStyle = Stroke(
                width = 2.4.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )

            fun drawPoints(pts: List<Offset>, color: Color) {
                if (pts.isEmpty()) return
                if (pts.size == 1) {
                    drawCircle(color = color, radius = 1.4.dp.toPx(), center = pts[0])
                    return
                }
                val path = Path().apply {
                    moveTo(pts[0].x, pts[0].y)
                    for (i in 1 until pts.size) {
                        lineTo(pts[i].x, pts[i].y)
                    }
                }
                drawPath(path = path, color = color, style = strokeStyle)
            }

            strokes.forEach { (isRed, pts) ->
                drawPoints(pts, if (isRed) redInk else primaryInk)
            }
            drawPoints(activeStroke, if (useRedInk) redInk else primaryInk)
        }
    }
}

@Composable
private fun QuickRefDialog(onDismiss: () -> Unit) {
    var activeTab by remember { mutableStateOf(QuickRefTab.ASCII) }
    val chipColors = FilterChipDefaults.filterChipColors(
        selectedContainerColor = ApcsColors.MujiRedSoft,
        selectedLabelColor = ApcsColors.MujiRed
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(ApcsColors.PaperBg)
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ApcsColors.CardBg)
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onDismiss) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "返回",
                        tint = ApcsColors.InkPrimary
                    )
                }
                Text(
                    text = "考場速查小抄",
                    color = ApcsColors.InkPrimary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.weight(1f)
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(ApcsColors.Hairline)
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 12.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    QuickRefTab.entries.forEach { tab ->
                        FilterChip(
                            selected = activeTab == tab,
                            onClick = { activeTab = tab },
                            label = { Text(tab.label, fontSize = 11.sp) },
                            colors = chipColors
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(ApcsColors.CardBg, RoundedCornerShape(4.dp))
                            .border(1.dp, ApcsColors.Hairline, RoundedCornerShape(4.dp))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(ApcsColors.SoftSurface)
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                        ) {
                            Text(
                                text = activeTab.colLeft,
                                color = ApcsColors.InkSecondary,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.weight(1.05f)
                            )
                            Text(
                                text = activeTab.colRight,
                                color = ApcsColors.InkSecondary,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.weight(1.25f)
                            )
                        }
                        activeTab.rows.forEach { row ->
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(ApcsColors.Hairline)
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = row.left,
                                    color = ApcsColors.InkPrimary,
                                    fontSize = 12.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.weight(1.05f)
                                )
                                Column(modifier = Modifier.weight(1.25f)) {
                                    Text(
                                        text = row.right,
                                        color = ApcsColors.InkPrimary,
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily.Monospace
                                    )
                                    if (row.note.isNotBlank()) {
                                        Text(
                                            text = row.note,
                                            color = if (row.note.contains("！")) ApcsColors.MujiRed else ApcsColors.InkMuted,
                                            fontSize = 10.5.sp
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(ApcsColors.MujiRedSoft, RoundedCornerShape(4.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "考場提醒：${activeTab.tip}",
                            color = ApcsColors.MujiRed,
                            fontSize = 12.sp,
                            lineHeight = 19.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                }
            }
        }
    }
}
