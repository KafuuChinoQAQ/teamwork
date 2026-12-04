package com.ximalaya.ting.lite.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;

/* JADX INFO: loaded from: classes2.dex */
public class ForbidableSeekBar extends SeekBar {
    private boolean dEL;

    public ForbidableSeekBar(Context context) {
        super(context);
    }

    public ForbidableSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ForbidableSeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public boolean aBc() {
        return this.dEL;
    }

    public void setCanSeek(boolean z) {
        this.dEL = z;
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return !this.dEL || super.onTouchEvent(motionEvent);
    }
}
