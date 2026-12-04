package android.support.design.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.support.v4.view.t;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
class i {
    private float nr;
    k pW;
    Drawable pX;
    Drawable pY;
    android.support.design.widget.e pZ;
    Drawable qa;
    float qb;
    float qc;
    final VisibilityAwareImageButton qe;
    final l qf;
    private ViewTreeObserver.OnPreDrawListener qg;
    static final Interpolator pT = android.support.design.widget.a.ly;
    static final int[] PRESSED_ENABLED_STATE_SET = {R.attr.state_pressed, R.attr.state_enabled};
    static final int[] qd = {R.attr.state_focused, R.attr.state_enabled};
    static final int[] ENABLED_STATE_SET = {R.attr.state_enabled};
    static final int[] EMPTY_STATE_SET = new int[0];
    int pU = 0;
    private final Rect ou = new Rect();
    private final n pV = new n();

    interface c {
        void di();

        void dj();
    }

    void dm() {
    }

    /* JADX INFO: renamed from: do, reason: not valid java name */
    boolean mo0do() {
        return true;
    }

    void e(Rect rect) {
    }

    i(VisibilityAwareImageButton visibilityAwareImageButton, l lVar) {
        this.qe = visibilityAwareImageButton;
        this.qf = lVar;
        this.pV.a(PRESSED_ENABLED_STATE_SET, a(new b()));
        this.pV.a(qd, a(new b()));
        this.pV.a(ENABLED_STATE_SET, a(new d()));
        this.pV.a(EMPTY_STATE_SET, a(new a()));
        this.nr = this.qe.getRotation();
    }

    void a(ColorStateList colorStateList, PorterDuff.Mode mode, int i, int i2) {
        Drawable[] drawableArr;
        this.pX = android.support.v4.a.a.a.k(dr());
        android.support.v4.a.a.a.a(this.pX, colorStateList);
        if (mode != null) {
            android.support.v4.a.a.a.a(this.pX, mode);
        }
        this.pY = android.support.v4.a.a.a.k(dr());
        android.support.v4.a.a.a.a(this.pY, aC(i));
        if (i2 > 0) {
            this.pZ = a(i2, colorStateList);
            drawableArr = new Drawable[]{this.pZ, this.pX, this.pY};
        } else {
            this.pZ = null;
            drawableArr = new Drawable[]{this.pX, this.pY};
        }
        this.qa = new LayerDrawable(drawableArr);
        Context context = this.qe.getContext();
        Drawable drawable = this.qa;
        float radius = this.qf.getRadius();
        float f = this.qb;
        this.pW = new k(context, drawable, radius, f, f + this.qc);
        this.pW.x(false);
        this.qf.setBackgroundDrawable(this.pW);
    }

    void setBackgroundTintList(ColorStateList colorStateList) {
        Drawable drawable = this.pX;
        if (drawable != null) {
            android.support.v4.a.a.a.a(drawable, colorStateList);
        }
        android.support.design.widget.e eVar = this.pZ;
        if (eVar != null) {
            eVar.a(colorStateList);
        }
    }

    void setBackgroundTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.pX;
        if (drawable != null) {
            android.support.v4.a.a.a.a(drawable, mode);
        }
    }

    void setRippleColor(int i) {
        Drawable drawable = this.pY;
        if (drawable != null) {
            android.support.v4.a.a.a.a(drawable, aC(i));
        }
    }

    final void setElevation(float f) {
        if (this.qb != f) {
            this.qb = f;
            c(f, this.qc);
        }
    }

    float getElevation() {
        return this.qb;
    }

    final void q(float f) {
        if (this.qc != f) {
            this.qc = f;
            c(this.qb, f);
        }
    }

    void c(float f, float f2) {
        k kVar = this.pW;
        if (kVar != null) {
            kVar.d(f, this.qc + f);
            dn();
        }
    }

    void e(int[] iArr) {
        this.pV.f(iArr);
    }

    void dl() {
        this.pV.jumpToCurrentState();
    }

    void a(final c cVar, final boolean z) {
        if (du()) {
            return;
        }
        this.qe.animate().cancel();
        if (dv()) {
            this.pU = 1;
            this.qe.animate().scaleX(0.0f).scaleY(0.0f).alpha(0.0f).setDuration(200L).setInterpolator(android.support.design.widget.a.ly).setListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.i.1
                private boolean qh;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    i.this.qe.k(0, z);
                    this.qh = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    this.qh = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    i iVar = i.this;
                    iVar.pU = 0;
                    if (this.qh) {
                        return;
                    }
                    iVar.qe.k(z ? 8 : 4, z);
                    c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.dj();
                    }
                }
            });
        } else {
            this.qe.k(z ? 8 : 4, z);
            if (cVar != null) {
                cVar.dj();
            }
        }
    }

    void b(final c cVar, final boolean z) {
        if (dt()) {
            return;
        }
        this.qe.animate().cancel();
        if (dv()) {
            this.pU = 2;
            if (this.qe.getVisibility() != 0) {
                this.qe.setAlpha(0.0f);
                this.qe.setScaleY(0.0f);
                this.qe.setScaleX(0.0f);
            }
            this.qe.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(200L).setInterpolator(android.support.design.widget.a.lz).setListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.i.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    i.this.qe.k(0, z);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    i.this.pU = 0;
                    c cVar2 = cVar;
                    if (cVar2 != null) {
                        cVar2.di();
                    }
                }
            });
            return;
        }
        this.qe.k(0, z);
        this.qe.setAlpha(1.0f);
        this.qe.setScaleY(1.0f);
        this.qe.setScaleX(1.0f);
        if (cVar != null) {
            cVar.di();
        }
    }

    final Drawable getContentBackground() {
        return this.qa;
    }

    final void dn() {
        Rect rect = this.ou;
        d(rect);
        e(rect);
        this.qf.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    void d(Rect rect) {
        this.pW.getPadding(rect);
    }

    void onAttachedToWindow() {
        if (mo0do()) {
            cT();
            this.qe.getViewTreeObserver().addOnPreDrawListener(this.qg);
        }
    }

    void onDetachedFromWindow() {
        if (this.qg != null) {
            this.qe.getViewTreeObserver().removeOnPreDrawListener(this.qg);
            this.qg = null;
        }
    }

    android.support.design.widget.e a(int i, ColorStateList colorStateList) {
        Context context = this.qe.getContext();
        android.support.design.widget.e eVarDp = dp();
        eVarDp.c(android.support.v4.content.a.m(context, android.support.design.a.c.design_fab_stroke_top_outer_color), android.support.v4.content.a.m(context, android.support.design.a.c.design_fab_stroke_top_inner_color), android.support.v4.content.a.m(context, android.support.design.a.c.design_fab_stroke_end_inner_color), android.support.v4.content.a.m(context, android.support.design.a.c.design_fab_stroke_end_outer_color));
        eVarDp.i(i);
        eVarDp.a(colorStateList);
        return eVarDp;
    }

    android.support.design.widget.e dp() {
        return new android.support.design.widget.e();
    }

    void dq() {
        float rotation = this.qe.getRotation();
        if (this.nr != rotation) {
            this.nr = rotation;
            dw();
        }
    }

    private void cT() {
        if (this.qg == null) {
            this.qg = new ViewTreeObserver.OnPreDrawListener() { // from class: android.support.design.widget.i.3
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    i.this.dq();
                    return true;
                }
            };
        }
    }

    GradientDrawable dr() {
        GradientDrawable gradientDrawableDs = ds();
        gradientDrawableDs.setShape(1);
        gradientDrawableDs.setColor(-1);
        return gradientDrawableDs;
    }

    GradientDrawable ds() {
        return new GradientDrawable();
    }

    boolean dt() {
        if (this.qe.getVisibility() != 0) {
            return this.pU == 2;
        }
        return this.pU != 1;
    }

    boolean du() {
        if (this.qe.getVisibility() == 0) {
            return this.pU == 1;
        }
        return this.pU != 2;
    }

    private ValueAnimator a(e eVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(pT);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(eVar);
        valueAnimator.addUpdateListener(eVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    private abstract class e extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {
        private boolean ql;
        private float qm;
        private float qn;

        protected abstract float dx();

        private e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (!this.ql) {
                this.qm = i.this.pW.dC();
                this.qn = dx();
                this.ql = true;
            }
            k kVar = i.this.pW;
            float f = this.qm;
            kVar.s(f + ((this.qn - f) * valueAnimator.getAnimatedFraction()));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            i.this.pW.s(this.qn);
            this.ql = false;
        }
    }

    private class d extends e {
        d() {
            super();
        }

        @Override // android.support.design.widget.i.e
        protected float dx() {
            return i.this.qb;
        }
    }

    private class b extends e {
        b() {
            super();
        }

        @Override // android.support.design.widget.i.e
        protected float dx() {
            return i.this.qb + i.this.qc;
        }
    }

    private class a extends e {
        @Override // android.support.design.widget.i.e
        protected float dx() {
            return 0.0f;
        }

        a() {
            super();
        }
    }

    private static ColorStateList aC(int i) {
        return new ColorStateList(new int[][]{qd, PRESSED_ENABLED_STATE_SET, new int[0]}, new int[]{i, i, 0});
    }

    private boolean dv() {
        return t.aE(this.qe) && !this.qe.isInEditMode();
    }

    private void dw() {
        if (Build.VERSION.SDK_INT == 19) {
            if (this.nr % 90.0f != 0.0f) {
                if (this.qe.getLayerType() != 1) {
                    this.qe.setLayerType(1, null);
                }
            } else if (this.qe.getLayerType() != 0) {
                this.qe.setLayerType(0, null);
            }
        }
        k kVar = this.pW;
        if (kVar != null) {
            kVar.setRotation(-this.nr);
        }
        android.support.design.widget.e eVar = this.pZ;
        if (eVar != null) {
            eVar.setRotation(-this.nr);
        }
    }
}
