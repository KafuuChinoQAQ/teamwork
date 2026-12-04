package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class ShadowTextView extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f1907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RectF f1908b;
    private int c;

    public ShadowTextView(Context context) {
        this(context, null);
    }

    public ShadowTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = 0;
        a();
    }

    private void a() {
        setTextColor(-1);
        this.f1907a = new Paint();
        this.f1907a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f1907a.setColor(Color.parseColor("#99333333"));
        this.f1907a.setAntiAlias(true);
        this.f1907a.setStrokeWidth(0.0f);
        this.f1908b = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth > 0 && measuredHeight > 0) {
            this.c = (int) getPaint().measureText("00");
            int i3 = this.c;
            if (measuredWidth < i3) {
                measuredWidth = i3;
            }
            int i4 = measuredWidth + ((measuredHeight / 2) * 2);
            setMeasuredDimension(i4, measuredHeight);
            this.f1908b.set(0.0f, 0.0f, i4, measuredHeight);
            return;
        }
        this.f1908b.set(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f1908b;
        canvas.drawRoundRect(rectF, rectF.bottom / 2.0f, this.f1908b.bottom / 2.0f, this.f1907a);
        canvas.translate((this.f1908b.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }
}
