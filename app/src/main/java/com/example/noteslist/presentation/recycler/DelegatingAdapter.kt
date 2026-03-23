package com.example.noteslist.presentation.recycler

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder

class DelegatingAdapter(
    private val delegates: List<AdapterDelegate<ListItem, out ViewHolder>>
) : RecyclerView.Adapter<ViewHolder>() {

    private var items: List<ListItem> = emptyList()

    fun submitList(newItems: List<ListItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun getItemViewType(position: Int): Int {
        return delegates.indexOfFirst { it.isForViewType(items[position]) }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return delegates[viewType].onCreateViewHolder(parent)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val delegate = delegates[getItemViewType(position)]
        (delegate as AdapterDelegate<ListItem, ViewHolder>)
            .onBindViewHolder(holder, items[position], emptyList())
    }

    override fun getItemCount(): Int = items.size
}