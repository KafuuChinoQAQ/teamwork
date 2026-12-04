package com.ximalaya.ting.lite.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.astuetz.PagerSlidingTabStrip;
import com.ximalaya.ting.android.xmutil.d;

/* JADX INFO: loaded from: classes2.dex */
public class SearchPagerSlidingTabStrip extends PagerSlidingTabStrip {
    a dFK;

    public interface a {
        boolean h(MotionEvent motionEvent, int i);

        void onScrollChanged(int i, int i2, int i3, int i4);
    }

    public SearchPagerSlidingTabStrip(Context context) {
        super(context);
    }

    public SearchPagerSlidingTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SearchPagerSlidingTabStrip(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        a aVar = this.dFK;
        if (aVar != null) {
            aVar.onScrollChanged(i, i2, i3, i4);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        d.d("lhg", "scrollx:" + getScrollX());
        d.d("lhg", "scrollx:" + getScrollRange());
        a aVar = this.dFK;
        if (aVar != null) {
            aVar.h(motionEvent, getScrollX());
        }
        return super.onTouchEvent(motionEvent);
    }

    private int getScrollRange() {
        if (getChildCount() > 0) {
            return Math.max(0, getChildAt(0).getWidth() - ((getWidth() - getPaddingLeft()) - getPaddingLeft()));
        }
        return 0;
    }
}
