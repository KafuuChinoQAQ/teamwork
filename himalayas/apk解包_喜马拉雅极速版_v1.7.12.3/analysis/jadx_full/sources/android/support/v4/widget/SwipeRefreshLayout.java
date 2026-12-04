package android.support.v4.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import android.widget.ListView;

/* JADX INFO: loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements android.support.v4.view.h, android.support.v4.view.k {
    private static final String LOG_TAG = "SwipeRefreshLayout";
    private static final int[] MQ = {R.attr.enabled};
    private View OY;
    private final android.support.v4.view.j SA;
    private final int[] SB;
    private final int[] SC;
    private boolean SD;
    private int SE;
    int SF;
    private float SG;
    boolean SH;
    private boolean SI;
    private final DecelerateInterpolator SJ;
    c SK;
    private int SL;
    protected int SM;
    float SN;
    protected int SO;
    int SP;
    d SQ;
    private Animation SR;
    private Animation SS;
    private Animation ST;
    private Animation SU;
    private Animation SV;
    boolean SW;
    private int SX;
    boolean SY;
    private a SZ;
    b Sw;
    boolean Sx;
    private float Sy;
    private float Sz;
    private Animation.AnimationListener Ta;
    private final Animation Tb;
    private final Animation Tc;
    private float mInitialMotionY;
    private boolean mIsBeingDragged;
    private int mO;
    private int mTouchSlop;
    private final android.support.v4.view.m pg;

    public interface a {
        boolean a(SwipeRefreshLayout swipeRefreshLayout, View view);
    }

    public interface b {
        void onRefresh();
    }

    void reset() {
        this.SK.clearAnimation();
        this.SQ.stop();
        this.SK.setVisibility(8);
        setColorViewAlpha(255);
        if (this.SH) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.SO - this.SF);
        }
        this.SF = this.SK.getTop();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        reset();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        reset();
    }

    private void setColorViewAlpha(int i) {
        this.SK.getBackground().setAlpha(i);
        this.SQ.setAlpha(i);
    }

    public void setProgressViewOffset(boolean z, int i, int i2) {
        this.SH = z;
        this.SO = i;
        this.SP = i2;
        this.SY = true;
        reset();
        this.Sx = false;
    }

    public int getProgressViewStartOffset() {
        return this.SO;
    }

    public int getProgressViewEndOffset() {
        return this.SP;
    }

    public void setProgressViewEndTarget(boolean z, int i) {
        this.SP = i;
        this.SH = z;
        this.SK.invalidate();
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (i == 0) {
                this.SX = (int) (displayMetrics.density * 56.0f);
            } else {
                this.SX = (int) (displayMetrics.density * 40.0f);
            }
            this.SK.setImageDrawable(null);
            this.SQ.cn(i);
            this.SK.setImageDrawable(this.SQ);
        }
    }

    public SwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Sx = false;
        this.Sy = -1.0f;
        this.SB = new int[2];
        this.SC = new int[2];
        this.mO = -1;
        this.SL = -1;
        this.Ta = new Animation.AnimationListener() { // from class: android.support.v4.widget.SwipeRefreshLayout.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (SwipeRefreshLayout.this.Sx) {
                    SwipeRefreshLayout.this.SQ.setAlpha(255);
                    SwipeRefreshLayout.this.SQ.start();
                    if (SwipeRefreshLayout.this.SW && SwipeRefreshLayout.this.Sw != null) {
                        SwipeRefreshLayout.this.Sw.onRefresh();
                    }
                    SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
                    swipeRefreshLayout.SF = swipeRefreshLayout.SK.getTop();
                    return;
                }
                SwipeRefreshLayout.this.reset();
            }
        };
        this.Tb = new Animation() { // from class: android.support.v4.widget.SwipeRefreshLayout.6
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                int iAbs;
                if (!SwipeRefreshLayout.this.SY) {
                    iAbs = SwipeRefreshLayout.this.SP - Math.abs(SwipeRefreshLayout.this.SO);
                } else {
                    iAbs = SwipeRefreshLayout.this.SP;
                }
                SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((SwipeRefreshLayout.this.SM + ((int) ((iAbs - SwipeRefreshLayout.this.SM) * f))) - SwipeRefreshLayout.this.SK.getTop());
                SwipeRefreshLayout.this.SQ.G(1.0f - f);
            }
        };
        this.Tc = new Animation() { // from class: android.support.v4.widget.SwipeRefreshLayout.7
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.P(f);
            }
        };
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.SE = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.SJ = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.SX = (int) (displayMetrics.density * 40.0f);
        iQ();
        setChildrenDrawingOrderEnabled(true);
        this.SP = (int) (displayMetrics.density * 64.0f);
        this.Sy = this.SP;
        this.pg = new android.support.v4.view.m(this);
        this.SA = new android.support.v4.view.j(this);
        setNestedScrollingEnabled(true);
        int i = -this.SX;
        this.SF = i;
        this.SO = i;
        P(1.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, MQ);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int i3 = this.SL;
        if (i3 < 0) {
            return i2;
        }
        if (i2 == i - 1) {
            return i3;
        }
        return i2 >= i3 ? i2 + 1 : i2;
    }

    private void iQ() {
        this.SK = new c(getContext(), -328966);
        this.SQ = new d(getContext());
        this.SQ.cn(1);
        this.SK.setImageDrawable(this.SQ);
        this.SK.setVisibility(8);
        addView(this.SK);
    }

    public void setOnRefreshListener(b bVar) {
        this.Sw = bVar;
    }

    public void setRefreshing(boolean z) {
        int i;
        if (z && this.Sx != z) {
            this.Sx = z;
            if (!this.SY) {
                i = this.SP + this.SO;
            } else {
                i = this.SP;
            }
            setTargetOffsetTopAndBottom(i - this.SF);
            this.SW = false;
            a(this.Ta);
            return;
        }
        f(z, false);
    }

    private void a(Animation.AnimationListener animationListener) {
        this.SK.setVisibility(0);
        this.SQ.setAlpha(255);
        this.SR = new Animation() { // from class: android.support.v4.widget.SwipeRefreshLayout.2
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(f);
            }
        };
        this.SR.setDuration(this.SE);
        if (animationListener != null) {
            this.SK.setAnimationListener(animationListener);
        }
        this.SK.clearAnimation();
        this.SK.startAnimation(this.SR);
    }

    void setAnimationProgress(float f) {
        this.SK.setScaleX(f);
        this.SK.setScaleY(f);
    }

    private void f(boolean z, boolean z2) {
        if (this.Sx != z) {
            this.SW = z2;
            iT();
            this.Sx = z;
            if (this.Sx) {
                a(this.SF, this.Ta);
            } else {
                b(this.Ta);
            }
        }
    }

    void b(Animation.AnimationListener animationListener) {
        this.SS = new Animation() { // from class: android.support.v4.widget.SwipeRefreshLayout.3
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
            }
        };
        this.SS.setDuration(150L);
        this.SK.setAnimationListener(animationListener);
        this.SK.clearAnimation();
        this.SK.startAnimation(this.SS);
    }

    private void iR() {
        this.ST = L(this.SQ.getAlpha(), 76);
    }

    private void iS() {
        this.SU = L(this.SQ.getAlpha(), 255);
    }

    private Animation L(final int i, final int i2) {
        Animation animation = new Animation() { // from class: android.support.v4.widget.SwipeRefreshLayout.4
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                d dVar = SwipeRefreshLayout.this.SQ;
                int i3 = i;
                dVar.setAlpha((int) (i3 + ((i2 - i3) * f)));
            }
        };
        animation.setDuration(300L);
        this.SK.setAnimationListener(null);
        this.SK.clearAnimation();
        this.SK.startAnimation(animation);
        return animation;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i) {
        setProgressBackgroundColorSchemeResource(i);
    }

    public void setProgressBackgroundColorSchemeResource(int i) {
        setProgressBackgroundColorSchemeColor(android.support.v4.content.a.m(getContext(), i));
    }

    public void setProgressBackgroundColorSchemeColor(int i) {
        this.SK.setBackgroundColor(i);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = android.support.v4.content.a.m(context, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setColorSchemeColors(int... iArr) {
        iT();
        this.SQ.setColorSchemeColors(iArr);
    }

    private void iT() {
        if (this.OY == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.SK)) {
                    this.OY = childAt;
                    return;
                }
            }
        }
    }

    public void setDistanceToTriggerSync(int i) {
        this.Sy = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.OY == null) {
            iT();
        }
        View view = this.OY;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.SK.getMeasuredWidth();
        int measuredHeight2 = this.SK.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.SF;
        this.SK.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.OY == null) {
            iT();
        }
        View view = this.OY;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.SK.measure(View.MeasureSpec.makeMeasureSpec(this.SX, 1073741824), View.MeasureSpec.makeMeasureSpec(this.SX, 1073741824));
        this.SL = -1;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3) == this.SK) {
                this.SL = i3;
                return;
            }
        }
    }

    public int getProgressCircleDiameter() {
        return this.SX;
    }

    public boolean iU() {
        a aVar = this.SZ;
        if (aVar != null) {
            return aVar.a(this, this.OY);
        }
        View view = this.OY;
        if (view instanceof ListView) {
            return k.b((ListView) view, -1);
        }
        return view.canScrollVertically(-1);
    }

    public void setOnChildScrollUpCallback(a aVar) {
        this.SZ = aVar;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        iT();
        int actionMasked = motionEvent.getActionMasked();
        if (this.SI && actionMasked == 0) {
            this.SI = false;
        }
        if (!isEnabled() || this.SI || iU() || this.Sx || this.SD) {
            return false;
        }
        if (actionMasked != 6) {
            switch (actionMasked) {
                case 0:
                    setTargetOffsetTopAndBottom(this.SO - this.SK.getTop());
                    this.mO = motionEvent.getPointerId(0);
                    this.mIsBeingDragged = false;
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.mO);
                    if (iFindPointerIndex < 0) {
                        return false;
                    }
                    this.SG = motionEvent.getY(iFindPointerIndex);
                    break;
                case 1:
                case 3:
                    this.mIsBeingDragged = false;
                    this.mO = -1;
                    break;
                case 2:
                    int i = this.mO;
                    if (i == -1) {
                        Log.e(LOG_TAG, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(i);
                    if (iFindPointerIndex2 < 0) {
                        return false;
                    }
                    O(motionEvent.getY(iFindPointerIndex2));
                    break;
                    break;
            }
        } else {
            f(motionEvent);
        }
        return this.mIsBeingDragged;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        if (Build.VERSION.SDK_INT >= 21 || !(this.OY instanceof AbsListView)) {
            View view = this.OY;
            if (view == null || t.aC(view)) {
                super.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (!isEnabled() || this.SI || this.Sx || (i & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.pg.onNestedScrollAccepted(view, view2, i);
        startNestedScroll(i & 2);
        this.Sz = 0.0f;
        this.SD = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        if (i2 > 0) {
            float f = this.Sz;
            if (f > 0.0f) {
                float f2 = i2;
                if (f2 > f) {
                    iArr[1] = i2 - ((int) f);
                    this.Sz = 0.0f;
                } else {
                    this.Sz = f - f2;
                    iArr[1] = i2;
                }
                M(this.Sz);
            }
        }
        if (this.SY && i2 > 0 && this.Sz == 0.0f && Math.abs(i2 - iArr[1]) > 0) {
            this.SK.setVisibility(8);
        }
        int[] iArr2 = this.SB;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.pg.getNestedScrollAxes();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onStopNestedScroll(View view) {
        this.pg.onStopNestedScroll(view);
        this.SD = false;
        float f = this.Sz;
        if (f > 0.0f) {
            N(f);
            this.Sz = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        dispatchNestedScroll(i, i2, i3, i4, this.SC);
        int i5 = i4 + this.SC[1];
        if (i5 >= 0 || iU()) {
            return;
        }
        this.Sz += Math.abs(i5);
        M(this.Sz);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.SA.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View, android.support.v4.view.h
    public boolean isNestedScrollingEnabled() {
        return this.SA.isNestedScrollingEnabled();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.SA.startNestedScroll(i);
    }

    @Override // android.view.View, android.support.v4.view.h
    public void stopNestedScroll() {
        this.SA.stopNestedScroll();
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.SA.hasNestedScrollingParent();
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return this.SA.dispatchNestedScroll(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.SA.dispatchNestedPreScroll(i, i2, iArr, iArr2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public boolean onNestedPreFling(View view, float f, float f2) {
        return dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.SA.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.SA.dispatchNestedPreFling(f, f2);
    }

    private boolean b(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void M(float f) {
        this.SQ.ab(true);
        float fMin = Math.min(1.0f, Math.abs(f / this.Sy));
        double d = fMin;
        Double.isNaN(d);
        float fMax = (((float) Math.max(d - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f) - this.Sy;
        float f2 = this.SY ? this.SP - this.SO : this.SP;
        double dMax = Math.max(0.0f, Math.min(fAbs, f2 * 2.0f) / f2) / 4.0f;
        double dPow = Math.pow(dMax, 2.0d);
        Double.isNaN(dMax);
        float f3 = ((float) (dMax - dPow)) * 2.0f;
        int i = this.SO + ((int) ((f2 * fMin) + (f2 * f3 * 2.0f)));
        if (this.SK.getVisibility() != 0) {
            this.SK.setVisibility(0);
        }
        if (!this.SH) {
            this.SK.setScaleX(1.0f);
            this.SK.setScaleY(1.0f);
        }
        if (this.SH) {
            setAnimationProgress(Math.min(1.0f, f / this.Sy));
        }
        if (f < this.Sy) {
            if (this.SQ.getAlpha() > 76 && !b(this.ST)) {
                iR();
            }
        } else if (this.SQ.getAlpha() < 255 && !b(this.SU)) {
            iS();
        }
        this.SQ.q(0.0f, Math.min(0.8f, fMax * 0.8f));
        this.SQ.G(Math.min(1.0f, fMax));
        this.SQ.H((((fMax * 0.4f) - 0.25f) + (f3 * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i - this.SF);
    }

    private void N(float f) {
        if (f > this.Sy) {
            f(true, true);
            return;
        }
        this.Sx = false;
        this.SQ.q(0.0f, 0.0f);
        b(this.SF, this.SH ? null : new Animation.AnimationListener() { // from class: android.support.v4.widget.SwipeRefreshLayout.5
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                if (SwipeRefreshLayout.this.SH) {
                    return;
                }
                SwipeRefreshLayout.this.b((Animation.AnimationListener) null);
            }
        });
        this.SQ.ab(false);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.SI && actionMasked == 0) {
            this.SI = false;
        }
        if (!isEnabled() || this.SI || iU() || this.Sx || this.SD) {
            return false;
        }
        switch (actionMasked) {
            case 0:
                this.mO = motionEvent.getPointerId(0);
                this.mIsBeingDragged = false;
                return true;
            case 1:
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mO);
                if (iFindPointerIndex < 0) {
                    Log.e(LOG_TAG, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.mIsBeingDragged) {
                    float y = (motionEvent.getY(iFindPointerIndex) - this.mInitialMotionY) * 0.5f;
                    this.mIsBeingDragged = false;
                    N(y);
                }
                this.mO = -1;
                return false;
            case 2:
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.mO);
                if (iFindPointerIndex2 < 0) {
                    Log.e(LOG_TAG, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y2 = motionEvent.getY(iFindPointerIndex2);
                O(y2);
                if (!this.mIsBeingDragged) {
                    return true;
                }
                float f = (y2 - this.mInitialMotionY) * 0.5f;
                if (f <= 0.0f) {
                    return false;
                }
                M(f);
                return true;
            case 3:
                return false;
            case 4:
            default:
                return true;
            case 5:
                int actionIndex = motionEvent.getActionIndex();
                if (actionIndex < 0) {
                    Log.e(LOG_TAG, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                    return false;
                }
                this.mO = motionEvent.getPointerId(actionIndex);
                return true;
            case 6:
                f(motionEvent);
                return true;
        }
    }

    private void O(float f) {
        float f2 = this.SG;
        float f3 = f - f2;
        int i = this.mTouchSlop;
        if (f3 <= i || this.mIsBeingDragged) {
            return;
        }
        this.mInitialMotionY = f2 + i;
        this.mIsBeingDragged = true;
        this.SQ.setAlpha(76);
    }

    private void a(int i, Animation.AnimationListener animationListener) {
        this.SM = i;
        this.Tb.reset();
        this.Tb.setDuration(200L);
        this.Tb.setInterpolator(this.SJ);
        if (animationListener != null) {
            this.SK.setAnimationListener(animationListener);
        }
        this.SK.clearAnimation();
        this.SK.startAnimation(this.Tb);
    }

    private void b(int i, Animation.AnimationListener animationListener) {
        if (this.SH) {
            c(i, animationListener);
            return;
        }
        this.SM = i;
        this.Tc.reset();
        this.Tc.setDuration(200L);
        this.Tc.setInterpolator(this.SJ);
        if (animationListener != null) {
            this.SK.setAnimationListener(animationListener);
        }
        this.SK.clearAnimation();
        this.SK.startAnimation(this.Tc);
    }

    void P(float f) {
        int i = this.SM;
        setTargetOffsetTopAndBottom((i + ((int) ((this.SO - i) * f))) - this.SK.getTop());
    }

    private void c(int i, Animation.AnimationListener animationListener) {
        this.SM = i;
        this.SN = this.SK.getScaleX();
        this.SV = new Animation() { // from class: android.support.v4.widget.SwipeRefreshLayout.8
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                SwipeRefreshLayout.this.setAnimationProgress(SwipeRefreshLayout.this.SN + ((-SwipeRefreshLayout.this.SN) * f));
                SwipeRefreshLayout.this.P(f);
            }
        };
        this.SV.setDuration(150L);
        if (animationListener != null) {
            this.SK.setAnimationListener(animationListener);
        }
        this.SK.clearAnimation();
        this.SK.startAnimation(this.SV);
    }

    void setTargetOffsetTopAndBottom(int i) {
        this.SK.bringToFront();
        t.t(this.SK, i);
        this.SF = this.SK.getTop();
    }

    private void f(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mO) {
            this.mO = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }
}
