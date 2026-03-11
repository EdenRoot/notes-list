package com.example.noteslist.presentation.components

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.drawable.Drawable
import android.text.TextPaint
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat
import androidx.core.graphics.toColorInt
import com.example.noteslist.R

class NoteCardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {
    companion object {
        private const val CARD_WIDTH = 750f
        private const val CARD_HEIGHT = 380f
        private const val DEFAULT_RADIUS = 24f
        private const val PADDING_INNER = 50f
    }

    private var title = "Заголовок"
    private var content =
        "Текст заметки, Текст заметки, Текст заметки, Текст заметки, Текст заметки"
    private var date = "01.01.2026"
    private var isImportant = true

    private val bgColor = "#FFFFFF".toColorInt()
    private val starIcon: Drawable? = ContextCompat.getDrawable(context, R.drawable.ic_star)
    private var cornerRadius = 0f

    private val cardRect = RectF()

    private val bgPaint = Paint().apply {
        isAntiAlias = true
        style = Paint.Style.FILL
    }

    private val titlePaint = TextPaint().apply {
        isAntiAlias = true
        color = Color.BLACK
        textSize = 46f
        isFakeBoldText = true
    }

    private val contentPaint = TextPaint().apply {
        isAntiAlias = true
        color = Color.BLACK
        textSize = 36f
    }

    private val datePaint = TextPaint().apply {
        isAntiAlias = true
        color = Color.GRAY
        textSize = 30f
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
        cardRect.set(0f, 0f, w.toFloat(), h.toFloat())
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        drawCardBase(canvas)
        drawNoteContent(canvas)
    }

    private fun drawNoteContent(canvas: Canvas) {
        val startX = cardRect.left + PADDING_INNER
        var textOffset = 0f

        if (isImportant) {
            starIcon?.let {
                val size = 50
                val top = (cardRect.top + PADDING_INNER - 10).toInt()
                it.setBounds(startX.toInt(), top, (startX + size).toInt(), top + size)
                it.draw(canvas)
                textOffset = size + 15f
            }
        }

        canvas.drawText(title, startX + textOffset, cardRect.top + PADDING_INNER + 40f, titlePaint)

        canvas.drawText(content, startX, cardRect.top + PADDING_INNER + 110f, contentPaint)

        canvas.drawText(date, startX, cardRect.bottom - PADDING_INNER, datePaint)
    }

    private fun drawCardBase(canvas: Canvas) {
        bgPaint.color = bgColor
        canvas.drawRoundRect(cardRect, cornerRadius, cornerRadius, bgPaint)
    }
}
