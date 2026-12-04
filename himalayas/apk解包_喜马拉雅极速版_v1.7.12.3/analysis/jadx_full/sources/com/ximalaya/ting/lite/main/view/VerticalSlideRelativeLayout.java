package com.ximalaya.ting.lite.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.RelativeLayout;
import android.widget.Scroller;

/* JADX INFO: loaded from: classes2.dex */
public class VerticalSlideRelativeLayout extends RelativeLayout {
    private Scroller Na;
    private boolean dFg;
    boolean dFj;
    private int dFk;
    private int dFl;
    private boolean dFm;
    private boolean dFn;
    private a dFo;
    private float mLastMotionX;
    private float mLastMotionY;
    private VelocityTracker mN;
    private int mTouchSlop;

    public interface a {
        void ayb();
    }

    public VerticalSlideRelativeLayout(Context context) {
        super(context);
        this.dFj = false;
        this.dFg = true;
        this.dFm = false;
        this.dFn = false;
        init();
    }

    public VerticalSlideRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dFj = false;
        this.dFg = true;
        this.dFm = false;
        this.dFn = false;
        init();
    }

    public VerticalSlideRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.dFj = false;
        this.dFg = true;
        this.dFm = false;
        this.dFn = false;
        init();
    }

    private void init() {
        this.Na = new Scroller(getContext());
        this.mN = VelocityTracker.obtain();
        this.mTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.dFg) {
            return false;
        }
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (action == 0) {
            this.mLastMotionX = x;
            this.mLastMotionY = y;
            this.dFj = false;
        } else if (action == 2) {
            float fAbs = Math.abs(x - this.mLastMotionX);
            float fAbs2 = Math.abs(y - this.mLastMotionY);
            if (this.dFn && getScrollY() == 0 && this.mLastMotionY - y > 0.0f) {
                return false;
            }
            if ((getScrollY() + this.mLastMotionY) - y > 0.0f && this.dFm) {
                return false;
            }
            int i = this.mTouchSlop;
            if (fAbs > i || fAbs2 > i) {
                return true;
            }
        }
        return this.dFj || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (!this.dFg) {
            return false;
        }
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        float fAbs = 0.0f;
        switch (action) {
            case 0:
                if (!this.Na.isFinished()) {
                    this.Na.abortAnimation();
                }
                this.mLastMotionY = y;
                z = false;
                break;
            case 1:
            case 3:
                if (this.dFj) {
                    VelocityTracker velocityTracker = this.mN;
                    velocityTracker.computeCurrentVelocity(100);
                    float yVelocity = velocityTracker.getYVelocity();
                    int scrollY = getScrollY();
                    if (scrollY <= 0) {
                        if (yVelocity > 50.0f) {
                            fAbs = -(this.dFk - Math.abs(scrollY));
                        } else if (yVelocity < -50.0f) {
                            fAbs = Math.abs(scrollY);
                        } else {
                            int iAbs = Math.abs(scrollY);
                            int i = this.dFk;
                            if (iAbs >= i / 2) {
                                fAbs = -(i - Math.abs(scrollY));
                            } else {
                                fAbs = Math.abs(scrollY);
                            }
                        }
                    }
                    if (scrollY > (-this.dFl)) {
                        on((int) fAbs);
                    }
                    z = true;
                } else {
                    z = false;
                }
                this.dFj = false;
                break;
            case 2:
                float f = this.mLastMotionY - y;
                if (Math.abs(f) <= 10.0f && !this.dFj) {
                    z = false;
                } else {
                    this.dFj = true;
                    this.mLastMotionY = y;
                    float scrollY2 = getScrollY();
                    float f2 = f + scrollY2;
                    if (f2 > 0.0f) {
                        f2 = 0.0f;
                    }
                    if (scrollY2 < (-this.dFl)) {
                        aBf();
                        this.Na.abortAnimation();
                    } else {
                        scrollTo(getScrollX(), (int) f2);
                    }
                    z = true;
                }
                break;
            default:
                z = false;
                break;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.Na.isFinished() || !this.Na.computeScrollOffset()) {
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.Na.getCurrX();
        int currY = this.Na.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (currY < scrollY && currY < (-this.dFl)) {
                aBf();
                this.Na.abortAnimation();
            }
        }
        postInvalidate();
    }

    private void aBf() {
        a aVar = this.dFo;
        if (aVar != null) {
            aVar.ayb();
        }
    }

    private void on(int i) {
        this.Na.startScroll(getScrollX(), getScrollY(), getScrollX(), i, 500);
        invalidate();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getChildCount() > 0) {
            this.dFl = getChildAt(0).getMeasuredHeight();
            this.dFk = this.dFl + 10;
        }
    }

    public void setSlideListen(a aVar) {
        this.dFo = aVar;
    }

    public void setOnOverAreaReturn(boolean z) {
        this.dFm = z;
    }

    public void setCanScroll(boolean z) {
        this.dFg = z;
    }

    public void setCheckLastY(boolean z) {
        this.dFn = z;
    }
}
