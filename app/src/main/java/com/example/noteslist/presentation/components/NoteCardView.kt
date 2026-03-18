package com.example.noteslist.presentation.components

import android.animation.ArgbEvaluator
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Shader
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.os.Parcelable
import android.text.StaticLayout
import android.text.TextPaint
import android.text.TextUtils
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View
import android.view.animation.DecelerateInterpolator
import androidx.core.content.ContextCompat
import com.example.noteslist.R
import com.example.noteslist.domain.model.Note

class NoteCardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    companion object {
        private const val KEY_SUPER_STATE = "superState"
        private const val KEY_IS_READ = "isRead"
        private const val ANIM_DURATION = 300L
        private const val HEADER_HEIGHT = 120f
        private const val PADDING_INNER = 45f
        private const val CARD_MARGIN = 35f
        private const val FADE_WIDTH = 120f
        private const val STAR_SIZE = 46
    }

    fun setNote(note: Note?) {
        note?.let {
            title = it.title
            content = it.textNote
            date = it.timeStamp
            isImportant = it.isImportant
            isRead = it.isRead
        }
    }

    private var defaultBgColor = 0
    private var defaultReadBgColor = 0
    private var defaultTextColor = 0
    private var defaultReadTextColor = 0
    private var defaultHeaderColor = 0
    private var shadowColor = 0
    private var initialCornerRadius = 24f
    private var initialElevation = 6f

    var title: String = ""
        private set(value) {
            field = value; invalidate()
        }
    var content: String = ""
        private set(value) {
            field = value; invalidate()
        }
    var date: String = ""
        private set(value) {
            field = value; invalidate()
        }
    var isImportant: Boolean = false
        private set(value) {
            field = value; invalidate()
        }

    private var _isRead = false
    var isRead: Boolean
        get() = _isRead
        private set(value) {
            if (_isRead != value) {
                _isRead = value
                callback?.onReadChanged(this, _isRead)
                startTransition(value)
            }
        }

    private var currentBgColor = 0
    private var currentTextColor = 0
    private var currentHeaderColor = 0
    private var currentAlpha = 0
    private var currentElevation = 0f

    private val cardRect = RectF()
    private val headerPath = Path()
    private val starIcon: Drawable? = ContextCompat.getDrawable(context, R.drawable.ic_star)
    private val checkIcon: Drawable? = ContextCompat.getDrawable(context, R.drawable.ic_done)
    private var animator: ValueAnimator? = null

    private val bgPaint = Paint().apply { isAntiAlias = true }
    private val headerPaint = Paint().apply { isAntiAlias = true }
    private val titleTextPaint = TextPaint().apply { isAntiAlias = true }
    private val contentTextPaint = TextPaint().apply { isAntiAlias = true }
    private val dateTextPaint = TextPaint().apply { isAntiAlias = true }

    interface OnNoteChangeListener {
        fun onReadChanged(view: NoteCardView, isRead: Boolean)
    }

    private var callback: OnNoteChangeListener? = null

    init {
        initAttrs(attrs, defStyleAttr)
        initPaints()
        setLayerType(LAYER_TYPE_SOFTWARE, null)
    }

    private fun initAttrs(attrs: AttributeSet?, defStyle: Int) {
        context.obtainStyledAttributes(attrs, R.styleable.NoteCardView, defStyle, 0).apply {
            try {
                defaultBgColor = getColor(
                    R.styleable.NoteCardView_noteBackgroundColor,
                    ContextCompat.getColor(context, R.color.md_theme_surface)
                )
                defaultReadBgColor =
                    ContextCompat.getColor(context, R.color.md_theme_surfaceContainerLow)
                defaultTextColor = getColor(
                    R.styleable.NoteCardView_noteTextColor,
                    ContextCompat.getColor(context, R.color.md_theme_onSurface)
                )
                defaultReadTextColor =
                    ContextCompat.getColor(context, R.color.md_theme_onSurfaceVariant)
                defaultHeaderColor = getColor(
                    R.styleable.NoteCardView_noteHeaderColor,
                    ContextCompat.getColor(context, R.color.md_theme_primary)
                )
                shadowColor = ContextCompat.getColor(context, R.color.md_theme_scrim)

                title = getString(R.styleable.NoteCardView_noteTitle) ?: ""
                content = getString(R.styleable.NoteCardView_noteContent) ?: ""
                date = getString(R.styleable.NoteCardView_noteDate) ?: ""
                isImportant = getBoolean(R.styleable.NoteCardView_isImportant, false)
                _isRead = getBoolean(R.styleable.NoteCardView_isRead, false)
                initialCornerRadius = getDimension(R.styleable.NoteCardView_noteCornerRadius, 24f)
                initialElevation = getDimension(R.styleable.NoteCardView_noteElevation, 6f)

                currentBgColor = if (_isRead) defaultReadBgColor else defaultBgColor
                currentTextColor = if (_isRead) defaultReadTextColor else defaultTextColor
                currentHeaderColor = if (_isRead) currentBgColor else defaultHeaderColor
                currentAlpha = if (_isRead) 255 else 0
                currentElevation = if (_isRead) 0.1f else initialElevation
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
        drawFooter(canvas)
    }

    private fun drawCardBase(canvas: Canvas) {
        bgPaint.color = if (isRead) defaultReadBgColor else currentBgColor
        canvas.drawRoundRect(cardRect, initialCornerRadius, initialCornerRadius, bgPaint)
    }

    private fun drawHeader(canvas: Canvas) {
        headerPaint.color = if (isRead) defaultReadBgColor else currentHeaderColor
        canvas.drawPath(headerPath, headerPaint)
    }

    private fun drawTitle(canvas: Canvas) {
        titleTextPaint.apply {
            textSize = 46f
            color = if (isRead) defaultReadTextColor else currentTextColor
        }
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
            color = if (isRead) defaultReadTextColor else defaultTextColor
        }

        val x = cardRect.left + PADDING_INNER
        val y = cardRect.top + HEADER_HEIGHT + 60f
        val maxWidth = cardRect.width() - (PADDING_INNER * 2)

        val layout = StaticLayout.Builder.obtain(
            content, 0, content.length, contentTextPaint, maxWidth.toInt()
        ).build()

        if (layout.lineCount > 0) {
            canvas.drawText(
                content.substring(0, layout.getLineEnd(0)).trim(), x, y, contentTextPaint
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

    private fun drawFooter(canvas: Canvas) {
        canvas.drawText(date, cardRect.left + PADDING_INNER, cardRect.bottom - 45f, dateTextPaint)
        if (currentAlpha > 0) {
            checkIcon?.let {
                it.alpha = currentAlpha
                val r = cardRect.right.toInt() - 40
                val b = cardRect.bottom.toInt() - 40
                it.setBounds(r - 45, b - 45, r, b)
                it.draw(canvas)
            }
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_UP) {
            performClick()
            isRead = !isRead
            return true
        }
        return true
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    private fun startTransition(read: Boolean) {
        animator?.cancel()
        val sBg = currentBgColor
        val tBg = if (read) defaultReadBgColor else defaultBgColor
        val sTxt = currentTextColor
        val tTxt = if (read) defaultReadTextColor else defaultTextColor
        val sHdr = currentHeaderColor
        val tHdr = if (read) tBg else defaultHeaderColor
        val sElev = currentElevation
        val tElev = if (read) 0.1f else initialElevation
        val sAlpha = currentAlpha
        val tAlpha = if (read) 255 else 0

        val eval = ArgbEvaluator()
        animator = ValueAnimator.ofFloat(0f, 1f).apply {
            duration = ANIM_DURATION
            interpolator = DecelerateInterpolator()
            addUpdateListener {
                val f = it.animatedFraction
                currentBgColor = eval.evaluate(f, sBg, tBg) as Int
                currentTextColor = eval.evaluate(f, sTxt, tTxt) as Int
                currentHeaderColor = eval.evaluate(f, sHdr, tHdr) as Int
                currentElevation = sElev + (tElev - sElev) * f
                currentAlpha = (sAlpha + (tAlpha - sAlpha) * f).toInt()

                if (currentElevation > 0.5f) {
                    bgPaint.setShadowLayer(currentElevation, 0f, currentElevation / 2, shadowColor)
                } else bgPaint.clearShadowLayer()

                invalidate()
            }
            start()
        }
    }

    override fun onSaveInstanceState(): Parcelable {
        return Bundle().apply {
            putParcelable(KEY_SUPER_STATE, super.onSaveInstanceState())
            putBoolean(KEY_IS_READ, isRead)
        }
    }

    override fun onRestoreInstanceState(state: Parcelable) {
        if (state is Bundle) {
            _isRead = state.getBoolean(KEY_IS_READ)
            super.onRestoreInstanceState(state.getParcelable(KEY_SUPER_STATE))
            currentBgColor = if (_isRead) defaultReadBgColor else defaultBgColor
            currentAlpha = if (_isRead) 255 else 0
            invalidate()
        } else super.onRestoreInstanceState(state)
    }
}
