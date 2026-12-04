package com.ximalaya.ting.android.host.view.layout;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.ximalaya.ting.android.host.a;

/* JADX INFO: loaded from: classes2.dex */
public class ShadowLayout extends FrameLayout {
    private Bitmap HC;
    private final Canvas cxp;
    private boolean cxq;
    private boolean cxr;
    private int cxs;
    private int cxt;
    private float cxu;
    private float cxv;
    private float cxw;
    private float cxx;
    private float cxy;
    private final Paint ng;
    private final Rect wG;

    public ShadowLayout(Context context) {
        this(context, null);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ng = new Paint(1) { // from class: com.ximalaya.ting.android.host.view.layout.ShadowLayout.1
            {
                setDither(true);
                setFilterBitmap(true);
            }
        };
        this.cxp = new Canvas();
        this.wG = new Rect();
        this.cxq = true;
        setWillNotDraw(false);
        setLayerType(2, this.ng);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.ShadowLayout);
        try {
            setIsShadowed(typedArrayObtainStyledAttributes.getBoolean(a.j.ShadowLayout_sl_shadowed, true));
            setShadowRadius(typedArrayObtainStyledAttributes.getDimension(a.j.ShadowLayout_sl_shadow_radius, 30.0f));
            setShadowDistance(typedArrayObtainStyledAttributes.getDimension(a.j.ShadowLayout_sl_shadow_distance, 15.0f));
            setShadowAngle(typedArrayObtainStyledAttributes.getInteger(a.j.ShadowLayout_sl_shadow_angle, 45));
            setShadowColor(typedArrayObtainStyledAttributes.getColor(a.j.ShadowLayout_sl_shadow_color, -12303292));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.HC;
        if (bitmap != null) {
            bitmap.recycle();
            this.HC = null;
        }
    }

    public void setIsShadowed(boolean z) {
        this.cxr = z;
        postInvalidate();
    }

    public float getShadowDistance() {
        return this.cxv;
    }

    public void setShadowDistance(float f) {
        this.cxv = f;
        ahI();
    }

    public float getShadowAngle() {
        return this.cxw;
    }

    @SuppressLint({"SupportAnnotationUsage"})
    public void setShadowAngle(float f) {
        this.cxw = Math.max(0.0f, Math.min(f, 360.0f));
        ahI();
    }

    public float getShadowRadius() {
        return this.cxu;
    }

    public void setShadowRadius(float f) {
        this.cxu = Math.max(0.1f, f);
        if (isInEditMode()) {
            return;
        }
        this.ng.setMaskFilter(new BlurMaskFilter(this.cxu, BlurMaskFilter.Blur.NORMAL));
        ahI();
    }

    public int getShadowColor() {
        return this.cxs;
    }

    public void setShadowColor(int i) {
        this.cxs = i;
        this.cxt = Color.alpha(i);
        ahI();
    }

    public float getShadowDx() {
        return this.cxx;
    }

    public float getShadowDy() {
        return this.cxy;
    }

    private void ahI() {
        double d = this.cxv;
        double d2 = this.cxw / 180.0f;
        Double.isNaN(d2);
        double dCos = Math.cos(d2 * 3.141592653589793d);
        Double.isNaN(d);
        this.cxx = (float) (d * dCos);
        double d3 = this.cxv;
        double d4 = this.cxw / 180.0f;
        Double.isNaN(d4);
        double dSin = Math.sin(d4 * 3.141592653589793d);
        Double.isNaN(d3);
        this.cxy = (float) (d3 * dSin);
        int i = (int) (this.cxv + this.cxu);
        setPadding(i, i, i, i);
        requestLayout();
    }

    private int eD(boolean z) {
        return Color.argb(z ? 255 : this.cxt, Color.red(this.cxs), Color.green(this.cxs), Color.blue(this.cxs));
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.wG.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.cxq = true;
        super.requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Bitmap bitmap;
        if (this.cxr) {
            if (this.cxq) {
                if (this.wG.width() != 0 && this.wG.height() != 0) {
                    this.HC = Bitmap.createBitmap(this.wG.width(), this.wG.height(), Bitmap.Config.ARGB_8888);
                    this.cxp.setBitmap(this.HC);
                    this.cxq = false;
                    super.dispatchDraw(this.cxp);
                    Bitmap bitmapExtractAlpha = this.HC.extractAlpha();
                    this.cxp.drawColor(0, PorterDuff.Mode.CLEAR);
                    this.ng.setColor(eD(false));
                    this.cxp.drawBitmap(bitmapExtractAlpha, this.cxx, this.cxy, this.ng);
                    bitmapExtractAlpha.recycle();
                } else {
                    this.HC = Bitmap.createBitmap(1, 1, Bitmap.Config.RGB_565);
                }
            }
            this.ng.setColor(eD(true));
            if (this.cxp != null && (bitmap = this.HC) != null && !bitmap.isRecycled()) {
                canvas.drawBitmap(this.HC, 0.0f, 0.0f, this.ng);
            }
        }
        super.dispatchDraw(canvas);
    }
}
