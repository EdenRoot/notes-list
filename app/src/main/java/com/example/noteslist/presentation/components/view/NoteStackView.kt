package com.example.noteslist.presentation.components.view

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.animation.PathInterpolator
import android.widget.TextView
import androidx.core.animation.addListener
import androidx.core.graphics.toColorInt
import com.example.noteslist.R
import com.example.noteslist.domain.model.Note
import com.example.noteslist.presentation.recycler.utils.timestampToMillis
import kotlin.math.max
import kotlin.math.min
import androidx.core.content.withStyledAttributes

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

    private val itemSpacing = dp(8)
    private var expanded = false

    private val timestamps = mutableMapOf<View, Long>()

    private val customInterpolator = PathInterpolator(0.4f, 0.1f, 0.2f, 1f)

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
            context.withStyledAttributes(it, R.styleable.NoteStackView) {
                stackSpacing =
                    getDimensionPixelSize(R.styleable.NoteStackView_stackSpacing, stackSpacing)
                stackMaxVisible = getInt(R.styleable.NoteStackView_stackMaxVisible, stackMaxVisible)
            }
        }

        addView(collapseButton)

        setOnClickListener {
            if (!expanded) {
                expandWithAnimation()
            }
        }
    }

    fun addNote(view: View, timestamp: Long) {
        timestamps[view] = timestamp
        addView(view, childCount - 1)
        sortChildren()
    }

    fun setNotes(notes: List<Note>) {
        val realChildren = childrenNotes()

        if (realChildren.size == notes.size) {
            realChildren.forEachIndexed { i, view ->
                (view as? NoteCardView)?.setNote(notes[i])
                timestamps[view] = notes[i].timestampToMillis()
            }
            sortChildren()
            requestLayout()
            return
        }
        realChildren.forEach { removeView(it) }
        timestamps.clear()

        notes.forEach { note ->
            val noteView = NoteCardView(context).apply { setNote(note) }
            val timeInMillis = note.timestampToMillis()
            addNote(noteView, timeInMillis)
        }
        requestLayout()
    }

    fun setStackSettings(stackSpacingDp: Int, stackMaxVisible: Int) {
        stackSpacing = dp(stackSpacingDp)
        this.stackMaxVisible = stackMaxVisible
        requestLayout()
        invalidate()
    }

    private fun calculateDuration(n: Int): Long {
        val baseDuration = 200L
        val step = 40L
        val maxDuration = 800L
        return min(maxDuration, baseDuration + n * step)
    }

    private fun expandWithAnimation() {
        expanded = true
        val notes = childrenNotes()
        val n = notes.size
        if (n == 0) return

        requestLayout()

        post {
            val totalDuration = calculateDuration(n)
            val animatorSet = AnimatorSet()
            val animators = mutableListOf<android.animation.Animator>()

            val startY = paddingTop.toFloat()

            notes.reversed().forEachIndexed { i, view ->

                val targetY = view.top.toFloat()
                val initialOffset = startY - targetY
                view.translationY = initialOffset

                val anim = ObjectAnimator.ofFloat(view, "translationY", initialOffset, 0f).apply {
                    duration = totalDuration
                    startDelay = i * 20L
                    interpolator = customInterpolator
                }
                animators.add(anim)
            }

            animatorSet.playTogether(animators)
            animatorSet.addListener(onEnd = {
                showCollapseButtonWithAnimation()
            })
            animatorSet.start()
        }
    }

    private fun showCollapseButtonWithAnimation() {
        collapseButton.apply {
            alpha = 0f
            scaleX = 0.7f
            scaleY = 0.7f
            visibility = VISIBLE

            animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setStartDelay(100L)
                .setDuration(200L)
                .setInterpolator(customInterpolator)
                .start()
        }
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
            var cardsHeight = 0
            realChildren.forEach {
                measureChild(
                    it,
                    childWidthSpec,
                    MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
                )
                cardsHeight += it.measuredHeight + itemSpacing
            }
            measureChild(
                collapseButton,
                childWidthSpec,
                MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED)
            )
            totalHeight += cardsHeight + collapseButton.measuredHeight + paddingBottom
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