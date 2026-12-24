package com.shounak.localmeshai.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.snap
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.shounak.localmeshai.ui.theme.Typography
import kotlin.math.cos
import kotlin.math.sin

private enum class WavePreviewState(val title: String, val detail: String, val accent: Color) {
    IDLE("آماده‌به‌کار", "منتظر فرمان شما هستم", Color(0xFF35D8C8)),
    LISTENING("در حال شنیدن", "ورودی میکروفون در این پیش‌نمایش شبیه‌سازی نمی‌شود", Color(0xFF35D8C8)),
    THINKING("در حال پردازش", "در حال آماده‌سازی پاسخ", Color(0xFF579DFF)),
    SPEAKING("در حال پاسخ‌گویی", "نمایش حالت خروجی صوتی", Color(0xFF43D6E8)),
    INTERRUPTED("مکالمه متوقف شد", "آماده دریافت گفتار جدید", Color(0xFFFFBD66)),
    ERROR("نیازمند بررسی", "وضعیت خطا در طراحی رابط", Color(0xFFFF7785))
}

private val WavePreviewColors = darkColorScheme(
    primary = Color(0xFF35D8C8),
    onPrimary = Color(0xFF002B29),
    secondary = Color(0xFF579DFF),
    onSecondary = Color(0xFF061C38),
    background = Color(0xFF080D13),
    onBackground = Color(0xFFEAF4F6),
    surface = Color(0xFF111B25),
    onSurface = Color(0xFFEAF4F6),
    surfaceVariant = Color(0xFF1A2935),
    onSurfaceVariant = Color(0xFFB4C5CE),
    outline = Color(0xFF38505D)
)

/**
 * Isolated visual prototype for the HooshMan design review.
 * State controls are deliberately manual; no microphone or model state is fabricated.
 */
@Composable
fun WaveCorePreviewScreen(onExit: () -> Unit) {
    var selectedName by rememberSaveable { mutableStateOf(WavePreviewState.IDLE.name) }
    val selectedState = WavePreviewState.valueOf(selectedName)
    val reduceMotion = com.shounak.localmeshai.features.LocalWorkspaceVisuals.current.reduceMotion
    val pulse by animateFloatAsState(
        targetValue = when (selectedState) {
            WavePreviewState.LISTENING, WavePreviewState.SPEAKING -> 1.06f
            WavePreviewState.THINKING -> 1.035f
            else -> 1f
        },
        animationSpec = if (reduceMotion) snap() else tween(durationMillis = 420),
        label = "wave_preview_state_pulse"
    )

    MaterialTheme(colorScheme = WavePreviewColors, typography = Typography) {
        androidx.compose.runtime.CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(WavePreviewColors.background)
                    .padding(horizontal = 20.dp, vertical = 14.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(horizontalAlignment = Alignment.Start) {
                        Text("هوش من", color = Color(0xFF35D8C8), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        Text("آزمایش رابط کاربری", color = Color(0xFF91A8B5), fontSize = 11.sp)
                    }
                    TextButton(onClick = onExit) {
                        Text("بازگشت به گفتگو", color = Color(0xFF8DDDD7))
                    }
                }

                Spacer(Modifier.height(18.dp))
                Text(
                    text = "همراه هوشمند، ساده و زنده",
                    color = Color(0xFFEAF4F6),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(5.dp))
                Text(
                    text = "پیش‌نمایش تم Wave Core • Dark Neural",
                    color = Color(0xFF9CB0BA),
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .size(252.dp)
                        .graphicsLayer { scaleX = pulse; scaleY = pulse },
                    contentAlignment = Alignment.Center
                ) {
                    WaveCoreArtwork(accent = selectedState.accent)
                    Surface(
                        modifier = Modifier.size(112.dp),
                        shape = CircleShape,
                        color = Color(0xFF122631),
                        border = BorderStroke(1.dp, selectedState.accent.copy(alpha = 0.65f)),
                        shadowElevation = 18.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.radialGradient(
                                            listOf(selectedState.accent.copy(alpha = 0.42f), Color(0xFF10202A))
                                        )
                                    )
                            )
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFFE7FFFF))
                            )
                        }
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = Color(0xFF111B25),
                    border = BorderStroke(1.dp, selectedState.accent.copy(alpha = 0.28f))
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 15.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(selectedState.title, color = selectedState.accent, fontSize = 19.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(selectedState.detail, color = Color(0xFFB4C5CE), fontSize = 12.sp)
                    }
                }

                Spacer(Modifier.height(16.dp))
                Text("تغییر وضعیت برای بررسی طراحی", color = Color(0xFFEAF4F6), fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    WavePreviewState.values().forEach { state ->
                        FilterChip(
                            selected = selectedState == state,
                            onClick = { selectedName = state.name },
                            label = { Text(state.title, maxLines = 1) }
                        )
                    }
                }

                Spacer(Modifier.height(14.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF111B25))
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text("وضعیت نمونه", color = Color(0xFFEAF4F6), fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(9.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Surface(Modifier.size(8.dp), shape = CircleShape, color = selectedState.accent) {}
                            Spacer(Modifier.width(8.dp))
                            Text("رابط نمایشی • بدون اتصال به میکروفون", color = Color(0xFFB4C5CE), fontSize = 12.sp)
                        }
                        Spacer(Modifier.height(7.dp))
                        Text("هویت فعلی برنامه و قابلیت‌های اصلی هوش من در این آزمایش تغییر نمی‌کنند.", color = Color(0xFF8FA5B1), fontSize = 12.sp)
                    }
                }

                Spacer(Modifier.height(14.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = Color(0xFF14232D),
                    border = BorderStroke(1.dp, Color(0xFF2C4855))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("پیام خود را بنویسید…", color = Color(0xFF8FA5B1), modifier = Modifier.weight(1f), fontSize = 13.sp)
                        Surface(shape = CircleShape, color = Color(0xFF35D8C8)) {
                            Text("↑", color = Color(0xFF002B29), modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp), fontWeight = FontWeight.Bold)
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text("این صفحه فقط پیش‌نمایش طراحی است؛ کنترل‌های آن فرمان واقعی اجرا نمی‌کنند.", color = Color(0xFF728994), fontSize = 10.sp)
            }
        }
    }
}

@Composable
private fun WaveCoreArtwork(accent: Color) {
    Canvas(Modifier.fillMaxSize()) {
        val c = Offset(size.width / 2f, size.height / 2f)
        val radius = size.minDimension * 0.34f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(accent.copy(alpha = 0.18f), accent.copy(alpha = 0.04f), Color.Transparent),
                center = c,
                radius = radius * 2.05f
            ),
            radius = radius * 2.05f,
            center = c
        )
        drawCircle(color = accent.copy(alpha = 0.12f), radius = radius * 1.55f, center = c, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.dp.toPx()))
        drawCircle(color = accent.copy(alpha = 0.25f), radius = radius * 1.30f, center = c, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.dp.toPx()))
        for (index in 0 until 56) {
            val angle = (index / 56f) * (Math.PI.toFloat() * 2f)
            val variation = 0.42f + ((index * 17) % 13) / 22f
            val inner = radius * 1.42f
            val outer = inner + radius * (0.08f + variation * 0.22f)
            drawLine(
                color = accent.copy(alpha = 0.32f + variation * 0.38f),
                start = Offset(c.x + cos(angle) * inner, c.y + sin(angle) * inner),
                end = Offset(c.x + cos(angle) * outer, c.y + sin(angle) * outer),
                strokeWidth = 2.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }
}
