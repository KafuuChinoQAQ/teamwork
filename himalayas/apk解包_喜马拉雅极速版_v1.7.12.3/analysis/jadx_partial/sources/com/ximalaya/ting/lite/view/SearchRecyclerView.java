package com.ximalaya.ting.lite.view;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class SearchRecyclerView extends RecyclerView {
    private ViewGroup mDisallowInterceptTouchEventView;

    public SearchRecyclerView(Context context) {
        super(context);
    }

    public SearchRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SearchRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup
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
}
