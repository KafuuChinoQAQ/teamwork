package android.support.design.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.view.ViewPager;
import android.support.v4.view.t;
import android.support.v7.app.ActionBar;
import android.support.v7.widget.bi;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@ViewPager.a
public class TabLayout extends HorizontalScrollView {
    private static final android.support.v4.f.k.a<e> rv = new android.support.v4.f.k.c(16);
    int rA;
    int rB;
    int rC;
    int rD;
    ColorStateList rE;
    float rF;
    float rG;
    final int rH;
    int rI;
    private final int rJ;
    private final int rK;
    private final int rL;
    private int rM;
    int rN;
    int rO;
    private b rP;
    private final ArrayList<b> rQ;
    private b rR;
    private ValueAnimator rS;
    ViewPager rT;
    private android.support.v4.view.o rU;
    private DataSetObserver rV;
    private f rW;
    private a rX;
    private boolean rY;
    private final android.support.v4.f.k.a<g> rZ;
    private final ArrayList<e> rw;
    private e rx;
    private final d ry;
    int rz;

    public interface b {
        void h(e eVar);

        void i(e eVar);

        void j(e eVar);
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.rw = new ArrayList<>();
        this.rI = Integer.MAX_VALUE;
        this.rQ = new ArrayList<>();
        this.rZ = new android.support.v4.f.k.b(12);
        p.E(context);
        setHorizontalScrollBarEnabled(false);
        this.ry = new d(context);
        super.addView(this.ry, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.TabLayout, i, android.support.design.a.j.Widget_Design_TabLayout);
        this.ry.aM(typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.TabLayout_tabIndicatorHeight, 0));
        this.ry.aL(typedArrayObtainStyledAttributes.getColor(android.support.design.a.k.TabLayout_tabIndicatorColor, 0));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.TabLayout_tabPadding, 0);
        this.rC = dimensionPixelSize;
        this.rB = dimensionPixelSize;
        this.rA = dimensionPixelSize;
        this.rz = dimensionPixelSize;
        this.rz = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.TabLayout_tabPaddingStart, this.rz);
        this.rA = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.TabLayout_tabPaddingTop, this.rA);
        this.rB = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.TabLayout_tabPaddingEnd, this.rB);
        this.rC = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.TabLayout_tabPaddingBottom, this.rC);
        this.rD = typedArrayObtainStyledAttributes.getResourceId(android.support.design.a.k.TabLayout_tabTextAppearance, android.support.design.a.j.TextAppearance_Design_Tab);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(this.rD, android.support.v7.a.a.j.TextAppearance);
        try {
            this.rF = typedArrayObtainStyledAttributes2.getDimensionPixelSize(android.support.v7.a.a.j.TextAppearance_android_textSize, 0);
            this.rE = typedArrayObtainStyledAttributes2.getColorStateList(android.support.v7.a.a.j.TextAppearance_android_textColor);
            typedArrayObtainStyledAttributes2.recycle();
            if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.TabLayout_tabTextColor)) {
                this.rE = typedArrayObtainStyledAttributes.getColorStateList(android.support.design.a.k.TabLayout_tabTextColor);
            }
            if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.TabLayout_tabSelectedTextColor)) {
                this.rE = q(this.rE.getDefaultColor(), typedArrayObtainStyledAttributes.getColor(android.support.design.a.k.TabLayout_tabSelectedTextColor, 0));
            }
            this.rJ = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.TabLayout_tabMinWidth, -1);
            this.rK = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.TabLayout_tabMaxWidth, -1);
            this.rH = typedArrayObtainStyledAttributes.getResourceId(android.support.design.a.k.TabLayout_tabBackground, 0);
            this.rM = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.TabLayout_tabContentStart, 0);
            this.rO = typedArrayObtainStyledAttributes.getInt(android.support.design.a.k.TabLayout_tabMode, 1);
            this.rN = typedArrayObtainStyledAttributes.getInt(android.support.design.a.k.TabLayout_tabGravity, 0);
            typedArrayObtainStyledAttributes.recycle();
            Resources resources = getResources();
            this.rG = resources.getDimensionPixelSize(android.support.design.a.d.design_tab_text_size_2line);
            this.rL = resources.getDimensionPixelSize(android.support.design.a.d.design_tab_scrollable_min_width);
            dK();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public void setSelectedTabIndicatorColor(int i) {
        this.ry.aL(i);
    }

    public void setSelectedTabIndicatorHeight(int i) {
        this.ry.aM(i);
    }

    public void setScrollPosition(int i, float f2, boolean z) {
        a(i, f2, z, true);
    }

    void a(int i, float f2, boolean z, boolean z2) {
        int iRound = Math.round(i + f2);
        if (iRound < 0 || iRound >= this.ry.getChildCount()) {
            return;
        }
        if (z2) {
            this.ry.b(i, f2);
        }
        ValueAnimator valueAnimator = this.rS;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.rS.cancel();
        }
        scrollTo(a(i, f2), 0);
        if (z) {
            setSelectedTabView(iRound);
        }
    }

    private float getScrollPosition() {
        return this.ry.dM();
    }

    public void a(e eVar) {
        a(eVar, this.rw.isEmpty());
    }

    public void a(e eVar, boolean z) {
        a(eVar, this.rw.size(), z);
    }

    public void a(e eVar, int i, boolean z) {
        if (eVar.su != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        a(eVar, i);
        c(eVar);
        if (z) {
            eVar.select();
        }
    }

    private void a(TabItem tabItem) {
        e eVarDF = dF();
        if (tabItem.nO != null) {
            eVarDF.b(tabItem.nO);
        }
        if (tabItem.rt != null) {
            eVarDF.b(tabItem.rt);
        }
        if (tabItem.ru != 0) {
            eVarDF.aN(tabItem.ru);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            eVarDF.c(tabItem.getContentDescription());
        }
        a(eVarDF);
    }

    @Deprecated
    public void setOnTabSelectedListener(b bVar) {
        b bVar2 = this.rP;
        if (bVar2 != null) {
            b(bVar2);
        }
        this.rP = bVar;
        if (bVar != null) {
            a(bVar);
        }
    }

    public void a(b bVar) {
        if (this.rQ.contains(bVar)) {
            return;
        }
        this.rQ.add(bVar);
    }

    public void b(b bVar) {
        this.rQ.remove(bVar);
    }

    public e dF() {
        e eVarAP = rv.aP();
        if (eVarAP == null) {
            eVarAP = new e();
        }
        eVarAP.su = this;
        eVarAP.sv = b(eVarAP);
        return eVarAP;
    }

    public int getTabCount() {
        return this.rw.size();
    }

    public e aH(int i) {
        if (i < 0 || i >= getTabCount()) {
            return null;
        }
        return this.rw.get(i);
    }

    public int getSelectedTabPosition() {
        e eVar = this.rx;
        if (eVar != null) {
            return eVar.getPosition();
        }
        return -1;
    }

    public void removeAllTabs() {
        for (int childCount = this.ry.getChildCount() - 1; childCount >= 0; childCount--) {
            aJ(childCount);
        }
        Iterator<e> it = this.rw.iterator();
        while (it.hasNext()) {
            e next = it.next();
            it.remove();
            next.reset();
            rv.o(next);
        }
        this.rx = null;
    }

    public void setTabMode(int i) {
        if (i != this.rO) {
            this.rO = i;
            dK();
        }
    }

    public int getTabMode() {
        return this.rO;
    }

    public void setTabGravity(int i) {
        if (this.rN != i) {
            this.rN = i;
            dK();
        }
    }

    public int getTabGravity() {
        return this.rN;
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.rE != colorStateList) {
            this.rE = colorStateList;
            dH();
        }
    }

    public ColorStateList getTabTextColors() {
        return this.rE;
    }

    public void setTabTextColors(int i, int i2) {
        setTabTextColors(q(i, i2));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        setupWithViewPager(viewPager, true);
    }

    public void setupWithViewPager(ViewPager viewPager, boolean z) {
        a(viewPager, z, false);
    }

    private void a(ViewPager viewPager, boolean z, boolean z2) {
        ViewPager viewPager2 = this.rT;
        if (viewPager2 != null) {
            f fVar = this.rW;
            if (fVar != null) {
                viewPager2.b(fVar);
            }
            a aVar = this.rX;
            if (aVar != null) {
                this.rT.b(aVar);
            }
        }
        b bVar = this.rR;
        if (bVar != null) {
            b(bVar);
            this.rR = null;
        }
        if (viewPager != null) {
            this.rT = viewPager;
            if (this.rW == null) {
                this.rW = new f(this);
            }
            this.rW.reset();
            viewPager.a(this.rW);
            this.rR = new h(viewPager);
            a(this.rR);
            android.support.v4.view.o adapter = viewPager.getAdapter();
            if (adapter != null) {
                a(adapter, z);
            }
            if (this.rX == null) {
                this.rX = new a();
            }
            this.rX.z(z);
            viewPager.a(this.rX);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.rT = null;
            a((android.support.v4.view.o) null, false);
        }
        this.rY = z2;
    }

    @Deprecated
    public void setTabsFromPagerAdapter(android.support.v4.view.o oVar) {
        a(oVar, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.rT == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                a((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.rY) {
            setupWithViewPager(null);
            this.rY = false;
        }
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.ry.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    void a(android.support.v4.view.o oVar, boolean z) {
        DataSetObserver dataSetObserver;
        android.support.v4.view.o oVar2 = this.rU;
        if (oVar2 != null && (dataSetObserver = this.rV) != null) {
            oVar2.unregisterDataSetObserver(dataSetObserver);
        }
        this.rU = oVar;
        if (z && oVar != null) {
            if (this.rV == null) {
                this.rV = new c();
            }
            oVar.registerDataSetObserver(this.rV);
        }
        dG();
    }

    void dG() {
        int currentItem;
        removeAllTabs();
        android.support.v4.view.o oVar = this.rU;
        if (oVar != null) {
            int count = oVar.getCount();
            for (int i = 0; i < count; i++) {
                a(dF().b(this.rU.bT(i)), false);
            }
            ViewPager viewPager = this.rT;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            d(aH(currentItem));
        }
    }

    private void dH() {
        int size = this.rw.size();
        for (int i = 0; i < size; i++) {
            this.rw.get(i).dO();
        }
    }

    private g b(e eVar) {
        android.support.v4.f.k.a<g> aVar = this.rZ;
        g gVarAP = aVar != null ? aVar.aP() : null;
        if (gVarAP == null) {
            gVarAP = new g(getContext());
        }
        gVarAP.k(eVar);
        gVarAP.setFocusable(true);
        gVarAP.setMinimumWidth(getTabMinWidth());
        return gVarAP;
    }

    private void a(e eVar, int i) {
        eVar.setPosition(i);
        this.rw.add(i, eVar);
        int size = this.rw.size();
        while (true) {
            i++;
            if (i >= size) {
                return;
            } else {
                this.rw.get(i).setPosition(i);
            }
        }
    }

    private void c(e eVar) {
        this.ry.addView(eVar.sv, eVar.getPosition(), dI());
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        D(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i) {
        D(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        D(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        D(view);
    }

    private void D(View view) {
        if (view instanceof TabItem) {
            a((TabItem) view);
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    private LinearLayout.LayoutParams dI() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        a(layoutParams);
        return layoutParams;
    }

    private void a(LinearLayout.LayoutParams layoutParams) {
        if (this.rO == 1 && this.rN == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    int aI(int i) {
        return Math.round(getResources().getDisplayMetrics().density * i);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int iAI = aI(getDefaultHeight()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(iAI, View.MeasureSpec.getSize(i2)), 1073741824);
        } else if (mode == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(iAI, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i);
        if (View.MeasureSpec.getMode(i) != 0) {
            int iAI2 = this.rK;
            if (iAI2 <= 0) {
                iAI2 = size - aI(56);
            }
            this.rI = iAI2;
        }
        super.onMeasure(i, i2);
        if (getChildCount() == 1) {
            boolean z = false;
            View childAt = getChildAt(0);
            switch (this.rO) {
                case 0:
                    if (childAt.getMeasuredWidth() < getMeasuredWidth()) {
                        z = true;
                    }
                    break;
                case 1:
                    if (childAt.getMeasuredWidth() != getMeasuredWidth()) {
                        z = true;
                    }
                    break;
            }
            if (z) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
            }
        }
    }

    private void aJ(int i) {
        g gVar = (g) this.ry.getChildAt(i);
        this.ry.removeViewAt(i);
        if (gVar != null) {
            gVar.reset();
            this.rZ.o(gVar);
        }
        requestLayout();
    }

    private void aK(int i) {
        if (i == -1) {
            return;
        }
        if (getWindowToken() == null || !t.aE(this) || this.ry.dL()) {
            setScrollPosition(i, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iA = a(i, 0.0f);
        if (scrollX != iA) {
            dJ();
            this.rS.setIntValues(scrollX, iA);
            this.rS.start();
        }
        this.ry.s(i, 300);
    }

    private void dJ() {
        if (this.rS == null) {
            this.rS = new ValueAnimator();
            this.rS.setInterpolator(android.support.design.widget.a.lx);
            this.rS.setDuration(300L);
            this.rS.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.TabLayout.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                }
            });
        }
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        dJ();
        this.rS.addListener(animatorListener);
    }

    private void setSelectedTabView(int i) {
        int childCount = this.ry.getChildCount();
        if (i < childCount) {
            int i2 = 0;
            while (i2 < childCount) {
                this.ry.getChildAt(i2).setSelected(i2 == i);
                i2++;
            }
        }
    }

    void d(e eVar) {
        b(eVar, true);
    }

    void b(e eVar, boolean z) {
        e eVar2 = this.rx;
        if (eVar2 == eVar) {
            if (eVar2 != null) {
                g(eVar);
                aK(eVar.getPosition());
                return;
            }
            return;
        }
        int position = eVar != null ? eVar.getPosition() : -1;
        if (z) {
            if ((eVar2 == null || eVar2.getPosition() == -1) && position != -1) {
                setScrollPosition(position, 0.0f, true);
            } else {
                aK(position);
            }
            if (position != -1) {
                setSelectedTabView(position);
            }
        }
        if (eVar2 != null) {
            f(eVar2);
        }
        this.rx = eVar;
        if (eVar != null) {
            e(eVar);
        }
    }

    private void e(e eVar) {
        for (int size = this.rQ.size() - 1; size >= 0; size--) {
            this.rQ.get(size).h(eVar);
        }
    }

    private void f(e eVar) {
        for (int size = this.rQ.size() - 1; size >= 0; size--) {
            this.rQ.get(size).i(eVar);
        }
    }

    private void g(e eVar) {
        for (int size = this.rQ.size() - 1; size >= 0; size--) {
            this.rQ.get(size).j(eVar);
        }
    }

    private int a(int i, float f2) {
        if (this.rO != 0) {
            return 0;
        }
        View childAt = this.ry.getChildAt(i);
        int i2 = i + 1;
        View childAt2 = i2 < this.ry.getChildCount() ? this.ry.getChildAt(i2) : null;
        int width = childAt != null ? childAt.getWidth() : 0;
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i3 = (int) ((width + width2) * 0.5f * f2);
        return t.al(this) == 0 ? left + i3 : left - i3;
    }

    private void dK() {
        t.h(this.ry, this.rO == 0 ? Math.max(0, this.rM - this.rz) : 0, 0, 0, 0);
        switch (this.rO) {
            case 0:
                this.ry.setGravity(8388611);
                break;
            case 1:
                this.ry.setGravity(1);
                break;
        }
        y(true);
    }

    void y(boolean z) {
        for (int i = 0; i < this.ry.getChildCount(); i++) {
            View childAt = this.ry.getChildAt(i);
            childAt.setMinimumWidth(getTabMinWidth());
            a((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z) {
                childAt.requestLayout();
            }
        }
    }

    public static final class e {
        private int mPosition = -1;
        private CharSequence nO;
        private Drawable rt;
        private Object sr;
        private CharSequence ss;
        private View st;
        TabLayout su;
        g sv;

        e() {
        }

        public View getCustomView() {
            return this.st;
        }

        public e E(View view) {
            this.st = view;
            dO();
            return this;
        }

        public e aN(int i) {
            return E(LayoutInflater.from(this.sv.getContext()).inflate(i, (ViewGroup) this.sv, false));
        }

        public Drawable getIcon() {
            return this.rt;
        }

        public int getPosition() {
            return this.mPosition;
        }

        void setPosition(int i) {
            this.mPosition = i;
        }

        public CharSequence getText() {
            return this.nO;
        }

        public e b(Drawable drawable) {
            this.rt = drawable;
            dO();
            return this;
        }

        public e b(CharSequence charSequence) {
            this.nO = charSequence;
            dO();
            return this;
        }

        public void select() {
            TabLayout tabLayout = this.su;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.d(this);
        }

        public boolean isSelected() {
            TabLayout tabLayout = this.su;
            if (tabLayout != null) {
                return tabLayout.getSelectedTabPosition() == this.mPosition;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        public e c(CharSequence charSequence) {
            this.ss = charSequence;
            dO();
            return this;
        }

        public CharSequence getContentDescription() {
            return this.ss;
        }

        void dO() {
            g gVar = this.sv;
            if (gVar != null) {
                gVar.update();
            }
        }

        void reset() {
            this.su = null;
            this.sv = null;
            this.sr = null;
            this.rt = null;
            this.nO = null;
            this.ss = null;
            this.mPosition = -1;
            this.st = null;
        }
    }

    class g extends LinearLayout {
        private TextView sA;
        private ImageView sB;
        private TextView sC;
        private ImageView sD;
        private int sE;
        private View st;
        private e sz;

        public g(Context context) {
            super(context);
            this.sE = 2;
            if (TabLayout.this.rH != 0) {
                t.setBackground(this, android.support.v7.c.a.b.k(context, TabLayout.this.rH));
            }
            t.h(this, TabLayout.this.rz, TabLayout.this.rA, TabLayout.this.rB, TabLayout.this.rC);
            setGravity(17);
            setOrientation(1);
            setClickable(true);
            t.a(this, android.support.v4.view.r.n(getContext(), 1002));
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.sz == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.sz.select();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z && Build.VERSION.SDK_INT < 16) {
                sendAccessibilityEvent(4);
            }
            TextView textView = this.sA;
            if (textView != null) {
                textView.setSelected(z);
            }
            ImageView imageView = this.sB;
            if (imageView != null) {
                imageView.setSelected(z);
            }
            View view = this.st;
            if (view != null) {
                view.setSelected(z);
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName(ActionBar.b.class.getName());
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName(ActionBar.b.class.getName());
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i = View.MeasureSpec.makeMeasureSpec(TabLayout.this.rI, Integer.MIN_VALUE);
            }
            super.onMeasure(i, i2);
            if (this.sA != null) {
                getResources();
                float f = TabLayout.this.rF;
                int i3 = this.sE;
                ImageView imageView = this.sB;
                boolean z = true;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.sA;
                    if (textView != null && textView.getLineCount() > 1) {
                        f = TabLayout.this.rG;
                    }
                } else {
                    i3 = 1;
                }
                float textSize = this.sA.getTextSize();
                int lineCount = this.sA.getLineCount();
                int iB = android.support.v4.widget.m.b(this.sA);
                if (f != textSize || (iB >= 0 && i3 != iB)) {
                    if (TabLayout.this.rO == 1 && f > textSize && lineCount == 1 && ((layout = this.sA.getLayout()) == null || a(layout, 0, f) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        z = false;
                    }
                    if (z) {
                        this.sA.setTextSize(0, f);
                        this.sA.setMaxLines(i3);
                        super.onMeasure(i, i2);
                    }
                }
            }
        }

        void k(e eVar) {
            if (eVar != this.sz) {
                this.sz = eVar;
                update();
            }
        }

        void reset() {
            k(null);
            setSelected(false);
        }

        final void update() {
            e eVar = this.sz;
            View customView = eVar != null ? eVar.getCustomView() : null;
            if (customView != null) {
                ViewParent parent = customView.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(customView);
                    }
                    addView(customView);
                }
                this.st = customView;
                TextView textView = this.sA;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.sB;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.sB.setImageDrawable(null);
                }
                this.sC = (TextView) customView.findViewById(R.id.text1);
                TextView textView2 = this.sC;
                if (textView2 != null) {
                    this.sE = android.support.v4.widget.m.b(textView2);
                }
                this.sD = (ImageView) customView.findViewById(R.id.icon);
            } else {
                View view = this.st;
                if (view != null) {
                    removeView(view);
                    this.st = null;
                }
                this.sC = null;
                this.sD = null;
            }
            boolean z = false;
            if (this.st == null) {
                if (this.sB == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(android.support.design.a.h.design_layout_tab_icon, (ViewGroup) this, false);
                    addView(imageView2, 0);
                    this.sB = imageView2;
                }
                if (this.sA == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(android.support.design.a.h.design_layout_tab_text, (ViewGroup) this, false);
                    addView(textView3);
                    this.sA = textView3;
                    this.sE = android.support.v4.widget.m.b(this.sA);
                }
                android.support.v4.widget.m.b(this.sA, TabLayout.this.rD);
                if (TabLayout.this.rE != null) {
                    this.sA.setTextColor(TabLayout.this.rE);
                }
                a(this.sA, this.sB);
            } else if (this.sC != null || this.sD != null) {
                a(this.sC, this.sD);
            }
            if (eVar != null && eVar.isSelected()) {
                z = true;
            }
            setSelected(z);
        }

        private void a(TextView textView, ImageView imageView) {
            e eVar = this.sz;
            Drawable icon = eVar != null ? eVar.getIcon() : null;
            e eVar2 = this.sz;
            CharSequence text = eVar2 != null ? eVar2.getText() : null;
            e eVar3 = this.sz;
            CharSequence contentDescription = eVar3 != null ? eVar3.getContentDescription() : null;
            int iAI = 0;
            if (imageView != null) {
                if (icon != null) {
                    imageView.setImageDrawable(icon);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
                imageView.setContentDescription(contentDescription);
            }
            boolean z = !TextUtils.isEmpty(text);
            if (textView != null) {
                if (z) {
                    textView.setText(text);
                    textView.setVisibility(0);
                    setVisibility(0);
                } else {
                    textView.setVisibility(8);
                    textView.setText((CharSequence) null);
                }
                textView.setContentDescription(contentDescription);
            }
            if (imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                if (z && imageView.getVisibility() == 0) {
                    iAI = TabLayout.this.aI(8);
                }
                if (iAI != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iAI;
                    imageView.requestLayout();
                }
            }
            bi.a(this, z ? null : contentDescription);
        }

        private float a(Layout layout, int i, float f) {
            return layout.getLineWidth(i) * (f / layout.getPaint().getTextSize());
        }
    }

    private class d extends LinearLayout {
        private int sc;
        private final Paint sd;
        int se;
        float sf;
        private int sg;
        private int sh;
        private int si;
        private ValueAnimator sj;

        d(Context context) {
            super(context);
            this.se = -1;
            this.sg = -1;
            this.sh = -1;
            this.si = -1;
            setWillNotDraw(false);
            this.sd = new Paint();
        }

        void aL(int i) {
            if (this.sd.getColor() != i) {
                this.sd.setColor(i);
                t.aj(this);
            }
        }

        void aM(int i) {
            if (this.sc != i) {
                this.sc = i;
                t.aj(this);
            }
        }

        boolean dL() {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (getChildAt(i).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        void b(int i, float f) {
            ValueAnimator valueAnimator = this.sj;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.sj.cancel();
            }
            this.se = i;
            this.sf = f;
            dN();
        }

        float dM() {
            return this.se + this.sf;
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i) {
            super.onRtlPropertiesChanged(i);
            if (Build.VERSION.SDK_INT >= 23 || this.sg == i) {
                return;
            }
            requestLayout();
            this.sg = i;
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (View.MeasureSpec.getMode(i) != 1073741824) {
                return;
            }
            boolean z = true;
            if (TabLayout.this.rO == 1 && TabLayout.this.rN == 1) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = getChildAt(i3);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (TabLayout.this.aI(16) * 2)) {
                    boolean z2 = false;
                    for (int i4 = 0; i4 < childCount; i4++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i4).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z2 = true;
                        }
                    }
                    z = z2;
                } else {
                    TabLayout tabLayout = TabLayout.this;
                    tabLayout.rN = 0;
                    tabLayout.y(false);
                }
                if (z) {
                    super.onMeasure(i, i2);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
            ValueAnimator valueAnimator = this.sj;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.sj.cancel();
                s(this.se, Math.round((1.0f - this.sj.getAnimatedFraction()) * this.sj.getDuration()));
                return;
            }
            dN();
        }

        private void dN() {
            int left;
            int right;
            View childAt = getChildAt(this.se);
            if (childAt == null || childAt.getWidth() <= 0) {
                left = -1;
                right = -1;
            } else {
                left = childAt.getLeft();
                right = childAt.getRight();
                if (this.sf > 0.0f && this.se < getChildCount() - 1) {
                    View childAt2 = getChildAt(this.se + 1);
                    float left2 = this.sf * childAt2.getLeft();
                    float f = this.sf;
                    left = (int) (left2 + ((1.0f - f) * left));
                    right = (int) ((f * childAt2.getRight()) + ((1.0f - this.sf) * right));
                }
            }
            r(left, right);
        }

        void r(int i, int i2) {
            if (i == this.sh && i2 == this.si) {
                return;
            }
            this.sh = i;
            this.si = i2;
            t.aj(this);
        }

        void s(final int i, int i2) {
            final int i3;
            final int i4;
            ValueAnimator valueAnimator = this.sj;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.sj.cancel();
            }
            boolean z = t.al(this) == 1;
            View childAt = getChildAt(i);
            if (childAt == null) {
                dN();
                return;
            }
            final int left = childAt.getLeft();
            final int right = childAt.getRight();
            if (Math.abs(i - this.se) <= 1) {
                i3 = this.sh;
                i4 = this.si;
            } else {
                int iAI = TabLayout.this.aI(24);
                if (i < this.se) {
                    if (z) {
                        i3 = left - iAI;
                        i4 = i3;
                    } else {
                        i3 = iAI + right;
                        i4 = i3;
                    }
                } else if (z) {
                    i3 = iAI + right;
                    i4 = i3;
                } else {
                    i3 = left - iAI;
                    i4 = i3;
                }
            }
            if (i3 == left && i4 == right) {
                return;
            }
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.sj = valueAnimator2;
            valueAnimator2.setInterpolator(android.support.design.widget.a.lx);
            valueAnimator2.setDuration(i2);
            valueAnimator2.setFloatValues(0.0f, 1.0f);
            valueAnimator2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.TabLayout.d.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    float animatedFraction = valueAnimator3.getAnimatedFraction();
                    d.this.r(android.support.design.widget.a.a(i3, left, animatedFraction), android.support.design.widget.a.a(i4, right, animatedFraction));
                }
            });
            valueAnimator2.addListener(new AnimatorListenerAdapter() { // from class: android.support.design.widget.TabLayout.d.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    d dVar = d.this;
                    dVar.se = i;
                    dVar.sf = 0.0f;
                }
            });
            valueAnimator2.start();
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            super.draw(canvas);
            int i = this.sh;
            if (i < 0 || this.si <= i) {
                return;
            }
            canvas.drawRect(i, getHeight() - this.sc, this.si, getHeight(), this.sd);
        }
    }

    private static ColorStateList q(int i, int i2) {
        return new ColorStateList(new int[][]{SELECTED_STATE_SET, EMPTY_STATE_SET}, new int[]{i2, i});
    }

    private int getDefaultHeight() {
        int size = this.rw.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            e eVar = this.rw.get(i);
            if (eVar != null && eVar.getIcon() != null && !TextUtils.isEmpty(eVar.getText())) {
                z = true;
                break;
            }
        }
        return z ? 72 : 48;
    }

    private int getTabMinWidth() {
        int i = this.rJ;
        if (i != -1) {
            return i;
        }
        if (this.rO == 0) {
            return this.rL;
        }
        return 0;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    int getTabMaxWidth() {
        return this.rI;
    }

    public static class f implements ViewPager.e {
        private final WeakReference<TabLayout> sw;
        private int sx;
        private int sy;

        public f(TabLayout tabLayout) {
            this.sw = new WeakReference<>(tabLayout);
        }

        @Override // android.support.v4.view.ViewPager.e
        public void onPageScrollStateChanged(int i) {
            this.sx = this.sy;
            this.sy = i;
        }

        @Override // android.support.v4.view.ViewPager.e
        public void onPageScrolled(int i, float f, int i2) {
            TabLayout tabLayout = this.sw.get();
            if (tabLayout != null) {
                tabLayout.a(i, f, this.sy != 2 || this.sx == 1, (this.sy == 2 && this.sx == 0) ? false : true);
            }
        }

        @Override // android.support.v4.view.ViewPager.e
        public void onPageSelected(int i) {
            TabLayout tabLayout = this.sw.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
                return;
            }
            int i2 = this.sy;
            tabLayout.b(tabLayout.aH(i), i2 == 0 || (i2 == 2 && this.sx == 0));
        }

        void reset() {
            this.sy = 0;
            this.sx = 0;
        }
    }

    public static class h implements b {
        private final ViewPager rT;

        @Override // android.support.design.widget.TabLayout.b
        public void i(e eVar) {
        }

        @Override // android.support.design.widget.TabLayout.b
        public void j(e eVar) {
        }

        public h(ViewPager viewPager) {
            this.rT = viewPager;
        }

        @Override // android.support.design.widget.TabLayout.b
        public void h(e eVar) {
            this.rT.setCurrentItem(eVar.getPosition());
        }
    }

    private class c extends DataSetObserver {
        c() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.dG();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.dG();
        }
    }

    private class a implements ViewPager.d {
        private boolean sb;

        a() {
        }

        @Override // android.support.v4.view.ViewPager.d
        public void a(ViewPager viewPager, android.support.v4.view.o oVar, android.support.v4.view.o oVar2) {
            if (TabLayout.this.rT == viewPager) {
                TabLayout.this.a(oVar2, this.sb);
            }
        }

        void z(boolean z) {
            this.sb = z;
        }
    }
}
