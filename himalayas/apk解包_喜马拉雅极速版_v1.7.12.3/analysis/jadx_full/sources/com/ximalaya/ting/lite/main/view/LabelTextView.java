package com.ximalaya.ting.lite.main.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes2.dex */
public class LabelTextView extends AppCompatTextView {
    private Paint bzH;
    private int cpN;
    private float dER;

    public LabelTextView(Context context) {
        super(context);
        init();
    }

    public LabelTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public LabelTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    private void init() {
        this.bzH = new Paint();
        this.bzH.setAntiAlias(true);
        this.bzH.setStyle(Paint.Style.STROKE);
        this.cpN = com.ximalaya.ting.android.framework.g.b.d(getContext(), 1.0f);
        this.bzH.setStrokeWidth(this.cpN);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.dER = getMeasuredHeight() * 0.2f;
        int i = this.cpN;
        RectF rectF = new RectF(i / 2, i / 2, getMeasuredWidth() - (this.cpN / 2), getMeasuredHeight() - (this.cpN / 2));
        this.bzH.setColor(getCurrentTextColor());
        float f = this.dER;
        canvas.drawRoundRect(rectF, f, f, this.bzH);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        invalidate();
    }

    public void setBorderColor(int i) {
        this.bzH.setColor(i);
        invalidate();
    }

    public void setBorderRadius(int i) {
        this.dER = i;
        invalidate();
    }
}
