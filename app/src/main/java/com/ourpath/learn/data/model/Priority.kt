package com.ourpath.learn.data.model

import androidx.compose.ui.graphics.Color
import com.ourpath.learn.ui.theme.HighPriority
import com.ourpath.learn.ui.theme.LowPriority
import com.ourpath.learn.ui.theme.MediumPriority
import com.ourpath.learn.ui.theme.NonPriority

enum class Priority(val color: Color) {
    LOW(LowPriority),
    MEDIUM(MediumPriority),
    HIGH(HighPriority),
    NONE(NonPriority)
}