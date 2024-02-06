package com.example.androiddemo.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;

import androidx.annotation.Nullable;

/**
 * 中黑体TextView
 */
@SuppressLint("AppCompatCustomView")
public class MidBlackTextView extends TextView {
    public MidBlackTextView(Context context) {
        this(context, null);
    }

    public MidBlackTextView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MidBlackTextView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        TextPaint tp = this.getPaint();
        tp.setFakeBoldText(true);
    }
}
