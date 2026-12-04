package android.support.v7.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements android.support.v4.view.k, z {
    static final int[] ATTRS = {android.support.v7.a.a.C0028a.actionBarSize, R.attr.windowContentOverlay};
    private final android.support.v4.view.m RG;
    private aa WO;
    private boolean XD;
    private boolean adA;
    boolean adB;
    private int adC;
    private int adD;
    private final Rect adE;
    private final Rect adF;
    private final Rect adG;
    private final Rect adH;
    private final Rect adI;
    private final Rect adJ;
    private final Rect adK;
    private a adL;
    private final int adM;
    private OverScroller adN;
    ViewPropertyAnimator adO;
    final AnimatorListenerAdapter adP;
    private final Runnable adQ;
    private final Runnable adR;
    private int adt;
    private int adu;
    private ContentFrameLayout adv;
    ActionBarContainer adw;
    private Drawable adx;
    private boolean ady;
    private boolean adz;

    public interface a {
        void aj(boolean z);

        void jP();

        void jR();

        void jT();

        void jU();

        void onWindowVisibilityChanged(int i);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public boolean onNestedPreFling(View view, float f, float f2) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int i) {
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.adu = 0;
        this.adE = new Rect();
        this.adF = new Rect();
        this.adG = new Rect();
        this.adH = new Rect();
        this.adI = new Rect();
        this.adJ = new Rect();
        this.adK = new Rect();
        this.adM = 600;
        this.adP = new AnimatorListenerAdapter() { // from class: android.support.v7.widget.ActionBarOverlayLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.adO = null;
                actionBarOverlayLayout.adB = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.adO = null;
                actionBarOverlayLayout.adB = false;
            }
        };
        this.adQ = new Runnable() { // from class: android.support.v7.widget.ActionBarOverlayLayout.2
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.ma();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.adO = actionBarOverlayLayout.adw.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.adP);
            }
        };
        this.adR = new Runnable() { // from class: android.support.v7.widget.ActionBarOverlayLayout.3
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.ma();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.adO = actionBarOverlayLayout.adw.animate().translationY(-ActionBarOverlayLayout.this.adw.getHeight()).setListener(ActionBarOverlayLayout.this.adP);
            }
        };
        init(context);
        this.RG = new android.support.v4.view.m(this);
    }

    private void init(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(ATTRS);
        this.adt = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.adx = typedArrayObtainStyledAttributes.getDrawable(1);
        setWillNotDraw(this.adx == null);
        typedArrayObtainStyledAttributes.recycle();
        this.ady = context.getApplicationInfo().targetSdkVersion < 19;
        this.adN = new OverScroller(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ma();
    }

    public void setActionBarVisibilityCallback(a aVar) {
        this.adL = aVar;
        if (getWindowToken() != null) {
            this.adL.onWindowVisibilityChanged(this.adu);
            int i = this.adD;
            if (i != 0) {
                onWindowSystemUiVisibilityChanged(i);
                android.support.v4.view.t.aw(this);
            }
        }
    }

    public void setOverlayMode(boolean z) {
        this.adz = z;
        this.ady = z && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public boolean lX() {
        return this.adz;
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.adA = z;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        init(getContext());
        android.support.v4.view.t.aw(this);
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            super.onWindowSystemUiVisibilityChanged(i);
        }
        lZ();
        int i2 = this.adD ^ i;
        this.adD = i;
        boolean z = (i & 4) == 0;
        boolean z2 = (i & 256) != 0;
        a aVar = this.adL;
        if (aVar != null) {
            aVar.aj(!z2);
            if (z || !z2) {
                this.adL.jP();
            } else {
                this.adL.jR();
            }
        }
        if ((i2 & 256) == 0 || this.adL == null) {
            return;
        }
        android.support.v4.view.t.aw(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.adu = i;
        a aVar = this.adL;
        if (aVar != null) {
            aVar.onWindowVisibilityChanged(i);
        }
    }

    private boolean a(View view, Rect rect, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!z || layoutParams.leftMargin == rect.left) {
            z5 = false;
        } else {
            layoutParams.leftMargin = rect.left;
            z5 = true;
        }
        if (z2 && layoutParams.topMargin != rect.top) {
            layoutParams.topMargin = rect.top;
            z5 = true;
        }
        if (z4 && layoutParams.rightMargin != rect.right) {
            layoutParams.rightMargin = rect.right;
            z5 = true;
        }
        if (!z3 || layoutParams.bottomMargin == rect.bottom) {
            return z5;
        }
        layoutParams.bottomMargin = rect.bottom;
        return true;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        lZ();
        int iAv = android.support.v4.view.t.av(this) & 256;
        boolean zA = a(this.adw, rect, true, true, false, true);
        this.adH.set(rect);
        bo.a(this, this.adH, this.adE);
        if (!this.adI.equals(this.adH)) {
            this.adI.set(this.adH);
            zA = true;
        }
        if (!this.adF.equals(this.adE)) {
            this.adF.set(this.adE);
            zA = true;
        }
        if (zA) {
            requestLayout();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: lY, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int measuredHeight;
        lZ();
        measureChildWithMargins(this.adw, i, 0, i2, 0);
        LayoutParams layoutParams = (LayoutParams) this.adw.getLayoutParams();
        int iMax = Math.max(0, this.adw.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin);
        int iMax2 = Math.max(0, this.adw.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.adw.getMeasuredState());
        boolean z = (android.support.v4.view.t.av(this) & 256) != 0;
        if (z) {
            measuredHeight = this.adt;
            if (this.adA && this.adw.getTabContainer() != null) {
                measuredHeight += this.adt;
            }
        } else {
            measuredHeight = this.adw.getVisibility() != 8 ? this.adw.getMeasuredHeight() : 0;
        }
        this.adG.set(this.adE);
        this.adJ.set(this.adH);
        if (!this.adz && !z) {
            this.adG.top += measuredHeight;
            this.adG.bottom += 0;
        } else {
            this.adJ.top += measuredHeight;
            this.adJ.bottom += 0;
        }
        a(this.adv, this.adG, true, true, true, true);
        if (!this.adK.equals(this.adJ)) {
            this.adK.set(this.adJ);
            this.adv.h(this.adJ);
        }
        measureChildWithMargins(this.adv, i, 0, i2, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.adv.getLayoutParams();
        int iMax3 = Math.max(iMax, this.adv.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
        int iMax4 = Math.max(iMax2, this.adv.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.adv.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        getPaddingRight();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i6 = layoutParams.leftMargin + paddingLeft;
                int i7 = layoutParams.topMargin + paddingTop;
                childAt.layout(i6, i7, measuredWidth + i6, measuredHeight + i7);
            }
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.adx == null || this.ady) {
            return;
        }
        int bottom = this.adw.getVisibility() == 0 ? (int) (this.adw.getBottom() + this.adw.getTranslationY() + 0.5f) : 0;
        this.adx.setBounds(0, bottom, getWidth(), this.adx.getIntrinsicHeight() + bottom);
        this.adx.draw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public boolean onStartNestedScroll(View view, View view2, int i) {
        if ((i & 2) == 0 || this.adw.getVisibility() != 0) {
            return false;
        }
        return this.XD;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.RG.onNestedScrollAccepted(view, view2, i);
        this.adC = getActionBarHideOffset();
        ma();
        a aVar = this.adL;
        if (aVar != null) {
            aVar.jT();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        this.adC += i2;
        setActionBarHideOffset(this.adC);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public void onStopNestedScroll(View view) {
        if (this.XD && !this.adB) {
            if (this.adC <= this.adw.getHeight()) {
                mb();
            } else {
                mc();
            }
        }
        a aVar = this.adL;
        if (aVar != null) {
            aVar.jU();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, android.support.v4.view.k
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        if (!this.XD || !z) {
            return false;
        }
        if (t(f, f2)) {
            me();
        } else {
            md();
        }
        this.adB = true;
        return true;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.RG.getNestedScrollAxes();
    }

    void lZ() {
        if (this.adv == null) {
            this.adv = (ContentFrameLayout) findViewById(android.support.v7.a.a.f.action_bar_activity_content);
            this.adw = (ActionBarContainer) findViewById(android.support.v7.a.a.f.action_bar_container);
            this.WO = bw(findViewById(android.support.v7.a.a.f.action_bar));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private aa bw(View view) {
        if (view instanceof aa) {
            return (aa) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if (z != this.XD) {
            this.XD = z;
            if (z) {
                return;
            }
            ma();
            setActionBarHideOffset(0);
        }
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.adw;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public void setActionBarHideOffset(int i) {
        ma();
        this.adw.setTranslationY(-Math.max(0, Math.min(i, this.adw.getHeight())));
    }

    void ma() {
        removeCallbacks(this.adQ);
        removeCallbacks(this.adR);
        ViewPropertyAnimator viewPropertyAnimator = this.adO;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    private void mb() {
        ma();
        postDelayed(this.adQ, 600L);
    }

    private void mc() {
        ma();
        postDelayed(this.adR, 600L);
    }

    private void md() {
        ma();
        this.adQ.run();
    }

    private void me() {
        ma();
        this.adR.run();
    }

    private boolean t(float f, float f2) {
        this.adN.fling(0, 0, 0, (int) f2, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.adN.getFinalY() > this.adw.getHeight();
    }

    @Override // android.support.v7.widget.z
    public void setWindowCallback(Window.Callback callback) {
        lZ();
        this.WO.setWindowCallback(callback);
    }

    @Override // android.support.v7.widget.z
    public void setWindowTitle(CharSequence charSequence) {
        lZ();
        this.WO.setWindowTitle(charSequence);
    }

    public CharSequence getTitle() {
        lZ();
        return this.WO.getTitle();
    }

    @Override // android.support.v7.widget.z
    public void dn(int i) {
        lZ();
        if (i == 2) {
            this.WO.nk();
        } else if (i == 5) {
            this.WO.nl();
        } else {
            if (i != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    public void setIcon(int i) {
        lZ();
        this.WO.setIcon(i);
    }

    public void setIcon(Drawable drawable) {
        lZ();
        this.WO.setIcon(drawable);
    }

    public void setLogo(int i) {
        lZ();
        this.WO.setLogo(i);
    }

    @Override // android.support.v7.widget.z
    public boolean mf() {
        lZ();
        return this.WO.mf();
    }

    @Override // android.support.v7.widget.z
    public boolean isOverflowMenuShowing() {
        lZ();
        return this.WO.isOverflowMenuShowing();
    }

    @Override // android.support.v7.widget.z
    public boolean mg() {
        lZ();
        return this.WO.mg();
    }

    @Override // android.support.v7.widget.z
    public boolean showOverflowMenu() {
        lZ();
        return this.WO.showOverflowMenu();
    }

    @Override // android.support.v7.widget.z
    public boolean hideOverflowMenu() {
        lZ();
        return this.WO.hideOverflowMenu();
    }

    @Override // android.support.v7.widget.z
    public void setMenuPrepared() {
        lZ();
        this.WO.setMenuPrepared();
    }

    @Override // android.support.v7.widget.z
    public void setMenu(Menu menu, android.support.v7.view.menu.r.a aVar) {
        lZ();
        this.WO.setMenu(menu, aVar);
    }

    @Override // android.support.v7.widget.z
    public void jG() {
        lZ();
        this.WO.dismissPopupMenus();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }
}
