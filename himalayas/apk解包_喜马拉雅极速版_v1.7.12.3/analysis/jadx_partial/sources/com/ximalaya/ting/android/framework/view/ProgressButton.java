package com.ximalaya.ting.android.framework.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes2.dex */
public class ProgressButton extends ImageButton {
    private Drawable byo;

    public ProgressButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.byo = getDrawable();
        this.byo.setAlpha(0);
        this.byo.setVisible(false, true);
    }

    public ProgressButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressButton(Context context) {
        this(context, null);
    }
}
