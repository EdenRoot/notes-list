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
        private const val HEADER_HEIGHT = 46f
        private const val PADDING_INNER = 18f
        private const val CARD_MARGIN = 12f
        private const val FADE_WIDTH = 40f
        private const val STAR_SIZE = 16f
        private const val LINE_SPACING_EXTRA = 5f
    }

    interface OnNoteChangeListener {
        fun onReadChanged(view: NoteCardView, isRead: Boolean)
    }

    var title: String = ""
        private set(value) {
            field = value; invalidate()
        }
    var content: String = ""
        private set(value) {
            field = value
            updateText()
            invalidate()
        }
    var date: String = ""
        private set(value) {
            field = value; invalidate()
        }

    var isImportant: Boolean = false
        private set(value) {
            field = value; invalidate()
        }

    var isRead: Boolean = false
        private set(value) {
            if (field != value) {
                field = value
                startTransition(value)
            }
        }
    private val density = resources.displayMetrics.density

    private val headerHeightPx = dp(HEADER_HEIGHT)
    private val paddingInnerPx = dp(PADDING_INNER)
    private val cardMarginPx = dp(CARD_MARGIN)
    private val fadeWidthPx = dp(FADE_WIDTH)
    private val starSizePx = dp(STAR_SIZE)

    private var contentLayout: StaticLayout? = null
    private var line1: String = ""
    private var line2: String = ""
    private var fadeShader: LinearGradient? = null
    private val lineSpacingExtra = dp(LINE_SPACING_EXTRA)

    private var defaultBgColor = 0
    private var defaultReadBgColor = 0
    private var defaultTextColor = 0
    private var defaultReadTextColor = 0
    private var defaultHeaderColor = 0
    private var shadowColor = 0
    private var initialCornerRadius = 0f

    private var initialElevation = 0f

    private var currentBgColor = 0
    private var currentTextColor = 0
    private var currentHeaderColor = 0
    private var currentAlpha = 0
    private var currentElevation = 0f

    private val cardRect = RectF()
    private val headerPath = Path()
    private val starIcon: Drawable? by lazy { ContextCompat.getDrawable(context, R.drawable.ic_star) }
    private val checkIcon: Drawable? by lazy { ContextCompat.getDrawable(context, R.drawable.ic_done) }
    private var animator: ValueAnimator? = null

    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val headerPaint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val titleTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        textSize = dp(17.5f)
    }
    private val contentTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG). apply {
        textSize = dp(14.5f)
    }
    private val dateTextPaint = TextPaint(Paint.ANTI_ALIAS_FLAG)

    var callback: OnNoteChangeListener? = null

    init {
        initAttrs(attrs, defStyleAttr)
        initPaints()
        setLayerType(LAYER_TYPE_SOFTWARE, null)
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val width = MeasureSpec.getSize(widthMeasureSpec)

        val height = resolveSize(dp(195f).toInt(), heightMeasureSpec)

        setMeasuredDimension(width, height)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        updateGeometry(w.toFloat(), h.toFloat())
        updateText()
    }

    override fun onDraw(canvas: Canvas) {
        drawCardBase(canvas)
        drawHeader(canvas)
        drawTitle(canvas)
        drawContent(canvas)
        drawFooter(canvas)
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

    override fun onSaveInstanceState(): Parcelable {
        return Bundle().apply {
            putParcelable(KEY_SUPER_STATE, super.onSaveInstanceState())
            putBoolean(KEY_IS_READ, isRead)
        }
    }

    override fun onRestoreInstanceState(state: Parcelable) {
        if (state is Bundle) {
            isRead = state.getBoolean(KEY_IS_READ)
            super.onRestoreInstanceState(state.getParcelable(KEY_SUPER_STATE))
            currentBgColor = if (isRead) defaultReadBgColor else defaultBgColor
            currentAlpha = if (isRead) 255 else 0
            invalidate()
        } else super.onRestoreInstanceState(state)
    }

    fun setNote(note: Note?) {
        note?.let {
            title = it.title
            content = it.textNote
            date = it.localDate.toString()
            isImportant = it.isImportant
            isRead = it.isRead
        }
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
                isRead = getBoolean(R.styleable.NoteCardView_isRead, false)
                initialCornerRadius = getDimension(
                    R.styleable.NoteCardView_noteCornerRadius,
                    resources.getDimension(R.dimen.note_corner_radius_default)
                )
                initialElevation = getDimension(
                    R.styleable.NoteCardView_noteElevation,
                    resources.getDimension(R.dimen.note_elevation_default)
                )

                currentBgColor = if (isRead) defaultReadBgColor else defaultBgColor
                currentTextColor = if (isRead) defaultReadTextColor else defaultTextColor
                currentHeaderColor = if (isRead) currentBgColor else defaultHeaderColor
                currentAlpha = if (isRead) 255 else 0
                currentElevation = if (isRead) 0.1f else initialElevation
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

        bgPaint.color = currentBgColor
        headerPaint.color = currentHeaderColor
        titleTextPaint.color = currentTextColor
        contentTextPaint.color = currentTextColor
        dateTextPaint.color = defaultReadTextColor

        if (currentElevation > 0.5f) {
            bgPaint.setShadowLayer(currentElevation, 0f, currentElevation / 2, shadowColor)
        } else {
            bgPaint.clearShadowLayer()
        }
    }

    private fun updateGeometry(w: Float, h: Float) {
        cardRect.set(
            cardMarginPx,
            cardMarginPx, w - cardMarginPx, h - cardMarginPx
        )
        headerPath.reset()
        headerPath.addRoundRect(
            RectF(cardRect.left, cardRect.top, cardRect.right, cardRect.top + headerHeightPx),
            floatArrayOf(
                initialCornerRadius, initialCornerRadius, initialCornerRadius, initialCornerRadius,
                0f, 0f, 0f, 0f
            ),
            Path.Direction.CW
        )
    }

    private fun updateText() {
        val maxWidth = cardRect.width() - paddingInnerPx * 2
        if (maxWidth <= 0 || content.isEmpty()) return

        contentLayout = StaticLayout.Builder.obtain(
            content, 0, content.length, contentTextPaint, maxWidth.toInt()
        ).build()

        contentLayout?.let { layout ->
            if (layout.lineCount > 0) {
                line1 = content.substring(0, layout.getLineEnd(0)).trim()

                if (layout.lineCount > 1) {
                    line2 = TextUtils.ellipsize(
                        content.substring(layout.getLineStart(1)).trim(),
                        contentTextPaint, maxWidth, TextUtils.TruncateAt.END
                    ).toString().replace("…", "..")

                    updateFadeShader()
                } else {
                    line2 = ""
                    fadeShader = null
                }
            }
        }
    }

    private fun updateFadeShader() {
        val maxWidth = cardRect.width() - paddingInnerPx * 2
        if (maxWidth <= 0 || line2.isEmpty()) return

        fadeShader = LinearGradient(
            x + maxWidth - fadeWidthPx, 0f,
            x + maxWidth, 0f,
            intArrayOf(contentTextPaint.color, Color.TRANSPARENT),
            null, Shader.TileMode.CLAMP
        )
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
        val startX = cardRect.left + paddingInnerPx
        val titleY = cardRect.top + 75f
        var offset = 0f

        if (isImportant) {
            starIcon?.let {
                val top = (titleY - starSizePx + 5).toInt()
                it.setBounds(startX.toInt(), top, (startX + starSizePx).toInt(), (top + starSizePx).toInt())
                it.draw(canvas)
                offset = starSizePx + 15f
            }
        }
        canvas.drawText(title, startX + offset, titleY, titleTextPaint)
    }

    private fun drawContent(canvas: Canvas) {
        val x = cardRect.left + paddingInnerPx
        val y = cardRect.top + headerHeightPx + 60f

        if (line1.isNotEmpty()) {
            canvas.drawText(line1, x, y, contentTextPaint)
        }

        if (line2.isNotEmpty()) {
            contentTextPaint.shader = fadeShader
            canvas.drawText(line2, x, y + contentTextPaint.textSize + lineSpacingExtra, contentTextPaint)
            contentTextPaint.shader = null
        }
    }

    private fun drawFooter(canvas: Canvas) {
        canvas.drawText(date, cardRect.left + paddingInnerPx, cardRect.bottom - 45f, dateTextPaint)
        if (isRead) {
            checkIcon?.let {
                it.alpha = currentAlpha
                val r = cardRect.right.toInt() - 40
                val b = cardRect.bottom.toInt() - 40
                it.setBounds(r - 45, b - 45, r, b)
                it.draw(canvas)
            }
        }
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

                titleTextPaint.color = currentTextColor
                contentTextPaint.color = currentTextColor

                updateFadeShader()

                if (currentElevation > 0.5f) {
                    bgPaint.setShadowLayer(currentElevation, 0f, currentElevation / 2, shadowColor)
                } else bgPaint.clearShadowLayer()

                invalidate()
            }
            start()
        }
    }

    private fun dp(value: Float): Float = value * density
}
