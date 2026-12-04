package com.ximalaya.ting.android.host.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class AlternativeCornerRelativeLayout extends RelativeLayout {
    private RectF aAf;
    private float cqA;
    private float cqB;
    private float cqC;
    private float cqD;
    private Path cqz;

    public AlternativeCornerRelativeLayout(Context context) {
        this(context, null);
    }

    public AlternativeCornerRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ximalaya.ting.android.host.a.j.AlternativeCornerRelativeLayout);
        this.cqA = typedArrayObtainStyledAttributes.getDimension(com.ximalaya.ting.android.host.a.j.AlternativeCornerRelativeLayout_alter_left_top_corner_radius, 0.0f);
        this.cqB = typedArrayObtainStyledAttributes.getDimension(com.ximalaya.ting.android.host.a.j.AlternativeCornerRelativeLayout_alter_right_top_corner_radius, 0.0f);
        this.cqC = typedArrayObtainStyledAttributes.getDimension(com.ximalaya.ting.android.host.a.j.AlternativeCornerRelativeLayout_alter_right_bottom_corner_radius, 0.0f);
        this.cqD = typedArrayObtainStyledAttributes.getDimension(com.ximalaya.ting.android.host.a.j.AlternativeCornerRelativeLayout_alter_left_bottom_corner_radius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        init();
    }

    private void init() {
        setWillNotDraw(false);
        this.cqz = new Path();
        this.aAf = new RectF();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        this.aAf.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        Path path = this.cqz;
        RectF rectF = this.aAf;
        float f = this.cqA;
        float f2 = this.cqB;
        float f3 = this.cqC;
        float f4 = this.cqD;
        path.addRoundRect(rectF, new float[]{f, f, f2, f2, f3, f3, f4, f4}, Path.Direction.CCW);
        canvas.clipPath(this.cqz);
        super.draw(canvas);
    }

    public void setSimpleCornerRadius(float f) {
        this.cqA = f;
        this.cqB = f;
        this.cqC = f;
        this.cqD = f;
        postInvalidate();
    }
}
