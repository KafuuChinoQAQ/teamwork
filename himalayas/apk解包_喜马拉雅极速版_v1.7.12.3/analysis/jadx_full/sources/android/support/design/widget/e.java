package android.support.design.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class e extends Drawable {
    float nj;
    private int nk;
    private int nl;
    private int nm;
    private int nn;
    private ColorStateList no;
    private int np;
    private float nr;
    final Rect nh = new Rect();
    final RectF ni = new RectF();
    private boolean nq = true;
    final Paint ng = new Paint(1);

    public e() {
        this.ng.setStyle(Paint.Style.STROKE);
    }

    void c(int i, int i2, int i3, int i4) {
        this.nk = i;
        this.nl = i2;
        this.nm = i3;
        this.nn = i4;
    }

    void i(float f) {
        if (this.nj != f) {
            this.nj = f;
            this.ng.setStrokeWidth(f * 1.3333f);
            this.nq = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.nq) {
            this.ng.setShader(cx());
            this.nq = false;
        }
        float strokeWidth = this.ng.getStrokeWidth() / 2.0f;
        RectF rectF = this.ni;
        copyBounds(this.nh);
        rectF.set(this.nh);
        rectF.left += strokeWidth;
        rectF.top += strokeWidth;
        rectF.right -= strokeWidth;
        rectF.bottom -= strokeWidth;
        canvas.save();
        canvas.rotate(this.nr, rectF.centerX(), rectF.centerY());
        canvas.drawOval(rectF, this.ng);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iRound = Math.round(this.nj);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.ng.setAlpha(i);
        invalidateSelf();
    }

    void a(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.np = colorStateList.getColorForState(getState(), this.np);
        }
        this.no = colorStateList;
        this.nq = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ng.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.nj > 0.0f ? -3 : -2;
    }

    final void setRotation(float f) {
        if (f != this.nr) {
            this.nr = f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.nq = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.no;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.no;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.np)) != this.np) {
            this.nq = true;
            this.np = colorForState;
        }
        if (this.nq) {
            invalidateSelf();
        }
        return this.nq;
    }

    private Shader cx() {
        Rect rect = this.nh;
        copyBounds(rect);
        float fHeight = this.nj / rect.height();
        return new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{android.support.v4.a.a.z(this.nk, this.np), android.support.v4.a.a.z(this.nl, this.np), android.support.v4.a.a.z(android.support.v4.a.a.C(this.nl, 0), this.np), android.support.v4.a.a.z(android.support.v4.a.a.C(this.nn, 0), this.np), android.support.v4.a.a.z(this.nn, this.np), android.support.v4.a.a.z(this.nm, this.np)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }
}
