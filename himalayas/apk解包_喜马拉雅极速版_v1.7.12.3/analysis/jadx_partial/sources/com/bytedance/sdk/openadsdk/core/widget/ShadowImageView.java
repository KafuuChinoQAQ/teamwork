package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class ShadowImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Paint f1905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RectF f1906b;

    public ShadowImageView(Context context) {
        super(context);
        a();
    }

    public ShadowImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public ShadowImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    private void a() {
        this.f1905a = new Paint();
        this.f1905a.setStyle(Paint.Style.FILL_AND_STROKE);
        this.f1905a.setColor(Color.parseColor("#99333333"));
        this.f1905a.setAntiAlias(true);
        this.f1905a.setStrokeWidth(0.0f);
        this.f1906b = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f1906b.right == getMeasuredWidth() && this.f1906b.bottom == getMeasuredHeight()) {
            return;
        }
        this.f1906b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        RectF rectF = this.f1906b;
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, this.f1906b.bottom / 2.0f, this.f1905a);
        super.onDraw(canvas);
    }
}
