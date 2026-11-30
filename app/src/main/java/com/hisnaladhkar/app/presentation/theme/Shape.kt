package com.hisnaladhkar.app.presentation.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * زوايا أكثر استدارة من افتراضي Material3 — "أقواس ناعمة" على كل بطاقة/زر/حقل في التطبيق
 * تلقائياً عبر MaterialTheme، دون تعديل كل شاشة على حدة.
 */
val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(36.dp)
)
