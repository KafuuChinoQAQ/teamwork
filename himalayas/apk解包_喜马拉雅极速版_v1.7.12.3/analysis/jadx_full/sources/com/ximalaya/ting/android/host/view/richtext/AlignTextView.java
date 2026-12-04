package com.ximalaya.ting.android.host.view.richtext;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class AlignTextView extends TextView {
    private int bottom;
    int cCK;
    private boolean cCL;
    private float cCM;
    private int cCN;
    private char[] cCO;
    private float cCP;
    private float cCQ;
    private float ctb;
    private int left;
    private int lines;
    private int right;
    private int y;

    public AlignTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cCL = true;
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.ximalaya.ting.android.host.view.richtext.AlignTextView.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                AlignTextView.this.aiA();
                return true;
            }
        });
    }

    public AlignTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AlignTextView(Context context) {
        this(context, null, 0);
    }

    public void aiA() {
        this.ctb = getTextSize();
        this.cCM = getLineHeight();
        this.left = 0;
        this.right = getRight();
        this.y = getTop();
        int i = this.right - this.left;
        String string = getText().toString();
        if (TextUtils.isEmpty(string) || !this.cCL) {
            return;
        }
        this.cCO = string.toCharArray();
        TextPaint textPaint = new TextPaint(1);
        textPaint.density = getResources().getDisplayMetrics().density;
        textPaint.setTextSize(this.ctb);
        this.cCP = textPaint.measureText("一") + this.cCQ;
        this.cCN = (int) (i / this.cCP);
        int length = this.cCO.length;
        int i2 = this.cCN;
        this.lines = length / i2;
        if (length % i2 > 0) {
            this.lines++;
        }
        this.cCL = false;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        float f = this.lines;
        float f2 = this.cCM;
        setHeight((int) ((f * f2) + (f2 * 2.0f) + getPaddingBottom() + getPaddingTop() + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin));
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.bottom = getBottom();
        int i = this.lines;
        int i2 = this.cCK;
        if (i2 != 0 && i > i2) {
            i = i2;
        }
        for (int i3 = 0; i3 < i; i3++) {
            try {
                int length = this.cCO.length;
                int i4 = this.left;
                int i5 = i3 * 1 * this.cCN;
                int i6 = this.cCN + i5;
                if (i6 > length) {
                    this.y = (int) (this.y + this.cCM);
                } else {
                    this.y = (int) (this.y + this.cCM);
                    length = i6;
                }
                while (i5 < length) {
                    float f = i4;
                    canvas.drawText(String.valueOf(this.cCO[i5]), f, this.y, getPaint());
                    i4 = (int) (f + this.cCP);
                    i5++;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        this.cCK = i;
    }

    public void setLineSpacingExtra(int i) {
        this.cCQ = i;
    }
}
