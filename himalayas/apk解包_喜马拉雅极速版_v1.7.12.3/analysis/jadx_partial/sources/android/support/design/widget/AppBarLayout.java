package android.support.design.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.AbsSavedState;
import android.support.v4.view.ab;
import android.support.v4.view.t;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@CoordinatorLayout.b(Behavior.class)
public class AppBarLayout extends LinearLayout {
    private int lB;
    private int lC;
    private int lD;
    private boolean lE;
    private int lF;
    private ab lG;
    private List<a> lH;
    private boolean lI;
    private boolean lJ;
    private int[] lK;

    public interface a {
        void d(AppBarLayout appBarLayout, int i);
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.lB = -1;
        this.lC = -1;
        this.lD = -1;
        this.lF = 0;
        setOrientation(1);
        p.E(context);
        if (Build.VERSION.SDK_INT >= 21) {
            s.F(this);
            s.a(this, attributeSet, 0, android.support.design.a.j.Widget_Design_AppBarLayout);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.AppBarLayout, 0, android.support.design.a.j.Widget_Design_AppBarLayout);
        t.setBackground(this, typedArrayObtainStyledAttributes.getDrawable(android.support.design.a.k.AppBarLayout_android_background));
        if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.AppBarLayout_expanded)) {
            b(typedArrayObtainStyledAttributes.getBoolean(android.support.design.a.k.AppBarLayout_expanded, false), false, false);
        }
        if (Build.VERSION.SDK_INT >= 21 && typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.AppBarLayout_elevation)) {
            s.d(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.AppBarLayout_elevation, 0));
        }
        if (Build.VERSION.SDK_INT >= 26) {
            if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.AppBarLayout_android_keyboardNavigationCluster)) {
                setKeyboardNavigationCluster(typedArrayObtainStyledAttributes.getBoolean(android.support.design.a.k.AppBarLayout_android_keyboardNavigationCluster, false));
            }
            if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.AppBarLayout_android_touchscreenBlocksFocus)) {
                setTouchscreenBlocksFocus(typedArrayObtainStyledAttributes.getBoolean(android.support.design.a.k.AppBarLayout_android_touchscreenBlocksFocus, false));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        t.a(this, new android.support.v4.view.n() { // from class: android.support.design.widget.AppBarLayout.1
            @Override // android.support.v4.view.n
            public ab a(View view, ab abVar) {
                return AppBarLayout.this.c(abVar);
            }
        });
    }

    public void a(a aVar) {
        if (this.lH == null) {
            this.lH = new ArrayList();
        }
        if (aVar == null || this.lH.contains(aVar)) {
            return;
        }
        this.lH.add(aVar);
    }

    public void b(a aVar) {
        List<a> list = this.lH;
        if (list == null || aVar == null) {
            return;
        }
        list.remove(aVar);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ch();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ch();
        this.lE = false;
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            if (((LayoutParams) getChildAt(i5).getLayoutParams()).cp() != null) {
                this.lE = true;
                break;
            }
        }
        cg();
    }

    private void cg() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (((LayoutParams) getChildAt(i).getLayoutParams()).cq()) {
                z = true;
                break;
            }
        }
        r(z);
    }

    private void ch() {
        this.lB = -1;
        this.lC = -1;
        this.lD = -1;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i) {
        if (i != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i);
    }

    public void setExpanded(boolean z) {
        setExpanded(z, t.aE(this));
    }

    public void setExpanded(boolean z, boolean z2) {
        b(z, z2, true);
    }

    private void b(boolean z, boolean z2, boolean z3) {
        this.lF = (z ? 1 : 2) | (z2 ? 4 : 0) | (z3 ? 8 : 0);
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: ci, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (Build.VERSION.SDK_INT >= 19 && (layoutParams instanceof LinearLayout.LayoutParams)) {
            return new LayoutParams((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    boolean cj() {
        return this.lE;
    }

    public final int getTotalScrollRange() {
        int i = this.lB;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int iAq = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i3 = layoutParams.lZ;
            if ((i3 & 1) == 0) {
                break;
            }
            iAq += measuredHeight + layoutParams.topMargin + layoutParams.bottomMargin;
            if ((i3 & 2) != 0) {
                iAq -= t.aq(childAt);
                break;
            }
        }
        int iMax = Math.max(0, iAq - getTopInset());
        this.lB = iMax;
        return iMax;
    }

    boolean ck() {
        return getTotalScrollRange() != 0;
    }

    int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    int getDownNestedPreScrollRange() {
        int i = this.lC;
        if (i != -1) {
            return i;
        }
        int topInset = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i2 = layoutParams.lZ;
            if ((i2 & 5) != 5) {
                if (topInset > 0) {
                    break;
                }
            } else {
                int i3 = topInset + layoutParams.topMargin + layoutParams.bottomMargin;
                if ((i2 & 8) != 0) {
                    topInset = i3 + t.aq(childAt);
                } else if ((i2 & 2) != 0) {
                    topInset = i3 + (measuredHeight - t.aq(childAt));
                } else {
                    topInset = i3 + (measuredHeight - getTopInset());
                }
            }
        }
        int iMax = Math.max(0, topInset);
        this.lC = iMax;
        return iMax;
    }

    int getDownNestedScrollRange() {
        int i = this.lD;
        if (i != -1) {
            return i;
        }
        int childCount = getChildCount();
        int iAq = 0;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int i3 = layoutParams.lZ;
            if ((i3 & 1) == 0) {
                break;
            }
            iAq += measuredHeight;
            if ((i3 & 2) != 0) {
                iAq -= t.aq(childAt) + getTopInset();
                break;
            }
        }
        int iMax = Math.max(0, iAq);
        this.lD = iMax;
        return iMax;
    }

    void Y(int i) {
        List<a> list = this.lH;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                a aVar = this.lH.get(i2);
                if (aVar != null) {
                    aVar.d(this, i);
                }
            }
        }
    }

    final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        int iAq = t.aq(this);
        if (iAq != 0) {
            return (iAq * 2) + topInset;
        }
        int childCount = getChildCount();
        int iAq2 = childCount >= 1 ? t.aq(getChildAt(childCount - 1)) : 0;
        return iAq2 != 0 ? (iAq2 * 2) + topInset : getHeight() / 3;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        if (this.lK == null) {
            this.lK = new int[2];
        }
        int[] iArr = this.lK;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + iArr.length);
        iArr[0] = this.lI ? android.support.design.a.b.state_collapsible : -android.support.design.a.b.state_collapsible;
        iArr[1] = (this.lI && this.lJ) ? android.support.design.a.b.state_collapsed : -android.support.design.a.b.state_collapsed;
        return mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    private boolean r(boolean z) {
        if (this.lI == z) {
            return false;
        }
        this.lI = z;
        refreshDrawableState();
        return true;
    }

    boolean s(boolean z) {
        if (this.lJ == z) {
            return false;
        }
        this.lJ = z;
        refreshDrawableState();
        return true;
    }

    @Deprecated
    public void setTargetElevation(float f) {
        if (Build.VERSION.SDK_INT >= 21) {
            s.d(this, f);
        }
    }

    int getPendingAction() {
        return this.lF;
    }

    void cl() {
        this.lF = 0;
    }

    final int getTopInset() {
        ab abVar = this.lG;
        if (abVar != null) {
            return abVar.getSystemWindowInsetTop();
        }
        return 0;
    }

    ab c(ab abVar) {
        ab abVar2 = t.ax(this) ? abVar : null;
        if (!android.support.v4.f.i.equals(this.lG, abVar2)) {
            this.lG = abVar2;
            ch();
        }
        return abVar;
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {
        int lZ;
        Interpolator ma;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.lZ = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.AppBarLayout_Layout);
            this.lZ = typedArrayObtainStyledAttributes.getInt(android.support.design.a.k.AppBarLayout_Layout_layout_scrollFlags, 0);
            if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.AppBarLayout_Layout_layout_scrollInterpolator)) {
                this.ma = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(android.support.design.a.k.AppBarLayout_Layout_layout_scrollInterpolator, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.lZ = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.lZ = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.lZ = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.lZ = 1;
        }

        public int co() {
            return this.lZ;
        }

        public Interpolator cp() {
            return this.ma;
        }

        boolean cq() {
            int i = this.lZ;
            return (i & 1) == 1 && (i & 10) != 0;
        }
    }

    public static class Behavior extends HeaderBehavior<AppBarLayout> {
        private int lM;
        private ValueAnimator lN;
        private int lO;
        private boolean lP;
        private float lQ;
        private WeakReference<View> lR;
        private a lS;

        public static abstract class a {
            public abstract boolean d(AppBarLayout appBarLayout);
        }

        private static boolean p(int i, int i2) {
            return (i & i2) == i2;
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean Z(int i) {
            return super.Z(i);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ int cn() {
            return super.cn();
        }

        public Behavior() {
            this.lO = -1;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.lO = -1;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, View view2, int i, int i2) {
            ValueAnimator valueAnimator;
            boolean z = (i & 2) != 0 && appBarLayout.ck() && coordinatorLayout.getHeight() - view.getHeight() <= appBarLayout.getHeight();
            if (z && (valueAnimator = this.lN) != null) {
                valueAnimator.cancel();
            }
            this.lR = null;
            return z;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public void a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int[] iArr, int i3) {
            int i4;
            int downNestedPreScrollRange;
            if (i2 != 0) {
                if (i2 < 0) {
                    int i5 = -appBarLayout.getTotalScrollRange();
                    i4 = i5;
                    downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange() + i5;
                } else {
                    i4 = -appBarLayout.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                if (i4 != downNestedPreScrollRange) {
                    iArr[1] = b(coordinatorLayout, appBarLayout, i2, i4, downNestedPreScrollRange);
                }
            }
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public void a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i, int i2, int i3, int i4, int i5) {
            if (i4 < 0) {
                b(coordinatorLayout, appBarLayout, i4, -appBarLayout.getDownNestedScrollRange(), 0);
            }
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public void a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
            if (i == 0) {
                a(coordinatorLayout, appBarLayout);
            }
            this.lR = new WeakReference<>(view);
        }

        private void a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, float f) {
            int height;
            int iAbs = Math.abs(cm() - i);
            float fAbs = Math.abs(f);
            if (fAbs > 0.0f) {
                height = Math.round((iAbs / fAbs) * 1000.0f) * 3;
            } else {
                height = (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            }
            a(coordinatorLayout, appBarLayout, i, height);
        }

        private void a(final CoordinatorLayout coordinatorLayout, final AppBarLayout appBarLayout, int i, int i2) {
            int iCm = cm();
            if (iCm == i) {
                ValueAnimator valueAnimator = this.lN;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.lN.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.lN;
            if (valueAnimator2 == null) {
                this.lN = new ValueAnimator();
                this.lN.setInterpolator(android.support.design.widget.a.lA);
                this.lN.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.AppBarLayout.Behavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                        Behavior.this.b(coordinatorLayout, appBarLayout, ((Integer) valueAnimator3.getAnimatedValue()).intValue());
                    }
                });
            } else {
                valueAnimator2.cancel();
            }
            this.lN.setDuration(Math.min(i2, 600));
            this.lN.setIntValues(iCm, i);
            this.lN.start();
        }

        private int a(AppBarLayout appBarLayout, int i) {
            int childCount = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                int i3 = -i;
                if (childAt.getTop() <= i3 && childAt.getBottom() >= i3) {
                    return i2;
                }
            }
            return -1;
        }

        private void a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int iCm = cm();
            int iA = a(appBarLayout, iCm);
            if (iA >= 0) {
                View childAt = appBarLayout.getChildAt(iA);
                int iCo = ((LayoutParams) childAt.getLayoutParams()).co();
                if ((iCo & 17) == 17) {
                    int i = -childAt.getTop();
                    int iAq = -childAt.getBottom();
                    if (iA == appBarLayout.getChildCount() - 1) {
                        iAq += appBarLayout.getTopInset();
                    }
                    if (p(iCo, 2)) {
                        iAq += t.aq(childAt);
                    } else if (p(iCo, 5)) {
                        int iAq2 = t.aq(childAt) + iAq;
                        if (iCm < iAq2) {
                            i = iAq2;
                        } else {
                            iAq = iAq2;
                        }
                    }
                    if (iCm < (iAq + i) / 2) {
                        i = iAq;
                    }
                    a(coordinatorLayout, appBarLayout, android.support.v4.c.a.d(i, -appBarLayout.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3, int i4) {
            if (((CoordinatorLayout.d) appBarLayout.getLayoutParams()).height == -2) {
                coordinatorLayout.e(appBarLayout, i, i2, View.MeasureSpec.makeMeasureSpec(0, 0), i4);
                return true;
            }
            return super.a(coordinatorLayout, appBarLayout, i, i2, i3, i4);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior, android.support.design.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i) {
            int iRound;
            boolean zA = super.a(coordinatorLayout, appBarLayout, i);
            int pendingAction = appBarLayout.getPendingAction();
            int i2 = this.lO;
            if (i2 >= 0 && (pendingAction & 8) == 0) {
                View childAt = appBarLayout.getChildAt(i2);
                int i3 = -childAt.getBottom();
                if (this.lP) {
                    iRound = i3 + t.aq(childAt) + appBarLayout.getTopInset();
                } else {
                    iRound = i3 + Math.round(childAt.getHeight() * this.lQ);
                }
                b(coordinatorLayout, appBarLayout, iRound);
            } else if (pendingAction != 0) {
                boolean z = (pendingAction & 4) != 0;
                if ((pendingAction & 2) != 0) {
                    int i4 = -appBarLayout.getUpNestedPreScrollRange();
                    if (z) {
                        a(coordinatorLayout, appBarLayout, i4, 0.0f);
                    } else {
                        b(coordinatorLayout, appBarLayout, i4);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z) {
                        a(coordinatorLayout, appBarLayout, 0, 0.0f);
                    } else {
                        b(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.cl();
            this.lO = -1;
            Z(android.support.v4.c.a.d(cn(), -appBarLayout.getTotalScrollRange(), 0));
            a(coordinatorLayout, appBarLayout, cn(), 0, true);
            appBarLayout.Y(cn());
            return zA;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.support.design.widget.HeaderBehavior
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean i(AppBarLayout appBarLayout) {
            a aVar = this.lS;
            if (aVar != null) {
                return aVar.d(appBarLayout);
            }
            WeakReference<View> weakReference = this.lR;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.support.design.widget.HeaderBehavior
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            a(coordinatorLayout, appBarLayout);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.support.design.widget.HeaderBehavior
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int h(AppBarLayout appBarLayout) {
            return -appBarLayout.getDownNestedScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.support.design.widget.HeaderBehavior
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int g(AppBarLayout appBarLayout) {
            return appBarLayout.getTotalScrollRange();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // android.support.design.widget.HeaderBehavior
        public int a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, int i3) {
            int iCm = cm();
            int i4 = 0;
            if (i2 != 0 && iCm >= i2 && iCm <= i3) {
                int iD = android.support.v4.c.a.d(i, i2, i3);
                if (iCm != iD) {
                    int iB = appBarLayout.cj() ? b(appBarLayout, iD) : iD;
                    boolean Z = Z(iB);
                    i4 = iCm - iD;
                    this.lM = iD - iB;
                    if (!Z && appBarLayout.cj()) {
                        coordinatorLayout.w(appBarLayout);
                    }
                    appBarLayout.Y(cn());
                    a(coordinatorLayout, appBarLayout, iD, iD < iCm ? -1 : 1, false);
                }
            } else {
                this.lM = 0;
            }
            return i4;
        }

        private int b(AppBarLayout appBarLayout, int i) {
            int iAbs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            int topInset = 0;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator interpolatorCp = layoutParams.cp();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (interpolatorCp == null) {
                        break;
                    }
                    int iCo = layoutParams.co();
                    if ((iCo & 1) != 0) {
                        topInset = 0 + childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
                        if ((iCo & 2) != 0) {
                            topInset -= t.aq(childAt);
                        }
                    }
                    if (t.ax(childAt)) {
                        topInset -= appBarLayout.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f = topInset;
                    return Integer.signum(i) * (childAt.getTop() + Math.round(f * interpolatorCp.getInterpolation((iAbs - childAt.getTop()) / f)));
                }
            }
            return i;
        }

        private void a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i, int i2, boolean z) {
            View viewC = c(appBarLayout, i);
            if (viewC != null) {
                int iCo = ((LayoutParams) viewC.getLayoutParams()).co();
                boolean z2 = false;
                if ((iCo & 1) != 0) {
                    int iAq = t.aq(viewC);
                    if (i2 > 0 && (iCo & 12) != 0) {
                        if ((-i) >= (viewC.getBottom() - iAq) - appBarLayout.getTopInset()) {
                            z2 = true;
                        }
                    } else if ((iCo & 2) != 0 && (-i) >= (viewC.getBottom() - iAq) - appBarLayout.getTopInset()) {
                        z2 = true;
                    }
                }
                boolean zS = appBarLayout.s(z2);
                if (Build.VERSION.SDK_INT >= 11) {
                    if (z || (zS && c(coordinatorLayout, appBarLayout))) {
                        appBarLayout.jumpDrawablesToCurrentState();
                    }
                }
            }
        }

        private boolean c(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            List<View> listY = coordinatorLayout.y(appBarLayout);
            int size = listY.size();
            for (int i = 0; i < size; i++) {
                CoordinatorLayout.Behavior behaviorCY = ((CoordinatorLayout.d) listY.get(i).getLayoutParams()).cY();
                if (behaviorCY instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) behaviorCY).dA() != 0;
                }
            }
            return false;
        }

        private static View c(AppBarLayout appBarLayout, int i) {
            int iAbs = Math.abs(i);
            int childCount = appBarLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = appBarLayout.getChildAt(i2);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        @Override // android.support.design.widget.HeaderBehavior
        int cm() {
            return cn() + this.lM;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Parcelable b(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            Parcelable parcelableB = super.b(coordinatorLayout, appBarLayout);
            int iCn = cn();
            int childCount = appBarLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = appBarLayout.getChildAt(i);
                int bottom = childAt.getBottom() + iCn;
                if (childAt.getTop() + iCn <= 0 && bottom >= 0) {
                    SavedState savedState = new SavedState(parcelableB);
                    savedState.lW = i;
                    savedState.lY = bottom == t.aq(childAt) + appBarLayout.getTopInset();
                    savedState.lX = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return parcelableB;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public void a(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                SavedState savedState = (SavedState) parcelable;
                super.a(coordinatorLayout, appBarLayout, savedState.getSuperState());
                this.lO = savedState.lW;
                this.lQ = savedState.lX;
                this.lP = savedState.lY;
                return;
            }
            super.a(coordinatorLayout, appBarLayout, parcelable);
            this.lO = -1;
        }

        protected static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.AppBarLayout.Behavior.SavedState.1
                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new SavedState(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return new SavedState(parcel, null);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: aa, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }
            };
            int lW;
            float lX;
            boolean lY;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.lW = parcel.readInt();
                this.lX = parcel.readFloat();
                this.lY = parcel.readByte() != 0;
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }

            @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                super.writeToParcel(parcel, i);
                parcel.writeInt(this.lW);
                parcel.writeFloat(this.lX);
                parcel.writeByte(this.lY ? (byte) 1 : (byte) 0);
            }
        }
    }

    public static class ScrollingViewBehavior extends HeaderScrollingViewBehavior {
        @Override // android.support.design.widget.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean Z(int i) {
            return super.Z(i);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior, android.support.design.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean a(CoordinatorLayout coordinatorLayout, View view, int i) {
            return super.a(coordinatorLayout, view, i);
        }

        @Override // android.support.design.widget.HeaderScrollingViewBehavior, android.support.design.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ boolean a(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
            return super.a(coordinatorLayout, view, i, i2, i3, i4);
        }

        @Override // android.support.design.widget.ViewOffsetBehavior
        public /* bridge */ /* synthetic */ int cn() {
            return super.cn();
        }

        @Override // android.support.design.widget.HeaderScrollingViewBehavior
        /* synthetic */ View f(List list) {
            return e((List<View>) list);
        }

        public ScrollingViewBehavior() {
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.ScrollingViewBehavior_Layout);
            aD(typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
            c(coordinatorLayout, view, view2);
            return false;
        }

        @Override // android.support.design.widget.CoordinatorLayout.Behavior
        public boolean a(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z) {
            AppBarLayout appBarLayoutE = e(coordinatorLayout.x(view));
            if (appBarLayoutE != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.qv;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    appBarLayoutE.setExpanded(false, !z);
                    return true;
                }
            }
            return false;
        }

        private void c(CoordinatorLayout coordinatorLayout, View view, View view2) {
            CoordinatorLayout.Behavior behaviorCY = ((CoordinatorLayout.d) view2.getLayoutParams()).cY();
            if (behaviorCY instanceof Behavior) {
                t.t(view, (((view2.getBottom() - view.getTop()) + ((Behavior) behaviorCY).lM) + dz()) - B(view2));
            }
        }

        @Override // android.support.design.widget.HeaderScrollingViewBehavior
        float j(View view) {
            int i;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                int iE = e(appBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + iE > downNestedPreScrollRange) && (i = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (iE / i) + 1.0f;
                }
            }
            return 0.0f;
        }

        private static int e(AppBarLayout appBarLayout) {
            CoordinatorLayout.Behavior behaviorCY = ((CoordinatorLayout.d) appBarLayout.getLayoutParams()).cY();
            if (behaviorCY instanceof Behavior) {
                return ((Behavior) behaviorCY).cm();
            }
            return 0;
        }

        AppBarLayout e(List<View> list) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = list.get(i);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // android.support.design.widget.HeaderScrollingViewBehavior
        int k(View view) {
            if (view instanceof AppBarLayout) {
                return ((AppBarLayout) view).getTotalScrollRange();
            }
            return super.k(view);
        }
    }
}
