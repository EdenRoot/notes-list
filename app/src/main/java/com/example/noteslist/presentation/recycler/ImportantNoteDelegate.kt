package com.example.noteslist.presentation.recycler

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.domain.model.Note
import com.example.noteslist.presentation.components.NoteCardView

class ImportantNoteDelegate(
    private val onNoteReadChanged: (Note) -> Unit
) : AdapterDelegate<ListItem, ImportantNoteDelegate.ImportantNoteViewHolder>() {

    override fun isForViewType(item: ListItem): Boolean = item is ListItem.ImportantNoteItem

    override fun onCreateViewHolder(parent: ViewGroup): ImportantNoteViewHolder {
        val noteView = NoteCardView(parent.context).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }
        return ImportantNoteViewHolder(noteView)
    }

    override fun onBindViewHolder(
        holder: ImportantNoteViewHolder,
        item: ListItem,
        payloads: List<Any>
    ) {
        holder.bind((item as ListItem.ImportantNoteItem).note, onNoteReadChanged)
    }

    class ImportantNoteViewHolder(val itemView: NoteCardView) : RecyclerView.ViewHolder(itemView) {
        fun bind(note: Note, onNoteReadChanged: (Note) -> Unit) {
            itemView.note = note
            itemView.callback = object : NoteCardView.OnNoteChangeListener {
                override fun onReadChanged(view: NoteCardView, isRead: Boolean) {
                    view.note?.let { originalNote ->
                        val updatedNote = originalNote.copy(isRead = isRead)
                        view.note = updatedNote
                        onNoteReadChanged(updatedNote)
                    }
                }
            }
        }
    }
}