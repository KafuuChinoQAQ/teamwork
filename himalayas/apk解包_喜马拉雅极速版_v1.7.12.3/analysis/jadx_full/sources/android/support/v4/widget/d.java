package android.support.v4.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.tencent.smtt.sdk.WebView;

/* JADX INFO: loaded from: classes.dex */
public class d extends Drawable implements Animatable {
    private Animator CF;
    private final a PE = new a();
    private Resources PF;
    private float PG;
    private boolean PH;
    private float nr;
    private static final Interpolator lw = new LinearInterpolator();
    private static final Interpolator PC = new android.support.v4.view.b.b();
    private static final int[] PD = {WebView.NIGHT_MODE_COLOR};

    private int a(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public d(Context context) {
        this.PF = ((Context) android.support.v4.f.l.as(context)).getResources();
        this.PE.setColors(PD);
        setStrokeWidth(2.5f);
        ig();
    }

    private void g(float f, float f2, float f3, float f4) {
        a aVar = this.PE;
        float f5 = this.PF.getDisplayMetrics().density;
        aVar.setStrokeWidth(f2 * f5);
        aVar.K(f * f5);
        aVar.co(0);
        aVar.r(f3 * f5, f4 * f5);
    }

    public void cn(int i) {
        if (i == 0) {
            g(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            g(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    public void setStrokeWidth(float f) {
        this.PE.setStrokeWidth(f);
        invalidateSelf();
    }

    public void ab(boolean z) {
        this.PE.ac(z);
        invalidateSelf();
    }

    public void G(float f) {
        this.PE.G(f);
        invalidateSelf();
    }

    public void q(float f, float f2) {
        this.PE.I(f);
        this.PE.J(f2);
        invalidateSelf();
    }

    public void H(float f) {
        this.PE.setRotation(f);
        invalidateSelf();
    }

    public void setColorSchemeColors(int... iArr) {
        this.PE.setColors(iArr);
        this.PE.co(0);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.nr, bounds.exactCenterX(), bounds.exactCenterY());
        this.PE.draw(canvas, bounds);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.PE.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.PE.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.PE.setColorFilter(colorFilter);
        invalidateSelf();
    }

    private void setRotation(float f) {
        this.nr = f;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.CF.isRunning();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.CF.cancel();
        this.PE.iq();
        if (this.PE.io() != this.PE.ik()) {
            this.PH = true;
            this.CF.setDuration(666L);
            this.CF.start();
        } else {
            this.PE.co(0);
            this.PE.ir();
            this.CF.setDuration(1332L);
            this.CF.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.CF.cancel();
        setRotation(0.0f);
        this.PE.ac(false);
        this.PE.co(0);
        this.PE.ir();
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f, a aVar) {
        if (f > 0.75f) {
            aVar.setColor(a((f - 0.75f) / 0.25f, aVar.in(), aVar.ih()));
        } else {
            aVar.setColor(aVar.in());
        }
    }

    private void b(float f, a aVar) {
        a(f, aVar);
        float fFloor = (float) (Math.floor(aVar.ip() / 0.8f) + 1.0d);
        aVar.I(aVar.il() + (((aVar.im() - 0.01f) - aVar.il()) * f));
        aVar.J(aVar.im());
        aVar.setRotation(aVar.ip() + ((fFloor - aVar.ip()) * f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(float f, a aVar, boolean z) {
        float fIl;
        float interpolation;
        if (this.PH) {
            b(f, aVar);
            return;
        }
        if (f != 1.0f || z) {
            float fIp = aVar.ip();
            if (f < 0.5f) {
                float fIl2 = aVar.il();
                fIl = (PC.getInterpolation(f / 0.5f) * 0.79f) + 0.01f + fIl2;
                interpolation = fIl2;
            } else {
                fIl = aVar.il() + 0.79f;
                interpolation = fIl - (((1.0f - PC.getInterpolation((f - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
            }
            float f2 = fIp + (0.20999998f * f);
            float f3 = (f + this.PG) * 216.0f;
            aVar.I(interpolation);
            aVar.J(fIl);
            aVar.setRotation(f2);
            setRotation(f3);
        }
    }

    private void ig() {
        final a aVar = this.PE;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.v4.widget.d.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d.this.a(fFloatValue, aVar);
                d.this.a(fFloatValue, aVar, false);
                d.this.invalidateSelf();
            }
        });
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(lw);
        valueAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: android.support.v4.widget.d.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                d.this.PG = 0.0f;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                d.this.a(1.0f, aVar, true);
                aVar.iq();
                aVar.ij();
                if (d.this.PH) {
                    d.this.PH = false;
                    animator.cancel();
                    animator.setDuration(1332L);
                    animator.start();
                    aVar.ac(false);
                    return;
                }
                d.this.PG += 1.0f;
            }
        });
        this.CF = valueAnimatorOfFloat;
    }

    private static class a {
        int HM;
        int[] PP;
        int PQ;
        float PR;
        float PS;
        float PT;
        boolean PU;
        Path PV;
        float PX;
        int PY;
        int PZ;
        final RectF PK = new RectF();
        final Paint ng = new Paint();
        final Paint PL = new Paint();
        final Paint PM = new Paint();
        float PN = 0.0f;
        float PO = 0.0f;
        float nr = 0.0f;
        float ux = 5.0f;
        float PW = 1.0f;
        int Qa = 255;

        a() {
            this.ng.setStrokeCap(Paint.Cap.SQUARE);
            this.ng.setAntiAlias(true);
            this.ng.setStyle(Paint.Style.STROKE);
            this.PL.setStyle(Paint.Style.FILL);
            this.PL.setAntiAlias(true);
            this.PM.setColor(0);
        }

        void r(float f, float f2) {
            this.PY = (int) f;
            this.PZ = (int) f2;
        }

        void draw(Canvas canvas, Rect rect) {
            RectF rectF = this.PK;
            float f = this.PX;
            float fMin = (this.ux / 2.0f) + f;
            if (f <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.PY * this.PW) / 2.0f, this.ux / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f2 = this.PN;
            float f3 = this.nr;
            float f4 = (f2 + f3) * 360.0f;
            float f5 = ((this.PO + f3) * 360.0f) - f4;
            this.ng.setColor(this.HM);
            this.ng.setAlpha(this.Qa);
            float f6 = this.ux / 2.0f;
            rectF.inset(f6, f6);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.PM);
            float f7 = -f6;
            rectF.inset(f7, f7);
            canvas.drawArc(rectF, f4, f5, false, this.ng);
            a(canvas, f4, f5, rectF);
        }

        void a(Canvas canvas, float f, float f2, RectF rectF) {
            if (this.PU) {
                Path path = this.PV;
                if (path == null) {
                    this.PV = new Path();
                    this.PV.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f3 = (this.PY * this.PW) / 2.0f;
                this.PV.moveTo(0.0f, 0.0f);
                this.PV.lineTo(this.PY * this.PW, 0.0f);
                Path path2 = this.PV;
                float f4 = this.PY;
                float f5 = this.PW;
                path2.lineTo((f4 * f5) / 2.0f, this.PZ * f5);
                this.PV.offset((fMin + rectF.centerX()) - f3, rectF.centerY() + (this.ux / 2.0f));
                this.PV.close();
                this.PL.setColor(this.HM);
                this.PL.setAlpha(this.Qa);
                canvas.save();
                canvas.rotate(f + f2, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.PV, this.PL);
                canvas.restore();
            }
        }

        void setColors(int[] iArr) {
            this.PP = iArr;
            co(0);
        }

        void setColor(int i) {
            this.HM = i;
        }

        void co(int i) {
            this.PQ = i;
            this.HM = this.PP[this.PQ];
        }

        int ih() {
            return this.PP[ii()];
        }

        int ii() {
            return (this.PQ + 1) % this.PP.length;
        }

        void ij() {
            co(ii());
        }

        void setColorFilter(ColorFilter colorFilter) {
            this.ng.setColorFilter(colorFilter);
        }

        void setAlpha(int i) {
            this.Qa = i;
        }

        int getAlpha() {
            return this.Qa;
        }

        void setStrokeWidth(float f) {
            this.ux = f;
            this.ng.setStrokeWidth(f);
        }

        void I(float f) {
            this.PN = f;
        }

        float ik() {
            return this.PN;
        }

        float il() {
            return this.PR;
        }

        float im() {
            return this.PS;
        }

        int in() {
            return this.PP[this.PQ];
        }

        void J(float f) {
            this.PO = f;
        }

        float io() {
            return this.PO;
        }

        void setRotation(float f) {
            this.nr = f;
        }

        void K(float f) {
            this.PX = f;
        }

        void ac(boolean z) {
            if (this.PU != z) {
                this.PU = z;
            }
        }

        void G(float f) {
            if (f != this.PW) {
                this.PW = f;
            }
        }

        float ip() {
            return this.PT;
        }

        void iq() {
            this.PR = this.PN;
            this.PS = this.PO;
            this.PT = this.nr;
        }

        void ir() {
            this.PR = 0.0f;
            this.PS = 0.0f;
            this.PT = 0.0f;
            I(0.0f);
            J(0.0f);
            setRotation(0.0f);
        }
    }
}
