package android.support.design.widget;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class j extends i {
    private InsetDrawable qo;

    @Override // android.support.design.widget.i
    void dl() {
    }

    @Override // android.support.design.widget.i
    /* JADX INFO: renamed from: do */
    boolean mo0do() {
        return false;
    }

    @Override // android.support.design.widget.i
    void e(int[] iArr) {
    }

    j(VisibilityAwareImageButton visibilityAwareImageButton, l lVar) {
        super(visibilityAwareImageButton, lVar);
    }

    @Override // android.support.design.widget.i
    void a(ColorStateList colorStateList, PorterDuff.Mode mode, int i, int i2) {
        Drawable layerDrawable;
        this.pX = android.support.v4.a.a.a.k(dr());
        android.support.v4.a.a.a.a(this.pX, colorStateList);
        if (mode != null) {
            android.support.v4.a.a.a.a(this.pX, mode);
        }
        if (i2 > 0) {
            this.pZ = a(i2, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{this.pZ, this.pX});
        } else {
            this.pZ = null;
            layerDrawable = this.pX;
        }
        this.pY = new RippleDrawable(ColorStateList.valueOf(i), layerDrawable, null);
        this.qa = this.pY;
        this.qf.setBackgroundDrawable(this.pY);
    }

    @Override // android.support.design.widget.i
    void setRippleColor(int i) {
        if (this.pY instanceof RippleDrawable) {
            ((RippleDrawable) this.pY).setColor(ColorStateList.valueOf(i));
        } else {
            super.setRippleColor(i);
        }
    }

    @Override // android.support.design.widget.i
    void c(float f, float f2) {
        if (Build.VERSION.SDK_INT == 21) {
            if (this.qe.isEnabled()) {
                this.qe.setElevation(f);
                if (this.qe.isFocused() || this.qe.isPressed()) {
                    this.qe.setTranslationZ(f2);
                } else {
                    this.qe.setTranslationZ(0.0f);
                }
            } else {
                this.qe.setElevation(0.0f);
                this.qe.setTranslationZ(0.0f);
            }
        } else {
            StateListAnimator stateListAnimator = new StateListAnimator();
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(ObjectAnimator.ofFloat(this.qe, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.qe, (Property<VisibilityAwareImageButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
            animatorSet.setInterpolator(pT);
            stateListAnimator.addState(PRESSED_ENABLED_STATE_SET, animatorSet);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(ObjectAnimator.ofFloat(this.qe, "elevation", f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.qe, (Property<VisibilityAwareImageButton, Float>) View.TRANSLATION_Z, f2).setDuration(100L));
            animatorSet2.setInterpolator(pT);
            stateListAnimator.addState(qd, animatorSet2);
            AnimatorSet animatorSet3 = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(this.qe, "elevation", f).setDuration(0L));
            if (Build.VERSION.SDK_INT >= 22 && Build.VERSION.SDK_INT <= 24) {
                arrayList.add(ObjectAnimator.ofFloat(this.qe, (Property<VisibilityAwareImageButton, Float>) View.TRANSLATION_Z, this.qe.getTranslationZ()).setDuration(100L));
            }
            arrayList.add(ObjectAnimator.ofFloat(this.qe, (Property<VisibilityAwareImageButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet3.playSequentially((Animator[]) arrayList.toArray(new ObjectAnimator[0]));
            animatorSet3.setInterpolator(pT);
            stateListAnimator.addState(ENABLED_STATE_SET, animatorSet3);
            AnimatorSet animatorSet4 = new AnimatorSet();
            animatorSet4.play(ObjectAnimator.ofFloat(this.qe, "elevation", 0.0f).setDuration(0L)).with(ObjectAnimator.ofFloat(this.qe, (Property<VisibilityAwareImageButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(0L));
            animatorSet4.setInterpolator(pT);
            stateListAnimator.addState(EMPTY_STATE_SET, animatorSet4);
            this.qe.setStateListAnimator(stateListAnimator);
        }
        if (this.qf.dk()) {
            dn();
        }
    }

    @Override // android.support.design.widget.i
    public float getElevation() {
        return this.qe.getElevation();
    }

    @Override // android.support.design.widget.i
    void dm() {
        dn();
    }

    @Override // android.support.design.widget.i
    void e(Rect rect) {
        if (this.qf.dk()) {
            this.qo = new InsetDrawable(this.pY, rect.left, rect.top, rect.right, rect.bottom);
            this.qf.setBackgroundDrawable(this.qo);
        } else {
            this.qf.setBackgroundDrawable(this.pY);
        }
    }

    @Override // android.support.design.widget.i
    e dp() {
        return new f();
    }

    @Override // android.support.design.widget.i
    GradientDrawable ds() {
        return new a();
    }

    @Override // android.support.design.widget.i
    void d(Rect rect) {
        if (this.qf.dk()) {
            float radius = this.qf.getRadius();
            float elevation = getElevation() + this.qc;
            int iCeil = (int) Math.ceil(k.b(elevation, radius, false));
            int iCeil2 = (int) Math.ceil(k.a(elevation, radius, false));
            rect.set(iCeil, iCeil2, iCeil, iCeil2);
            return;
        }
        rect.set(0, 0, 0, 0);
    }

    static class a extends GradientDrawable {
        @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }

        a() {
        }
    }
}
