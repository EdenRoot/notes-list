package com.example.noteslist.presentation.components

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.drawable.Drawable
import android.text.StaticLayout
import android.text.TextPaint
import android.text.TextUtils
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
        private const val HEADER_HEIGHT = 120f
        private const val CARD_MARGIN = 35f
        private const val SHADOW_COLOR = 0x40000000
    }

    private var defElevation = 15f
    private val headerColor = "#6CB5FB".toColorInt()

    private val headerPath = Path()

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
        setLayerType(LAYER_TYPE_SOFTWARE, null)
    }

    private fun initConstants() {
        cornerRadius = DEFAULT_RADIUS
    }

    private fun initPaints() {
        bgPaint.style = Paint.Style.FILL
        bgPaint.color = bgColor
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val marginBonus = (CARD_MARGIN * 2).toInt()
        val desiredWidth = CARD_WIDTH.toInt() + paddingLeft + paddingRight + marginBonus
        val desiredHeight = CARD_HEIGHT.toInt() + paddingTop + paddingBottom + marginBonus

        val width = resolveSize(desiredWidth, widthMeasureSpec)
        val height = resolveSize(desiredHeight, heightMeasureSpec)

        setMeasuredDimension(width, height)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        cardRect.set(CARD_MARGIN, CARD_MARGIN, w - CARD_MARGIN, h - CARD_MARGIN)

        headerPath.reset()
        headerPath.addRoundRect(
            RectF(cardRect.left, cardRect.top, cardRect.right, cardRect.top + HEADER_HEIGHT),
            floatArrayOf(
                DEFAULT_RADIUS, DEFAULT_RADIUS,
                DEFAULT_RADIUS, DEFAULT_RADIUS,
                0f, 0f,
                0f, 0f
            ),
            Path.Direction.CW
        )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        drawCardBase(canvas)
        drawHeader(canvas)
        drawNoteContent(canvas)
    }

    private fun drawNoteContent(canvas: Canvas) {
        val maxWidth = (cardRect.width() - PADDING_INNER * 2).toInt()
        val startX = cardRect.left + PADDING_INNER
        val titleY = cardRect.top + 70f
        var textOffset = 0f

        if (isImportant) {
            starIcon?.let {
                val size = 50
                val top = (titleY - size + 10).toInt()
                it.setBounds(startX.toInt(), top, (startX + size).toInt(), top + size)
                it.draw(canvas)
                textOffset = size + 15f
            }
        }

        val ellipsizedTitle =
            TextUtils.ellipsize(title, titlePaint, maxWidth - textOffset, TextUtils.TruncateAt.END)
        canvas.drawText(ellipsizedTitle.toString(), startX + textOffset, titleY, titlePaint)

        val contentY = titleY + 80f

        val layout = StaticLayout.Builder.obtain(content, 0, content.length, contentPaint, maxWidth)
            .setMaxLines(2)
            .setEllipsize(TextUtils.TruncateAt.END)
            .build()

        canvas.save()
        canvas.translate(startX, contentY)
        layout.draw(canvas)
        canvas.restore()

        canvas.drawText(date, startX, cardRect.bottom - 35f, datePaint)
    }

    private fun drawCardBase(canvas: Canvas) {
        bgPaint.color = bgColor
        bgPaint.setShadowLayer(defElevation, 0f, defElevation / 2, SHADOW_COLOR)
        canvas.drawRoundRect(cardRect, cornerRadius, cornerRadius, bgPaint)
        bgPaint.clearShadowLayer()
    }

    private fun drawHeader(canvas: Canvas) {
        bgPaint.color = headerColor
        canvas.drawPath(headerPath, bgPaint)
    }
}
