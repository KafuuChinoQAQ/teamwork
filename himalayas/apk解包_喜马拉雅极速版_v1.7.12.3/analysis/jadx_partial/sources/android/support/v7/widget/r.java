package android.support.v7.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
class r extends q {
    private bc agV;
    private bc agW;

    r(TextView textView) {
        super(textView);
    }

    @Override // android.support.v7.widget.q
    void a(AttributeSet attributeSet, int i) {
        super.a(attributeSet, i);
        Context context = this.agL.getContext();
        k kVarMP = k.mP();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.AppCompatTextHelper, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableStart)) {
            this.agV = a(context, kVarMP, typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableStart, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableEnd)) {
            this.agW = a(context, kVarMP, typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AppCompatTextHelper_android_drawableEnd, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.support.v7.widget.q
    void mV() {
        super.mV();
        if (this.agV == null && this.agW == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.agL.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.agV);
        a(compoundDrawablesRelative[2], this.agW);
    }
}
