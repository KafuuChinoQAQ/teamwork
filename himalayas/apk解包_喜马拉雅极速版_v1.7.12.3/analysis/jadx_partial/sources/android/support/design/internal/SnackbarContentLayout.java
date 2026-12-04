package android.support.design.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout implements android.support.design.widget.b.c {
    private int cD;
    private TextView lr;
    private Button ls;
    private int lt;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.SnackbarLayout);
        this.cD = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.SnackbarLayout_android_maxWidth, -1);
        this.lt = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.SnackbarLayout_maxActionInlineWidth, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.lr = (TextView) findViewById(android.support.design.a.f.snackbar_text);
        this.ls = (Button) findViewById(android.support.design.a.f.snackbar_action);
    }

    public TextView getMessageView() {
        return this.lr;
    }

    public Button getActionView() {
        return this.ls;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.cD > 0) {
            int measuredWidth = getMeasuredWidth();
            int i3 = this.cD;
            if (measuredWidth > i3) {
                i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
                super.onMeasure(i, i2);
            }
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(android.support.design.a.d.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(android.support.design.a.d.design_snackbar_padding_vertical);
        boolean z = true;
        boolean z2 = this.lr.getLayout().getLineCount() > 1;
        if (z2 && this.lt > 0 && this.ls.getMeasuredWidth() > this.lt) {
            if (!c(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
                z = false;
            }
        } else {
            if (!z2) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!c(0, dimensionPixelSize, dimensionPixelSize)) {
                z = false;
            }
        }
        if (z) {
            super.onMeasure(i, i2);
        }
    }

    private boolean c(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.lr.getPaddingTop() == i2 && this.lr.getPaddingBottom() == i3) {
            return z;
        }
        c(this.lr, i2, i3);
        return true;
    }

    private static void c(View view, int i, int i2) {
        if (t.az(view)) {
            t.h(view, t.an(view), i, t.ao(view), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    @Override // android.support.design.widget.b.c
    public void n(int i, int i2) {
        this.lr.setAlpha(0.0f);
        long j = i2;
        long j2 = i;
        this.lr.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        if (this.ls.getVisibility() == 0) {
            this.ls.setAlpha(0.0f);
            this.ls.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).start();
        }
    }

    @Override // android.support.design.widget.b.c
    public void o(int i, int i2) {
        this.lr.setAlpha(1.0f);
        long j = i2;
        long j2 = i;
        this.lr.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        if (this.ls.getVisibility() == 0) {
            this.ls.setAlpha(1.0f);
            this.ls.animate().alpha(0.0f).setDuration(j).setStartDelay(j2).start();
        }
    }
}
