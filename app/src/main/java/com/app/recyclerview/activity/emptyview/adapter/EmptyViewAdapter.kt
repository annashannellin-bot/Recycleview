package com.app.recyclerview.activity.emptyview.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.app.recyclerview.databinding.LayoutAnimationBinding
import com.app.recyclerview.entity.Status
import com.app.library.adapter4.BaseQuickAdapter

class EmptyViewAdapter : BaseQuickAdapter<Status, EmptyViewAdapter.VH>() {

    class VH(
        parent: ViewGroup,
        val binding: LayoutAnimationBinding = LayoutAnimationBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        ),
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(context: Context, parent: ViewGroup, viewType: Int): VH {
        return VH(parent)
    }

    override fun onBindViewHolder(holder: VH, position: Int, item: Status?) {
        if (item == null) return
        holder.binding.img.setImageResource(item.userAvatar)
        holder.binding.tweetName.text = item.userName
        holder.binding.tweetText.text = "O ever youthful,O ever weeping"
    }

}