package com.cmcm.cmgame.view.tablayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.support.v7.widget.AppCompatTextView;
import android.util.AttributeSet;
import android.view.View;
import com.cmcm.cmgame.l;

/* JADX INFO: loaded from: classes.dex */
public class CmMsgView extends AppCompatTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2634a;
    private GradientDrawable aQh;
    private int c;
    private int d;
    private int e;
    private int f;
    private boolean g;
    private boolean h;

    public CmMsgView(Context context) {
        this(context, null);
    }

    public CmMsgView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CmMsgView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.aQh = new GradientDrawable();
        this.f2634a = context;
        a(context, attributeSet);
    }

    private void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.h.CmMsgView);
        this.c = typedArrayObtainStyledAttributes.getColor(l.h.CmMsgView_cmgame_backgroundColor, 0);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.h.CmMsgView_cmgame_cornerRadius, 0);
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(l.h.CmMsgView_cmgame_strokeWidth, 0);
        this.f = typedArrayObtainStyledAttributes.getColor(l.h.CmMsgView_cmgame_strokeColor, 0);
        this.g = typedArrayObtainStyledAttributes.getBoolean(l.h.CmMsgView_cmgame_isRadiusHalfHeight, false);
        this.h = typedArrayObtainStyledAttributes.getBoolean(l.h.CmMsgView_cmgame_isWidthHeightEqual, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        if (b() && getWidth() > 0 && getHeight() > 0) {
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(getWidth(), getHeight()), 1073741824);
            super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.support.v7.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (a()) {
            setCornerRadius(getHeight() / 2);
        } else {
            c();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.c = i;
        c();
    }

    private void setCornerRadius(int i) {
        this.d = a(i);
        c();
    }

    public void setStrokeWidth(int i) {
        this.e = a(i);
        c();
    }

    public void setStrokeColor(int i) {
        this.f = i;
        c();
    }

    public void setIsRadiusHalfHeight(boolean z) {
        this.g = z;
        c();
    }

    public void setIsWidthHeightEqual(boolean z) {
        this.h = z;
        c();
    }

    public int getBackgroundColor() {
        return this.c;
    }

    public int getCornerRadius() {
        return this.d;
    }

    public int getStrokeWidth() {
        return this.e;
    }

    public int getStrokeColor() {
        return this.f;
    }

    private boolean a() {
        return this.g;
    }

    private boolean b() {
        return this.h;
    }

    private int a(float f) {
        return (int) ((f * this.f2634a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void a(GradientDrawable gradientDrawable, int i, int i2) {
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(this.d);
        gradientDrawable.setStroke(this.e, i2);
    }

    private void c() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        a(this.aQh, this.c, this.f);
        stateListDrawable.addState(new int[]{-16842919}, this.aQh);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(stateListDrawable);
        } else {
            setBackgroundDrawable(stateListDrawable);
        }
    }
}
