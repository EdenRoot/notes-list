package com.example.noteslist.presentation.recycler

import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.noteslist.domain.model.Note
import com.example.noteslist.presentation.components.view.NoteCardView

class ImportantNoteDelegate(
    private val onNoteReadChanged: (Note) -> Unit,
    private val onNoteClick: (Int) -> Unit
) : AdapterDelegate<ListItem, ImportantNoteDelegate.ImportantNoteViewHolder>() {

    override fun isForViewType(item: ListItem): Boolean = item is ListItem.ImportantNoteItem

    override fun onCreateViewHolder(parent: ViewGroup): ImportantNoteViewHolder {
        val noteView = NoteCardView(parent.context).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }
        return ImportantNoteViewHolder(noteView, onNoteReadChanged, onNoteClick)
    }

    override fun onBindViewHolder(
        holder: ImportantNoteViewHolder,
        item: ListItem,
        payloads: List<Any>
    ) {
        holder.bind((item as ListItem.ImportantNoteItem).note)
    }

    class ImportantNoteViewHolder(
        val itemView: NoteCardView,
        onNoteReadStatus: (Note) -> Unit,
        onNoteClick: (Int) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {
        private var currentNote: Note? = null

        init {
            itemView.setOnClickListener {
                currentNote?.let { note ->
                    onNoteClick(note.id)
                }
            }

            itemView.setOnLongClickListener {
                currentNote?.let { note ->
                    onNoteReadStatus(note)
                }
                true
            }
        }

        fun bind(note: Note) {
            currentNote = note
            itemView.setNote(note)
        }
    }
}