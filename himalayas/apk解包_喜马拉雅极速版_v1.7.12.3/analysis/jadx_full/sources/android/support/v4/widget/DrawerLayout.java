package android.support.v4.widget;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.view.AbsSavedState;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {
    static final boolean Qy;
    private static final boolean Qz;
    private boolean Cd;
    private boolean Nz;
    private final b QA;
    private float QB;
    private int QC;
    private int QD;
    private float QE;
    private final p QF;
    private final p QG;
    private final d QH;
    private final d QI;
    private int QJ;
    private int QK;
    private int QL;
    private int QM;
    private int QN;
    private boolean QO;
    private boolean QP;
    private c QQ;
    private Drawable QR;
    private Drawable QS;
    private CharSequence QT;
    private CharSequence QU;
    private Object QV;
    private Drawable QW;
    private Drawable QX;
    private Drawable QY;
    private Drawable QZ;
    private final ArrayList<View> Ra;
    private List<c> lH;
    private float mInitialMotionX;
    private float mInitialMotionY;
    private Paint oU;
    private boolean pc;
    private Drawable pd;
    private static final int[] Qx = {R.attr.colorPrimaryDark};
    static final int[] MQ = {R.attr.layout_gravity};

    public interface c {
        void bf(View view);

        void bg(View view);

        void ct(int i);

        void l(View view, float f);
    }

    static {
        Qy = Build.VERSION.SDK_INT >= 19;
        Qz = Build.VERSION.SDK_INT >= 21;
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.QA = new b();
        this.QD = -1728053248;
        this.oU = new Paint();
        this.Nz = true;
        this.QK = 3;
        this.QL = 3;
        this.QM = 3;
        this.QN = 3;
        this.QW = null;
        this.QX = null;
        this.QY = null;
        this.QZ = null;
        setDescendantFocusability(262144);
        float f = getResources().getDisplayMetrics().density;
        this.QC = (int) ((64.0f * f) + 0.5f);
        float f2 = 400.0f * f;
        this.QH = new d(3);
        this.QI = new d(5);
        this.QF = p.a(this, 1.0f, this.QH);
        this.QF.cB(1);
        this.QF.Q(f2);
        this.QH.a(this.QF);
        this.QG = p.a(this, 1.0f, this.QI);
        this.QG.cB(2);
        this.QG.Q(f2);
        this.QI.a(this.QG);
        setFocusableInTouchMode(true);
        t.r(this, 1);
        t.a(this, new a());
        setMotionEventSplittingEnabled(false);
        if (t.ax(this)) {
            if (Build.VERSION.SDK_INT >= 21) {
                setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: android.support.v4.widget.DrawerLayout.1
                    @Override // android.view.View.OnApplyWindowInsetsListener
                    @TargetApi(21)
                    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                        ((DrawerLayout) view).setChildInsets(windowInsets, windowInsets.getSystemWindowInsetTop() > 0);
                        return windowInsets.consumeSystemWindowInsets();
                    }
                });
                setSystemUiVisibility(1280);
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Qx);
                try {
                    this.pd = typedArrayObtainStyledAttributes.getDrawable(0);
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
            } else {
                this.pd = null;
            }
        }
        this.QB = f * 10.0f;
        this.Ra = new ArrayList<>();
    }

    public void setDrawerElevation(float f) {
        this.QB = f;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (aZ(childAt)) {
                t.f(childAt, this.QB);
            }
        }
    }

    public float getDrawerElevation() {
        if (Qz) {
            return this.QB;
        }
        return 0.0f;
    }

    public void setChildInsets(Object obj, boolean z) {
        this.QV = obj;
        this.pc = z;
        setWillNotDraw(!z && getBackground() == null);
        requestLayout();
    }

    public void setDrawerShadow(Drawable drawable, int i) {
        if (Qz) {
            return;
        }
        if ((i & 8388611) == 8388611) {
            this.QW = drawable;
        } else if ((i & 8388613) == 8388613) {
            this.QX = drawable;
        } else if ((i & 3) == 3) {
            this.QY = drawable;
        } else if ((i & 5) != 5) {
            return;
        } else {
            this.QZ = drawable;
        }
        iw();
        invalidate();
    }

    public void setDrawerShadow(int i, int i2) {
        setDrawerShadow(android.support.v4.content.a.k(getContext(), i), i2);
    }

    public void setScrimColor(int i) {
        this.QD = i;
        invalidate();
    }

    @Deprecated
    public void setDrawerListener(c cVar) {
        c cVar2 = this.QQ;
        if (cVar2 != null) {
            b(cVar2);
        }
        if (cVar != null) {
            a(cVar);
        }
        this.QQ = cVar;
    }

    public void a(c cVar) {
        if (cVar == null) {
            return;
        }
        if (this.lH == null) {
            this.lH = new ArrayList();
        }
        this.lH.add(cVar);
    }

    public void b(c cVar) {
        List<c> list;
        if (cVar == null || (list = this.lH) == null) {
            return;
        }
        list.remove(cVar);
    }

    public void setDrawerLockMode(int i) {
        setDrawerLockMode(i, 3);
        setDrawerLockMode(i, 5);
    }

    public void setDrawerLockMode(int i, int i2) {
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(i2, t.al(this));
        if (i2 == 3) {
            this.QK = i;
        } else if (i2 == 5) {
            this.QL = i;
        } else if (i2 == 8388611) {
            this.QM = i;
        } else if (i2 == 8388613) {
            this.QN = i;
        }
        if (i != 0) {
            (absoluteGravity == 3 ? this.QF : this.QG).cancel();
        }
        switch (i) {
            case 1:
                View viewCr = cr(absoluteGravity);
                if (viewCr != null) {
                    bb(viewCr);
                }
                break;
            case 2:
                View viewCr2 = cr(absoluteGravity);
                if (viewCr2 != null) {
                    ba(viewCr2);
                }
                break;
        }
    }

    public void setDrawerLockMode(int i, View view) {
        if (!aZ(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
        }
        setDrawerLockMode(i, ((LayoutParams) view.getLayoutParams()).gravity);
    }

    public int cp(int i) {
        int iAl = t.al(this);
        if (i == 3) {
            int i2 = this.QK;
            if (i2 != 3) {
                return i2;
            }
            int i3 = iAl == 0 ? this.QM : this.QN;
            if (i3 != 3) {
                return i3;
            }
            return 0;
        }
        if (i == 5) {
            int i4 = this.QL;
            if (i4 != 3) {
                return i4;
            }
            int i5 = iAl == 0 ? this.QN : this.QM;
            if (i5 != 3) {
                return i5;
            }
            return 0;
        }
        if (i == 8388611) {
            int i6 = this.QM;
            if (i6 != 3) {
                return i6;
            }
            int i7 = iAl == 0 ? this.QK : this.QL;
            if (i7 != 3) {
                return i7;
            }
            return 0;
        }
        if (i != 8388613) {
            return 0;
        }
        int i8 = this.QN;
        if (i8 != 3) {
            return i8;
        }
        int i9 = iAl == 0 ? this.QL : this.QK;
        if (i9 != 3) {
            return i9;
        }
        return 0;
    }

    public int aS(View view) {
        if (!aZ(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        return cp(((LayoutParams) view.getLayoutParams()).gravity);
    }

    public void setDrawerTitle(int i, CharSequence charSequence) {
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(i, t.al(this));
        if (absoluteGravity == 3) {
            this.QT = charSequence;
        } else if (absoluteGravity == 5) {
            this.QU = charSequence;
        }
    }

    public CharSequence cq(int i) {
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(i, t.al(this));
        if (absoluteGravity == 3) {
            return this.QT;
        }
        if (absoluteGravity == 5) {
            return this.QU;
        }
        return null;
    }

    void a(int i, int i2, View view) {
        int iIV = this.QF.iV();
        int iIV2 = this.QG.iV();
        int i3 = 2;
        if (iIV == 1 || iIV2 == 1) {
            i3 = 1;
        } else if (iIV != 2 && iIV2 != 2) {
            i3 = 0;
        }
        if (view != null && i2 == 0) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (layoutParams.Rc == 0.0f) {
                aT(view);
            } else if (layoutParams.Rc == 1.0f) {
                aU(view);
            }
        }
        if (i3 != this.QJ) {
            this.QJ = i3;
            List<c> list = this.lH;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.lH.get(size).ct(i3);
                }
            }
        }
    }

    void aT(View view) {
        View rootView;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.Re & 1) == 1) {
            layoutParams.Re = 0;
            List<c> list = this.lH;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.lH.get(size).bg(view);
                }
            }
            g(view, false);
            if (!hasWindowFocus() || (rootView = getRootView()) == null) {
                return;
            }
            rootView.sendAccessibilityEvent(32);
        }
    }

    void aU(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if ((layoutParams.Re & 1) == 0) {
            layoutParams.Re = 1;
            List<c> list = this.lH;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.lH.get(size).bf(view);
                }
            }
            g(view, true);
            if (hasWindowFocus()) {
                sendAccessibilityEvent(32);
            }
        }
    }

    private void g(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((!z && !aZ(childAt)) || (z && childAt == view)) {
                t.r(childAt, 1);
            } else {
                t.r(childAt, 4);
            }
        }
    }

    void i(View view, float f) {
        List<c> list = this.lH;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.lH.get(size).l(view, f);
            }
        }
    }

    void j(View view, float f) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (f == layoutParams.Rc) {
            return;
        }
        layoutParams.Rc = f;
        i(view, f);
    }

    float aV(View view) {
        return ((LayoutParams) view.getLayoutParams()).Rc;
    }

    int aW(View view) {
        return android.support.v4.view.c.getAbsoluteGravity(((LayoutParams) view.getLayoutParams()).gravity, t.al(this));
    }

    boolean v(View view, int i) {
        return (aW(view) & i) == i;
    }

    View iv() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if ((((LayoutParams) childAt.getLayoutParams()).Re & 1) == 1) {
                return childAt;
            }
        }
        return null;
    }

    void k(View view, float f) {
        float fAV = aV(view);
        float width = view.getWidth();
        int i = ((int) (width * f)) - ((int) (fAV * width));
        if (!v(view, 3)) {
            i = -i;
        }
        view.offsetLeftAndRight(i);
        j(view, f);
    }

    View cr(int i) {
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(i, t.al(this)) & 7;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if ((aW(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    static String cs(int i) {
        if ((i & 3) == 3) {
            return "LEFT";
        }
        return (i & 5) == 5 ? "RIGHT" : Integer.toHexString(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.Nz = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.Nz = true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824 || mode2 != 1073741824) {
            if (!isInEditMode()) {
                throw new IllegalArgumentException("DrawerLayout must be measured with MeasureSpec.EXACTLY.");
            }
            if (mode != Integer.MIN_VALUE && mode == 0) {
                size = 300;
            }
            if (mode2 != Integer.MIN_VALUE && mode2 == 0) {
                size2 = 300;
            }
        }
        setMeasuredDimension(size, size2);
        int i3 = 0;
        boolean z = this.QV != null && t.ax(this);
        int iAl = t.al(this);
        int childCount = getChildCount();
        int i4 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z) {
                    int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(layoutParams.gravity, iAl);
                    if (t.ax(childAt)) {
                        if (Build.VERSION.SDK_INT >= 21) {
                            WindowInsets windowInsetsReplaceSystemWindowInsets = (WindowInsets) this.QV;
                            if (absoluteGravity == 3) {
                                windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), i3, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                            } else if (absoluteGravity == 5) {
                                windowInsetsReplaceSystemWindowInsets = windowInsetsReplaceSystemWindowInsets.replaceSystemWindowInsets(i3, windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets.getSystemWindowInsetBottom());
                            }
                            childAt.dispatchApplyWindowInsets(windowInsetsReplaceSystemWindowInsets);
                        }
                    } else if (Build.VERSION.SDK_INT >= 21) {
                        WindowInsets windowInsetsReplaceSystemWindowInsets2 = (WindowInsets) this.QV;
                        if (absoluteGravity == 3) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), i3, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        } else if (absoluteGravity == 5) {
                            windowInsetsReplaceSystemWindowInsets2 = windowInsetsReplaceSystemWindowInsets2.replaceSystemWindowInsets(i3, windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight(), windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom());
                        }
                        layoutParams.leftMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetLeft();
                        layoutParams.topMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetTop();
                        layoutParams.rightMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetRight();
                        layoutParams.bottomMargin = windowInsetsReplaceSystemWindowInsets2.getSystemWindowInsetBottom();
                    }
                }
                if (aY(childAt)) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((size - layoutParams.leftMargin) - layoutParams.rightMargin, 1073741824), View.MeasureSpec.makeMeasureSpec((size2 - layoutParams.topMargin) - layoutParams.bottomMargin, 1073741824));
                } else if (aZ(childAt)) {
                    if (Qz) {
                        float fAs = t.as(childAt);
                        float f = this.QB;
                        if (fAs != f) {
                            t.f(childAt, f);
                        }
                    }
                    int iAW = aW(childAt) & 7;
                    boolean z4 = iAW == 3;
                    if ((z4 && z2) || (!z4 && z3)) {
                        throw new IllegalStateException("Child drawer has absolute gravity " + cs(iAW) + " but this DrawerLayout already has a drawer view along that edge");
                    }
                    if (z4) {
                        z2 = true;
                    } else {
                        z3 = true;
                    }
                    childAt.measure(getChildMeasureSpec(i, this.QC + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), getChildMeasureSpec(i2, layoutParams.topMargin + layoutParams.bottomMargin, layoutParams.height));
                } else {
                    throw new IllegalStateException("Child " + childAt + " at index " + i4 + " does not have a valid layout_gravity - must be Gravity.LEFT, Gravity.RIGHT or Gravity.NO_GRAVITY");
                }
            }
            i4++;
            i3 = 0;
        }
    }

    private void iw() {
        if (Qz) {
            return;
        }
        this.QR = ix();
        this.QS = iy();
    }

    private Drawable ix() {
        int iAl = t.al(this);
        if (iAl == 0) {
            Drawable drawable = this.QW;
            if (drawable != null) {
                c(drawable, iAl);
                return this.QW;
            }
        } else {
            Drawable drawable2 = this.QX;
            if (drawable2 != null) {
                c(drawable2, iAl);
                return this.QX;
            }
        }
        return this.QY;
    }

    private Drawable iy() {
        int iAl = t.al(this);
        if (iAl == 0) {
            Drawable drawable = this.QX;
            if (drawable != null) {
                c(drawable, iAl);
                return this.QX;
            }
        } else {
            Drawable drawable2 = this.QW;
            if (drawable2 != null) {
                c(drawable2, iAl);
                return this.QW;
            }
        }
        return this.QZ;
    }

    private boolean c(Drawable drawable, int i) {
        if (drawable == null || !android.support.v4.a.a.a.f(drawable)) {
            return false;
        }
        android.support.v4.a.a.a.b(drawable, i);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        this.Cd = true;
        int i6 = i3 - i;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (aY(childAt)) {
                    childAt.layout(layoutParams.leftMargin, layoutParams.topMargin, layoutParams.leftMargin + childAt.getMeasuredWidth(), layoutParams.topMargin + childAt.getMeasuredHeight());
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (v(childAt, 3)) {
                        float f2 = measuredWidth;
                        i5 = (-measuredWidth) + ((int) (layoutParams.Rc * f2));
                        f = (measuredWidth + i5) / f2;
                    } else {
                        float f3 = measuredWidth;
                        int i8 = i6 - ((int) (layoutParams.Rc * f3));
                        f = (i6 - i8) / f3;
                        i5 = i8;
                    }
                    boolean z2 = f != layoutParams.Rc;
                    int i9 = layoutParams.gravity & 112;
                    if (i9 == 16) {
                        int i10 = i4 - i2;
                        int i11 = (i10 - measuredHeight) / 2;
                        if (i11 < layoutParams.topMargin) {
                            i11 = layoutParams.topMargin;
                        } else if (i11 + measuredHeight > i10 - layoutParams.bottomMargin) {
                            i11 = (i10 - layoutParams.bottomMargin) - measuredHeight;
                        }
                        childAt.layout(i5, i11, measuredWidth + i5, measuredHeight + i11);
                    } else if (i9 != 80) {
                        childAt.layout(i5, layoutParams.topMargin, measuredWidth + i5, layoutParams.topMargin + measuredHeight);
                    } else {
                        int i12 = i4 - i2;
                        childAt.layout(i5, (i12 - layoutParams.bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i5, i12 - layoutParams.bottomMargin);
                    }
                    if (z2) {
                        j(childAt, f);
                    }
                    int i13 = layoutParams.Rc > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i13) {
                        childAt.setVisibility(i13);
                    }
                }
            }
        }
        this.Cd = false;
        this.Nz = false;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.Cd) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i = 0; i < childCount; i++) {
            fMax = Math.max(fMax, ((LayoutParams) getChildAt(i).getLayoutParams()).Rc);
        }
        this.QE = fMax;
        boolean zAe = this.QF.ae(true);
        boolean zAe2 = this.QG.ae(true);
        if (zAe || zAe2) {
            t.aj(this);
        }
    }

    private static boolean aX(View view) {
        Drawable background = view.getBackground();
        return background != null && background.getOpacity() == -1;
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.pd = drawable;
        invalidate();
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.pd;
    }

    public void setStatusBarBackground(int i) {
        this.pd = i != 0 ? android.support.v4.content.a.k(getContext(), i) : null;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i) {
        this.pd = new ColorDrawable(i);
        invalidate();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        iw();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Object obj;
        super.onDraw(canvas);
        if (!this.pc || this.pd == null) {
            return;
        }
        int systemWindowInsetTop = (Build.VERSION.SDK_INT < 21 || (obj = this.QV) == null) ? 0 : ((WindowInsets) obj).getSystemWindowInsetTop();
        if (systemWindowInsetTop > 0) {
            this.pd.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.pd.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        int i;
        int height = getHeight();
        boolean zAY = aY(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i2 = 0;
        if (zAY) {
            int childCount = getChildCount();
            i = width;
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = getChildAt(i4);
                if (childAt != view && childAt.getVisibility() == 0 && aX(childAt) && aZ(childAt) && childAt.getHeight() >= height) {
                    if (v(childAt, 3)) {
                        int right = childAt.getRight();
                        if (right > i3) {
                            i3 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < i) {
                            i = left;
                        }
                    }
                }
            }
            canvas.clipRect(i3, 0, i, getHeight());
            i2 = i3;
        } else {
            i = width;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(iSave);
        float f = this.QE;
        if (f > 0.0f && zAY) {
            int i5 = this.QD;
            this.oU.setColor((i5 & 16777215) | (((int) ((((-16777216) & i5) >>> 24) * f)) << 24));
            canvas.drawRect(i2, 0.0f, i, getHeight(), this.oU);
        } else if (this.QR != null && v(view, 3)) {
            int intrinsicWidth = this.QR.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.QF.iW(), 1.0f));
            this.QR.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.QR.setAlpha((int) (fMax * 255.0f));
            this.QR.draw(canvas);
        } else if (this.QS != null && v(view, 5)) {
            int intrinsicWidth2 = this.QS.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.QG.iW(), 1.0f));
            this.QS.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.QS.setAlpha((int) (fMax2 * 255.0f));
            this.QS.draw(canvas);
        }
        return zDrawChild;
    }

    boolean aY(View view) {
        return ((LayoutParams) view.getLayoutParams()).gravity == 0;
    }

    boolean aZ(View view) {
        int absoluteGravity = android.support.v4.view.c.getAbsoluteGravity(((LayoutParams) view.getLayoutParams()).gravity, t.al(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewP;
        int actionMasked = motionEvent.getActionMasked();
        boolean zH = this.QF.h(motionEvent) | this.QG.h(motionEvent);
        switch (actionMasked) {
            case 0:
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                this.mInitialMotionX = x;
                this.mInitialMotionY = y;
                z = this.QE > 0.0f && (viewP = this.QF.P((int) x, (int) y)) != null && aY(viewP);
                this.QO = false;
                this.QP = false;
                break;
            case 1:
            case 3:
                ad(true);
                this.QO = false;
                this.QP = false;
                z = false;
                break;
            case 2:
                if (this.QF.cG(3)) {
                    this.QH.is();
                    this.QI.is();
                }
                z = false;
                break;
            default:
                z = false;
                break;
        }
        return zH || z || iA() || this.QP;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        View viewIv;
        this.QF.i(motionEvent);
        this.QG.i(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 3) {
            switch (action) {
                case 0:
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    this.mInitialMotionX = x;
                    this.mInitialMotionY = y;
                    this.QO = false;
                    this.QP = false;
                    break;
                case 1:
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View viewP = this.QF.P((int) x2, (int) y2);
                    if (viewP == null || !aY(viewP)) {
                        z = true;
                    } else {
                        float f = x2 - this.mInitialMotionX;
                        float f2 = y2 - this.mInitialMotionY;
                        int touchSlop = this.QF.getTouchSlop();
                        z = (f * f) + (f2 * f2) >= ((float) (touchSlop * touchSlop)) || (viewIv = iv()) == null || aS(viewIv) == 2;
                    }
                    ad(z);
                    this.QO = false;
                    break;
            }
        } else {
            ad(true);
            this.QO = false;
            this.QP = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        this.QO = z;
        if (z) {
            ad(true);
        }
    }

    public void iz() {
        ad(false);
    }

    void ad(boolean z) {
        int childCount = getChildCount();
        boolean zK = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            if (aZ(childAt) && (!z || layoutParams.Rd)) {
                int width = childAt.getWidth();
                if (v(childAt, 3)) {
                    zK |= this.QF.k(childAt, -width, childAt.getTop());
                } else {
                    zK |= this.QG.k(childAt, getWidth(), childAt.getTop());
                }
                layoutParams.Rd = false;
            }
        }
        this.QH.is();
        this.QI.is();
        if (zK) {
            invalidate();
        }
    }

    public void ba(View view) {
        h(view, true);
    }

    public void h(View view, boolean z) {
        if (!aZ(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.Nz) {
            layoutParams.Rc = 1.0f;
            layoutParams.Re = 1;
            g(view, true);
        } else if (z) {
            layoutParams.Re |= 2;
            if (v(view, 3)) {
                this.QF.k(view, 0, view.getTop());
            } else {
                this.QG.k(view, getWidth() - view.getWidth(), view.getTop());
            }
        } else {
            k(view, 1.0f);
            a(layoutParams.gravity, 0, view);
            view.setVisibility(0);
        }
        invalidate();
    }

    public void bb(View view) {
        i(view, true);
    }

    public void i(View view, boolean z) {
        if (!aZ(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (this.Nz) {
            layoutParams.Rc = 0.0f;
            layoutParams.Re = 0;
        } else if (z) {
            layoutParams.Re |= 4;
            if (v(view, 3)) {
                this.QF.k(view, -view.getWidth(), view.getTop());
            } else {
                this.QG.k(view, getWidth(), view.getTop());
            }
        } else {
            k(view, 0.0f);
            a(layoutParams.gravity, 0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    public boolean bc(View view) {
        if (aZ(view)) {
            return (((LayoutParams) view.getLayoutParams()).Re & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    public boolean bd(View view) {
        if (aZ(view)) {
            return ((LayoutParams) view.getLayoutParams()).Rc > 0.0f;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    private boolean iA() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).Rd) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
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

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        boolean z = false;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (aZ(childAt)) {
                if (bc(childAt)) {
                    childAt.addFocusables(arrayList, i, i2);
                    z = true;
                }
            } else {
                this.Ra.add(childAt);
            }
        }
        if (!z) {
            int size = this.Ra.size();
            for (int i4 = 0; i4 < size; i4++) {
                View view = this.Ra.get(i4);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i, i2);
                }
            }
        }
        this.Ra.clear();
    }

    private boolean iB() {
        return iC() != null;
    }

    View iC() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (aZ(childAt) && bd(childAt)) {
                return childAt;
            }
        }
        return null;
    }

    void iD() {
        if (this.QP) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).dispatchTouchEvent(motionEventObtain);
        }
        motionEventObtain.recycle();
        this.QP = true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4 && iB()) {
            keyEvent.startTracking();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            View viewIC = iC();
            if (viewIC != null && aS(viewIC) == 0) {
                iz();
            }
            return viewIC != null;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        View viewCr;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.Rf != 0 && (viewCr = cr(savedState.Rf)) != null) {
            ba(viewCr);
        }
        if (savedState.Rg != 3) {
            setDrawerLockMode(savedState.Rg, 3);
        }
        if (savedState.Rh != 3) {
            setDrawerLockMode(savedState.Rh, 5);
        }
        if (savedState.Ri != 3) {
            setDrawerLockMode(savedState.Ri, 8388611);
        }
        if (savedState.Rj != 3) {
            setDrawerLockMode(savedState.Rj, 8388613);
        }
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i).getLayoutParams();
            boolean z = layoutParams.Re == 1;
            boolean z2 = layoutParams.Re == 2;
            if (z || z2) {
                savedState.Rf = layoutParams.gravity;
                break;
            }
        }
        savedState.Rg = this.QK;
        savedState.Rh = this.QL;
        savedState.Ri = this.QM;
        savedState.Rj = this.QN;
        return savedState;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (iv() != null || aZ(view)) {
            t.r(view, 4);
        } else {
            t.r(view, 1);
        }
        if (Qy) {
            return;
        }
        t.a(view, this.QA);
    }

    static boolean be(View view) {
        return (t.ak(view) == 4 || t.ak(view) == 2) ? false : true;
    }

    protected static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.v4.widget.DrawerLayout.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: cu, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int Rf;
        int Rg;
        int Rh;
        int Ri;
        int Rj;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.Rf = 0;
            this.Rf = parcel.readInt();
            this.Rg = parcel.readInt();
            this.Rh = parcel.readInt();
            this.Ri = parcel.readInt();
            this.Rj = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
            this.Rf = 0;
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.Rf);
            parcel.writeInt(this.Rg);
            parcel.writeInt(this.Rh);
            parcel.writeInt(this.Ri);
            parcel.writeInt(this.Rj);
        }
    }

    private class d extends p.a {
        private final int Rk;
        private p Rl;
        private final Runnable Rm = new Runnable() { // from class: android.support.v4.widget.DrawerLayout.d.1
            @Override // java.lang.Runnable
            public void run() {
                d.this.iF();
            }
        };

        @Override // android.support.v4.widget.p.a
        public boolean cv(int i) {
            return false;
        }

        d(int i) {
            this.Rk = i;
        }

        public void a(p pVar) {
            this.Rl = pVar;
        }

        public void is() {
            DrawerLayout.this.removeCallbacks(this.Rm);
        }

        @Override // android.support.v4.widget.p.a
        public boolean f(View view, int i) {
            return DrawerLayout.this.aZ(view) && DrawerLayout.this.v(view, this.Rk) && DrawerLayout.this.aS(view) == 0;
        }

        @Override // android.support.v4.widget.p.a
        public void al(int i) {
            DrawerLayout.this.a(this.Rk, i, this.Rl.iX());
        }

        @Override // android.support.v4.widget.p.a
        public void d(View view, int i, int i2, int i3, int i4) {
            int width = view.getWidth();
            float width2 = DrawerLayout.this.v(view, 3) ? (i + width) / width : (DrawerLayout.this.getWidth() - i) / width;
            DrawerLayout.this.j(view, width2);
            view.setVisibility(width2 == 0.0f ? 4 : 0);
            DrawerLayout.this.invalidate();
        }

        @Override // android.support.v4.widget.p.a
        public void o(View view, int i) {
            ((LayoutParams) view.getLayoutParams()).Rd = false;
            iE();
        }

        private void iE() {
            View viewCr = DrawerLayout.this.cr(this.Rk == 3 ? 5 : 3);
            if (viewCr != null) {
                DrawerLayout.this.bb(viewCr);
            }
        }

        @Override // android.support.v4.widget.p.a
        public void a(View view, float f, float f2) {
            int i;
            float fAV = DrawerLayout.this.aV(view);
            int width = view.getWidth();
            if (DrawerLayout.this.v(view, 3)) {
                i = (f > 0.0f || (f == 0.0f && fAV > 0.5f)) ? 0 : -width;
            } else {
                int width2 = DrawerLayout.this.getWidth();
                if (f < 0.0f || (f == 0.0f && fAV > 0.5f)) {
                    width2 -= width;
                }
                i = width2;
            }
            this.Rl.M(i, view.getTop());
            DrawerLayout.this.invalidate();
        }

        @Override // android.support.v4.widget.p.a
        public void H(int i, int i2) {
            DrawerLayout.this.postDelayed(this.Rm, 160L);
        }

        void iF() {
            View viewCr;
            int width;
            int iIW = this.Rl.iW();
            boolean z = this.Rk == 3;
            if (z) {
                viewCr = DrawerLayout.this.cr(3);
                width = (viewCr != null ? -viewCr.getWidth() : 0) + iIW;
            } else {
                viewCr = DrawerLayout.this.cr(5);
                width = DrawerLayout.this.getWidth() - iIW;
            }
            if (viewCr != null) {
                if (((!z || viewCr.getLeft() >= width) && (z || viewCr.getLeft() <= width)) || DrawerLayout.this.aS(viewCr) != 0) {
                    return;
                }
                LayoutParams layoutParams = (LayoutParams) viewCr.getLayoutParams();
                this.Rl.k(viewCr, width, viewCr.getTop());
                layoutParams.Rd = true;
                DrawerLayout.this.invalidate();
                iE();
                DrawerLayout.this.iD();
            }
        }

        @Override // android.support.v4.widget.p.a
        public void I(int i, int i2) {
            View viewCr;
            if ((i & 1) == 1) {
                viewCr = DrawerLayout.this.cr(3);
            } else {
                viewCr = DrawerLayout.this.cr(5);
            }
            if (viewCr == null || DrawerLayout.this.aS(viewCr) != 0) {
                return;
            }
            this.Rl.y(viewCr, i2);
        }

        @Override // android.support.v4.widget.p.a
        public int C(View view) {
            if (DrawerLayout.this.aZ(view)) {
                return view.getWidth();
            }
            return 0;
        }

        @Override // android.support.v4.widget.p.a
        public int e(View view, int i, int i2) {
            if (DrawerLayout.this.v(view, 3)) {
                return Math.max(-view.getWidth(), Math.min(i, 0));
            }
            int width = DrawerLayout.this.getWidth();
            return Math.max(width - view.getWidth(), Math.min(i, width));
        }

        @Override // android.support.v4.widget.p.a
        public int d(View view, int i, int i2) {
            return view.getTop();
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        float Rc;
        boolean Rd;
        int Re;
        public int gravity;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.gravity = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, DrawerLayout.MQ);
            this.gravity = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.gravity = 0;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            this.gravity = 0;
            this.gravity = layoutParams.gravity;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.gravity = 0;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.gravity = 0;
        }
    }

    class a extends android.support.v4.view.a {
        private final Rect ou = new Rect();

        a() {
        }

        @Override // android.support.v4.view.a
        public void a(View view, android.support.v4.view.a.b bVar) {
            if (DrawerLayout.Qy) {
                super.a(view, bVar);
            } else {
                android.support.v4.view.a.b bVarA = android.support.v4.view.a.b.a(bVar);
                super.a(view, bVarA);
                bVar.setSource(view);
                Object objAm = t.am(view);
                if (objAm instanceof View) {
                    bVar.setParent((View) objAm);
                }
                a(bVar, bVarA);
                bVarA.recycle();
                a(bVar, (ViewGroup) view);
            }
            bVar.setClassName(DrawerLayout.class.getName());
            bVar.setFocusable(false);
            bVar.setFocused(false);
            bVar.a(android.support.v4.view.a.b.a.Oi);
            bVar.a(android.support.v4.view.a.b.a.Oj);
        }

        @Override // android.support.v4.view.a
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setClassName(DrawerLayout.class.getName());
        }

        @Override // android.support.v4.view.a
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            if (accessibilityEvent.getEventType() == 32) {
                List<CharSequence> text = accessibilityEvent.getText();
                View viewIC = DrawerLayout.this.iC();
                if (viewIC == null) {
                    return true;
                }
                CharSequence charSequenceCq = DrawerLayout.this.cq(DrawerLayout.this.aW(viewIC));
                if (charSequenceCq == null) {
                    return true;
                }
                text.add(charSequenceCq);
                return true;
            }
            return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }

        @Override // android.support.v4.view.a
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            if (DrawerLayout.Qy || DrawerLayout.be(view)) {
                return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            }
            return false;
        }

        private void a(android.support.v4.view.a.b bVar, ViewGroup viewGroup) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (DrawerLayout.be(childAt)) {
                    bVar.addChild(childAt);
                }
            }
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
        }
    }

    static final class b extends android.support.v4.view.a {
        b() {
        }

        @Override // android.support.v4.view.a
        public void a(View view, android.support.v4.view.a.b bVar) {
            super.a(view, bVar);
            if (DrawerLayout.be(view)) {
                return;
            }
            bVar.setParent(null);
        }
    }
}
