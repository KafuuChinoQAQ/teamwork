package com.ximalaya.ting.android.framework.view;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class ViewPagerInScroll extends ViewPager {
    private boolean byx;
    private int byy;
    private int byz;
    private Context mContext;
    private ViewGroup mDisallowInterceptTouchEventView;

    public ViewPagerInScroll(Context context) {
        super(context);
        this.byx = false;
        this.mContext = context;
    }

    public ViewPagerInScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.byx = false;
        this.mContext = context;
    }

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        try {
            if (this.mDisallowInterceptTouchEventView != null) {
                if (this.byx) {
                    int x = (int) motionEvent.getX();
                    int y = (int) motionEvent.getY();
                    switch (motionEvent.getAction()) {
                        case 0:
                            this.mDisallowInterceptTouchEventView.requestDisallowInterceptTouchEvent(true);
                            break;
                        case 2:
                            if (Math.abs(x - this.byy) < Math.abs(y - this.byz)) {
                                this.mDisallowInterceptTouchEventView.requestDisallowInterceptTouchEvent(false);
                            }
                            break;
                    }
                    this.byy = x;
                    this.byz = y;
                } else {
                    switch (motionEvent.getAction()) {
                        case 0:
                        case 2:
                            this.mDisallowInterceptTouchEventView.requestDisallowInterceptTouchEvent(true);
                            break;
                        case 1:
                        case 3:
                            this.mDisallowInterceptTouchEventView.requestDisallowInterceptTouchEvent(false);
                            break;
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        } catch (Exception e) {
            e.printStackTrace();
            super.onInterceptTouchEvent(motionEvent);
            return false;
        }
    }

    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setDisallowInterceptTouchEventView(ViewGroup viewGroup) {
        this.mDisallowInterceptTouchEventView = viewGroup;
        this.byx = false;
    }

    public void setDisallowInterceptTouchEventView(ViewGroup viewGroup, boolean z) {
        this.mDisallowInterceptTouchEventView = viewGroup;
        this.byx = z;
    }
}
