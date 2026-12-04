package android.support.v7.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class i {
    private bc afI;
    private bc afJ;
    private bc afK;
    private final View mV;
    private int afH = -1;
    private final k afG = k.mP();

    i(View view) {
        this.mV = view;
    }

    void a(AttributeSet attributeSet, int i) {
        be beVarA = be.a(this.mV.getContext(), attributeSet, android.support.v7.a.a.j.ViewBackgroundHelper, i, 0);
        try {
            if (beVarA.hasValue(android.support.v7.a.a.j.ViewBackgroundHelper_android_background)) {
                this.afH = beVarA.getResourceId(android.support.v7.a.a.j.ViewBackgroundHelper_android_background, -1);
                ColorStateList colorStateListU = this.afG.u(this.mV.getContext(), this.afH);
                if (colorStateListU != null) {
                    d(colorStateListU);
                }
            }
            if (beVarA.hasValue(android.support.v7.a.a.j.ViewBackgroundHelper_backgroundTint)) {
                android.support.v4.view.t.a(this.mV, beVarA.getColorStateList(android.support.v7.a.a.j.ViewBackgroundHelper_backgroundTint));
            }
            if (beVarA.hasValue(android.support.v7.a.a.j.ViewBackgroundHelper_backgroundTintMode)) {
                android.support.v4.view.t.a(this.mV, ad.a(beVarA.getInt(android.support.v7.a.a.j.ViewBackgroundHelper_backgroundTintMode, -1), null));
            }
        } finally {
            beVarA.recycle();
        }
    }

    void dA(int i) {
        this.afH = i;
        k kVar = this.afG;
        d(kVar != null ? kVar.u(this.mV.getContext(), i) : null);
        mL();
    }

    void r(Drawable drawable) {
        this.afH = -1;
        d(null);
        mL();
    }

    void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (this.afJ == null) {
            this.afJ = new bc();
        }
        bc bcVar = this.afJ;
        bcVar.arO = colorStateList;
        bcVar.arQ = true;
        mL();
    }

    ColorStateList getSupportBackgroundTintList() {
        bc bcVar = this.afJ;
        if (bcVar != null) {
            return bcVar.arO;
        }
        return null;
    }

    void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.afJ == null) {
            this.afJ = new bc();
        }
        bc bcVar = this.afJ;
        bcVar.vl = mode;
        bcVar.arP = true;
        mL();
    }

    PorterDuff.Mode getSupportBackgroundTintMode() {
        bc bcVar = this.afJ;
        if (bcVar != null) {
            return bcVar.vl;
        }
        return null;
    }

    void mL() {
        Drawable background = this.mV.getBackground();
        if (background != null) {
            if (mM() && s(background)) {
                return;
            }
            bc bcVar = this.afJ;
            if (bcVar != null) {
                k.a(background, bcVar, this.mV.getDrawableState());
                return;
            }
            bc bcVar2 = this.afI;
            if (bcVar2 != null) {
                k.a(background, bcVar2, this.mV.getDrawableState());
            }
        }
    }

    void d(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.afI == null) {
                this.afI = new bc();
            }
            bc bcVar = this.afI;
            bcVar.arO = colorStateList;
            bcVar.arQ = true;
        } else {
            this.afI = null;
        }
        mL();
    }

    private boolean mM() {
        int i = Build.VERSION.SDK_INT;
        if (i > 21) {
            return this.afI != null;
        }
        return i == 21;
    }

    private boolean s(Drawable drawable) {
        if (this.afK == null) {
            this.afK = new bc();
        }
        bc bcVar = this.afK;
        bcVar.clear();
        ColorStateList colorStateListAA = android.support.v4.view.t.aA(this.mV);
        if (colorStateListAA != null) {
            bcVar.arQ = true;
            bcVar.arO = colorStateListAA;
        }
        PorterDuff.Mode modeAB = android.support.v4.view.t.aB(this.mV);
        if (modeAB != null) {
            bcVar.arP = true;
            bcVar.vl = modeAB;
        }
        if (!bcVar.arQ && !bcVar.arP) {
            return false;
        }
        k.a(drawable, bcVar, this.mV.getDrawableState());
        return true;
    }
}
