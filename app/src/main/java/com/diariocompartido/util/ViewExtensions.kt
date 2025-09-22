package com.diariocompartido.util

import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import com.diariocompartido.R

fun LinearLayout.applyBubbleStyle(isMine: Boolean) {
    val params = layoutParams as ViewGroup.MarginLayoutParams
    if (isMine) {
        setBackgroundResource(R.drawable.bg_comment_right)
        params.marginEnd = 16
        params.marginStart = 64
        (layoutParams as LinearLayout.LayoutParams).gravity = Gravity.END
    } else {
        setBackgroundResource(R.drawable.bg_comment_left)
        params.marginStart = 16
        params.marginEnd = 64
        (layoutParams as LinearLayout.LayoutParams).gravity = Gravity.START
    }
    layoutParams = params
}