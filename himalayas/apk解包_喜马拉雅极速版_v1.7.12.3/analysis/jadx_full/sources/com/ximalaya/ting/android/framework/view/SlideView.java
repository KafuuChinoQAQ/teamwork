package com.ximalaya.ting.android.framework.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Scroller;
import com.ximalaya.ting.android.framework.c;

/* JADX INFO: loaded from: classes2.dex */
public class SlideView extends FrameLayout {
    private Scroller Na;
    private a brT;
    private b brU;
    private int bsg;
    private View byp;
    private ViewGroup byq;
    private View byr;
    private boolean bys;
    private int byt;
    private int byu;
    private boolean byv;
    private boolean byw;
    private boolean isFinish;
    private boolean isFirst;
    private Context mContext;
    private boolean mIsBeingDragged;
    private float mLastMotionX;
    private float mLastMotionY;
    private VelocityTracker mN;
    private int mTouchSlop;
    private int screenWidth;

    public interface a {
        boolean IF();
    }

    public interface b {
        void KY();

        void KZ();

        void La();
    }

    public void setContentViewLayoutType(int i) {
        this.byu = i;
    }

    public SlideView(Context context, int i, int i2) {
        super(context);
        this.bsg = c.d.framework_white_ffffff;
        this.bys = true;
        this.byu = 0;
        this.mIsBeingDragged = false;
        this.byv = true;
        this.byw = false;
        this.isFinish = false;
        this.isFirst = true;
        this.byu = i;
        this.bsg = i2;
        init(context);
    }

    public SlideView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.bsg = c.d.framework_white_ffffff;
        this.bys = true;
        this.byu = 0;
        this.mIsBeingDragged = false;
        this.byv = true;
        this.byw = false;
        this.isFinish = false;
        this.isFirst = true;
        init(context);
    }

    public SlideView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.bsg = c.d.framework_white_ffffff;
        this.bys = true;
        this.byu = 0;
        this.mIsBeingDragged = false;
        this.byv = true;
        this.byw = false;
        this.isFinish = false;
        this.isFirst = true;
        init(context);
    }

    public ViewGroup getContentView() {
        return this.byq;
    }

    private void init(Context context) {
        this.mContext = context;
        this.mTouchSlop = ViewConfiguration.get(this.mContext).getScaledTouchSlop();
        this.Na = new Scroller(this.mContext);
        setBackgroundResource(0);
        Context context2 = this.mContext;
        if (context2 instanceof Activity) {
            this.screenWidth = ((Activity) context2).getWindowManager().getDefaultDisplay().getWidth();
        }
        this.byr = new View(context);
        this.byr.setBackgroundResource(c.f.framework_bg_shadow_left);
        int iCm = com.ximalaya.ting.android.framework.g.b.cm(context);
        if (iCm <= 0) {
            iCm = com.ximalaya.ting.android.framework.g.b.d(context, 600.0f);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iCm, -1);
        layoutParams.setMargins(-iCm, 0, 0, 0);
        addView(this.byr, layoutParams);
        int i = this.byu;
        if (i == 1) {
            this.byq = new RelativeLayout(context);
        } else if (i == 2) {
            this.byq = new LinearLayout(context);
        } else {
            this.byq = new FrameLayout(context);
        }
        this.byq.setClickable(true);
        this.byq.setBackgroundColor(getResources().getColor(this.bsg));
        addView(this.byq, new FrameLayout.LayoutParams(-1, -1));
        this.byp = this;
        this.byt = com.ximalaya.ting.android.framework.g.b.d(this.mContext, 20.0f);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.byv) {
            int action = motionEvent.getAction();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (action == 0) {
                this.mLastMotionX = x;
                this.mLastMotionY = y;
                this.mIsBeingDragged = false;
            } else if (action == 2) {
                if (!this.bys && this.mLastMotionX > this.byt) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                float f = x - this.mLastMotionX;
                float fAbs = Math.abs(f);
                float fAbs2 = Math.abs(y - this.mLastMotionY);
                if (f < 0.0f && fAbs > this.mTouchSlop) {
                    return false;
                }
                if (fAbs > this.mTouchSlop && fAbs > fAbs2) {
                    this.mIsBeingDragged = true;
                    this.isFirst = true;
                }
            }
            boolean z = this.mIsBeingDragged;
            return z ? z : super.onInterceptTouchEvent(motionEvent);
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float f;
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int i = 0;
        if (this.isFirst) {
            this.isFirst = false;
            b bVar = this.brU;
            if (bVar != null) {
                bVar.KY();
            }
        }
        switch (action) {
            case 0:
                this.byw = true;
                if (!this.Na.isFinished()) {
                    this.Na.abortAnimation();
                }
                this.mLastMotionX = x;
                this.mLastMotionY = y;
                return true;
            case 1:
            case 3:
                this.byw = false;
                if (this.byp != null) {
                    b bVar2 = this.brU;
                    if (bVar2 != null) {
                        bVar2.KZ();
                    }
                    VelocityTracker velocityTracker = this.mN;
                    velocityTracker.computeCurrentVelocity(100);
                    float xVelocity = velocityTracker.getXVelocity();
                    int scrollX = this.byp.getScrollX();
                    if (scrollX <= 0) {
                        if (xVelocity > 50.0f) {
                            i = (-this.screenWidth) - scrollX;
                        } else if (xVelocity < -50.0f) {
                            i = -scrollX;
                        } else {
                            int i2 = this.screenWidth;
                            if (scrollX < (-i2) / 2) {
                                i = (-i2) - scrollX;
                            } else if (scrollX >= (-i2) / 2) {
                                i = -scrollX;
                            }
                        }
                    }
                    if (scrollX > 0) {
                        i = -scrollX;
                    }
                    smoothScrollTo(i);
                }
                return true;
            case 2:
                this.byw = true;
                View view = this.byp;
                if (view != null) {
                    float f2 = this.mLastMotionX - x;
                    this.mLastMotionX = x;
                    float scrollX2 = view.getScrollX();
                    float f3 = scrollX2 + f2;
                    if (f3 > 0.0f) {
                        f3 = 0.0f;
                    }
                    if (f2 >= 0.0f || scrollX2 >= 0.0f) {
                        f = f3;
                    } else {
                        f = -this.screenWidth;
                        if (f3 > 0.0f) {
                            f = 0.0f;
                        } else if (f3 >= f) {
                            f = f3;
                        }
                    }
                    View view2 = this.byp;
                    view2.scrollTo((int) f, view2.getScrollY());
                    KX();
                }
                return true;
            default:
                return true;
        }
    }

    private void smoothScrollTo(int i) {
        View view = this.byp;
        if (view == null) {
            return;
        }
        this.Na.startScroll(view.getScrollX(), this.byp.getScrollY(), i, this.byp.getScrollY(), 500);
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        b bVar;
        if (this.byp == null) {
            return;
        }
        if (!this.Na.isFinished()) {
            if (this.Na.computeScrollOffset()) {
                int scrollX = this.byp.getScrollX();
                int scrollY = this.byp.getScrollY();
                int currX = this.Na.getCurrX();
                int currY = this.Na.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    this.byp.scrollTo(currX, currY);
                    KX();
                    if (this.byp.getScrollX() < (-this.screenWidth) + 10) {
                        finish();
                    }
                    if (this.byp.getScrollX() == 0 && (bVar = this.brU) != null) {
                        bVar.La();
                    }
                }
                postInvalidate();
                return;
            }
            return;
        }
        if (this.byw) {
            return;
        }
        setBackgroundDrawable(null);
    }

    private void finish() {
        if (this.isFinish) {
            return;
        }
        this.isFinish = true;
        if (this.mContext == null) {
            return;
        }
        a aVar = this.brT;
        if (aVar == null || !aVar.IF()) {
            View view = this.byp;
            if (view != null) {
                view.setVisibility(8);
            }
            Context context = this.mContext;
            if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
                return;
            }
            ((Activity) this.mContext).finish();
        }
    }

    public void setOnSlideListener(b bVar) {
        this.brU = bVar;
    }

    public void setSlide(boolean z) {
        this.byv = z;
    }

    @Deprecated
    public void setForbidSlide(boolean z) {
        this.byv = !z;
    }

    public void setOnFinishListener(a aVar) {
        this.brT = aVar;
    }

    private void KX() {
        if (this.byr == null) {
            return;
        }
        this.byr.setAlpha(((this.screenWidth * 1.0f) + this.byp.getScrollX()) / this.screenWidth);
    }

    public void setContentViewBackgroundResource(int i) {
        ViewGroup viewGroup = this.byq;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(i);
        }
    }

    public void setFullSlideAble(boolean z) {
        this.bys = z;
    }
}
