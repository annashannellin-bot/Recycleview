package com.app.recyclerview.activity.dragswipe.adapter

import android.content.Context
import android.view.ViewGroup
import com.app.recyclerview.R
import com.app.recyclerview.activity.differ.adapter.DiffEntityCallback
import com.app.recyclerview.entity.DiffEntity
import com.app.library.adapter4.BaseQuickAdapter
import com.app.library.adapter4.viewholder.QuickViewHolder

/**
 * Create adapter
 */
class DiffDragAndSwipeAdapter :
    BaseQuickAdapter<DiffEntity, QuickViewHolder>(DiffEntityCallback()) {

    override fun onCreateViewHolder(
        context: Context, parent: ViewGroup, viewType: Int
    ): QuickViewHolder {
        return QuickViewHolder(R.layout.layout_animation, parent)
    }

    override fun onBindViewHolder(
        holder: QuickViewHolder, position: Int, item: DiffEntity?
    ) {
        if (item == null) return

        holder.setText(R.id.tweetName, item.title)
            .setText(R.id.tweetText, item.content)
            .setText(R.id.tweetDate, item.date)
    }
}