package com.example.noteslist.presentation.components

import android.content.Context
import android.transition.TransitionManager
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.graphics.toColorInt
import com.example.noteslist.R
import com.example.noteslist.domain.model.Note
import com.example.noteslist.presentation.recycler.utils.timestampToMillis
import kotlin.math.max
import kotlin.math.min

class NoteStackView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : ViewGroup(context, attrs, defStyleAttr) {
    private val density = resources.displayMetrics.density
    private fun dp(value: Int): Int = (value * density).toInt()
    private var stackSpacing = 0
    private var stackMaxVisible = 3

    private val widthStep = dp(24)

    private var expanded = false

    private val timestamps = mutableMapOf<View, Long>()

    private val collapseButton = TextView(context).apply {
        text = "<< Свернуть"
        textSize = 14f
        setPadding(dp(12), dp(8), dp(12), dp(8))
        setTextColor("#5D5D5D".toColorInt())
        setOnClickListener {
            expanded = false
            requestLayout()
        }
        visibility = GONE
    }

    init {
        stackSpacing = dp(40)

        attrs?.let {
            val a = context.obtainStyledAttributes(it, R.styleable.NoteStackView)
            stackSpacing =
                a.getDimensionPixelSize(R.styleable.NoteStackView_stackSpacing, stackSpacing)
            stackMaxVisible = a.getInt(R.styleable.NoteStackView_stackMaxVisible, stackMaxVisible)
            a.recycle()
        }

        addView(collapseButton)

        setOnClickListener {
            if (!expanded) {
                TransitionManager.beginDelayedTransition(this)
                expanded = true
                requestLayout()
            }
        }
    }

    fun addNote(view: View, timestamp: Long) {
        timestamps[view] = timestamp
        addView(view, childCount - 1)
        sortChildren()
    }

    fun setNotes(notes: List<Note>, onNoteReadChanged: (Note) -> Unit) {
        val toRemove = mutableListOf<View>()
        for (i in 0 until childCount) {
            val child = getChildAt(i)
            if (child != collapseButton) {
                toRemove.add(child)
            }
        }
        toRemove.forEach { removeView(it) }
        timestamps.clear()

        notes.forEach { note ->
            val noteView = NoteCardView(context).apply {
                this.note = note
                callback = object : NoteCardView.OnNoteChangeListener {
                    override fun onReadChanged(view: NoteCardView, isRead: Boolean) {
                        view.note?.let { originalNote ->
                            val updatedNote = originalNote.copy(isRead = isRead)
                            view.note = updatedNote
                            onNoteReadChanged(updatedNote)
                        }
                    }
                }
            }
            val timeInMillis = note.timestampToMillis()
            addNote(noteView, timeInMillis)
        }
        requestLayout()
    }

    private fun sortChildren() {

        val notes = timestamps.keys.sortedBy { timestamps[it] }

        notes.forEach {
            bringChildToFront(it)
        }

        bringChildToFront(collapseButton)
    }

    override fun onInterceptTouchEvent(ev: MotionEvent): Boolean {
        return !expanded
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val parentWidth = MeasureSpec.getSize(widthMeasureSpec)
        val availableWidth = parentWidth - paddingLeft - paddingRight
        val childWidthSpec = MeasureSpec.makeMeasureSpec(availableWidth, MeasureSpec.EXACTLY)

        val realChildren = childrenNotes()
        var totalHeight = paddingTop + paddingBottom

        if (expanded) {
            realChildren.forEach {
                measureChild(
                    it,
                    childWidthSpec,
                    MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
                )
                totalHeight += it.measuredHeight + dp(8)
            }
            measureChild(
                collapseButton,
                childWidthSpec,
                MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
            )
            val cardsHeight = realChildren.sumOf { it.measuredHeight + dp(4) }
            totalHeight = paddingTop + cardsHeight + collapseButton.measuredHeight + paddingBottom
        } else {
            var maxChildHeight = 0
            realChildren.forEach {
                measureChild(
                    it,
                    childWidthSpec,
                    MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
                )
                maxChildHeight = max(maxChildHeight, it.measuredHeight)
            }
            val visibleCount = min(stackMaxVisible, realChildren.size)
            val stackOffset = if (visibleCount > 0) (visibleCount - 1) * stackSpacing else 0
            totalHeight += maxChildHeight + stackOffset
        }

        setMeasuredDimension(parentWidth, totalHeight)
    }

    override fun onLayout(changed: Boolean, l: Int, t: Int, r: Int, b: Int) {
        val realChildren = childrenNotes()
        if (realChildren.isEmpty()) return

        val parentWidth = width - paddingLeft - paddingRight
        val visibleCount =
            if (expanded) realChildren.size else min(stackMaxVisible, realChildren.size)
        val startIndex = max(0, realChildren.size - visibleCount)

        var currentTop = paddingTop

        for (i in realChildren.indices) {
            val child = realChildren[i]
            if (!expanded && i < startIndex) {
                child.layout(0, 0, 0, 0)
                continue
            }

            val indexInVisibleStack = i - startIndex
            val targetTop =
                if (expanded) currentTop else paddingTop + indexInVisibleStack * stackSpacing
            val childHeight = child.measuredHeight
            val childWidth =
                if (expanded) parentWidth else parentWidth - indexInVisibleStack * widthStep

            val right = paddingLeft + parentWidth
            val left = right - childWidth

            child.layout(left, targetTop, right, targetTop + childHeight)

            if (expanded) {
                currentTop = targetTop + childHeight + dp(4)
                child.isClickable = true
                child.isEnabled = true
            } else {
                child.isClickable = false
                child.isEnabled = false
            }
        }

        if (expanded) {
            collapseButton.visibility = VISIBLE
            val buttonTop = currentTop + dp(4)
            collapseButton.layout(
                paddingLeft + dp(20),
                buttonTop,
                paddingLeft + dp(20) + collapseButton.measuredWidth,
                buttonTop + collapseButton.measuredHeight
            )
        } else {
            collapseButton.visibility = GONE
        }
    }

    private fun childrenNotes(): List<View> {
        val list = mutableListOf<View>()

        for (i in 0 until childCount) {
            val v = getChildAt(i)
            if (v != collapseButton) list.add(v)
        }

        return list
    }
}