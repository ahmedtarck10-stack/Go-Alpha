package com.example.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.ui.theme.CairoFontFamily
import kotlin.math.abs

@Composable
fun WelcomeJourneyScreen(
    appLanguage: AppLanguage,
    onToggleLanguage: () -> Unit,
    onStartJourney: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isArabic = appLanguage == AppLanguage.ARABIC
    val startLabel = if (isArabic) "ابدأ الرحلة!" else "Start Journey!"
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    0.0f to Color(0xFF240D2A),
                    0.5f to Color(0xFF260E2C),
                    1.0f to Color(0xFF29102E)
                )
            )
            .testTag("opening_logo_splash")
    ) {
        BoxWithConstraints(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            val posterAspect = 1080f / 2340f
            val containerAspect = if (maxHeight.value > 0f) maxWidth.value / maxHeight.value else posterAspect
            // Fill edge-to-edge on standard portrait phones (18:9 .. 21.5:9) with zero gap;
            // keep exact aspect ratio on tablets/landscape seamlessly blended into the matched backdrop.
            val fillFullScreen = abs(containerAspect - posterAspect) <= 0.055f
            val displayWidth = if (fillFullScreen) {
                maxWidth
            } else if (containerAspect > posterAspect) {
                maxHeight * posterAspect
            } else {
                maxWidth
            }
            val displayHeight = if (fillFullScreen) {
                maxHeight
            } else {
                displayWidth / posterAspect
            }

            Box(
                modifier = Modifier.size(width = displayWidth, height = displayHeight)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_1049),
                    contentDescription = if (isArabic) "شاشة ترحيب جو ألفا" else "Go Alpha Welcome Screen",
                    modifier = Modifier
                        .fillMaxSize()
                        .testTag("welcome_poster_image"),
                    contentScale = ContentScale.FillBounds
                )

                // Exact coordinates of the golden "ابدأ الرحلة!" button inside img_1049 (1080x2340)
                val pillTopOffset = displayHeight * 0.802f
                val pillHeight = (displayHeight * 0.062f).coerceAtLeast(48.dp)

                val buttonModifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(y = pillTopOffset)
                    .fillMaxWidth(0.62f)
                    .height(pillHeight)
                    .heightIn(min = 48.dp)
                    .clip(RoundedCornerShape(50))

                if (isArabic) {
                    // Use the artwork's native "ابدأ الرحلة!" gold pill directly with an aligned interactive ripple hitbox
                    Box(
                        modifier = buttonModifier
                            .clickable(
                                interactionSource = interactionSource,
                                indication = ripple(color = Color(0x77FFF8E1)),
                                role = Role.Button,
                                onClickLabel = startLabel,
                                onClick = onStartJourney
                            )
                            .semantics {
                                contentDescription = startLabel
                            }
                            .testTag("start_journey_button")
                    )
                } else {
                    // English mode: seamlessly render matching gold pill with English CTA over the button region
                    Box(
                        modifier = buttonModifier
                            .shadow(
                                elevation = 12.dp,
                                shape = RoundedCornerShape(50),
                                ambientColor = Color(0x88F6C453),
                                spotColor = Color(0x88F6C453)
                            )
                            .background(
                                Brush.horizontalGradient(
                                    colors = listOf(
                                        Color(0xFFFDE291),
                                        Color(0xFFE7A92D),
                                        Color(0xFFCA8718)
                                    )
                                )
                            )
                            .border(1.5.dp, Color(0xFFFFF3C4), RoundedCornerShape(50))
                            .clickable(
                                interactionSource = interactionSource,
                                indication = ripple(color = Color(0xFFFFF8E1)),
                                role = Role.Button,
                                onClickLabel = startLabel,
                                onClick = onStartJourney
                            )
                            .padding(horizontal = 16.dp)
                            .semantics {
                                contentDescription = startLabel
                            }
                            .testTag("start_journey_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = startLabel,
                            fontFamily = CairoFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 19.sp,
                            color = Color(0xFF2B0C45)
                        )
                    }
                }
            }
        }

        // Discreet language toggle at top corner respecting camera notch safe area
        Row(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp)
                .heightIn(min = 48.dp)
                .clip(RoundedCornerShape(50))
                .background(Color(0x661A0B2E))
                .border(1.dp, Color(0x99F6C453), RoundedCornerShape(50))
                .clickable(onClick = onToggleLanguage)
                .padding(horizontal = 14.dp, vertical = 8.dp)
                .testTag("splash_language_toggle"),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Language,
                contentDescription = if (isArabic) "تبديل اللغة" else "Switch Language",
                tint = Color(0xFFF6C453),
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = if (isArabic) "EN" else "عربي",
                fontFamily = CairoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = Color(0xFFFFE599)
            )
        }
    }
}
