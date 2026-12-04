package com.ximalaya.ting.android.framework.view.snackbar.layouts;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public class SnackbarLayout extends LinearLayout {
    private int cD;
    private int cE;

    public SnackbarLayout(Context context) {
        super(context);
        this.cD = Integer.MAX_VALUE;
        this.cE = Integer.MAX_VALUE;
    }

    public SnackbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SnackbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cD = Integer.MAX_VALUE;
        this.cE = Integer.MAX_VALUE;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.cD < View.MeasureSpec.getSize(i)) {
            i = View.MeasureSpec.makeMeasureSpec(this.cD, View.MeasureSpec.getMode(i));
        }
        if (this.cE < View.MeasureSpec.getSize(i2)) {
            i2 = View.MeasureSpec.makeMeasureSpec(this.cE, View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }

    public void setMaxWidth(int i) {
        this.cD = i;
        requestLayout();
    }

    public void setMaxHeight(int i) {
        this.cE = i;
        requestLayout();
    }
}
