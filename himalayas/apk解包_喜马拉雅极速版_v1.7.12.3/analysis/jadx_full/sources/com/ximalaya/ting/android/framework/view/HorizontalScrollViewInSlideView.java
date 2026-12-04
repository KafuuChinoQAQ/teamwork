package com.ximalaya.ting.android.framework.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;

/* JADX INFO: loaded from: classes2.dex */
public class HorizontalScrollViewInSlideView extends HorizontalScrollView {
    private ViewTreeObserver.OnScrollChangedListener bxY;
    private ViewGroup mDisallowInterceptTouchEventView;

    public HorizontalScrollViewInSlideView(Context context) {
        super(context);
    }

    public HorizontalScrollViewInSlideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public HorizontalScrollViewInSlideView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.mDisallowInterceptTouchEventView != null) {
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
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setDisallowInterceptTouchEventView(ViewGroup viewGroup) {
        this.mDisallowInterceptTouchEventView = viewGroup;
    }

    public void setOnScrollListener(ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        this.bxY = onScrollChangedListener;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = this.bxY;
        if (onScrollChangedListener != null) {
            onScrollChangedListener.onScrollChanged();
        }
    }
}
