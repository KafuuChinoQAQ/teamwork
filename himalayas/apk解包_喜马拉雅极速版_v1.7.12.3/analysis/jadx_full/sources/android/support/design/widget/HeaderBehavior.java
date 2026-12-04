package android.support.design.widget;

import android.content.Context;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes.dex */
abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {
    private boolean mIsBeingDragged;
    private VelocityTracker mN;
    private int mO;
    private int mTouchSlop;
    private Runnable qp;
    OverScroller qq;
    private int qr;

    void a(CoordinatorLayout coordinatorLayout, V v) {
    }

    boolean i(V v) {
        return false;
    }

    public HeaderBehavior() {
        this.mO = -1;
        this.mTouchSlop = -1;
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mO = -1;
        this.mTouchSlop = -1;
    }

    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean a(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.mTouchSlop < 0) {
            this.mTouchSlop = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getAction() == 2 && this.mIsBeingDragged) {
            return true;
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                this.mIsBeingDragged = false;
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (i(v) && coordinatorLayout.g(v, x, y)) {
                    this.qr = y;
                    this.mO = motionEvent.getPointerId(0);
                    dy();
                }
                break;
            case 1:
            case 3:
                this.mIsBeingDragged = false;
                this.mO = -1;
                VelocityTracker velocityTracker = this.mN;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.mN = null;
                }
                break;
            case 2:
                int i = this.mO;
                if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                    int y2 = (int) motionEvent.getY(iFindPointerIndex);
                    if (Math.abs(y2 - this.qr) > this.mTouchSlop) {
                        this.mIsBeingDragged = true;
                        this.qr = y2;
                    }
                }
                break;
        }
        VelocityTracker velocityTracker2 = this.mN;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return this.mIsBeingDragged;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    @Override // android.support.design.widget.CoordinatorLayout.Behavior
    public boolean b(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int i;
        if (this.mTouchSlop < 0) {
            this.mTouchSlop = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        switch (motionEvent.getActionMasked()) {
            case 0:
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (!coordinatorLayout.g(v, x, y) || !i(v)) {
                    return false;
                }
                this.qr = y;
                this.mO = motionEvent.getPointerId(0);
                dy();
                velocityTracker = this.mN;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                return true;
            case 1:
                VelocityTracker velocityTracker3 = this.mN;
                if (velocityTracker3 != null) {
                    velocityTracker3.addMovement(motionEvent);
                    this.mN.computeCurrentVelocity(1000);
                    a(coordinatorLayout, v, -g(v), 0, this.mN.getYVelocity(this.mO));
                }
                this.mIsBeingDragged = false;
                this.mO = -1;
                velocityTracker2 = this.mN;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.mN = null;
                }
                velocityTracker = this.mN;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                return true;
            case 2:
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mO);
                if (iFindPointerIndex == -1) {
                    return false;
                }
                int y2 = (int) motionEvent.getY(iFindPointerIndex);
                int i2 = this.qr - y2;
                if (this.mIsBeingDragged) {
                    i = i2;
                } else {
                    int iAbs = Math.abs(i2);
                    int i3 = this.mTouchSlop;
                    if (iAbs > i3) {
                        this.mIsBeingDragged = true;
                        i = i2 > 0 ? i2 - i3 : i2 + i3;
                    } else {
                        i = i2;
                    }
                }
                if (this.mIsBeingDragged) {
                    this.qr = y2;
                    b(coordinatorLayout, v, i, h(v), 0);
                }
                velocityTracker = this.mN;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                return true;
            case 3:
                this.mIsBeingDragged = false;
                this.mO = -1;
                velocityTracker2 = this.mN;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.mN = null;
                }
                velocityTracker = this.mN;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                return true;
            default:
                velocityTracker = this.mN;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                return true;
        }
    }

    int b(CoordinatorLayout coordinatorLayout, V v, int i) {
        return a(coordinatorLayout, (View) v, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    int a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        int iD;
        int iCn = cn();
        if (i2 == 0 || iCn < i2 || iCn > i3 || iCn == (iD = android.support.v4.c.a.d(i, i2, i3))) {
            return 0;
        }
        Z(iD);
        return iCn - iD;
    }

    int cm() {
        return cn();
    }

    final int b(CoordinatorLayout coordinatorLayout, V v, int i, int i2, int i3) {
        return a(coordinatorLayout, (View) v, cm() - i, i2, i3);
    }

    final boolean a(CoordinatorLayout coordinatorLayout, V v, int i, int i2, float f) {
        Runnable runnable = this.qp;
        if (runnable != null) {
            v.removeCallbacks(runnable);
            this.qp = null;
        }
        if (this.qq == null) {
            this.qq = new OverScroller(v.getContext());
        }
        this.qq.fling(0, cn(), 0, Math.round(f), 0, 0, i, i2);
        if (this.qq.computeScrollOffset()) {
            this.qp = new a(coordinatorLayout, v);
            t.postOnAnimation(v, this.qp);
            return true;
        }
        a(coordinatorLayout, v);
        return false;
    }

    int h(V v) {
        return -v.getHeight();
    }

    int g(V v) {
        return v.getHeight();
    }

    private void dy() {
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
    }

    private class a implements Runnable {
        private final CoordinatorLayout qs;
        private final V qt;

        a(CoordinatorLayout coordinatorLayout, V v) {
            this.qs = coordinatorLayout;
            this.qt = v;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.qt == null || HeaderBehavior.this.qq == null) {
                return;
            }
            if (HeaderBehavior.this.qq.computeScrollOffset()) {
                HeaderBehavior headerBehavior = HeaderBehavior.this;
                headerBehavior.b(this.qs, this.qt, headerBehavior.qq.getCurrY());
                t.postOnAnimation(this.qt, this);
                return;
            }
            HeaderBehavior.this.a(this.qs, this.qt);
        }
    }
}
