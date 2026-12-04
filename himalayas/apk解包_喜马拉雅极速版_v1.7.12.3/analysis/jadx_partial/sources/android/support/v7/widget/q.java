package android.support.v7.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
class q {
    private int BK = 0;
    final TextView agL;
    private bc agM;
    private bc agN;
    private bc agO;
    private bc agP;
    private final s agQ;
    private Typeface agR;
    private boolean agS;

    static q d(TextView textView) {
        if (Build.VERSION.SDK_INT >= 17) {
            return new r(textView);
        }
        return new q(textView);
    }

    q(TextView textView) {
        this.agL = textView;
        this.agQ = new s(this.agL);
    }

    @SuppressLint({"NewApi"})
    void a(AttributeSet attributeSet, int i) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        boolean z;
        boolean z2;
        Context context = this.agL.getContext();
        k kVarMP = k.mP();
        be beVarA = be.a(context, attributeSet, android.support.v7.a.a.j.AppCompatTextHelper, i, 0);
        int resourceId = beVarA.getResourceId(android.support.v7.a.a.j.AppCompatTextHelper_android_textAppearance, -1);
        if (beVarA.hasValue(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableLeft)) {
            this.agM = a(context, kVarMP, beVarA.getResourceId(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if (beVarA.hasValue(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableTop)) {
            this.agN = a(context, kVarMP, beVarA.getResourceId(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableTop, 0));
        }
        if (beVarA.hasValue(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableRight)) {
            this.agO = a(context, kVarMP, beVarA.getResourceId(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableRight, 0));
        }
        if (beVarA.hasValue(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableBottom)) {
            this.agP = a(context, kVarMP, beVarA.getResourceId(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableBottom, 0));
        }
        beVarA.recycle();
        boolean z3 = this.agL.getTransformationMethod() instanceof PasswordTransformationMethod;
        boolean z4 = true;
        ColorStateList colorStateList3 = null;
        if (resourceId != -1) {
            be beVarA2 = be.a(context, resourceId, android.support.v7.a.a.j.TextAppearance);
            if (z3 || !beVarA2.hasValue(android.support.v7.a.a.j.TextAppearance_textAllCaps)) {
                z = false;
                z2 = false;
            } else {
                z2 = beVarA2.getBoolean(android.support.v7.a.a.j.TextAppearance_textAllCaps, false);
                z = true;
            }
            a(context, beVarA2);
            if (Build.VERSION.SDK_INT < 23) {
                ColorStateList colorStateList4 = beVarA2.hasValue(android.support.v7.a.a.j.TextAppearance_android_textColor) ? beVarA2.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColor) : null;
                colorStateList2 = beVarA2.hasValue(android.support.v7.a.a.j.TextAppearance_android_textColorHint) ? beVarA2.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColorHint) : null;
                if (beVarA2.hasValue(android.support.v7.a.a.j.TextAppearance_android_textColorLink)) {
                    ColorStateList colorStateList5 = colorStateList4;
                    colorStateList = beVarA2.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColorLink);
                    colorStateList3 = colorStateList5;
                } else {
                    ColorStateList colorStateList6 = colorStateList4;
                    colorStateList = null;
                    colorStateList3 = colorStateList6;
                }
            } else {
                colorStateList = null;
                colorStateList2 = null;
            }
            beVarA2.recycle();
        } else {
            colorStateList = null;
            colorStateList2 = null;
            z = false;
            z2 = false;
        }
        be beVarA3 = be.a(context, attributeSet, android.support.v7.a.a.j.TextAppearance, i, 0);
        if (z3 || !beVarA3.hasValue(android.support.v7.a.a.j.TextAppearance_textAllCaps)) {
            z4 = z;
        } else {
            z2 = beVarA3.getBoolean(android.support.v7.a.a.j.TextAppearance_textAllCaps, false);
        }
        if (Build.VERSION.SDK_INT < 23) {
            if (beVarA3.hasValue(android.support.v7.a.a.j.TextAppearance_android_textColor)) {
                colorStateList3 = beVarA3.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColor);
            }
            if (beVarA3.hasValue(android.support.v7.a.a.j.TextAppearance_android_textColorHint)) {
                colorStateList2 = beVarA3.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColorHint);
            }
            if (beVarA3.hasValue(android.support.v7.a.a.j.TextAppearance_android_textColorLink)) {
                colorStateList = beVarA3.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColorLink);
            }
        }
        a(context, beVarA3);
        beVarA3.recycle();
        if (colorStateList3 != null) {
            this.agL.setTextColor(colorStateList3);
        }
        if (colorStateList2 != null) {
            this.agL.setHintTextColor(colorStateList2);
        }
        if (colorStateList != null) {
            this.agL.setLinkTextColor(colorStateList);
        }
        if (!z3 && z4) {
            setAllCaps(z2);
        }
        Typeface typeface = this.agR;
        if (typeface != null) {
            this.agL.setTypeface(typeface, this.BK);
        }
        this.agQ.a(attributeSet, i);
        if (!android.support.v4.widget.b.Pw || this.agQ.getAutoSizeTextType() == 0) {
            return;
        }
        int[] autoSizeTextAvailableSizes = this.agQ.getAutoSizeTextAvailableSizes();
        if (autoSizeTextAvailableSizes.length > 0) {
            if (this.agL.getAutoSizeStepGranularity() != -1.0f) {
                this.agL.setAutoSizeTextTypeUniformWithConfiguration(this.agQ.getAutoSizeMinTextSize(), this.agQ.getAutoSizeMaxTextSize(), this.agQ.getAutoSizeStepGranularity(), 0);
            } else {
                this.agL.setAutoSizeTextTypeUniformWithPresetSizes(autoSizeTextAvailableSizes, 0);
            }
        }
    }

    private void a(Context context, be beVar) {
        String string;
        this.BK = beVar.getInt(android.support.v7.a.a.j.TextAppearance_android_textStyle, this.BK);
        boolean z = true;
        if (beVar.hasValue(android.support.v7.a.a.j.TextAppearance_android_fontFamily) || beVar.hasValue(android.support.v7.a.a.j.TextAppearance_fontFamily)) {
            this.agR = null;
            int i = beVar.hasValue(android.support.v7.a.a.j.TextAppearance_fontFamily) ? android.support.v7.a.a.j.TextAppearance_fontFamily : android.support.v7.a.a.j.TextAppearance_android_fontFamily;
            if (!context.isRestricted()) {
                final WeakReference weakReference = new WeakReference(this.agL);
                try {
                    this.agR = beVar.a(i, this.BK, new android.support.v4.content.a.b.a() { // from class: android.support.v7.widget.q.1
                        @Override // android.support.v4.content.a.b.a
                        public void bo(int i2) {
                        }

                        @Override // android.support.v4.content.a.b.a
                        public void d(Typeface typeface) {
                            q.this.a((WeakReference<TextView>) weakReference, typeface);
                        }
                    });
                    if (this.agR != null) {
                        z = false;
                    }
                    this.agS = z;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.agR != null || (string = beVar.getString(i)) == null) {
                return;
            }
            this.agR = Typeface.create(string, this.BK);
            return;
        }
        if (beVar.hasValue(android.support.v7.a.a.j.TextAppearance_android_typeface)) {
            this.agS = false;
            switch (beVar.getInt(android.support.v7.a.a.j.TextAppearance_android_typeface, 1)) {
                case 1:
                    this.agR = Typeface.SANS_SERIF;
                    break;
                case 2:
                    this.agR = Typeface.SERIF;
                    break;
                case 3:
                    this.agR = Typeface.MONOSPACE;
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(WeakReference<TextView> weakReference, Typeface typeface) {
        if (this.agS) {
            this.agR = typeface;
            TextView textView = weakReference.get();
            if (textView != null) {
                textView.setTypeface(typeface, this.BK);
            }
        }
    }

    void x(Context context, int i) {
        ColorStateList colorStateList;
        be beVarA = be.a(context, i, android.support.v7.a.a.j.TextAppearance);
        if (beVarA.hasValue(android.support.v7.a.a.j.TextAppearance_textAllCaps)) {
            setAllCaps(beVarA.getBoolean(android.support.v7.a.a.j.TextAppearance_textAllCaps, false));
        }
        if (Build.VERSION.SDK_INT < 23 && beVarA.hasValue(android.support.v7.a.a.j.TextAppearance_android_textColor) && (colorStateList = beVarA.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColor)) != null) {
            this.agL.setTextColor(colorStateList);
        }
        a(context, beVarA);
        beVarA.recycle();
        Typeface typeface = this.agR;
        if (typeface != null) {
            this.agL.setTypeface(typeface, this.BK);
        }
    }

    void setAllCaps(boolean z) {
        this.agL.setAllCaps(z);
    }

    void mV() {
        if (this.agM == null && this.agN == null && this.agO == null && this.agP == null) {
            return;
        }
        Drawable[] compoundDrawables = this.agL.getCompoundDrawables();
        a(compoundDrawables[0], this.agM);
        a(compoundDrawables[1], this.agN);
        a(compoundDrawables[2], this.agO);
        a(compoundDrawables[3], this.agP);
    }

    final void a(Drawable drawable, bc bcVar) {
        if (drawable == null || bcVar == null) {
            return;
        }
        k.a(drawable, bcVar, this.agL.getDrawableState());
    }

    protected static bc a(Context context, k kVar, int i) {
        ColorStateList colorStateListU = kVar.u(context, i);
        if (colorStateListU == null) {
            return null;
        }
        bc bcVar = new bc();
        bcVar.arQ = true;
        bcVar.arO = colorStateListU;
        return bcVar;
    }

    void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (android.support.v4.widget.b.Pw) {
            return;
        }
        mW();
    }

    void setTextSize(int i, float f) {
        if (android.support.v4.widget.b.Pw || mX()) {
            return;
        }
        e(i, f);
    }

    void mW() {
        this.agQ.mW();
    }

    boolean mX() {
        return this.agQ.mX();
    }

    private void e(int i, float f) {
        this.agQ.e(i, f);
    }

    void setAutoSizeTextTypeWithDefaults(int i) {
        this.agQ.setAutoSizeTextTypeWithDefaults(i);
    }

    void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) throws IllegalArgumentException {
        this.agQ.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
    }

    void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) throws IllegalArgumentException {
        this.agQ.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
    }

    int getAutoSizeTextType() {
        return this.agQ.getAutoSizeTextType();
    }

    int getAutoSizeStepGranularity() {
        return this.agQ.getAutoSizeStepGranularity();
    }

    int getAutoSizeMinTextSize() {
        return this.agQ.getAutoSizeMinTextSize();
    }

    int getAutoSizeMaxTextSize() {
        return this.agQ.getAutoSizeMaxTextSize();
    }

    int[] getAutoSizeTextAvailableSizes() {
        return this.agQ.getAutoSizeTextAvailableSizes();
    }
}
