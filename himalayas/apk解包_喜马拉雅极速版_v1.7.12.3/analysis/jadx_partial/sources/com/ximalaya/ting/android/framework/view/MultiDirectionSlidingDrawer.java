package com.ximalaya.ting.android.framework.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Scroller;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.c;

/* JADX INFO: loaded from: classes2.dex */
public class MultiDirectionSlidingDrawer extends FrameLayout {
    public static int bxZ = c.g.framework_content;
    private Scroller Na;
    private int SM;
    private View Xn;
    private View bya;
    private float byb;
    private float byc;
    private boolean byd;
    private int bye;
    private a byf;
    private boolean byg;
    private int byh;
    private boolean byi;
    private boolean byj;
    private ImageView byk;
    private boolean byl;
    private boolean bym;
    private int byn;
    private VelocityTracker mN;
    private int mTouchSlop;

    public interface a {
        void KU();

        void KV();

        void KW();
    }

    public MultiDirectionSlidingDrawer(Context context) {
        super(context);
        this.byg = true;
        this.SM = 0;
        this.byj = false;
        this.byl = false;
        this.bym = false;
        this.byn = -1;
        init(context);
    }

    public MultiDirectionSlidingDrawer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.byg = true;
        this.SM = 0;
        this.byj = false;
        this.byl = false;
        this.bym = false;
        this.byn = -1;
        init(context);
    }

    public MultiDirectionSlidingDrawer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.byg = true;
        this.SM = 0;
        this.byj = false;
        this.byl = false;
        this.bym = false;
        this.byn = -1;
        init(context);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() > 3) {
            throw new IllegalArgumentException("The widget only and must only have 2 child views");
        }
        super.addView(view, i, layoutParams);
    }

    private void KS() {
        float scrollY;
        switch (this.SM) {
            case 0:
                scrollY = (this.byh - this.bya.getScrollY()) / this.byh;
                break;
            case 1:
                scrollY = (this.byh - this.bya.getScrollX()) / this.byh;
                break;
            default:
                scrollY = 0.0f;
                break;
        }
        this.byk.setAlpha((int) (scrollY * 200.0f));
    }

    public void KT() {
        this.Na = new Scroller(getContext(), new AccelerateInterpolator());
        switch (this.SM) {
            case 0:
                this.Na.startScroll(0, this.bya.getScrollY(), 0, this.byh - this.bya.getScrollY(), 0);
                break;
            case 1:
                this.Na.startScroll(this.bya.getScrollX(), 0, this.byh - this.bya.getScrollX(), 0, 0);
                break;
        }
        this.bym = false;
        a aVar = this.byf;
        if (aVar != null) {
            aVar.KU();
        }
        cW(true);
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.Na.computeScrollOffset()) {
            switch (this.SM) {
                case 0:
                    this.bya.scrollTo(0, this.Na.getCurrY());
                    break;
                case 1:
                    this.bya.scrollTo(this.Na.getCurrX(), 0);
                    break;
            }
            KS();
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int i;
        if (!this.byd && (i = this.byh) > 0) {
            switch (this.SM) {
                case 0:
                    this.bya.scrollTo(0, i);
                    this.byd = true;
                    break;
                case 1:
                    this.bya.scrollTo(i, 0);
                    this.byd = true;
                    break;
            }
        }
        super.dispatchDraw(canvas);
    }

    public void cW(boolean z) {
        this.byg = z;
    }

    private void init(Context context) {
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.Na = new Scroller(context);
        this.byk = new ImageView(context);
        this.byk.setImageResource(c.f.framework_shape_window_dim);
        this.byk.setAlpha(0);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.bya = findViewWithTag("pull_down_content_view");
        this.Xn = findViewWithTag("content_view");
        if (this.bya == null) {
            this.bya = findViewById(c.g.framework_pulldown_widget);
        }
        if (this.Xn == null) {
            this.Xn = findViewById(bxZ);
        }
        addView(this.byk, 1);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.byl && !this.bym) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        switch (this.SM) {
            case 0:
                if (this.bya.getScrollY() == 0 && motionEvent.getY() > this.bya.getHeight()) {
                    this.byi = true;
                    return true;
                }
                break;
            case 1:
                if (this.bya.getScrollX() == 0 && motionEvent.getX() > this.bya.getWidth()) {
                    this.byi = true;
                    return true;
                }
                break;
        }
        if (!this.byg && !this.byj) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.byc = x;
            this.byb = y;
            if (!this.Na.isFinished()) {
                return true;
            }
        } else if (action == 2) {
            switch (this.SM) {
                case 0:
                    if (Math.abs(y - this.byb) > Math.abs(x - this.byc) && Math.abs(y - this.byb) > this.mTouchSlop) {
                        return true;
                    }
                    break;
                case 1:
                    if (Math.abs(x - this.byc) > Math.abs(y - this.byb) && Math.abs(x - this.byc) > this.mTouchSlop) {
                        return true;
                    }
                    break;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        if (childCount > 3) {
            throw new IllegalArgumentException("The widget only and must only have 2 child views");
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                if (childAt == this.bya) {
                    switch (this.SM) {
                        case 0:
                            childAt.layout(i, 0, childAt.getMeasuredWidth() + i, childAt.getMeasuredHeight());
                            break;
                        case 1:
                            childAt.layout(i, 0, i3 - this.bye, childAt.getMeasuredHeight());
                            break;
                    }
                } else if (childAt == this.Xn) {
                    childAt.layout(i, 0, childAt.getMeasuredWidth() + i, childAt.getMeasuredHeight());
                } else {
                    ImageView imageView = this.byk;
                    if (childAt == imageView) {
                        imageView.layout(i, 0, i3, getMeasuredHeight());
                    }
                }
            }
        }
        if (this.byh == 0) {
            switch (this.SM) {
                case 0:
                    this.byh = getHeight() - this.bye;
                    return;
                case 1:
                    this.byh = getWidth() - this.bye;
                    return;
                default:
                    return;
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        View view = this.bya;
        if (view == null) {
            throw new IllegalArgumentException("Pull down panel can't be null");
        }
        switch (this.SM) {
            case 0:
                view.measure(i, View.MeasureSpec.makeMeasureSpec(size - this.bye, 1073741824));
                return;
            case 1:
                view.measure(View.MeasureSpec.makeMeasureSpec(size2 - this.bye, 1073741824), i2);
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:135:0x03ea A[RETURN] */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
        this.mN.addMovement(motionEvent);
        switch (motionEvent.getAction()) {
            case 0:
                if (!this.Na.isFinished()) {
                    this.Na.abortAnimation();
                }
                a aVar = this.byf;
                if (aVar != null) {
                    aVar.KW();
                }
                this.byc = x;
                this.byb = y;
                return true;
            case 1:
            case 3:
                if (this.byi) {
                    KT();
                    this.byi = false;
                    return true;
                }
                this.byc = 0.0f;
                this.byb = 0.0f;
                this.mN.computeCurrentVelocity(1000);
                int yVelocity = (int) this.mN.getYVelocity();
                int xVelocity = (int) this.mN.getXVelocity();
                switch (this.SM) {
                    case 0:
                        if (yVelocity <= 300) {
                            if (yVelocity < -300) {
                                if (this.bya.getScrollY() < this.byh) {
                                    this.Na = new Scroller(getContext(), new AccelerateInterpolator());
                                    this.Na.startScroll(0, this.bya.getScrollY(), 0, this.byh - this.bya.getScrollY(), ((this.byh - this.bya.getScrollY()) * TbsListener.ErrorCode.INFO_CODE_BASE) / this.byh);
                                    this.bym = false;
                                    a aVar2 = this.byf;
                                    if (aVar2 != null) {
                                        aVar2.KU();
                                    }
                                    cW(true);
                                    invalidate();
                                }
                            } else {
                                int scrollY = this.bya.getScrollY();
                                int i = this.byh;
                                if (scrollY > i - (i >> 2)) {
                                    if (this.bya.getScrollY() < this.byh) {
                                        this.Na = new Scroller(getContext(), new AccelerateInterpolator());
                                        this.Na.startScroll(0, this.bya.getScrollY(), 0, this.byh - this.bya.getScrollY(), ((this.byh - this.bya.getScrollY()) * TbsListener.ErrorCode.INFO_CODE_BASE) / this.byh);
                                        this.bym = false;
                                        a aVar3 = this.byf;
                                        if (aVar3 != null) {
                                            aVar3.KU();
                                        }
                                        cW(true);
                                        invalidate();
                                    }
                                } else if (this.bya.getScrollY() > 0) {
                                    this.Na = new Scroller(getContext(), new AccelerateDecelerateInterpolator());
                                    this.Na.startScroll(0, this.bya.getScrollY(), 0, -this.bya.getScrollY(), (this.bya.getScrollY() * TbsListener.ErrorCode.INFO_CODE_BASE) / this.byh);
                                    this.bym = true;
                                    a aVar4 = this.byf;
                                    if (aVar4 != null) {
                                        aVar4.KV();
                                    }
                                    cW(false);
                                    invalidate();
                                }
                            }
                        } else if (this.bya.getScrollY() > 0) {
                            this.Na = new Scroller(getContext(), new AccelerateDecelerateInterpolator());
                            this.Na.startScroll(0, this.bya.getScrollY(), 0, -this.bya.getScrollY(), (this.bya.getScrollY() * TbsListener.ErrorCode.INFO_CODE_BASE) / this.byh);
                            this.bym = true;
                            a aVar5 = this.byf;
                            if (aVar5 != null) {
                                aVar5.KV();
                            }
                            cW(false);
                            invalidate();
                        }
                        break;
                    case 1:
                        if (xVelocity <= 300) {
                            if (xVelocity < -300) {
                                if (this.bya.getScrollX() < this.byh) {
                                    this.Na = new Scroller(getContext(), new AccelerateInterpolator());
                                    this.Na.startScroll(this.bya.getScrollX(), 0, this.byh - this.bya.getScrollX(), 0, ((this.byh - this.bya.getScrollX()) * TbsListener.ErrorCode.INFO_CODE_BASE) / this.byh);
                                    this.bym = false;
                                    a aVar6 = this.byf;
                                    if (aVar6 != null) {
                                        aVar6.KU();
                                    }
                                    cW(true);
                                    invalidate();
                                }
                            } else {
                                int scrollX = this.bya.getScrollX();
                                int i2 = this.byh;
                                if (scrollX > i2 - (i2 >> 2)) {
                                    if (this.bya.getScrollX() < this.byh) {
                                        this.Na = new Scroller(getContext(), new AccelerateInterpolator());
                                        this.Na.startScroll(this.bya.getScrollX(), 0, this.byh - this.bya.getScrollX(), 0, ((this.byh - this.bya.getScrollX()) * TbsListener.ErrorCode.INFO_CODE_BASE) / this.byh);
                                        this.bym = false;
                                        a aVar7 = this.byf;
                                        if (aVar7 != null) {
                                            aVar7.KU();
                                        }
                                        cW(true);
                                        invalidate();
                                    }
                                } else if (this.bya.getScrollX() > 0) {
                                    this.Na = new Scroller(getContext(), new AccelerateDecelerateInterpolator());
                                    this.Na.startScroll(this.bya.getScrollX(), 0, -this.bya.getScrollX(), 0, (this.bya.getScrollX() * TbsListener.ErrorCode.INFO_CODE_BASE) / this.byh);
                                    this.bym = true;
                                    a aVar8 = this.byf;
                                    if (aVar8 != null) {
                                        aVar8.KV();
                                    }
                                    cW(false);
                                    invalidate();
                                }
                            }
                        } else if (this.bya.getScrollX() > 0) {
                            this.Na = new Scroller(getContext(), new AccelerateDecelerateInterpolator());
                            this.Na.startScroll(this.bya.getScrollX(), 0, -this.bya.getScrollX(), 0, (this.bya.getScrollX() * TbsListener.ErrorCode.INFO_CODE_BASE) / this.byh);
                            this.bym = true;
                            a aVar9 = this.byf;
                            if (aVar9 != null) {
                                aVar9.KV();
                            }
                            cW(false);
                            invalidate();
                        }
                        break;
                }
                break;
            case 2:
                float scrollY2 = this.byb - y;
                float scrollX2 = this.byc - x;
                this.byc = x;
                this.byb = y;
                switch (this.SM) {
                    case 0:
                        if ((this.bya.getScrollY() <= 0 && scrollY2 < 0.0f) || (this.bya.getScrollY() >= this.byh && scrollY2 > 0.0f)) {
                            return this.byi;
                        }
                        if (this.bya.getScrollY() + scrollY2 <= 0.0f && scrollY2 < 0.0f) {
                            scrollY2 = -this.bya.getScrollY();
                            this.bym = true;
                            a aVar10 = this.byf;
                            if (aVar10 != null) {
                                aVar10.KV();
                            }
                            cW(false);
                        } else {
                            float scrollY3 = this.bya.getScrollY() + scrollY2;
                            int i3 = this.byh;
                            if (scrollY3 >= i3 && scrollY2 > 0.0f) {
                                scrollY2 = i3 - this.bya.getScrollY();
                                this.bym = false;
                                a aVar11 = this.byf;
                                if (aVar11 != null) {
                                    aVar11.KU();
                                }
                                cW(true);
                            }
                        }
                        this.bya.scrollBy(0, (int) scrollY2);
                        KS();
                        return true;
                    case 1:
                        if ((this.bya.getScrollX() <= 0 && scrollX2 < 0.0f) || (this.bya.getScrollX() >= this.byh && scrollX2 > 0.0f)) {
                            return this.byi;
                        }
                        if (this.bya.getScrollX() + scrollX2 <= 0.0f && scrollX2 < 0.0f) {
                            scrollX2 = -this.bya.getScrollX();
                            this.bym = true;
                            a aVar12 = this.byf;
                            if (aVar12 != null) {
                                aVar12.KV();
                            }
                            cW(false);
                        } else {
                            float scrollX3 = this.bya.getScrollX() + scrollX2;
                            int i4 = this.byh;
                            if (scrollX3 >= i4 && scrollX2 > 0.0f) {
                                scrollX2 = i4 - this.bya.getScrollX();
                                this.bym = false;
                                a aVar13 = this.byf;
                                if (aVar13 != null) {
                                    aVar13.KU();
                                }
                                cW(true);
                            }
                        }
                        this.bya.scrollBy((int) scrollX2, 0);
                        KS();
                        return true;
                    default:
                        return true;
                }
            default:
                return true;
        }
    }

    public void setAlwaysGesureControl(boolean z) {
        this.byj = z;
    }

    public void setCallback(a aVar) {
        this.byf = aVar;
    }

    public void setContentView(View view) {
        View view2 = this.Xn;
        if (view2 != null) {
            removeView(view2);
        }
        this.Xn = view;
        addView(view);
    }

    public void setFrom(int i) {
        this.SM = i;
    }

    public void setPullDownContentView(View view) {
        View view2 = this.bya;
        if (view2 != null) {
            removeView(view2);
        }
        this.bya = view;
        if (this.Xn != null) {
            addView(this.byk, 1);
            addView(this.bya, 2);
        } else {
            addView(view);
        }
    }

    public void setPullDownViewMarginBottom(int i) {
        this.bye = i;
        requestLayout();
    }

    public void setUpDistance(int i) {
        this.byh = i;
    }

    public void setPullDownViewHeight(int i) {
        if (i < com.ximalaya.ting.android.framework.g.b.cn(getContext())) {
            this.byn = i;
        }
    }
}
