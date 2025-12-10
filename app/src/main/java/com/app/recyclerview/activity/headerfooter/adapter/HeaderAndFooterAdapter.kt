package com.app.recyclerview.activity.headerfooter.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.recyclerview.R
import com.app.recyclerview.databinding.ItemHeaderAndFooterBinding
import com.app.recyclerview.entity.Status
import com.app.library.adapter4.BaseQuickAdapter

/**
 * https://github.com/CymChad/BaseRecyclerViewAdapterHelper
 */
class HeaderAndFooterAdapter(list: List<Status>) :
    BaseQuickAdapter<Status, HeaderAndFooterAdapter.VH>(list) {

    class VH(var binding: ItemHeaderAndFooterBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(context: Context, parent: ViewGroup, viewType: Int): VH {
        val binding =
            ItemHeaderAndFooterBinding.inflate(LayoutInflater.from(context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int, item: Status?) {
        when (holder.layoutPosition % 3) {
            0 -> holder.binding.iv.setImageResource(R.mipmap.animation_img1)
            1 -> holder.binding.iv.setImageResource(R.mipmap.animation_img2)
            2 -> holder.binding.iv.setImageResource(R.mipmap.animation_img3)
            else -> {}
        }
    }
}