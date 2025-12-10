package com.app.recyclerview.activity.upfetch.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.recyclerview.R
import com.app.recyclerview.databinding.ItemHeaderAndFooterBinding
import com.app.recyclerview.entity.Movie
import com.app.library.adapter4.BaseQuickAdapter

/**
 * @author: limuyang
 * @date: 2019-12-06
 * @Description:
 */
class UpFetchAdapter : BaseQuickAdapter<Movie, UpFetchAdapter.VH>() {
    class VH(
        parent: ViewGroup,
        val viewBinding: ItemHeaderAndFooterBinding = ItemHeaderAndFooterBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
    ) : RecyclerView.ViewHolder(viewBinding.root)

    override fun onCreateViewHolder(context: Context, parent: ViewGroup, viewType: Int): VH {
        return VH(parent)
    }

    override fun onBindViewHolder(holder: VH, position: Int, item: Movie?) {
        when (holder.layoutPosition % 3) {
            0 -> holder.viewBinding.iv.setImageResource(R.mipmap.animation_img1)
            1 -> holder.viewBinding.iv.setImageResource(R.mipmap.animation_img2)
            2 -> holder.viewBinding.iv.setImageResource(R.mipmap.animation_img3)
            else -> {}
        }
    }
}