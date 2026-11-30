package com.hisnaladhkar.app.presentation.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.hisnaladhkar.app.R

/** خط واجهة عربي حديث وواضح (مرحلة ٠ من هوية "زمردي + ذهبي + عاجي"). */
val Tajawal = FontFamily(
    Font(R.font.tajawal_light, FontWeight.Light),
    Font(R.font.tajawal_regular, FontWeight.Normal),
    Font(R.font.tajawal_medium, FontWeight.Medium),
    Font(R.font.tajawal_bold, FontWeight.Bold)
)

/**
 * خط عثماني يحافظ على التشكيل الكامل وعلامات الوقف — محجوز لوحدة قراءة القرآن
 * (المرحلة ١ القادمة)، غير مُستخدم في Typography العامة لأنه مصمَّم لنص القرآن
 * تحديداً لا لواجهة التطبيق.
 */
val AmiriQuran = FontFamily(
    Font(R.font.amiri_quran_regular, FontWeight.Normal)
)

private val base = Typography()

val AppTypography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = Tajawal),
    displayMedium = base.displayMedium.copy(fontFamily = Tajawal),
    displaySmall = base.displaySmall.copy(fontFamily = Tajawal),
    headlineLarge = base.headlineLarge.copy(fontFamily = Tajawal),
    headlineMedium = base.headlineMedium.copy(fontFamily = Tajawal),
    headlineSmall = base.headlineSmall.copy(fontFamily = Tajawal),
    titleLarge = base.titleLarge.copy(fontFamily = Tajawal, fontWeight = FontWeight.Bold, fontSize = 24.sp, lineHeight = 32.sp),
    titleMedium = base.titleMedium.copy(fontFamily = Tajawal, fontWeight = FontWeight.Medium),
    titleSmall = base.titleSmall.copy(fontFamily = Tajawal, fontWeight = FontWeight.Medium),
    bodyLarge = base.bodyLarge.copy(fontFamily = Tajawal, fontSize = 20.sp, lineHeight = 32.sp),
    bodyMedium = base.bodyMedium.copy(fontFamily = Tajawal),
    bodySmall = base.bodySmall.copy(fontFamily = Tajawal),
    labelLarge = base.labelLarge.copy(fontFamily = Tajawal, fontWeight = FontWeight.Medium),
    labelMedium = base.labelMedium.copy(fontFamily = Tajawal),
    labelSmall = base.labelSmall.copy(fontFamily = Tajawal)
)
