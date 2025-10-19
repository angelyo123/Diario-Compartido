package com.diariocompartido.util

import android.text.SpannableStringBuilder
import android.widget.TextView
import androidx.core.text.bold

fun TextView.setAuthorComment(author: String, text: String) {
    this.text = SpannableStringBuilder()
        .bold { append(author) }
        .append(" ")
        .append(text)
}
