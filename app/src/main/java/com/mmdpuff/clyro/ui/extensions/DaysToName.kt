package com.mmdpuff.clyro.ui.extensions

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
fun String.toDayName(): String {
    return LocalDate.parse(this).dayOfWeek.name
        .lowercase()
        .replaceFirstChar { it.uppercase() }
}
