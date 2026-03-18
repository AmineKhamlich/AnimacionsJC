package com.noel.animacionsjc

import android.R
import android.R.attr.bottom
import android.R.attr.end
import android.R.attr.label
import android.R.attr.radius
import android.R.attr.rotation
import android.R.attr.start
import android.R.attr.top
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.constraintlayout.compose.ConstraintSet
import androidx.constraintlayout.compose.ExperimentalMotionApi
import androidx.constraintlayout.compose.MotionLayout
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat
import com.noel.animacionsjc.ui.theme.AnimacionsJCTheme
import kotlinx.coroutines.NonDisposableHandle.parent
import kotlinx.coroutines.delay
import kotlin.io.path.Path

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AnimacionsJCTheme {
                AnimatedVisibilityExample()
            }
        }
    }
}


@Composable
fun AnimatedVisibilityExample() {
    var visible by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Button(onClick = { visible = !visible },
            modifier = Modifier.align(Alignment.Center)
        ) {
            Text(if (visible) "Hide" else "Show")
        }

        AnimatedVisibility(visible,
            modifier = Modifier.align(Alignment.BottomCenter)
                .fillMaxWidth()
                .fillMaxHeight(0.4f)
        ) {
            //GraphicsLayerExample()
            MotionLayoutExample()
        }

    }
}

@Composable
fun GraphicsLayerExample(modifier: Modifier = Modifier) {
    var rotation by remember { mutableFloatStateOf(0f) }

    val infiniteTransition = rememberInfiniteTransition()
    val animatedColor by infiniteTransition.animateColor(
        initialValue = Color.White,
        targetValue = Color.Black,
        animationSpec = infiniteRepeatable(
            tween(2000),
            RepeatMode.Reverse
        )
    )
    LaunchedEffect(Unit) {
        while (true) {
            delay(16)
            rotation += 2f
        }
    }

    Box(
        modifier = modifier
            .size(100.dp)
            .clip(CircleShape)
            .graphicsLayer(rotationZ = rotation)
            .background(animatedColor),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Amine Khamlich",
            textAlign = TextAlign.Center,
            color = Color.Green
        )
    }
}

@OptIn(ExperimentalMotionApi::class)
@Composable
fun MotionLayoutExample() {
    val motorTranslacio = rememberInfiniteTransition(label = "moviment")

    val progress by motorTranslacio.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "progres_horitzontal"
    )

    MotionLayout(
        start = ConstraintSet {
            val circle = createRefFor("circle")
            constrain(circle) {
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
                start.linkTo(parent.start)
            }
        },
        end = ConstraintSet {
            val circle = createRefFor("circle")
            constrain(circle) {
                top.linkTo(parent.top)
                bottom.linkTo(parent.bottom)
                end.linkTo(parent.end)
            }
        },
        progress = progress,
        modifier = Modifier.fillMaxSize()
    ) {
        GraphicsLayerExample(modifier = Modifier.layoutId("circle"))
    }
}

