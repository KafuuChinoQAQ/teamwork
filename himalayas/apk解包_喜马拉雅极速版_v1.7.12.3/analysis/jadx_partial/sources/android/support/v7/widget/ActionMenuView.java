package android.support.v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.support.v7.view.menu.ActionMenuItemView;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuView extends LinearLayoutCompat implements android.support.v7.view.menu.j.b, android.support.v7.view.menu.s {
    private Context acS;
    private boolean adW;
    private int aeA;
    d aeB;
    private int aef;
    private int aeu;
    private ActionMenuPresenter aev;
    private android.support.v7.view.menu.r.a aew;
    android.support.v7.view.menu.j.a aex;
    private boolean aey;
    private int aez;
    private android.support.v7.view.menu.j kB;

    public interface a {
        boolean kZ();

        boolean la();
    }

    public interface d {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.aef = (int) (56.0f * f);
        this.aeA = (int) (f * 4.0f);
        this.acS = context;
        this.aeu = 0;
    }

    public void setPopupTheme(int i) {
        if (this.aeu != i) {
            this.aeu = i;
            if (i == 0) {
                this.acS = getContext();
            } else {
                this.acS = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public int getPopupTheme() {
        return this.aeu;
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.aev = actionMenuPresenter;
        this.aev.a(this);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.aev;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.o(false);
            if (this.aev.isOverflowMenuShowing()) {
                this.aev.hideOverflowMenu();
                this.aev.showOverflowMenu();
            }
        }
    }

    public void setOnMenuItemClickListener(d dVar) {
        this.aeB = dVar;
    }

    @Override // android.support.v7.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i, int i2) {
        android.support.v7.view.menu.j jVar;
        boolean z = this.aey;
        this.aey = View.MeasureSpec.getMode(i) == 1073741824;
        if (z != this.aey) {
            this.aez = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.aey && (jVar = this.kB) != null && size != this.aez) {
            this.aez = size;
            jVar.q(true);
        }
        int childCount = getChildCount();
        if (this.aey && childCount > 0) {
            aa(i, i2);
            return;
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i3).getLayoutParams();
            layoutParams.rightMargin = 0;
            layoutParams.leftMargin = 0;
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x023b  */
    /* JADX WARN: Code duplicated, block: B:138:0x0240 A[ADDED_TO_REGION, LOOP:5: B:138:0x0240->B:143:0x025f, LOOP_START, PHI: r13
      0x0240: PHI (r13v4 int) = (r13v3 int), (r13v5 int) binds: [B:137:0x023e, B:143:0x025f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:139:0x0242  */
    /* JADX WARN: Code duplicated, block: B:142:0x0251  */
    /* JADX WARN: Code duplicated, block: B:145:0x0264  */
    /* JADX WARN: Code duplicated, block: B:146:0x0269  */
    /* JADX WARN: Code duplicated, block: B:171:0x025f A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v18 */
    private void aa(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        View childAt;
        LayoutParams layoutParams;
        ?? r13;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = getChildMeasureSpec(i2, paddingTop, -2);
        int i7 = size - paddingLeft;
        int i8 = this.aef;
        int i9 = i7 / i8;
        int i10 = i7 % i8;
        if (i9 == 0) {
            setMeasuredDimension(i7, 0);
            return;
        }
        int i11 = i8 + (i10 / i9);
        int childCount = getChildCount();
        int i12 = i9;
        int i13 = 0;
        int iMax = 0;
        boolean z2 = false;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        long j = 0;
        while (i13 < childCount) {
            View childAt2 = getChildAt(i13);
            int i17 = size2;
            if (childAt2.getVisibility() != 8) {
                boolean z3 = childAt2 instanceof ActionMenuItemView;
                int i18 = i14 + 1;
                if (z3) {
                    int i19 = this.aeA;
                    r13 = 0;
                    childAt2.setPadding(i19, 0, i19, 0);
                } else {
                    r13 = 0;
                }
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                layoutParams2.aeH = r13;
                layoutParams2.aeE = r13;
                layoutParams2.aeD = r13;
                layoutParams2.aeF = r13;
                layoutParams2.leftMargin = r13;
                layoutParams2.rightMargin = r13;
                layoutParams2.aeG = z3 && ((ActionMenuItemView) childAt2).hasText();
                int iJ = j(childAt2, i11, layoutParams2.aeC ? 1 : i12, childMeasureSpec, paddingTop);
                int iMax2 = Math.max(i15, iJ);
                if (layoutParams2.aeF) {
                    i16++;
                }
                if (layoutParams2.aeC) {
                    z2 = true;
                }
                i12 -= iJ;
                iMax = Math.max(iMax, childAt2.getMeasuredHeight());
                if (iJ == 1) {
                    j |= (long) (1 << i13);
                    iMax = iMax;
                }
                i15 = iMax2;
                i14 = i18;
            }
            i13++;
            size2 = i17;
        }
        int i20 = size2;
        boolean z4 = z2 && i14 == 2;
        boolean z5 = false;
        while (true) {
            if (i16 <= 0 || i12 <= 0) {
                z = z5;
                i3 = iMax;
                break;
            }
            int i21 = Integer.MAX_VALUE;
            int i22 = 0;
            int i23 = 0;
            long j2 = 0;
            while (i22 < childCount) {
                boolean z6 = z5;
                LayoutParams layoutParams3 = (LayoutParams) getChildAt(i22).getLayoutParams();
                int i24 = iMax;
                if (layoutParams3.aeF) {
                    if (layoutParams3.aeD < i21) {
                        i21 = layoutParams3.aeD;
                        j2 = 1 << i22;
                        i23 = 1;
                    } else if (layoutParams3.aeD == i21) {
                        j2 |= 1 << i22;
                        i23++;
                    }
                }
                i22++;
                iMax = i24;
                z5 = z6;
            }
            z = z5;
            i3 = iMax;
            j |= j2;
            if (i23 > i12) {
                break;
            }
            int i25 = i21 + 1;
            int i26 = 0;
            while (i26 < childCount) {
                View childAt3 = getChildAt(i26);
                LayoutParams layoutParams4 = (LayoutParams) childAt3.getLayoutParams();
                int i27 = i7;
                int i28 = mode;
                long j3 = 1 << i26;
                if ((j2 & j3) == 0) {
                    if (layoutParams4.aeD == i25) {
                        j |= j3;
                    }
                    i25 = i25;
                } else {
                    if (z4 && layoutParams4.aeG && i12 == 1) {
                        int i29 = this.aeA;
                        childAt3.setPadding(i29 + i11, 0, i29, 0);
                    }
                    layoutParams4.aeD++;
                    layoutParams4.aeH = true;
                    i12--;
                }
                i26++;
                mode = i28;
                i25 = i25;
                i7 = i27;
            }
            iMax = i3;
            z5 = true;
        }
        if (!z2) {
            i4 = 1;
            boolean z7 = i14 == 1;
            if (i12 > 0 || j == 0 || (i12 >= i14 - i4 && !z7 && i15 <= i4)) {
                i5 = 0;
            } else {
                float fBitCount = Long.bitCount(j);
                if (z7) {
                    i5 = 0;
                } else {
                    if ((j & 1) != 0) {
                        i5 = 0;
                        if (!((LayoutParams) getChildAt(0).getLayoutParams()).aeG) {
                            fBitCount -= 0.5f;
                        }
                    } else {
                        i5 = 0;
                    }
                    int i30 = childCount - 1;
                    if ((j & ((long) (1 << i30))) != 0 && !((LayoutParams) getChildAt(i30).getLayoutParams()).aeG) {
                        fBitCount -= 0.5f;
                    }
                }
                int i31 = fBitCount > 0.0f ? (int) ((i12 * i11) / fBitCount) : 0;
                for (int i32 = 0; i32 < childCount; i32++) {
                    if ((j & ((long) (1 << i32))) != 0) {
                        View childAt4 = getChildAt(i32);
                        LayoutParams layoutParams5 = (LayoutParams) childAt4.getLayoutParams();
                        if (childAt4 instanceof ActionMenuItemView) {
                            layoutParams5.aeE = i31;
                            layoutParams5.aeH = true;
                            if (i32 == 0 && !layoutParams5.aeG) {
                                layoutParams5.leftMargin = (-i31) / 2;
                            }
                            z = true;
                        } else if (layoutParams5.aeC) {
                            layoutParams5.aeE = i31;
                            layoutParams5.aeH = true;
                            layoutParams5.rightMargin = (-i31) / 2;
                            z = true;
                        } else {
                            if (i32 != 0) {
                                layoutParams5.leftMargin = i31 / 2;
                            }
                            if (i32 != childCount - 1) {
                                layoutParams5.rightMargin = i31 / 2;
                            }
                        }
                    }
                }
            }
            if (z) {
                while (i5 < childCount) {
                    childAt = getChildAt(i5);
                    layoutParams = (LayoutParams) childAt.getLayoutParams();
                    if (!layoutParams.aeH) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec((layoutParams.aeD * i11) + layoutParams.aeE, 1073741824), childMeasureSpec);
                    }
                    i5++;
                }
            }
            if (mode != 1073741824) {
                i6 = i3;
            } else {
                i6 = i20;
            }
            setMeasuredDimension(i7, i6);
        }
        i4 = 1;
        if (i12 > 0) {
            i5 = 0;
        } else {
            i5 = 0;
        }
        if (z) {
            while (i5 < childCount) {
                childAt = getChildAt(i5);
                layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (!layoutParams.aeH) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((layoutParams.aeD * i11) + layoutParams.aeE, 1073741824), childMeasureSpec);
                }
                i5++;
            }
        }
        if (mode != 1073741824) {
            i6 = i3;
        } else {
            i6 = i20;
        }
        setMeasuredDimension(i7, i6);
    }

    static int j(View view, int i, int i2, int i3, int i4) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3) - i4, View.MeasureSpec.getMode(i3));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z = actionMenuItemView != null && actionMenuItemView.hasText();
        int i5 = 2;
        if (i2 <= 0 || (z && i2 < 2)) {
            i5 = 0;
        } else {
            view.measure(View.MeasureSpec.makeMeasureSpec(i2 * i, Integer.MIN_VALUE), iMakeMeasureSpec);
            int measuredWidth = view.getMeasuredWidth();
            int i6 = measuredWidth / i;
            if (measuredWidth % i != 0) {
                i6++;
            }
            if (!z || i6 >= 2) {
                i5 = i6;
            }
        }
        layoutParams.aeF = !layoutParams.aeC && z;
        layoutParams.aeD = i5;
        view.measure(View.MeasureSpec.makeMeasureSpec(i * i5, 1073741824), iMakeMeasureSpec);
        return i5;
    }

    @Override // android.support.v7.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int width;
        int paddingLeft;
        if (!this.aey) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i7 = (i4 - i2) / 2;
        int dividerWidth = getDividerWidth();
        int i8 = i3 - i;
        int paddingRight = (i8 - getPaddingRight()) - getPaddingLeft();
        boolean zCN = bo.cN(this);
        int measuredWidth = paddingRight;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.aeC) {
                    int measuredWidth2 = childAt.getMeasuredWidth();
                    if (dp(i11)) {
                        measuredWidth2 += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zCN) {
                        paddingLeft = getPaddingLeft() + layoutParams.leftMargin;
                        width = paddingLeft + measuredWidth2;
                    } else {
                        width = (getWidth() - getPaddingRight()) - layoutParams.rightMargin;
                        paddingLeft = width - measuredWidth2;
                    }
                    int i12 = i7 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i12, width, measuredHeight + i12);
                    measuredWidth -= measuredWidth2;
                    i9 = 1;
                } else {
                    measuredWidth -= (childAt.getMeasuredWidth() + layoutParams.leftMargin) + layoutParams.rightMargin;
                    dp(i11);
                    i10++;
                }
            }
        }
        if (childCount == 1 && i9 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth3 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i13 = (i8 / 2) - (measuredWidth3 / 2);
            int i14 = i7 - (measuredHeight2 / 2);
            childAt2.layout(i13, i14, measuredWidth3 + i13, measuredHeight2 + i14);
            return;
        }
        int i15 = i10 - (i9 ^ 1);
        if (i15 > 0) {
            i6 = measuredWidth / i15;
            i5 = 0;
        } else {
            i5 = 0;
            i6 = 0;
        }
        int iMax = Math.max(i5, i6);
        if (zCN) {
            int width2 = getWidth() - getPaddingRight();
            while (i5 < childCount) {
                View childAt3 = getChildAt(i5);
                LayoutParams layoutParams2 = (LayoutParams) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !layoutParams2.aeC) {
                    int i16 = width2 - layoutParams2.rightMargin;
                    int measuredWidth4 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i17 = i7 - (measuredHeight3 / 2);
                    childAt3.layout(i16 - measuredWidth4, i17, i16, measuredHeight3 + i17);
                    width2 = i16 - ((measuredWidth4 + layoutParams2.leftMargin) + iMax);
                }
                i5++;
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        while (i5 < childCount) {
            View childAt4 = getChildAt(i5);
            LayoutParams layoutParams3 = (LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !layoutParams3.aeC) {
                int i18 = paddingLeft2 + layoutParams3.leftMargin;
                int measuredWidth5 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i19 = i7 - (measuredHeight4 / 2);
                childAt4.layout(i18, i19, i18 + measuredWidth5, measuredHeight4 + i19);
                paddingLeft2 = i18 + measuredWidth5 + layoutParams3.rightMargin + iMax;
            }
            i5++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dismissPopupMenus();
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        this.aev.setOverflowIcon(drawable);
    }

    public Drawable getOverflowIcon() {
        getMenu();
        return this.aev.getOverflowIcon();
    }

    public boolean mk() {
        return this.adW;
    }

    public void setOverflowReserved(boolean z) {
        this.adW = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: ml, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        layoutParams.gravity = 16;
        return layoutParams;
    }

    @Override // android.support.v7.widget.LinearLayoutCompat
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.LinearLayoutCompat, android.view.ViewGroup
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            LayoutParams layoutParams2 = layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : new LayoutParams(layoutParams);
            if (layoutParams2.gravity <= 0) {
                layoutParams2.gravity = 16;
            }
            return layoutParams2;
        }
        return generateDefaultLayoutParams();
    }

    @Override // android.support.v7.widget.LinearLayoutCompat, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams != null && (layoutParams instanceof LayoutParams);
    }

    public LayoutParams mm() {
        LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.aeC = true;
        return layoutParamsGenerateDefaultLayoutParams;
    }

    @Override // android.support.v7.view.menu.j.b
    public boolean b(android.support.v7.view.menu.l lVar) {
        return this.kB.a(lVar, 0);
    }

    @Override // android.support.v7.view.menu.s
    public void a(android.support.v7.view.menu.j jVar) {
        this.kB = jVar;
    }

    public Menu getMenu() {
        if (this.kB == null) {
            Context context = getContext();
            this.kB = new android.support.v7.view.menu.j(context);
            this.kB.a(new c());
            this.aev = new ActionMenuPresenter(context);
            this.aev.ay(true);
            ActionMenuPresenter actionMenuPresenter = this.aev;
            android.support.v7.view.menu.r.a bVar = this.aew;
            if (bVar == null) {
                bVar = new b();
            }
            actionMenuPresenter.a(bVar);
            this.kB.a(this.aev, this.acS);
            this.aev.a(this);
        }
        return this.kB;
    }

    public void setMenuCallbacks(android.support.v7.view.menu.r.a aVar, android.support.v7.view.menu.j.a aVar2) {
        this.aew = aVar;
        this.aex = aVar2;
    }

    public android.support.v7.view.menu.j mn() {
        return this.kB;
    }

    public boolean showOverflowMenu() {
        ActionMenuPresenter actionMenuPresenter = this.aev;
        return actionMenuPresenter != null && actionMenuPresenter.showOverflowMenu();
    }

    public boolean hideOverflowMenu() {
        ActionMenuPresenter actionMenuPresenter = this.aev;
        return actionMenuPresenter != null && actionMenuPresenter.hideOverflowMenu();
    }

    public boolean isOverflowMenuShowing() {
        ActionMenuPresenter actionMenuPresenter = this.aev;
        return actionMenuPresenter != null && actionMenuPresenter.isOverflowMenuShowing();
    }

    public boolean mg() {
        ActionMenuPresenter actionMenuPresenter = this.aev;
        return actionMenuPresenter != null && actionMenuPresenter.mg();
    }

    public void dismissPopupMenus() {
        ActionMenuPresenter actionMenuPresenter = this.aev;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.mh();
        }
    }

    protected boolean dp(int i) {
        boolean zLa = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof a)) {
            zLa = false | ((a) childAt).la();
        }
        return (i <= 0 || !(childAt2 instanceof a)) ? zLa : zLa | ((a) childAt2).kZ();
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.aev.setExpandedActionViewsExclusive(z);
    }

    private class c implements android.support.v7.view.menu.j.a {
        c() {
        }

        @Override // android.support.v7.view.menu.j.a
        public boolean a(android.support.v7.view.menu.j jVar, MenuItem menuItem) {
            return ActionMenuView.this.aeB != null && ActionMenuView.this.aeB.onMenuItemClick(menuItem);
        }

        @Override // android.support.v7.view.menu.j.a
        public void b(android.support.v7.view.menu.j jVar) {
            if (ActionMenuView.this.aex != null) {
                ActionMenuView.this.aex.b(jVar);
            }
        }
    }

    private static class b implements android.support.v7.view.menu.r.a {
        @Override // android.support.v7.view.menu.r.a
        public void a(android.support.v7.view.menu.j jVar, boolean z) {
        }

        @Override // android.support.v7.view.menu.r.a
        public boolean d(android.support.v7.view.menu.j jVar) {
            return false;
        }

        b() {
        }
    }

    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {

        @ViewDebug.ExportedProperty
        public boolean aeC;

        @ViewDebug.ExportedProperty
        public int aeD;

        @ViewDebug.ExportedProperty
        public int aeE;

        @ViewDebug.ExportedProperty
        public boolean aeF;

        @ViewDebug.ExportedProperty
        public boolean aeG;
        boolean aeH;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.aeC = layoutParams.aeC;
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.aeC = false;
        }
    }
}
