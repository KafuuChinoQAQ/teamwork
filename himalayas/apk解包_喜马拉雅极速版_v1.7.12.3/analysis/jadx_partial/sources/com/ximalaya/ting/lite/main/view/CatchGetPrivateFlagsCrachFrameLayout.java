package com.ximalaya.ting.lite.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class CatchGetPrivateFlagsCrachFrameLayout extends FrameLayout {
    public CatchGetPrivateFlagsCrachFrameLayout(Context context) {
        super(context);
    }

    public CatchGetPrivateFlagsCrachFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CatchGetPrivateFlagsCrachFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }
}
