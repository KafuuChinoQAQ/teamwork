package android.support.design.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
class k extends android.support.v7.d.a.a {
    static final double qE = Math.cos(Math.toRadians(45.0d));
    private float nr;
    final Paint qF;
    final Paint qG;
    final RectF qH;
    float qI;
    Path qJ;
    float qK;
    float qL;
    float qM;
    float qN;
    private boolean qO;
    private final int qP;
    private final int qQ;
    private final int qR;
    private boolean qS;
    private boolean qT;

    @Override // android.support.v7.d.a.a, android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public k(Context context, Drawable drawable, float f, float f2, float f3) {
        super(drawable);
        this.qO = true;
        this.qS = true;
        this.qT = false;
        this.qP = android.support.v4.content.a.m(context, android.support.design.a.c.design_fab_shadow_start_color);
        this.qQ = android.support.v4.content.a.m(context, android.support.design.a.c.design_fab_shadow_mid_color);
        this.qR = android.support.v4.content.a.m(context, android.support.design.a.c.design_fab_shadow_end_color);
        this.qF = new Paint(5);
        this.qF.setStyle(Paint.Style.FILL);
        this.qI = Math.round(f);
        this.qH = new RectF();
        this.qG = new Paint(this.qF);
        this.qG.setAntiAlias(false);
        d(f2, f3);
    }

    private static int r(float f) {
        int iRound = Math.round(f);
        return iRound % 2 == 1 ? iRound - 1 : iRound;
    }

    public void x(boolean z) {
        this.qS = z;
        invalidateSelf();
    }

    @Override // android.support.v7.d.a.a, android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        super.setAlpha(i);
        this.qF.setAlpha(i);
        this.qG.setAlpha(i);
    }

    @Override // android.support.v7.d.a.a, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        this.qO = true;
    }

    void d(float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            throw new IllegalArgumentException("invalid shadow size");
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
        this.qM = Math.round(fR * 1.5f);
        this.qK = fR2;
        this.qO = true;
        invalidateSelf();
    }

    @Override // android.support.v7.d.a.a, android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        int iCeil = (int) Math.ceil(a(this.qL, this.qI, this.qS));
        int iCeil2 = (int) Math.ceil(b(this.qL, this.qI, this.qS));
        rect.set(iCeil2, iCeil, iCeil2, iCeil);
        return true;
    }

    public static float a(float f, float f2, boolean z) {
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

    public static float b(float f, float f2, boolean z) {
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

    @Override // android.support.v7.d.a.a, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.qO) {
            f(getBounds());
            this.qO = false;
        }
        c(canvas);
        super.draw(canvas);
    }

    final void setRotation(float f) {
        if (this.nr != f) {
            this.nr = f;
            invalidateSelf();
        }
    }

    private void c(Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(this.nr, this.qH.centerX(), this.qH.centerY());
        float f = this.qI;
        float f2 = (-f) - this.qM;
        float f3 = f * 2.0f;
        boolean z = this.qH.width() - f3 > 0.0f;
        boolean z2 = this.qH.height() - f3 > 0.0f;
        float f4 = this.qN;
        float f5 = f / ((f4 - (0.5f * f4)) + f);
        float f6 = f / ((f4 - (0.25f * f4)) + f);
        float f7 = f / ((f4 - (f4 * 1.0f)) + f);
        int iSave2 = canvas.save();
        canvas.translate(this.qH.left + f, this.qH.top + f);
        canvas.scale(f5, f6);
        canvas.drawPath(this.qJ, this.qF);
        if (z) {
            canvas.scale(1.0f / f5, 1.0f);
            canvas.drawRect(0.0f, f2, this.qH.width() - f3, -this.qI, this.qG);
        }
        canvas.restoreToCount(iSave2);
        int iSave3 = canvas.save();
        canvas.translate(this.qH.right - f, this.qH.bottom - f);
        canvas.scale(f5, f7);
        canvas.rotate(180.0f);
        canvas.drawPath(this.qJ, this.qF);
        if (z) {
            canvas.scale(1.0f / f5, 1.0f);
            canvas.drawRect(0.0f, f2, this.qH.width() - f3, (-this.qI) + this.qM, this.qG);
        }
        canvas.restoreToCount(iSave3);
        int iSave4 = canvas.save();
        canvas.translate(this.qH.left + f, this.qH.bottom - f);
        canvas.scale(f5, r6);
        canvas.rotate(270.0f);
        canvas.drawPath(this.qJ, this.qF);
        if (z2) {
            canvas.scale(1.0f / f7, 1.0f);
            canvas.drawRect(0.0f, f2, this.qH.height() - f3, -this.qI, this.qG);
        }
        canvas.restoreToCount(iSave4);
        int iSave5 = canvas.save();
        canvas.translate(this.qH.right - f, this.qH.top + f);
        canvas.scale(f5, f6);
        canvas.rotate(90.0f);
        canvas.drawPath(this.qJ, this.qF);
        if (z2) {
            canvas.scale(1.0f / f6, 1.0f);
            canvas.drawRect(0.0f, f2, this.qH.height() - f3, -this.qI, this.qG);
        }
        canvas.restoreToCount(iSave5);
        canvas.restoreToCount(iSave);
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
        float f3 = -rectF2.top;
        if (f3 > 0.0f) {
            float f4 = this.qI / f3;
            this.qF.setShader(new RadialGradient(0.0f, 0.0f, f3, new int[]{0, this.qP, this.qQ, this.qR}, new float[]{0.0f, f4, ((1.0f - f4) / 2.0f) + f4, 1.0f}, Shader.TileMode.CLAMP));
        }
        this.qG.setShader(new LinearGradient(0.0f, rectF.top, 0.0f, rectF2.top, new int[]{this.qP, this.qQ, this.qR}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.qG.setAntiAlias(false);
    }

    private void f(Rect rect) {
        float f = this.qL * 1.5f;
        this.qH.set(rect.left + this.qL, rect.top + f, rect.right - this.qL, rect.bottom - f);
        gE().setBounds((int) this.qH.left, (int) this.qH.top, (int) this.qH.right, (int) this.qH.bottom);
        dB();
    }

    public void s(float f) {
        d(f, this.qL);
    }

    public float dC() {
        return this.qN;
    }
}
