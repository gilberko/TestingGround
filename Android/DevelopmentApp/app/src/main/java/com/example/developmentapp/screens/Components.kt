package com.example.developmentapp.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SectionCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text       = title,
                color      = Color(0xFF00FF41),
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize   = 14.sp
            )
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                color    = Color(0xFF00FF41).copy(alpha = 0.4f)
            )
            content()
        }
    }
}

@Composable
fun BodyText(text: String) {
    Text(
        text       = text,
        color      = Color(0xFFE0E0E0),
        fontFamily = FontFamily.SansSerif,
        fontSize   = 13.sp,
        lineHeight = 20.sp
    )
}

@Composable
fun CodeBlock(code: String) {
    Spacer(modifier = Modifier.height(6.dp))
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0D0D0D), shape = RoundedCornerShape(4.dp))
            .padding(10.dp)
    ) {
        Text(
            text       = code,
            color      = Color(0xFF00FF41),
            fontFamily = FontFamily.Monospace,
            fontSize   = 11.sp,
            lineHeight = 17.sp
        )
    }
    Spacer(modifier = Modifier.height(6.dp))
}

/**
 * A scrolling row of tabs with the content of the selected tab below it.
 * Each tab starts at its top; the selected tab survives rotation.
 */
@Composable
fun SectionTabs(
    tabs: List<String>,
    modifier: Modifier = Modifier,
    content: LazyListScope.(tab: Int) -> Unit
) {
    var selected by rememberSaveable { mutableIntStateOf(0) }
    Column(modifier = modifier.fillMaxSize()) {
        ScrollableTabRow(
            selectedTabIndex = selected,
            containerColor   = Color.Black,
            contentColor     = Color(0xFF00FF41),
            edgePadding      = 8.dp
        ) {
            tabs.forEachIndexed { index, label ->
                Tab(
                    selected               = index == selected,
                    onClick                = { selected = index },
                    selectedContentColor   = Color(0xFF00FF41),
                    unselectedContentColor = Color(0xFFAAAAAA),
                    text = {
                        Text(
                            text       = label,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = if (index == selected) FontWeight.Bold else FontWeight.Normal,
                            fontSize   = 12.sp,
                            maxLines   = 1
                        )
                    }
                )
            }
        }
        key(selected) {
            LazyColumn(
                modifier       = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 24.dp)
            ) {
                content(selected)
            }
        }
    }
}
