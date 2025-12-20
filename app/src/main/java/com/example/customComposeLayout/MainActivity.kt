package com.example.customComposeLayout

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.customComposeLayout.ui.theme.TooltipTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TooltipTheme {

                FlowRow() {
                    repeat(50) {
                        Box(
                            modifier = Modifier
                                .width(Random.nextInt(50, 200).dp)
                                .height(Random.nextInt(50, 100).dp)
                                .background(Color(Random.nextLong(0xFFFFFFFF)))
                        )
                    }
                }

            }
        }
    }
}

@Composable
fun FlowRow(modifier: Modifier = Modifier.background(Color.Yellow), content: @Composable () -> Unit = {}) {

    Layout(modifier = modifier, measurePolicy = { measurables, constraints ->
        val placeables = measurables.map {
            it.measure(constraints)
        }
        layout(width = constraints.maxWidth, height = constraints.maxHeight) {
            var xPosition = 0
            var yPosition = 0
            var rowHeight = 0

            placeables.forEach { placeable ->
                placeable.place(x = xPosition, y = yPosition)
                xPosition += placeable.width
                if (xPosition >= constraints.maxWidth) {
                    xPosition = 0
                    yPosition += rowHeight
                    rowHeight = maxOf(rowHeight, placeable.height)


                }

            }

        }


    }, content = content)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TooltipTheme {
        FlowRow()
    }
}




