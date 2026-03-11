package com.example.noteslist.presentation.recycler

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.example.noteslist.R
import java.time.format.DateTimeFormatter

class DateHeaderDelegate : AdapterDelegate<ListItem, DateHeaderDelegate.DateHeaderViewHolder>() {

    override fun isForViewType(item: ListItem): Boolean = item is ListItem.DateHeader

    override fun onCreateViewHolder(parent: ViewGroup): DateHeaderViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_date_header, parent, false)
        return DateHeaderViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: DateHeaderViewHolder,
        item: ListItem,
        payloads: List<Any>
    ) {
        holder.bind(item as ListItem.DateHeader)
    }

    class DateHeaderViewHolder(itemView: View) : ViewHolder(itemView) {
        private val tvDate: TextView = itemView.findViewById(R.id.tvDate)

        fun bind(header: ListItem.DateHeader) {
            val formatted = header.date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
            tvDate.text = formatted
        }
    }
}