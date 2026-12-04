package com.ximalaya.ting.lite.main.view;

import android.content.Context;
import android.graphics.Rect;
import android.support.v4.app.Fragment;
import android.support.v4.app.m;
import android.support.v4.app.n;
import android.support.v4.view.ViewPager;
import android.support.v4.view.o;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.OverScroller;
import android.widget.ScrollView;
import com.handmark.pulltorefresh.library.PullToRefreshGridView;
import com.handmark.pulltorefresh.library.PullToRefreshRecyclerView;
import com.ximalaya.ting.android.framework.view.refreshload.RefreshLoadMoreListView;
import com.ximalaya.ting.android.host.manager.bundleframework.route.action.main.IMainFunctionAction;

/* JADX INFO: loaded from: classes2.dex */
public class StickyNavLayout extends LinearLayout {
    private final int Nr;
    private final int Ns;
    private float bCG;
    private float byb;
    private ViewGroup csE;
    private boolean cyA;
    private boolean dET;
    private View dEU;
    private View dEV;
    private ViewGroup dEW;
    private int dEX;
    private int dEY;
    private int dEZ;
    private boolean dFa;
    private int dFb;
    private boolean dFc;
    private int dFd;
    private b dFe;
    private a dFf;
    private boolean dFg;
    private boolean dFh;
    private VelocityTracker mN;
    private final int mTouchSlop;
    private final OverScroller qq;

    public interface a {
        void om(int i);
    }

    public interface b {
        void cA(int i, int i2);

        void cz(int i, int i2);

        void fU(boolean z);

        void z(int i, int i2, int i3);
    }

    public StickyNavLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dFa = false;
        this.dFc = false;
        this.dFd = -1;
        this.dFg = true;
        this.dFh = false;
        setOrientation(1);
        this.qq = new OverScroller(context, new DecelerateInterpolator(10.0f));
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.Ns = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.Nr = ViewConfiguration.get(context).getScaledMinimumFlingVelocity();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.dEU = findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_topview);
        this.dEV = findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_indicator);
        this.dEW = (ViewGroup) findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 0));
        ViewGroup.LayoutParams layoutParams = this.dEW.getLayoutParams();
        View view = this.dEV;
        int measuredHeight = view != null ? view.getMeasuredHeight() : 0;
        int iCt = com.ximalaya.ting.android.framework.g.b.ct(getContext());
        if (size <= 0) {
            size = iCt;
        }
        layoutParams.height = (size - measuredHeight) - this.dEZ;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.dEY = this.dEU.getMeasuredHeight();
        this.dEX = this.dEY - this.dEZ;
    }

    public void setTopViewHeight(int i) {
        this.dEX = i;
        this.dEY = i;
    }

    public int getTopViewHeight() {
        return this.dEX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.dFg) {
            return true;
        }
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        if (action == 0) {
            this.byb = y;
            this.bCG = y;
        } else if (action == 2) {
            float f = y - this.byb;
            if (this.dEU.getVisibility() == 8) {
                this.dEX = -this.dEZ;
            } else {
                this.dEX = this.dEU.getMeasuredHeight() - this.dEZ;
            }
            getCurrentScrollView();
            ViewGroup viewGroup = this.csE;
            if (viewGroup instanceof ScrollView) {
                if (viewGroup.getScrollY() == 0 && this.dFa && f > 0.0f && !this.dFc) {
                    this.dFc = true;
                    motionEvent.setAction(3);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    dispatchTouchEvent(motionEvent);
                    motionEventObtain.setAction(0);
                    return dispatchTouchEvent(motionEventObtain);
                }
            } else if (viewGroup instanceof ListView) {
                ListView listView = (ListView) viewGroup;
                View childAt = listView.getChildAt(listView.getFirstVisiblePosition());
                if ((this.dFc || childAt == null || ((childAt.getTop() <= 0 || this.dFa) && (childAt.getTop() != 0 || !this.dFa)) || f <= 0.0f) ? false : true) {
                    this.dFc = true;
                    motionEvent.setAction(3);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    dispatchTouchEvent(motionEvent);
                    motionEventObtain2.setAction(0);
                    return dispatchTouchEvent(motionEventObtain2);
                }
            } else if (viewGroup instanceof RefreshLoadMoreListView) {
                ListView listView2 = (ListView) ((RefreshLoadMoreListView) viewGroup).getRefreshableView();
                View childAt2 = listView2.getChildAt(listView2.getFirstVisiblePosition());
                if (!this.dFc && childAt2 != null && childAt2.getTop() == 0 && this.dFa && f > 0.0f) {
                    this.dFc = true;
                    motionEvent.setAction(3);
                    MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent);
                    dispatchTouchEvent(motionEvent);
                    motionEventObtain3.setAction(0);
                    return dispatchTouchEvent(motionEventObtain3);
                }
            } else if (viewGroup instanceof RecyclerView) {
                View childAt3 = ((RecyclerView) viewGroup).getChildAt(0);
                if (!this.dFc && childAt3 != null && childAt3.getTop() == 0 && this.dFa && f > 0.0f) {
                    this.dFc = true;
                    motionEvent.setAction(3);
                    MotionEvent motionEventObtain4 = MotionEvent.obtain(motionEvent);
                    dispatchTouchEvent(motionEvent);
                    motionEventObtain4.setAction(0);
                    return dispatchTouchEvent(motionEventObtain4);
                }
            } else if (viewGroup instanceof GridView) {
                GridView gridView = (GridView) viewGroup;
                View childAt4 = gridView.getChildAt(gridView.getFirstVisiblePosition());
                if (!this.dFc && childAt4 != null && childAt4.getTop() == 0 && this.dFa && f > 0.0f) {
                    this.dFc = true;
                    motionEvent.setAction(3);
                    MotionEvent motionEventObtain5 = MotionEvent.obtain(motionEvent);
                    dispatchTouchEvent(motionEvent);
                    motionEventObtain5.setAction(0);
                    return dispatchTouchEvent(motionEventObtain5);
                }
            } else if (viewGroup instanceof PullToRefreshGridView) {
                GridView gridView2 = (GridView) ((PullToRefreshGridView) viewGroup).getRefreshableView();
                View childAt5 = gridView2.getChildAt(gridView2.getFirstVisiblePosition());
                if (!this.dFc && childAt5 != null && childAt5.getTop() == 0 && this.dFa && f > 0.0f) {
                    this.dFc = true;
                    motionEvent.setAction(3);
                    MotionEvent motionEventObtain6 = MotionEvent.obtain(motionEvent);
                    dispatchTouchEvent(motionEvent);
                    motionEventObtain6.setAction(0);
                    return dispatchTouchEvent(motionEventObtain6);
                }
            } else if (viewGroup == null && this.dFa && f > 0.0f && !this.dFc && this.dFh) {
                this.dFc = true;
                motionEvent.setAction(3);
                MotionEvent motionEventObtain7 = MotionEvent.obtain(motionEvent);
                dispatchTouchEvent(motionEvent);
                motionEventObtain7.setAction(0);
                return dispatchTouchEvent(motionEventObtain7);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.dFg) {
            return true;
        }
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        boolean z = false;
        switch (action) {
            case 0:
                this.byb = y;
                this.bCG = y;
                break;
            case 1:
            case 3:
                this.cyA = false;
                this.dFh = false;
                iJ();
                break;
            case 2:
                float f = y - this.byb;
                getCurrentScrollView();
                if (Math.abs(f) > this.mTouchSlop) {
                    this.cyA = true;
                    ViewGroup viewGroup = this.csE;
                    if (viewGroup instanceof ScrollView) {
                        if (!this.dFa || (viewGroup.getScrollY() == 0 && this.dFa && f > 0.0f)) {
                            z = true;
                        }
                        if (z) {
                            iI();
                            this.mN.addMovement(motionEvent);
                            this.byb = y;
                            this.dFh = true;
                            return true;
                        }
                    } else if (viewGroup instanceof ListView) {
                        ListView listView = (ListView) viewGroup;
                        int firstVisiblePosition = listView.getFirstVisiblePosition();
                        View childAt = listView.getChildAt(firstVisiblePosition);
                        if ((!this.dFa && firstVisiblePosition <= 1 && childAt.getTop() == 0) || (childAt != null && childAt.getTop() == 0 && this.dFa && f > 0.0f)) {
                            z = true;
                        }
                        if (z) {
                            iI();
                            this.mN.addMovement(motionEvent);
                            this.byb = y;
                            this.dFh = true;
                            return true;
                        }
                    } else if (viewGroup instanceof RefreshLoadMoreListView) {
                        ListView listView2 = (ListView) ((RefreshLoadMoreListView) viewGroup).getRefreshableView();
                        View childAt2 = listView2.getChildAt(listView2.getFirstVisiblePosition());
                        if (getScrollY() == 0 && f > 0.0f) {
                            return false;
                        }
                        if (!this.dFa || (childAt2 != null && childAt2.getTop() == 0 && this.dFa && f > 0.0f)) {
                            z = true;
                        }
                        if (z) {
                            iI();
                            this.mN.addMovement(motionEvent);
                            this.byb = y;
                            this.dFh = true;
                            return true;
                        }
                    } else if (viewGroup instanceof PullToRefreshRecyclerView) {
                        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ((PullToRefreshRecyclerView) viewGroup).getRefreshableView().getLayoutManager();
                        int iNX = linearLayoutManager.nX();
                        View childAt3 = linearLayoutManager.getChildAt(0);
                        if (getScrollY() == 0 && f > 0.0f) {
                            return false;
                        }
                        if (!this.dFa || (childAt3 != null && iNX == 0 && childAt3.getTop() == 0 && this.dFa && f > 0.0f)) {
                            z = true;
                        }
                        if (z) {
                            iI();
                            this.mN.addMovement(motionEvent);
                            this.byb = y;
                            this.dFh = true;
                            return true;
                        }
                    } else if (viewGroup instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) viewGroup;
                        View childAt4 = recyclerView.getChildAt(0);
                        Rect rect = new Rect();
                        if (childAt4 != null) {
                            recyclerView.g(childAt4, rect);
                        }
                        if (!this.dFa || (childAt4 != null && rect.top == 0 && f > 0.0f)) {
                            z = true;
                        }
                        if (z) {
                            iI();
                            this.mN.addMovement(motionEvent);
                            this.byb = y;
                            this.dFh = true;
                            return true;
                        }
                    } else if (viewGroup instanceof GridView) {
                        GridView gridView = (GridView) viewGroup;
                        View childAt5 = gridView.getChildAt(gridView.getFirstVisiblePosition());
                        if ((!this.dFa && gridView.getFirstVisiblePosition() <= 1) || (childAt5 != null && childAt5.getTop() == 0 && this.dFa && f > 0.0f)) {
                            z = true;
                        }
                        if (z) {
                            iI();
                            this.mN.addMovement(motionEvent);
                            this.byb = y;
                            this.dFh = true;
                            return true;
                        }
                    } else if (viewGroup instanceof PullToRefreshGridView) {
                        GridView gridView2 = (GridView) ((PullToRefreshGridView) viewGroup).getRefreshableView();
                        View childAt6 = gridView2.getChildAt(gridView2.getFirstVisiblePosition());
                        if (getScrollY() == 0 && f > 0.0f) {
                            return false;
                        }
                        if (!this.dFa || (childAt6 != null && childAt6.getTop() == 0 && this.dFa && f > 0.0f)) {
                            z = true;
                        }
                        if (z) {
                            iI();
                            this.mN.addMovement(motionEvent);
                            this.byb = y;
                            this.dFh = true;
                            return true;
                        }
                    } else if (viewGroup == null && ((!this.dFa) || this.dFh)) {
                        iI();
                        this.mN.addMovement(motionEvent);
                        this.byb = y;
                        this.dFh = true;
                        return true;
                    }
                }
                break;
        }
        com.ximalaya.ting.android.xmutil.d.i("StickyNavLayout", "mIsInInterceptState: " + this.dFh);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.dFh = !z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void getCurrentScrollView() {
        ViewGroup viewGroup = this.dEW;
        if (viewGroup instanceof ViewPager) {
            int currentItem = ((ViewPager) viewGroup).getCurrentItem();
            if (currentItem != this.dFd || this.csE == null) {
                this.dFd = currentItem;
                o adapter = ((ViewPager) this.dEW).getAdapter();
                if (adapter instanceof com.ximalaya.ting.lite.main.view.a) {
                    Fragment fragment = (Fragment) adapter.b(this.dEW, currentItem);
                    if (fragment == null || fragment.getView() == null) {
                        return;
                    }
                    this.csE = (ViewGroup) fragment.getView().findViewById(((com.ximalaya.ting.lite.main.view.a) adapter).aBd());
                    return;
                }
                if (adapter instanceof m) {
                    Fragment fragment2 = (Fragment) ((m) adapter).b(this.dEW, currentItem);
                    if (fragment2 == 0 || fragment2.getView() == null) {
                        return;
                    }
                    this.csE = (ViewGroup) fragment2.getView().findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_innerscrollview);
                    if (this.csE == null && (fragment2 instanceof IMainFunctionAction.a)) {
                        this.csE = (ViewGroup) ((IMainFunctionAction.a) fragment2).Uj();
                        return;
                    }
                    return;
                }
                if (adapter instanceof n) {
                    Fragment fragment3 = (Fragment) ((n) adapter).b(this.dEW, currentItem);
                    if (fragment3 != 0 && (fragment3 instanceof com.ximalaya.ting.android.host.manager.bundleframework.route.action.h.a)) {
                        this.csE = ((com.ximalaya.ting.android.host.manager.bundleframework.route.action.h.a) fragment3).Ul();
                        return;
                    }
                    if (fragment3 == 0 || fragment3.getView() == null) {
                        return;
                    }
                    this.csE = (ViewGroup) fragment3.getView().findViewById(com.ximalaya.ting.android.a.a.f.main_id_stickynavlayout_innerscrollview);
                    if (this.csE == null && (fragment3 instanceof IMainFunctionAction.a)) {
                        this.csE = (ViewGroup) ((IMainFunctionAction.a) fragment3).Uj();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.csE = viewGroup;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.dFg) {
            return true;
        }
        iI();
        this.mN.addMovement(motionEvent);
        int action = motionEvent.getAction();
        float y = motionEvent.getY();
        int i = 0;
        switch (action) {
            case 0:
                if (!this.qq.isFinished()) {
                    this.qq.abortAnimation();
                }
                this.byb = y;
                this.bCG = y;
                return true;
            case 1:
                this.cyA = false;
                this.mN.computeCurrentVelocity(1000, this.Ns);
                int yVelocity = (int) this.mN.getYVelocity();
                this.dFb = yVelocity;
                if (Math.abs(yVelocity) > this.Nr) {
                    fling(-yVelocity);
                } else if (this.dFe != null) {
                    float f = this.bCG;
                    if (y - f > 0.0f) {
                        i = 12;
                    } else if (y - f < 0.0f) {
                        i = 21;
                    }
                    this.dFe.z(i, getScrollY(), this.dEX);
                }
                iJ();
                break;
            case 2:
                float f2 = y - this.byb;
                if (!this.cyA && Math.abs(f2) > this.mTouchSlop) {
                    this.cyA = true;
                }
                if (this.cyA) {
                    scrollBy(0, (int) (-f2));
                    b bVar = this.dFe;
                    if (bVar != null) {
                        bVar.cz(getScrollY(), this.dEX);
                    }
                    if (getScrollY() == this.dEX && f2 < 0.0f) {
                        motionEvent.setAction(0);
                        dispatchTouchEvent(motionEvent);
                        this.dFc = false;
                        this.dFh = false;
                    }
                }
                this.byb = y;
                break;
            case 3:
                this.cyA = false;
                iJ();
                if (!this.qq.isFinished()) {
                    this.qq.abortAnimation();
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    private void fling(int i) {
        this.qq.fling(0, getScrollY(), 0, i, 0, 0, 0, this.dEX);
        invalidate();
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.dEX;
        if (i2 > i3) {
            i2 = i3;
        }
        if (i2 != getScrollY()) {
            super.scrollTo(i, i2);
        }
        this.dFa = getScrollY() == this.dEX;
        a aVar = this.dFf;
        if (aVar != null) {
            aVar.om(getScrollY());
        }
        b bVar = this.dFe;
        if (bVar != null) {
            if (i2 == 0 || i2 == this.dEX) {
                this.dFe.cA(i2, this.dEX);
                if (!this.dET && i2 == this.dEX) {
                    this.dET = true;
                    this.dFe.fU(true);
                    return;
                } else {
                    if (!this.dET || i2 == this.dEX) {
                        return;
                    }
                    this.dET = false;
                    this.dFe.fU(false);
                    return;
                }
            }
            if (this.dET) {
                this.dET = false;
                bVar.fU(false);
            }
        }
    }

    public void resetState() {
        this.dFa = false;
        this.cyA = false;
        this.byb = 0.0f;
        this.dFc = false;
        iJ();
    }

    public void aBe() {
        resetState();
        this.dFd = -1;
        this.csE = null;
    }

    public void setTopHidden(boolean z) {
        this.dFa = z;
    }

    @Override // android.view.View
    public void computeScroll() {
        b bVar;
        int i = 0;
        if (this.qq.computeScrollOffset()) {
            scrollTo(0, this.qq.getCurrY());
            invalidate();
            if (this.cyA || (bVar = this.dFe) == null) {
                return;
            }
            bVar.cz(getScrollY(), this.dEX);
            return;
        }
        if (this.dFe == null || this.cyA || Math.abs(this.dFb) <= this.Nr) {
            return;
        }
        int i2 = this.dFb;
        if (i2 > 0) {
            i = 12;
        } else if (i2 < 0) {
            i = 21;
        }
        this.dFe.z(i, getScrollY(), this.dEX);
    }

    private void iI() {
        if (this.mN == null) {
            this.mN = VelocityTracker.obtain();
        }
    }

    private void iJ() {
        VelocityTracker velocityTracker = this.mN;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mN = null;
        }
    }

    public void setScrollListener(b bVar) {
        this.dFe = bVar;
    }

    public void C(int i, int i2, int i3) {
        this.qq.startScroll(0, i, 0, i2, i3);
        invalidate();
    }

    public void setTopOffset(int i) {
        this.dEZ = i;
    }

    public int getTopOffset() {
        return this.dEZ;
    }

    public void setOnNavScrollListener(a aVar) {
        this.dFf = aVar;
    }

    public void setCanScroll(boolean z) {
        this.dFg = z;
    }
}
