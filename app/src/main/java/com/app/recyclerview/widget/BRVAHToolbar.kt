package com.app.recyclerview.widget

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.LinearLayout
import androidx.core.content.ContextCompat
import androidx.core.view.updatePadding
import com.app.recyclerview.R
import com.app.recyclerview.databinding.LayoutToolBarBinding

class BRVAHToolbar @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : LinearLayout(context, attrs, defStyleAttr) {

    private val binding = LayoutToolBarBinding.inflate(LayoutInflater.from(context), this)

    var title: String?
        get() = binding.tvTitle.text.toString()
        set(value) {
            binding.tvTitle.text = value
        }

    init {
        orientation = HORIZONTAL
        setBackgroundColor(ContextCompat.getColor(context, R.color.spinner_bg))
        elevation = context.dpF(10)

        updatePadding(top = context.dp(12), bottom = context.dp(12))
    }


    fun setOnBackListener(listener: OnClickListener) {
        binding.ivBack.setOnClickListener(listener)
    }

    private companion object {
        fun Context.dp(value: Int): Int {
            return (value * this.resources.displayMetrics.density + 0.5f).toInt()
        }

        fun Context.dpF(value: Int): Float {
            return value * this.resources.displayMetrics.density + 0.5f
        }
    }

}