package com.example.noteslist.presentation.components

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.drawable.Drawable
import android.text.StaticLayout
import android.text.TextPaint
import android.text.TextUtils
import android.util.AttributeSet
import android.view.View
import androidx.core.content.ContextCompat
import androidx.core.graphics.toColorInt
import com.example.noteslist.R
import com.example.noteslist.domain.model.Note

class NoteCardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    companion object {
        private const val HEADER_HEIGHT = 120f
        private const val PADDING_INNER = 45f
        private const val CARD_MARGIN = 35f
        private const val FADE_WIDTH = 120f
        private const val STAR_SIZE = 46
    }

    var note: Note? = null
        set(value) {
            field = value
            value?.let {
                title = it.title
                content = it.textNote
                date = it.timeStamp
                isImportant = it.isImportant
            }
        }

    private val defaultBgColor = Color.WHITE
    private val defaultTextColor = Color.BLACK
    private val headerColor = "#7EBFFF".toColorInt()
    private val shadowColor = 0x40000000
    private var initialCornerRadius = 24f
    private var initialElevation = 6f

    var title: String = ""
        set(value) {
            field = value; invalidate()
        }
    var content: String = ""
        set(value) {
            field = value; invalidate()
        }
    var date: String = ""
        set(value) {
            field = value; invalidate()
        }
    var isImportant: Boolean = false
        set(value) {
            field = value; invalidate()
        }

    private var currentBgColor = defaultBgColor
    private var currentTextColor = defaultTextColor
    private var currentHeaderColor = headerColor
    private var currentElevation = 15f

    private val cardRect = RectF()
    private val headerPath = Path()
    private val starIcon: Drawable? = ContextCompat.getDrawable(context, R.drawable.ic_star)

    private val bgPaint = Paint().apply { isAntiAlias = true }
    private val headerPaint = Paint().apply { isAntiAlias = true }
    private val titleTextPaint = TextPaint().apply { isAntiAlias = true }
    private val contentTextPaint = TextPaint().apply { isAntiAlias = true }
    private val dateTextPaint = TextPaint().apply { isAntiAlias = true }

    init {
        initAttrs(attrs, defStyleAttr)
        initPaints()
        setLayerType(LAYER_TYPE_SOFTWARE, null)
    }

    private fun initAttrs(attrs: AttributeSet?, defStyle: Int) {
        context.obtainStyledAttributes(attrs, R.styleable.NoteCardView, defStyle, 0).apply {
            try {
                title = getString(R.styleable.NoteCardView_noteTitle) ?: ""
                content = getString(R.styleable.NoteCardView_noteContent) ?: ""
                date = getString(R.styleable.NoteCardView_noteDate) ?: ""
                isImportant = getBoolean(R.styleable.NoteCardView_isImportant, false)
                initialCornerRadius = getDimension(R.styleable.NoteCardView_noteCornerRadius, 24f)
                initialElevation = getDimension(R.styleable.NoteCardView_noteElevation, 6f)

                currentBgColor = defaultBgColor
                currentTextColor = defaultTextColor
                currentHeaderColor = headerColor
                currentElevation = initialElevation
            } finally {
                recycle()
            }
        }
    }

    private fun initPaints() {
        bgPaint.style = Paint.Style.FILL
        headerPaint.style = Paint.Style.FILL
        titleTextPaint.isFakeBoldText = true
        dateTextPaint.color = Color.LTGRAY
        dateTextPaint.textSize = 30f

        if (currentElevation > 0.5f) {
            bgPaint.setShadowLayer(currentElevation, 0f, currentElevation / 2, shadowColor)
        }
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        updateGeometry(w.toFloat(), h.toFloat())
    }

    private fun updateGeometry(w: Float, h: Float) {
        cardRect.set(
            CARD_MARGIN,
            CARD_MARGIN, w - CARD_MARGIN, h - CARD_MARGIN
        )
        headerPath.reset()
        headerPath.addRoundRect(
            RectF(cardRect.left, cardRect.top, cardRect.right, cardRect.top + HEADER_HEIGHT),
            floatArrayOf(
                initialCornerRadius,
                initialCornerRadius,
                initialCornerRadius,
                initialCornerRadius,
                0f,
                0f,
                0f,
                0f
            ),
            Path.Direction.CW
        )
    }

    override fun onDraw(canvas: Canvas) {
        drawCardBase(canvas)
        drawHeader(canvas)
        drawTitle(canvas)
        drawContent(canvas)
    }

    private fun drawCardBase(canvas: Canvas) {
        bgPaint.color = currentBgColor
        canvas.drawRoundRect(cardRect, initialCornerRadius, initialCornerRadius, bgPaint)
    }

    private fun drawHeader(canvas: Canvas) {
        headerPaint.color = currentHeaderColor
        canvas.drawPath(headerPath, headerPaint)
    }

    private fun drawTitle(canvas: Canvas) {
        titleTextPaint.apply { color = currentTextColor; textSize = 46f }
        val startX = cardRect.left + PADDING_INNER
        val titleY = cardRect.top + 75f
        var offset = 0f

        if (isImportant) {
            starIcon?.let {
                val top = (titleY - STAR_SIZE + 5).toInt()
                it.setBounds(startX.toInt(), top, (startX + STAR_SIZE).toInt(), top + STAR_SIZE)
                it.draw(canvas)
                offset = STAR_SIZE + 15f
            }
        }
        canvas.drawText(title, startX + offset, titleY, titleTextPaint)
    }

    private fun drawContent(canvas: Canvas) {

        contentTextPaint.apply {
            textSize = 38f
            color = Color.parseColor("#444444")
        }

        val x = cardRect.left + PADDING_INNER
        val y = cardRect.top + HEADER_HEIGHT + 60f
        val maxWidth = cardRect.width() - (PADDING_INNER * 2)

        val layout = StaticLayout.Builder.obtain(
            content,
            0,
            content.length,
            contentTextPaint,
            maxWidth.toInt()
        ).build()

        if (layout.lineCount > 0) {
            canvas.drawText(
                content.substring(0, layout.getLineEnd(0)).trim(),
                x,
                y,
                contentTextPaint
            )

            if (layout.lineCount > 1) {
                val s2 = TextUtils.ellipsize(
                    content.substring(layout.getLineStart(1)).trim(),
                    contentTextPaint, maxWidth, TextUtils.TruncateAt.END
                ).toString().replace("…", "..")

                contentTextPaint.shader = LinearGradient(
                    x + maxWidth - FADE_WIDTH,
                    0f,
                    x + maxWidth,
                    0f,
                    intArrayOf(contentTextPaint.color, Color.TRANSPARENT),
                    null,
                    Shader.TileMode.CLAMP
                )

                canvas.drawText(s2, x, y + contentTextPaint.textSize + 15f, contentTextPaint)
                contentTextPaint.shader = null
            }
        }
    }
}
