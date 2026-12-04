package com.ximalaya.ting.android.host.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class ShadowImageView extends View {
    RectF avA;
    int css;
    int cst;
    int csu;
    private Path csv;
    private Paint ng;

    public ShadowImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ng = new Paint();
        this.ng.setColor(-1);
        setLayerType(1, null);
        this.csu = com.ximalaya.ting.android.framework.g.b.d(context, 3.0f);
        this.cst = com.ximalaya.ting.android.framework.g.b.d(context, 2.0f);
        this.css = com.ximalaya.ting.android.framework.g.b.d(context, 1.0f);
        this.avA = new RectF();
        this.csv = new Path();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        this.avA.set(0.0f, 0.0f, getMeasuredWidth() - this.csu, getMeasuredHeight() - this.csu);
        Path path = this.csv;
        RectF rectF = this.avA;
        int i = this.csu;
        path.addRoundRect(rectF, i, i, Path.Direction.CW);
        canvas.clipPath(this.csv, Region.Op.DIFFERENCE);
        Paint paint = this.ng;
        float f = this.css;
        int i2 = this.cst;
        paint.setShadowLayer(f, i2, i2, Color.parseColor("#2F000000"));
        RectF rectF2 = this.avA;
        int i3 = this.csu;
        canvas.drawRoundRect(rectF2, i3, i3, this.ng);
    }
}
