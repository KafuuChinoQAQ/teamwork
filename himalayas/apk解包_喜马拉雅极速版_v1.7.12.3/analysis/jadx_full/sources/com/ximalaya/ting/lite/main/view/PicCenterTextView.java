package com.ximalaya.ting.lite.main.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class PicCenterTextView extends TextView {
    public PicCenterTextView(Context context) {
        super(context);
    }

    public PicCenterTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        float intrinsicWidth;
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable drawable = compoundDrawables[0];
        Drawable drawable2 = compoundDrawables[2];
        if (drawable != null || drawable2 != null) {
            float fMeasureText = getPaint().measureText(getText().toString());
            int compoundDrawablePadding = getCompoundDrawablePadding();
            if (drawable != null) {
                intrinsicWidth = fMeasureText + compoundDrawablePadding + drawable.getIntrinsicWidth();
            } else {
                intrinsicWidth = fMeasureText + compoundDrawablePadding + drawable2.getIntrinsicWidth();
                int width = (int) (getWidth() - intrinsicWidth);
                if (getPaddingRight() != width) {
                    setPadding(0, getPaddingTop(), width, getPaddingBottom());
                }
            }
            canvas.translate((getWidth() - intrinsicWidth) / 2.0f, 0.0f);
        }
        super.onDraw(canvas);
    }
}
