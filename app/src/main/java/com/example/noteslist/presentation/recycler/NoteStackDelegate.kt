package com.example.noteslist.presentation.recycler

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.domain.model.Note
import com.example.noteslist.presentation.components.view.NoteCardView
import com.example.noteslist.presentation.components.view.NoteStackView

class NoteStackDelegate(
    private val onNoteReadChanged: (Note) -> Unit,
    private val onNoteClick: (Int) -> Unit,
    private val stackSpacingProvider: () -> Int,
    private val stackMaxVisibleProvider: () -> Int
) : AdapterDelegate<ListItem, NoteStackDelegate.NoteStackViewHolder>() {

    override fun isForViewType(item: ListItem): Boolean = item is ListItem.NormalNoteStackItem

    override fun onCreateViewHolder(parent: ViewGroup): NoteStackViewHolder {
        val stackView = NoteStackView(parent.context).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }
        return NoteStackViewHolder(stackView)
    }

    override fun onBindViewHolder(
        holder: NoteStackViewHolder,
        item: ListItem,
        payloads: List<Any>
    ) {
        holder.itemView.setStackSettings(
            stackSpacingDp = stackSpacingProvider(),
            stackMaxVisible = stackMaxVisibleProvider()
        )
        holder.bind((item as ListItem.NormalNoteStackItem).notes, onNoteReadChanged, onNoteClick)
    }

    class NoteStackViewHolder(val itemView: NoteStackView) : RecyclerView.ViewHolder(itemView) {
        fun bind(notes: List<Note>, onNoteReadStatus: (Note) -> Unit, onNoteClick: (Int) -> Unit) {
            itemView.setNotes(notes)

            for (i in 0 until itemView.childCount) {
                val child = itemView.getChildAt(i) as? NoteCardView ?: continue
                val note = notes.getOrNull(i) ?: continue

                child.setOnClickListener {
                    onNoteClick(note.id)
                }

                child.setOnLongClickListener {
                    onNoteReadStatus(note)
                    true
                }
            }
        }
    }
}