package android.support.v4.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.AbsSavedState;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class SlidingPaneLayout extends ViewGroup {
    static final e Sn;
    boolean No;
    private boolean Nz;
    private int RY;
    private int RZ;
    private Drawable Sa;
    private Drawable Sb;
    private final int Sc;
    private boolean Sd;
    View Se;
    float Sf;
    private float Sg;
    int Sh;
    private int Si;
    private d Sj;
    final p Sk;
    boolean Sl;
    final ArrayList<b> Sm;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private final Rect ou;

    public interface d {
        void br(View view);

        void bs(View view);

        void m(View view, float f);
    }

    interface e {
        void a(SlidingPaneLayout slidingPaneLayout, View view);
    }

    static {
        if (Build.VERSION.SDK_INT >= 17) {
            Sn = new h();
        } else if (Build.VERSION.SDK_INT >= 16) {
            Sn = new g();
        } else {
            Sn = new f();
        }
    }

    public SlidingPaneLayout(Context context) {
        this(context, null);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SlidingPaneLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.RY = -858993460;
        this.Nz = true;
        this.ou = new Rect();
        this.Sm = new ArrayList<>();
        float f2 = context.getResources().getDisplayMetrics().density;
        this.Sc = (int) ((32.0f * f2) + 0.5f);
        setWillNotDraw(false);
        t.a(this, new a());
        t.r(this, 1);
        this.Sk = p.a(this, 0.5f, new c());
        this.Sk.Q(f2 * 400.0f);
    }

    public void setParallaxDistance(int i) {
        this.Si = i;
        requestLayout();
    }

    public int getParallaxDistance() {
        return this.Si;
    }

    public void setSliderFadeColor(int i) {
        this.RY = i;
    }

    public int getSliderFadeColor() {
        return this.RY;
    }

    public void setCoveredFadeColor(int i) {
        this.RZ = i;
    }

    public int getCoveredFadeColor() {
        return this.RZ;
    }

    public void setPanelSlideListener(d dVar) {
        this.Sj = dVar;
    }

    void bj(View view) {
        d dVar = this.Sj;
        if (dVar != null) {
            dVar.m(view, this.Sf);
        }
    }

    void bk(View view) {
        d dVar = this.Sj;
        if (dVar != null) {
            dVar.br(view);
        }
        sendAccessibilityEvent(32);
    }

    void bl(View view) {
        d dVar = this.Sj;
        if (dVar != null) {
            dVar.bs(view);
        }
        sendAccessibilityEvent(32);
    }

    void bm(View view) {
        int left;
        int right;
        int top;
        int bottom;
        View view2 = view;
        boolean zIP = iP();
        int width = zIP ? getWidth() - getPaddingRight() : getPaddingLeft();
        int paddingLeft = zIP ? getPaddingLeft() : getWidth() - getPaddingRight();
        int paddingTop = getPaddingTop();
        int height = getHeight() - getPaddingBottom();
        if (view2 == null || !bn(view)) {
            left = 0;
            right = 0;
            top = 0;
            bottom = 0;
        } else {
            left = view.getLeft();
            right = view.getRight();
            top = view.getTop();
            bottom = view.getBottom();
        }
        int childCount = getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = getChildAt(i);
            if (childAt == view2) {
                return;
            }
            if (childAt.getVisibility() == 8) {
                zIP = zIP;
            } else {
                childAt.setVisibility((Math.max(zIP ? paddingLeft : width, childAt.getLeft()) < left || Math.max(paddingTop, childAt.getTop()) < top || Math.min(zIP ? width : paddingLeft, childAt.getRight()) > right || Math.min(height, childAt.getBottom()) > bottom) ? 0 : 4);
            }
            i++;
            zIP = zIP;
            view2 = view;
        }
    }

    void iL() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    private static boolean bn(View view) {
        Drawable background;
        if (view.isOpaque()) {
            return true;
        }
        return Build.VERSION.SDK_INT < 18 && (background = view.getBackground()) != null && background.getOpacity() == -1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Nz = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Nz = true;
        int size = this.Sm.size();
        for (int i = 0; i < size; i++) {
            this.Sm.get(i).run();
        }
        this.Sm.clear();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b4 A[PHI: r12
      0x00b4: PHI (r12v2 float) = (r12v1 float), (r12v3 float) binds: [B:35:0x00a9, B:37:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00be  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:59:0x0117  */
    /* JADX WARN: Code duplicated, block: B:60:0x0119  */
    /* JADX WARN: Code duplicated, block: B:63:0x0121  */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int paddingTop;
        int paddingTop2;
        int i3;
        int iMakeMeasureSpec;
        int i4;
        int iMakeMeasureSpec2;
        int i5;
        int iMakeMeasureSpec3;
        int iMakeMeasureSpec4;
        int measuredHeight;
        boolean z;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Width must have an exact value or MATCH_PARENT");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
        } else if (mode2 == 0) {
            if (!isInEditMode()) {
                throw new IllegalStateException("Height must not be UNSPECIFIED");
            }
            if (mode2 == 0) {
                mode2 = Integer.MIN_VALUE;
                size2 = 300;
            }
        }
        boolean z2 = false;
        if (mode2 == Integer.MIN_VALUE) {
            paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop2 = 0;
        } else if (mode2 != 1073741824) {
            paddingTop2 = 0;
            paddingTop = 0;
        } else {
            paddingTop2 = (size2 - getPaddingTop()) - getPaddingBottom();
            paddingTop = paddingTop2;
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int childCount = getChildCount();
        if (childCount > 2) {
            Log.e("SlidingPaneLayout", "onMeasure: More than two child views are not supported.");
        }
        this.Se = null;
        int iMin = paddingTop2;
        int i6 = paddingLeft;
        int i7 = 0;
        boolean z3 = false;
        float f2 = 0.0f;
        while (true) {
            i3 = 8;
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (childAt.getVisibility() == 8) {
                layoutParams.Sr = z2;
            } else if (layoutParams.weight > 0.0f) {
                f2 += layoutParams.weight;
                if (layoutParams.width != 0) {
                    i5 = layoutParams.leftMargin + layoutParams.rightMargin;
                    if (layoutParams.width == -2) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i5, Integer.MIN_VALUE);
                    } else if (layoutParams.width == -1) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i5, 1073741824);
                    } else {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824);
                    }
                    if (layoutParams.height == -2) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                    } else if (layoutParams.height == -1) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                    } else {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
                    }
                    childAt.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    int measuredWidth = childAt.getMeasuredWidth();
                    measuredHeight = childAt.getMeasuredHeight();
                    if (mode2 == Integer.MIN_VALUE && measuredHeight > iMin) {
                        iMin = Math.min(measuredHeight, paddingTop);
                    }
                    i6 -= measuredWidth;
                    if (i6 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    layoutParams.Sq = z;
                    boolean z4 = z | z3;
                    if (layoutParams.Sq) {
                        this.Se = childAt;
                    }
                    z3 = z4;
                }
            } else {
                i5 = layoutParams.leftMargin + layoutParams.rightMargin;
                if (layoutParams.width == -2) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i5, Integer.MIN_VALUE);
                } else if (layoutParams.width == -1) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(paddingLeft - i5, 1073741824);
                } else {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(layoutParams.width, 1073741824);
                }
                if (layoutParams.height == -2) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                } else if (layoutParams.height == -1) {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                } else {
                    iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(layoutParams.height, 1073741824);
                }
                childAt.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                int measuredWidth2 = childAt.getMeasuredWidth();
                measuredHeight = childAt.getMeasuredHeight();
                if (mode2 == Integer.MIN_VALUE) {
                    iMin = Math.min(measuredHeight, paddingTop);
                }
                i6 -= measuredWidth2;
                if (i6 < 0) {
                    z = true;
                } else {
                    z = false;
                }
                layoutParams.Sq = z;
                boolean z5 = z | z3;
                if (layoutParams.Sq) {
                    this.Se = childAt;
                }
                z3 = z5;
            }
            i7++;
            z2 = false;
        }
        if (z3 || f2 > 0.0f) {
            int i8 = paddingLeft - this.Sc;
            int i9 = 0;
            while (i9 < childCount) {
                View childAt2 = getChildAt(i9);
                if (childAt2.getVisibility() != i3) {
                    LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                    if (childAt2.getVisibility() != i3) {
                        boolean z6 = layoutParams2.width == 0 && layoutParams2.weight > 0.0f;
                        int measuredWidth3 = z6 ? 0 : childAt2.getMeasuredWidth();
                        if (!z3 || childAt2 == this.Se) {
                            if (layoutParams2.weight > 0.0f) {
                                if (layoutParams2.width == 0) {
                                    if (layoutParams2.height == -2) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                    } else if (layoutParams2.height == -1) {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                    } else {
                                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(layoutParams2.height, 1073741824);
                                    }
                                } else {
                                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                                }
                                if (z3) {
                                    int i10 = paddingLeft - (layoutParams2.leftMargin + layoutParams2.rightMargin);
                                    int iMakeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
                                    if (measuredWidth3 != i10) {
                                        childAt2.measure(iMakeMeasureSpec5, iMakeMeasureSpec);
                                    }
                                } else {
                                    childAt2.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth3 + ((int) ((layoutParams2.weight * Math.max(0, i6)) / f2)), 1073741824), iMakeMeasureSpec);
                                }
                            }
                        } else if (layoutParams2.width < 0 && (measuredWidth3 > i8 || layoutParams2.weight > 0.0f)) {
                            if (z6) {
                                if (layoutParams2.height == -2) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop, Integer.MIN_VALUE);
                                    i4 = 1073741824;
                                } else if (layoutParams2.height == -1) {
                                    i4 = 1073741824;
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(paddingTop, 1073741824);
                                } else {
                                    i4 = 1073741824;
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(layoutParams2.height, 1073741824);
                                }
                            } else {
                                i4 = 1073741824;
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(childAt2.getMeasuredHeight(), 1073741824);
                            }
                            childAt2.measure(View.MeasureSpec.makeMeasureSpec(i8, i4), iMakeMeasureSpec2);
                        }
                    }
                }
                i9++;
                i8 = i8;
                i3 = 8;
            }
        }
        setMeasuredDimension(size, iMin + getPaddingTop() + getPaddingBottom());
        this.Sd = z3;
        if (this.Sk.iV() == 0 || z3) {
            return;
        }
        this.Sk.abort();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean zIP = iP();
        if (zIP) {
            this.Sk.cB(2);
        } else {
            this.Sk.cB(1);
        }
        int i10 = i3 - i;
        int paddingRight = zIP ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = zIP ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int childCount = getChildCount();
        if (this.Nz) {
            this.Sf = (this.Sd && this.Sl) ? 1.0f : 0.0f;
        }
        int width = paddingRight;
        int i11 = width;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                if (layoutParams.Sq) {
                    int i13 = i10 - paddingLeft;
                    int iMin = (Math.min(width, i13 - this.Sc) - i11) - (layoutParams.leftMargin + layoutParams.rightMargin);
                    this.Sh = iMin;
                    int i14 = zIP ? layoutParams.rightMargin : layoutParams.leftMargin;
                    layoutParams.Sr = ((i11 + i14) + iMin) + (measuredWidth / 2) > i13;
                    int i15 = (int) (iMin * this.Sf);
                    i5 = i14 + i15 + i11;
                    this.Sf = i15 / this.Sh;
                    i6 = 0;
                } else if (!this.Sd || (i7 = this.Si) == 0) {
                    i5 = width;
                    i6 = 0;
                } else {
                    i6 = (int) ((1.0f - this.Sf) * i7);
                    i5 = width;
                }
                if (zIP) {
                    i9 = (i10 - i5) + i6;
                    i8 = i9 - measuredWidth;
                } else {
                    i8 = i5 - i6;
                    i9 = i8 + measuredWidth;
                }
                childAt.layout(i8, paddingTop, i9, childAt.getMeasuredHeight() + paddingTop);
                width += childAt.getWidth();
                i11 = i5;
            }
        }
        if (this.Nz) {
            if (this.Sd) {
                if (this.Si != 0) {
                    L(this.Sf);
                }
                if (((LayoutParams) this.Se.getLayoutParams()).Sr) {
                    a(this.Se, this.Sf, this.RY);
                }
            } else {
                for (int i16 = 0; i16 < childCount; i16++) {
                    a(getChildAt(i16), 0.0f, this.RY);
                }
            }
            bm(this.Se);
            z2 = false;
        } else {
            z2 = false;
        }
        this.Nz = z2;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            this.Nz = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        super.requestChildFocus(view, view2);
        if (isInTouchMode() || this.Sd) {
            return;
        }
        this.Sl = view == this.Se;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View childAt;
        int actionMasked = motionEvent.getActionMasked();
        if (!this.Sd && actionMasked == 0 && getChildCount() > 1 && (childAt = getChildAt(1)) != null) {
            this.Sl = !this.Sk.l(childAt, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        if (!this.Sd || (this.No && actionMasked != 0)) {
            this.Sk.cancel();
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (actionMasked == 3 || actionMasked == 1) {
            this.Sk.cancel();
            return false;
        }
        if (actionMasked == 0) {
            this.No = false;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            this.mInitialMotionX = x;
            this.mInitialMotionY = y;
            if (this.Sk.l(this.Se, (int) x, (int) y) && bp(this.Se)) {
                z = true;
            }
            return this.Sk.h(motionEvent) || z;
        }
        if (actionMasked == 2) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            float fAbs = Math.abs(x2 - this.mInitialMotionX);
            float fAbs2 = Math.abs(y2 - this.mInitialMotionY);
            if (fAbs > this.Sk.getTouchSlop() && fAbs2 > fAbs) {
                this.Sk.cancel();
                this.No = true;
                return false;
            }
        }
        z = false;
        if (this.Sk.h(motionEvent)) {
            return true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.Sd) {
            return super.onTouchEvent(motionEvent);
        }
        this.Sk.i(motionEvent);
        switch (motionEvent.getActionMasked()) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.mInitialMotionX = x;
                this.mInitialMotionY = y;
                return true;
            case 1:
                if (bp(this.Se)) {
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    float f2 = x2 - this.mInitialMotionX;
                    float f3 = y2 - this.mInitialMotionY;
                    int touchSlop = this.Sk.getTouchSlop();
                    if ((f2 * f2) + (f3 * f3) < touchSlop * touchSlop && this.Sk.l(this.Se, (int) x2, (int) y2)) {
                        w(this.Se, 0);
                    }
                }
                return true;
            default:
                return true;
        }
    }

    private boolean w(View view, int i) {
        if (!this.Nz && !b(0.0f, i)) {
            return false;
        }
        this.Sl = false;
        return true;
    }

    private boolean x(View view, int i) {
        if (!this.Nz && !b(1.0f, i)) {
            return false;
        }
        this.Sl = true;
        return true;
    }

    public boolean iM() {
        return x(this.Se, 0);
    }

    public boolean iN() {
        return w(this.Se, 0);
    }

    public boolean isOpen() {
        return !this.Sd || this.Sf == 1.0f;
    }

    public boolean iO() {
        return this.Sd;
    }

    void cz(int i) {
        if (this.Se == null) {
            this.Sf = 0.0f;
            return;
        }
        boolean zIP = iP();
        LayoutParams layoutParams = (LayoutParams) this.Se.getLayoutParams();
        int width = this.Se.getWidth();
        if (zIP) {
            i = (getWidth() - i) - width;
        }
        this.Sf = (i - ((zIP ? getPaddingRight() : getPaddingLeft()) + (zIP ? layoutParams.rightMargin : layoutParams.leftMargin))) / this.Sh;
        if (this.Si != 0) {
            L(this.Sf);
        }
        if (layoutParams.Sr) {
            a(this.Se, this.Sf, this.RY);
        }
        bj(this.Se);
    }

    private void a(View view, float f2, int i) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f2 > 0.0f && i != 0) {
            int i2 = (((int) ((((-16777216) & i) >>> 24) * f2)) << 24) | (i & 16777215);
            if (layoutParams.Ss == null) {
                layoutParams.Ss = new Paint();
            }
            layoutParams.Ss.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_OVER));
            if (view.getLayerType() != 2) {
                view.setLayerType(2, layoutParams.Ss);
            }
            bo(view);
            return;
        }
        if (view.getLayerType() != 0) {
            if (layoutParams.Ss != null) {
                layoutParams.Ss.setColorFilter(null);
            }
            b bVar = new b(view);
            this.Sm.add(bVar);
            t.postOnAnimation(this, bVar);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iSave = canvas.save();
        if (this.Sd && !layoutParams.Sq && this.Se != null) {
            canvas.getClipBounds(this.ou);
            if (iP()) {
                Rect rect = this.ou;
                rect.left = Math.max(rect.left, this.Se.getRight());
            } else {
                Rect rect2 = this.ou;
                rect2.right = Math.min(rect2.right, this.Se.getLeft());
            }
            canvas.clipRect(this.ou);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        return zDrawChild;
    }

    void bo(View view) {
        Sn.a(this, view);
    }

    boolean b(float f2, int i) {
        int paddingLeft;
        if (!this.Sd) {
            return false;
        }
        boolean zIP = iP();
        LayoutParams layoutParams = (LayoutParams) this.Se.getLayoutParams();
        if (zIP) {
            paddingLeft = (int) (getWidth() - (((getPaddingRight() + layoutParams.rightMargin) + (f2 * this.Sh)) + this.Se.getWidth()));
        } else {
            paddingLeft = (int) (getPaddingLeft() + layoutParams.leftMargin + (f2 * this.Sh));
        }
        p pVar = this.Sk;
        View view = this.Se;
        if (!pVar.k(view, paddingLeft, view.getTop())) {
            return false;
        }
        iL();
        t.aj(this);
        return true;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.Sk.ae(true)) {
            if (!this.Sd) {
                this.Sk.abort();
            } else {
                t.aj(this);
            }
        }
    }

    @Deprecated
    public void setShadowDrawable(Drawable drawable) {
        setShadowDrawableLeft(drawable);
    }

    public void setShadowDrawableLeft(Drawable drawable) {
        this.Sa = drawable;
    }

    public void setShadowDrawableRight(Drawable drawable) {
        this.Sb = drawable;
    }

    @Deprecated
    public void setShadowResource(int i) {
        setShadowDrawable(getResources().getDrawable(i));
    }

    public void setShadowResourceLeft(int i) {
        setShadowDrawableLeft(android.support.v4.content.a.k(getContext(), i));
    }

    public void setShadowResourceRight(int i) {
        setShadowDrawableRight(android.support.v4.content.a.k(getContext(), i));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        int i;
        int right;
        super.draw(canvas);
        if (iP()) {
            drawable = this.Sb;
        } else {
            drawable = this.Sa;
        }
        View childAt = getChildCount() > 1 ? getChildAt(1) : null;
        if (childAt == null || drawable == null) {
            return;
        }
        int top = childAt.getTop();
        int bottom = childAt.getBottom();
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (iP()) {
            right = childAt.getRight();
            i = intrinsicWidth + right;
        } else {
            int left = childAt.getLeft();
            int i2 = left - intrinsicWidth;
            i = left;
            right = i2;
        }
        drawable.setBounds(right, top, i, bottom);
        drawable.draw(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    private void L(float f2) {
        boolean z;
        boolean zIP = iP();
        LayoutParams layoutParams = (LayoutParams) this.Se.getLayoutParams();
        if (!layoutParams.Sr) {
            z = false;
        } else if ((zIP ? layoutParams.rightMargin : layoutParams.leftMargin) <= 0) {
            z = true;
        } else {
            z = false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != this.Se) {
                float f3 = 1.0f - this.Sg;
                int i2 = this.Si;
                this.Sg = f2;
                int i3 = ((int) (f3 * i2)) - ((int) ((1.0f - f2) * i2));
                if (zIP) {
                    i3 = -i3;
                }
                childAt.offsetLeftAndRight(i3);
                if (z) {
                    a(childAt, zIP ? this.Sg - 1.0f : 1.0f - this.Sg, this.RZ);
                }
            }
        }
    }

    boolean bp(View view) {
        if (view == null) {
            return false;
        }
        return this.Sd && ((LayoutParams) view.getLayoutParams()).Sr && this.Sf > 0.0f;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.St = iO() ? isOpen() : this.Sl;
        return savedState;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.St) {
            iM();
        } else {
            iN();
        }
        this.Sl = savedState.St;
    }

    private class c extends p.a {
        c() {
        }

        @Override // android.support.v4.widget.p.a
        public boolean f(View view, int i) {
            if (SlidingPaneLayout.this.No) {
                return false;
            }
            return ((LayoutParams) view.getLayoutParams()).Sq;
        }

        @Override // android.support.v4.widget.p.a
        public void al(int i) {
            if (SlidingPaneLayout.this.Sk.iV() == 0) {
                if (SlidingPaneLayout.this.Sf == 0.0f) {
                    SlidingPaneLayout slidingPaneLayout = SlidingPaneLayout.this;
                    slidingPaneLayout.bm(slidingPaneLayout.Se);
                    SlidingPaneLayout slidingPaneLayout2 = SlidingPaneLayout.this;
                    slidingPaneLayout2.bl(slidingPaneLayout2.Se);
                    SlidingPaneLayout.this.Sl = false;
                    return;
                }
                SlidingPaneLayout slidingPaneLayout3 = SlidingPaneLayout.this;
                slidingPaneLayout3.bk(slidingPaneLayout3.Se);
                SlidingPaneLayout.this.Sl = true;
            }
        }

        @Override // android.support.v4.widget.p.a
        public void o(View view, int i) {
            SlidingPaneLayout.this.iL();
        }

        @Override // android.support.v4.widget.p.a
        public void d(View view, int i, int i2, int i3, int i4) {
            SlidingPaneLayout.this.cz(i);
            SlidingPaneLayout.this.invalidate();
        }

        @Override // android.support.v4.widget.p.a
        public void a(View view, float f, float f2) {
            int paddingLeft;
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (SlidingPaneLayout.this.iP()) {
                int paddingRight = SlidingPaneLayout.this.getPaddingRight() + layoutParams.rightMargin;
                if (f < 0.0f || (f == 0.0f && SlidingPaneLayout.this.Sf > 0.5f)) {
                    paddingRight += SlidingPaneLayout.this.Sh;
                }
                paddingLeft = (SlidingPaneLayout.this.getWidth() - paddingRight) - SlidingPaneLayout.this.Se.getWidth();
            } else {
                paddingLeft = layoutParams.leftMargin + SlidingPaneLayout.this.getPaddingLeft();
                if (f > 0.0f || (f == 0.0f && SlidingPaneLayout.this.Sf > 0.5f)) {
                    paddingLeft += SlidingPaneLayout.this.Sh;
                }
            }
            SlidingPaneLayout.this.Sk.M(paddingLeft, view.getTop());
            SlidingPaneLayout.this.invalidate();
        }

        @Override // android.support.v4.widget.p.a
        public int C(View view) {
            return SlidingPaneLayout.this.Sh;
        }

        @Override // android.support.v4.widget.p.a
        public int e(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) SlidingPaneLayout.this.Se.getLayoutParams();
            if (SlidingPaneLayout.this.iP()) {
                int width = SlidingPaneLayout.this.getWidth() - ((SlidingPaneLayout.this.getPaddingRight() + layoutParams.rightMargin) + SlidingPaneLayout.this.Se.getWidth());
                return Math.max(Math.min(i, width), width - SlidingPaneLayout.this.Sh);
            }
            int paddingLeft = SlidingPaneLayout.this.getPaddingLeft() + layoutParams.leftMargin;
            return Math.min(Math.max(i, paddingLeft), SlidingPaneLayout.this.Sh + paddingLeft);
        }

        @Override // android.support.v4.widget.p.a
        public int d(View view, int i, int i2) {
            return view.getTop();
        }

        @Override // android.support.v4.widget.p.a
        public void I(int i, int i2) {
            SlidingPaneLayout.this.Sk.y(SlidingPaneLayout.this.Se, i2);
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        private static final int[] ATTRS = {R.attr.layout_weight};
        boolean Sq;
        boolean Sr;
        Paint Ss;
        public float weight;

        public LayoutParams() {
            super(-1, -1);
            this.weight = 0.0f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.weight = 0.0f;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.weight = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.weight = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ATTRS);
            this.weight = typedArrayObtainStyledAttributes.getFloat(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.v4.widget.SlidingPaneLayout.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: cA, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        boolean St;

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.St = parcel.readInt() != 0;
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.St ? 1 : 0);
        }
    }

    static class f implements e {
        f() {
        }

        @Override // android.support.v4.widget.SlidingPaneLayout.e
        public void a(SlidingPaneLayout slidingPaneLayout, View view) {
            t.g(slidingPaneLayout, view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    static class g extends f {
        private Method Su;
        private Field Sv;

        g() {
            try {
                this.Su = View.class.getDeclaredMethod("getDisplayList", (Class[]) null);
            } catch (NoSuchMethodException e) {
                Log.e("SlidingPaneLayout", "Couldn't fetch getDisplayList method; dimming won't work right.", e);
            }
            try {
                this.Sv = View.class.getDeclaredField("mRecreateDisplayList");
                this.Sv.setAccessible(true);
            } catch (NoSuchFieldException e2) {
                Log.e("SlidingPaneLayout", "Couldn't fetch mRecreateDisplayList field; dimming will be slow.", e2);
            }
        }

        @Override // android.support.v4.widget.SlidingPaneLayout.f, android.support.v4.widget.SlidingPaneLayout.e
        public void a(SlidingPaneLayout slidingPaneLayout, View view) {
            Field field;
            if (this.Su != null && (field = this.Sv) != null) {
                try {
                    field.setBoolean(view, true);
                    this.Su.invoke(view, (Object[]) null);
                } catch (Exception e) {
                    Log.e("SlidingPaneLayout", "Error refreshing display list state", e);
                }
                super.a(slidingPaneLayout, view);
                return;
            }
            view.invalidate();
        }
    }

    static class h extends f {
        h() {
        }

        @Override // android.support.v4.widget.SlidingPaneLayout.f, android.support.v4.widget.SlidingPaneLayout.e
        public void a(SlidingPaneLayout slidingPaneLayout, View view) {
            t.a(view, ((LayoutParams) view.getLayoutParams()).Ss);
        }
    }

    class a extends android.support.v4.view.a {
        private final Rect ou = new Rect();

        a() {
        }

        @Override // android.support.v4.view.a
        public void a(View view, android.support.v4.view.a.b bVar) {
            android.support.v4.view.a.b bVarA = android.support.v4.view.a.b.a(bVar);
            super.a(view, bVarA);
            a(bVar, bVarA);
            bVarA.recycle();
            bVar.setClassName(SlidingPaneLayout.class.getName());
            bVar.setSource(view);
            Object objAm = t.am(view);
            if (objAm instanceof View) {
                bVar.setParent((View) objAm);
            }
            int childCount = SlidingPaneLayout.this.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = SlidingPaneLayout.this.getChildAt(i);
                if (!bq(childAt) && childAt.getVisibility() == 0) {
                    t.r(childAt, 1);
                    bVar.addChild(childAt);
                }
            }
        }

        @Override // android.support.v4.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(SlidingPaneLayout.class.getName());
        }

        @Override // android.support.v4.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (bq(view)) {
                return false;
            }
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }

        public boolean bq(View view) {
            return SlidingPaneLayout.this.bp(view);
        }

        private void a(android.support.v4.view.a.b bVar, android.support.v4.view.a.b bVar2) {
            Rect rect = this.ou;
            bVar2.getBoundsInParent(rect);
            bVar.setBoundsInParent(rect);
            bVar2.getBoundsInScreen(rect);
            bVar.setBoundsInScreen(rect);
            bVar.setVisibleToUser(bVar2.isVisibleToUser());
            bVar.setPackageName(bVar2.getPackageName());
            bVar.setClassName(bVar2.getClassName());
            bVar.setContentDescription(bVar2.getContentDescription());
            bVar.setEnabled(bVar2.isEnabled());
            bVar.setClickable(bVar2.isClickable());
            bVar.setFocusable(bVar2.isFocusable());
            bVar.setFocused(bVar2.isFocused());
            bVar.setAccessibilityFocused(bVar2.isAccessibilityFocused());
            bVar.setSelected(bVar2.isSelected());
            bVar.setLongClickable(bVar2.isLongClickable());
            bVar.addAction(bVar2.getActions());
            bVar.setMovementGranularities(bVar2.getMovementGranularities());
        }
    }

    private class b implements Runnable {
        final View Sp;

        b(View view) {
            this.Sp = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.Sp.getParent() == SlidingPaneLayout.this) {
                this.Sp.setLayerType(0, null);
                SlidingPaneLayout.this.bo(this.Sp);
            }
            SlidingPaneLayout.this.Sm.remove(this);
        }
    }

    boolean iP() {
        return t.al(this) == 1;
    }
}
