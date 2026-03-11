package com.example.noteslist.presentation.components

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View
import androidx.core.graphics.toColorInt

class NoteCardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {
    companion object {
        private const val CARD_WIDTH = 600f
        private const val CARD_HEIGHT = 380f
        private const val DEFAULT_RADIUS = 24f
    }

    private val bgColor = "#6CB5FB".toColorInt()

    private var cornerRadius = 0f

    private val cardRect = RectF()

    private val bgPaint = Paint().apply {
        isAntiAlias = true
        style = Paint.Style.FILL
    }

    init {
        initConstants()
        initPaints()
    }

    private fun initConstants() {
        cornerRadius = DEFAULT_RADIUS
    }

    private fun initPaints() {
        bgPaint.style = Paint.Style.FILL
        bgPaint.color = bgColor
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val desiredWidth = CARD_WIDTH.toInt() + paddingLeft + paddingRight
        val desiredHeight = CARD_HEIGHT.toInt() + paddingTop + paddingBottom

        val width = resolveSize(desiredWidth, widthMeasureSpec)
        val height = resolveSize(desiredHeight, heightMeasureSpec)

        setMeasuredDimension(width, height)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        cardRect.set(
            paddingLeft.toFloat(),
            paddingTop.toFloat(),
            w.toFloat() - paddingRight,
            h.toFloat() - paddingBottom
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        drawCardBase(canvas)
    }

    private fun drawCardBase(canvas: Canvas) {
        bgPaint.color = bgColor
        canvas.drawRoundRect(cardRect, cornerRadius, cornerRadius, bgPaint)
    }
}
