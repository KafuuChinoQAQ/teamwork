package com.ximalaya.ting.lite.main.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class GraduallyDisPlayLayout extends RelativeLayout {
    private int bxG;
    private Path csv;
    private int dEM;
    private boolean dEN;
    private boolean dEO;
    private boolean dEP;
    boolean dEQ;

    public GraduallyDisPlayLayout(Context context) {
        super(context);
        this.dEO = false;
        this.dEP = false;
        bP(context);
    }

    public GraduallyDisPlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dEO = false;
        this.dEP = false;
        bP(context);
    }

    public GraduallyDisPlayLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dEO = false;
        this.dEP = false;
        bP(context);
    }

    private void bP(Context context) {
        this.csv = new Path();
        if (Build.VERSION.SDK_INT <= 16) {
            setLayerType(1, null);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = (i * 1.0f) / 2.0f;
        float f2 = (i2 * 1.0f) / 2.0f;
        this.dEM = (int) Math.sqrt((f * f) + (f2 * f2));
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        if (this.dEN) {
            canvas.save();
            Path path = this.csv;
            if (path != null) {
                path.reset();
            }
            int measuredWidth = (getMeasuredWidth() - (this.bxG * 2)) / 2;
            int measuredHeight = (getMeasuredHeight() - (this.bxG * 2)) / 2;
            RectF rectF = new RectF(measuredWidth, measuredHeight, getMeasuredWidth() - measuredWidth, getMeasuredHeight() - measuredHeight);
            Path path2 = this.csv;
            int i = this.bxG;
            path2.addRoundRect(rectF, i, i, Path.Direction.CW);
            canvas.clipPath(this.csv);
            boolean zDrawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return zDrawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.dEQ = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.dEQ = false;
    }
}
