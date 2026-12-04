package com.ximalaya.ting.android.framework.view.refreshload;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Message;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.handmark.pulltorefresh.library.internal.ViewCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class ShowToastRefreshLoadMoreListView extends LinearLayout implements AbsListView.OnScrollListener {
    private TextView bAN;
    private LinearLayout bAO;
    private RefreshLoadMoreListView bAP;
    private SparseIntArray bAQ;
    private b bAR;
    private Handler bAS;
    private AbsListView.OnScrollListener bAT;
    private int bAU;
    private int bAV;
    private int bAW;
    private int bAX;
    private Interpolator mScrollAnimationInterpolator;

    interface a {
        void onSmoothScrollFinished();
    }

    public ShowToastRefreshLoadMoreListView(Context context) {
        this(context, null);
    }

    public ShowToastRefreshLoadMoreListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        setOrientation(1);
        Ls();
        this.bAP = new RefreshLoadMoreListView(context, attributeSet);
        this.bAP.setOnScrollListener(this);
        addView(this.bAP, new ViewGroup.LayoutParams(-1, -1));
        this.bAS = new c(this);
        this.bAQ = new SparseIntArray();
        this.bAW = 0;
    }

    private void Ls() {
        this.bAX = com.ximalaya.ting.android.framework.g.b.d(getContext(), 32.0f);
        this.bAO = new LinearLayout(getContext());
        this.bAO.setBackgroundColor(Color.parseColor("#FFECE8"));
        this.bAO.setGravity(17);
        this.bAN = new TextView(getContext());
        this.bAN.setTextSize(14.0f);
        this.bAN.setTextColor(Color.parseColor("#f86442"));
        this.bAN.setGravity(17);
        this.bAO.addView(this.bAN);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.bAX);
        layoutParams.gravity = 48;
        addView(this.bAO, layoutParams);
        scrollTo(0, this.bAX);
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom() - (this.bAX * 5));
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        try {
            super.onRestoreInstanceState(parcelable);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Lt();
    }

    public void setOnRefreshLoadMoreListener(com.ximalaya.ting.android.framework.view.refreshload.a aVar) {
        this.bAP.setOnRefreshLoadMoreListener(aVar);
    }

    public void setAdapter(ListAdapter listAdapter) {
        this.bAP.setAdapter(listAdapter);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ListView getRefreshableView() {
        return (ListView) this.bAP.getRefreshableView();
    }

    public void Lt() {
        a(this.bAX, 300L, null);
    }

    private void a(int i, long j, a aVar) {
        b bVar = this.bAR;
        if (bVar != null) {
            bVar.stop();
        }
        int scrollY = getScrollY();
        if (scrollY != i) {
            if (this.mScrollAnimationInterpolator == null) {
                this.mScrollAnimationInterpolator = new DecelerateInterpolator();
            }
            this.bAR = new b(scrollY, i, j, aVar);
            post(this.bAR);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        AbsListView.OnScrollListener onScrollListener = this.bAT;
        if (onScrollListener != null) {
            onScrollListener.onScrollStateChanged(absListView, i);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        int i4;
        if (i3 > 0) {
            int i5 = i;
            int i6 = 0;
            while (i6 < i2) {
                if (this.bAQ.indexOfKey(i5) < 0 || this.bAQ.get(i5) != absListView.getChildAt(i6).getHeight()) {
                    this.bAQ.put(i5, absListView.getChildAt(i6).getHeight());
                }
                i6++;
                i5++;
            }
            int i7 = this.bAW;
            if (i > i7) {
                i4 = 0;
                while (i7 < i) {
                    if (this.bAQ.indexOfKey(i7) >= 0) {
                        i4 += this.bAQ.get(i7);
                    }
                    i7++;
                }
            } else if (i < i7) {
                i4 = 0;
                for (int i8 = i; i8 < this.bAW; i8++) {
                    if (this.bAQ.indexOfKey(i8) >= 0) {
                        i4 -= this.bAQ.get(i8);
                    }
                }
            } else {
                i4 = 0;
            }
            this.bAW = i;
            this.bAV += i4;
            this.bAU = (this.bAV - absListView.getChildAt(0).getTop()) + getPaddingTop() + (((ListView) absListView).getDividerHeight() * i);
        }
        AbsListView.OnScrollListener onScrollListener = this.bAT;
        if (onScrollListener != null) {
            onScrollListener.onScroll(absListView, i, i2, i3);
        }
    }

    private static class c extends Handler {
        WeakReference<ShowToastRefreshLoadMoreListView> bBa;

        c(ShowToastRefreshLoadMoreListView showToastRefreshLoadMoreListView) {
            this.bBa = new WeakReference<>(showToastRefreshLoadMoreListView);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ShowToastRefreshLoadMoreListView showToastRefreshLoadMoreListView = this.bBa.get();
            if (showToastRefreshLoadMoreListView == null || message.what != 1) {
                return;
            }
            showToastRefreshLoadMoreListView.Lt();
        }
    }

    private class b implements Runnable {
        private a bAY;
        private final long mDuration;
        private final Interpolator mInterpolator;
        private final int mScrollFromY;
        private final int mScrollToY;
        private boolean mContinueRunning = true;
        private long mStartTime = -1;
        private int mCurrentY = -1;

        b(int i, int i2, long j, a aVar) {
            this.mScrollFromY = i;
            this.mScrollToY = i2;
            this.mInterpolator = ShowToastRefreshLoadMoreListView.this.mScrollAnimationInterpolator;
            this.mDuration = j;
            this.bAY = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.mStartTime == -1) {
                this.mStartTime = System.currentTimeMillis();
            } else {
                this.mCurrentY = this.mScrollFromY - Math.round((this.mScrollFromY - this.mScrollToY) * this.mInterpolator.getInterpolation(Math.max(Math.min(((System.currentTimeMillis() - this.mStartTime) * 1000) / this.mDuration, 1000L), 0L) / 1000.0f));
                ShowToastRefreshLoadMoreListView.this.scrollTo(0, this.mCurrentY);
            }
            if (this.mContinueRunning && this.mScrollToY != this.mCurrentY) {
                ViewCompat.postOnAnimation(ShowToastRefreshLoadMoreListView.this, this);
                return;
            }
            a aVar = this.bAY;
            if (aVar != null) {
                aVar.onSmoothScrollFinished();
            }
        }

        void stop() {
            this.mContinueRunning = false;
            ShowToastRefreshLoadMoreListView.this.removeCallbacks(this);
        }
    }

    public void setHasMore(boolean z) {
        this.bAP.setHasMore(z);
    }

    public void setFootViewText(String str) {
        this.bAP.setFootViewText(str);
    }

    public ViewGroup getRefreshListView() {
        return this.bAP;
    }
}
