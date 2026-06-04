packag com.hadiyarajesh.composetemplate
package com.hadiyarajesh.composetemplate

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

enum class IslandState { IDLE, COMPACT, EXPANDED }

@Composable
fun DynamicIslandView(
    state: IslandState,
        offsetY: Float,
            widthModifier: Float,
                onClick: () -> Unit
                ) {
                    val width by animateDpAsState(
                            targetValue = when (state) {
                                        IslandState.IDLE -> 150.dp
                                                    IslandState.COMPACT -> (200 * widthModifier).dp
                                                                IslandState.EXPANDED -> 320.dp
                                                                        }, animationSpec = tween(300), label = ""
                                                                            )

                                                                                val height by animateDpAsState(
                                                                                        targetValue = when (state) {
                                                                                                    IslandState.IDLE -> 30.dp
                                                                                                                IslandState.COMPACT -> 42.dp
                                                                                                                            IslandState.EXPANDED -> 120.dp
                                                                                                                                    }, animationSpec = tween(300), label = ""
                                                                                                                                        )

                                                                                                                                            Box(
                                                                                                                                                    modifier = Modifier
                                                                                                                                                                .offset(y = offsetY.dp)
                                                                                                                                                                            .width(width)
                                                                                                                                                                                        .height(height)
                                                                                                                                                                                                    .background(Color.Black, RoundedCornerShape(24.dp))
                                                                                                                                                                                                                .clickable { onClick() },
                                                                                                                                                                                                                        contentAlignment = Alignment.Center
                                                                                                                                                                                                                            ) {
                                                                                                                                                                                                                                    when (state) {
                                                                                                                                                                                                                                                IslandState.IDLE -> {}
                                                                                                                                                                                                                                                            IslandState.COMPACT -> {
                                                                                                                                                                                                                                                                            Text("New Notification", color = Color.White)
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                    IslandState.EXPANDED -> {
                                                                                                                                                                                                                                                                                                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                                                                                                                                                                                                                                                                                                        Text("Media Controls", color = Color.White)
                                                                                                                                                                                                                                                                                                                                                            Row(modifier = Modifier.padding(top = 8.dp)) {
                                                                                                                                                                                                                                                                                                                                                                                    Text("⏮  ", color = Color.White)
                                                                                                                                                                                                                                                                                                                                                                                                            Text("⏸  ", color = Color.White)
                                                                                                                                                                                                                                                                                                                                                                                                                                    Text("⏭", color = Color.White)
                                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                