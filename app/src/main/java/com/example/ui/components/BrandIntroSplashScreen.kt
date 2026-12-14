package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.example.R
import com.example.data.model.AppLanguage
import kotlinx.coroutines.delay

/**
 * Full-bleed opening splash screen displaying the Go Alpha & Developed by Ahmed Tarck artwork
 * seamlessly edge-to-edge across every phone and tablet aspect ratio with zero seam or letterbox gap.
 */
@Composable
fun BrandIntroSplashScreen(
    appLanguage: AppLanguage,
    onFinished: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isArabic = appLanguage == AppLanguage.ARABIC
    var revealStarted by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        revealStarted = true
        delay(2000L)
        onFinished()
    }

    val contentAlpha by animateFloatAsState(
        targetValue = if (revealStarted) 1f else 0f,
        animationSpec = tween(durationMillis = 360, easing = FastOutSlowInEasing),
        label = "brandSplashAlpha"
    )

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onFinished
            )
            .semantics {
                contentDescription = if (isArabic) {
                    "شاشة شعار جو ألفا - تطوير أحمد طارق"
                } else {
                    "Go Alpha Splash Screen - Developed by Ahmed Tarck"
                }
            }
            .testTag("brand_intro_splash"),
        contentAlignment = Alignment.Center
    ) {
        // Exact source dimensions of splash_brand_intro.jpg (590x1280) with purple->black split at 48.5%
        val splashAspect = 590f / 1280f
        val containerAspect = if (maxHeight.value > 0f) maxWidth.value / maxHeight.value else splashAspect
        val fittedWidth = if (containerAspect > splashAspect) maxHeight * splashAspect else maxWidth
        val fittedHeight = fittedWidth / splashAspect
        val topInset = (maxHeight - fittedHeight) / 2f
        val splitY = (topInset + fittedHeight * 0.485f).coerceIn(maxHeight * 0.1f, maxHeight * 0.9f)

        // Seamless edge-to-edge two-tone backdrop mathematically locked to the image's exact split row
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(splitY)
                    .background(Color(0xFF280140))
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color(0xFF000000))
            )
        }

        Image(
            painter = painterResource(id = R.drawable.splash_brand_intro),
            contentDescription = if (isArabic) {
                "شعار جو ألفا - تطوير أحمد طارق"
            } else {
                "Go Alpha - Developed by Ahmed Tarck"
            },
            modifier = Modifier
                .size(width = fittedWidth, height = fittedHeight)
                .alpha(contentAlpha)
                .testTag("brand_intro_logo"),
            contentScale = ContentScale.FillBounds
        )
    }
}
