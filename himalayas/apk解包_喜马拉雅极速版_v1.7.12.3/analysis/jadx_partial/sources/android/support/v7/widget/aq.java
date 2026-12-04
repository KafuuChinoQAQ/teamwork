package android.support.v7.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class aq extends Drawable {
    static a aou;
    private static final double qE = Math.cos(Math.toRadians(45.0d));
    private ColorStateList aos;
    private final int aot;
    private final RectF aov;
    private Paint qF;
    private Paint qG;
    private float qI;
    private Path qJ;
    private float qL;
    private float qM;
    private float qN;
    private final int qP;
    private final int qR;
    private boolean qO = true;
    private boolean qS = true;
    private boolean qT = false;
    private Paint ng = new Paint(5);

    interface a {
        void a(Canvas canvas, RectF rectF, float f, Paint paint);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    aq(Resources resources, ColorStateList colorStateList, float f, float f2, float f3) {
        this.qP = resources.getColor(android.support.v7.b.a.b.cardview_shadow_start_color);
        this.qR = resources.getColor(android.support.v7.b.a.b.cardview_shadow_end_color);
        this.aot = resources.getDimensionPixelSize(android.support.v7.b.a.c.cardview_compat_inset_shadow);
        e(colorStateList);
        this.qF = new Paint(5);
        this.qF.setStyle(Paint.Style.FILL);
        this.qI = (int) (f + 0.5f);
        this.aov = new RectF();
        this.qG = new Paint(this.qF);
        this.qG.setAntiAlias(false);
        d(f2, f3);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.aos = colorStateList;
        this.ng.setColor(this.aos.getColorForState(getState(), this.aos.getDefaultColor()));
    }

    private int r(float f) {
        int i = (int) (f + 0.5f);
        return i % 2 == 1 ? i - 1 : i;
    }

    void x(boolean z) {
        this.qS = z;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.ng.setAlpha(i);
        this.qF.setAlpha(i);
        this.qG.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.qO = true;
    }

    private void d(float f, float f2) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid shadow size " + f + ". Must be >= 0");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Invalid max shadow size " + f2 + ". Must be >= 0");
        }
        float fR = r(f);
        float fR2 = r(f2);
        if (fR > fR2) {
            if (!this.qT) {
                this.qT = true;
            }
            fR = fR2;
        }
        if (this.qN == fR && this.qL == fR2) {
            return;
        }
        this.qN = fR;
        this.qL = fR2;
        this.qM = (int) ((fR * 1.5f) + this.aot + 0.5f);
        this.qO = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(a(this.qL, this.qI, this.qS));
        int iCeil2 = (int) Math.ceil(b(this.qL, this.qI, this.qS));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    static float a(float f, float f2, boolean z) {
        if (!z) {
            return f * 1.5f;
        }
        double d = f * 1.5f;
        double d2 = 1.0d - qE;
        double d3 = f2;
        Double.isNaN(d3);
        Double.isNaN(d);
        return (float) (d + (d2 * d3));
    }

    static float b(float f, float f2, boolean z) {
        if (!z) {
            return f;
        }
        double d = f;
        double d2 = 1.0d - qE;
        double d3 = f2;
        Double.isNaN(d3);
        Double.isNaN(d);
        return (float) (d + (d2 * d3));
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        ColorStateList colorStateList = this.aos;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (this.ng.getColor() == colorForState) {
            return false;
        }
        this.ng.setColor(colorForState);
        this.qO = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.aos;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.ng.setColorFilter(colorFilter);
    }

    void setCornerRadius(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
        }
        float f2 = (int) (f + 0.5f);
        if (this.qI == f2) {
            return;
        }
        this.qI = f2;
        this.qO = true;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.qO) {
            f(getBounds());
            this.qO = false;
        }
        canvas.translate(0.0f, this.qN / 2.0f);
        c(canvas);
        canvas.translate(0.0f, (-this.qN) / 2.0f);
        aou.a(canvas, this.aov, this.qI, this.ng);
    }

    private void c(Canvas canvas) {
        float f = this.qI;
        float f2 = (-f) - this.qM;
        float f3 = f + this.aot + (this.qN / 2.0f);
        float f4 = f3 * 2.0f;
        boolean z = this.aov.width() - f4 > 0.0f;
        boolean z2 = this.aov.height() - f4 > 0.0f;
        int iSave = canvas.save();
        canvas.translate(this.aov.left + f3, this.aov.top + f3);
        canvas.drawPath(this.qJ, this.qF);
        if (z) {
            canvas.drawRect(0.0f, f2, this.aov.width() - f4, -this.qI, this.qG);
        }
        canvas.restoreToCount(iSave);
        int iSave2 = canvas.save();
        canvas.translate(this.aov.right - f3, this.aov.bottom - f3);
        canvas.rotate(180.0f);
        canvas.drawPath(this.qJ, this.qF);
        if (z) {
            canvas.drawRect(0.0f, f2, this.aov.width() - f4, (-this.qI) + this.qM, this.qG);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        canvas.translate(this.aov.left + f3, this.aov.bottom - f3);
        canvas.rotate(270.0f);
        canvas.drawPath(this.qJ, this.qF);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.aov.height() - f4, -this.qI, this.qG);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        canvas.translate(this.aov.right - f3, this.aov.top + f3);
        canvas.rotate(90.0f);
        canvas.drawPath(this.qJ, this.qF);
        if (z2) {
            canvas.drawRect(0.0f, f2, this.aov.height() - f4, -this.qI, this.qG);
        }
        canvas.restoreToCount(iSave4);
    }

    private void dB() {
        float f = this.qI;
        RectF rectF = new RectF(-f, -f, f, f);
        RectF rectF2 = new RectF(rectF);
        float f2 = this.qM;
        rectF2.inset(-f2, -f2);
        Path path = this.qJ;
        if (path == null) {
            this.qJ = new Path();
        } else {
            path.reset();
        }
        this.qJ.setFillType(Path.FillType.EVEN_ODD);
        this.qJ.moveTo(-this.qI, 0.0f);
        this.qJ.rLineTo(-this.qM, 0.0f);
        this.qJ.arcTo(rectF2, 180.0f, 90.0f, false);
        this.qJ.arcTo(rectF, 270.0f, -90.0f, false);
        this.qJ.close();
        float f3 = this.qI;
        float f4 = this.qM;
        float f5 = f3 / (f3 + f4);
        Paint paint = this.qF;
        float f6 = f3 + f4;
        int i = this.qP;
        paint.setShader(new RadialGradient(0.0f, 0.0f, f6, new int[]{i, i, this.qR}, new float[]{0.0f, f5, 1.0f}, Shader.TileMode.CLAMP));
        Paint paint2 = this.qG;
        float f7 = this.qI;
        float f8 = this.qM;
        int i2 = this.qP;
        paint2.setShader(new LinearGradient(0.0f, (-f7) + f8, 0.0f, (-f7) - f8, new int[]{i2, i2, this.qR}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.qG.setAntiAlias(false);
    }

    private void f(Rect rect) {
        float f = this.qL * 1.5f;
        this.aov.set(rect.left + this.qL, rect.top + f, rect.right - this.qL, rect.bottom - f);
        dB();
    }

    float getCornerRadius() {
        return this.qI;
    }

    void j(Rect rect) {
        getPadding(rect);
    }

    void s(float f) {
        d(f, this.qL);
    }

    void U(float f) {
        d(this.qN, f);
    }

    float dC() {
        return this.qN;
    }

    float pN() {
        return this.qL;
    }

    float pO() {
        float f = this.qL;
        return (Math.max(f, this.qI + this.aot + (f / 2.0f)) * 2.0f) + ((this.qL + this.aot) * 2.0f);
    }

    float pP() {
        float f = this.qL;
        return (Math.max(f, this.qI + this.aot + ((f * 1.5f) / 2.0f)) * 2.0f) + (((this.qL * 1.5f) + this.aot) * 2.0f);
    }

    void setColor(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    ColorStateList getColor() {
        return this.aos;
    }
}
