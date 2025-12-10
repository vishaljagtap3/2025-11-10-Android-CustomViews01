package com.aavidsoft.customviews

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.widget.Toast

class ExitButton(context: Context, attributeSet: AttributeSet?) :
    androidx.appcompat.widget.AppCompatButton(context, attributeSet) {

    constructor(context: Context) : this(context, null)

    var exitable = true

    init {
        setOnClickListener {
            if(exitable) {
                System.exit(0)
            }
            else {
                Toast.makeText(this@ExitButton.context, "Can not exit!", Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val paint = Paint()
        paint.color = Color.RED
        canvas.drawCircle(50F, 20F, 20F, paint)
    }
}