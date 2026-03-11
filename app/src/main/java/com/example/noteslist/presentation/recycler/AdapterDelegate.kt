package com.example.noteslist.presentation.recycler

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView.ViewHolder


abstract class AdapterDelegate<T, VH : ViewHolder> {
    abstract fun isForViewType(item: T): Boolean
    abstract fun onCreateViewHolder(parent: ViewGroup): VH
    abstract fun onBindViewHolder(holder: VH, item: T, payloads: List<Any>)
}