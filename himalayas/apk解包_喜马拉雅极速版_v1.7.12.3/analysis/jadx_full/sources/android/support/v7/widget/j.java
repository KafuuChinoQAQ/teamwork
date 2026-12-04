package android.support.v7.widget;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes.dex */
class j {
    private final CompoundButton afM;
    private ColorStateList afN = null;
    private PorterDuff.Mode afO = null;
    private boolean afP = false;
    private boolean afQ = false;
    private boolean afR;

    j(CompoundButton compoundButton) {
        this.afM = compoundButton;
    }

    void a(AttributeSet attributeSet, int i) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.afM.getContext().obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.CompoundButton, i, 0);
        try {
            if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.CompoundButton_android_button) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.CompoundButton_android_button, 0)) != 0) {
                this.afM.setButtonDrawable(android.support.v7.c.a.b.k(this.afM.getContext(), resourceId));
            }
            if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.CompoundButton_buttonTint)) {
                android.support.v4.widget.e.a(this.afM, typedArrayObtainStyledAttributes.getColorStateList(android.support.v7.a.a.j.CompoundButton_buttonTint));
            }
            if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.CompoundButton_buttonTintMode)) {
                android.support.v4.widget.e.a(this.afM, ad.a(typedArrayObtainStyledAttributes.getInt(android.support.v7.a.a.j.CompoundButton_buttonTintMode, -1), null));
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    void setSupportButtonTintList(ColorStateList colorStateList) {
        this.afN = colorStateList;
        this.afP = true;
        mO();
    }

    ColorStateList getSupportButtonTintList() {
        return this.afN;
    }

    void setSupportButtonTintMode(PorterDuff.Mode mode) {
        this.afO = mode;
        this.afQ = true;
        mO();
    }

    PorterDuff.Mode getSupportButtonTintMode() {
        return this.afO;
    }

    void mN() {
        if (this.afR) {
            this.afR = false;
        } else {
            this.afR = true;
            mO();
        }
    }

    void mO() {
        Drawable drawableA = android.support.v4.widget.e.a(this.afM);
        if (drawableA != null) {
            if (this.afP || this.afQ) {
                Drawable drawableMutate = android.support.v4.a.a.a.k(drawableA).mutate();
                if (this.afP) {
                    android.support.v4.a.a.a.a(drawableMutate, this.afN);
                }
                if (this.afQ) {
                    android.support.v4.a.a.a.a(drawableMutate, this.afO);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.afM.getDrawableState());
                }
                this.afM.setButtonDrawable(drawableMutate);
            }
        }
    }

    int dB(int i) {
        Drawable drawableA;
        return (Build.VERSION.SDK_INT >= 17 || (drawableA = android.support.v4.widget.e.a(this.afM)) == null) ? i : i + drawableA.getIntrinsicWidth();
    }
}
