package com.ximalaya.ting.android.host.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.Scroller;
import com.ximalaya.ting.android.framework.view.SlideView;

/* JADX INFO: loaded from: classes2.dex */
public class TopSlideView1 extends FrameLayout {
    private Scroller Na;
    private SlideView.a brT;
    private SlideView.b brU;
    private boolean cqv;
    private final int csB;
    private View csC;
    private ViewGroup csD;
    private ViewGroup csE;
    private boolean csF;
    private boolean isFirst;
    private Context mContext;
    private float mLastMotionX;
    private float mLastMotionY;
    private VelocityTracker mN;
    private int mTouchSlop;
    private int screenHeight;

    public TopSlideView1(Context context) {
        super(context);
        this.csB = 50;
        this.cqv = false;
        this.isFirst = true;
        this.csF = false;
        init(context);
    }

    public TopSlideView1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.csB = 50;
        this.cqv = false;
        this.isFirst = true;
        this.csF = false;
        init(context);
    }

    public TopSlideView1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.csB = 50;
        this.cqv = false;
        this.isFirst = true;
        this.csF = false;
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        this.Na = new Scroller(context);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        setBackgroundResource(0);
        this.csC = new View(context);
        this.csC.setBackgroundResource(com.ximalaya.ting.android.host.a.d.host_bg_shadow_top);
        this.screenHeight = com.ximalaya.ting.android.framework.g.b.cn(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.screenHeight);
        layoutParams.setMargins(0, -this.screenHeight, 0, 0);
        addView(this.csC, layoutParams);
        this.csD = new FrameLayout(context);
        this.csD.setBackgroundColor(-1);
        addView(this.csD, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ViewGroup viewGroup;
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.csF = false;
            this.mLastMotionX = x;
            this.mLastMotionY = y;
        } else if (action == 2) {
            float f = y - this.mLastMotionY;
            float fAbs = Math.abs(x - this.mLastMotionX);
            float fAbs2 = Math.abs(f);
            if (f < 0.0f && fAbs2 > this.mTouchSlop) {
                return false;
            }
            if (f > 0.0f && fAbs2 > this.mTouchSlop && fAbs2 > fAbs && (viewGroup = this.csE) != null && viewGroup.getScrollY() <= this.mTouchSlop) {
                this.csF = true;
                this.isFirst = true;
            }
        }
        boolean z = this.csF;
        return z ? z : super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int i = 0;
        if (this.isFirst) {
            this.isFirst = false;
            SlideView.b bVar = this.brU;
            if (bVar != null) {
                bVar.KY();
            }
        }
        switch (motionEvent.getAction()) {
            case 0:
                this.cqv = true;
                this.mLastMotionX = x;
                this.mLastMotionY = y;
                return true;
            case 1:
            case 3:
                this.cqv = false;
                SlideView.b bVar2 = this.brU;
                if (bVar2 != null) {
                    bVar2.KZ();
                }
                this.mN.computeCurrentVelocity(100);
                float yVelocity = this.mN.getYVelocity();
                int scrollY = getScrollY();
                if (scrollY <= 0) {
                    if (yVelocity > 50.0f) {
                        i = (-this.screenHeight) - scrollY;
                    } else if (yVelocity < -50.0f) {
                        i = -scrollY;
                    } else {
                        int i2 = this.screenHeight;
                        if (scrollY < (-i2) / 2) {
                            i = (-i2) - scrollY;
                        } else if (scrollY >= (-i2) / 2) {
                            i = -scrollY;
                        }
                    }
                }
                if (scrollY > 0) {
                    i = -scrollY;
                }
                smoothScrollTo(i);
                return true;
            case 2:
                this.cqv = true;
                float f = this.mLastMotionY - y;
                this.mLastMotionY = y;
                float scrollY2 = getScrollY() + f;
                if (scrollY2 > 0.0f) {
                    scrollY2 = 0.0f;
                } else {
                    int i3 = this.screenHeight;
                    if (scrollY2 < (-i3)) {
                        scrollY2 = -i3;
                    }
                }
                scrollTo(getScrollX(), (int) scrollY2);
                KX();
                return true;
            default:
                return true;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        SlideView.b bVar;
        if (!this.Na.isFinished()) {
            if (this.Na.computeScrollOffset()) {
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.Na.getCurrX();
                int currY = this.Na.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    KX();
                    if (currY < (-this.screenHeight) + 10) {
                        finish();
                    }
                    if (getScrollY() == 0 && (bVar = this.brU) != null) {
                        bVar.La();
                    }
                }
                postInvalidate();
                return;
            }
            return;
        }
        if (this.cqv) {
            return;
        }
        setBackgroundDrawable(null);
    }

    private void KX() {
        if (this.csC == null) {
            return;
        }
        this.csC.setAlpha(((this.screenHeight * 1.0f) + getScrollY()) / this.screenHeight);
    }

    private void smoothScrollTo(int i) {
        this.Na.startScroll(getScrollX(), getScrollY(), getScrollX(), i, 500);
        invalidate();
    }

    public void setInnerScrollView(ViewGroup viewGroup) {
        this.csE = viewGroup;
    }

    public void setOnFinishListener(SlideView.a aVar) {
        this.brT = aVar;
    }

    public void setSlideListener(SlideView.b bVar) {
        this.brU = bVar;
    }

    private void finish() {
        SlideView.a aVar = this.brT;
        if (aVar == null || aVar.IF()) {
        }
    }

    public void agE() {
        scrollTo(0, 0);
    }
}
