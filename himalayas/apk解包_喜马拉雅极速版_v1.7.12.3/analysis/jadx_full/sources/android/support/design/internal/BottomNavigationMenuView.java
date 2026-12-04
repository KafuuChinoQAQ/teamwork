package android.support.design.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.support.transition.AutoTransition;
import android.support.transition.TransitionSet;
import android.support.transition.ae;
import android.support.v4.f.k;
import android.support.v4.view.t;
import android.support.v7.view.menu.j;
import android.support.v7.view.menu.l;
import android.support.v7.view.menu.s;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationMenuView extends ViewGroup implements s {
    private BottomNavigationPresenter kA;
    private j kB;
    private boolean kf;
    private final TransitionSet km;
    private final int kn;
    private final int ko;
    private final int kp;
    private final int kq;
    private final View.OnClickListener kr;
    private final k.a<BottomNavigationItemView> ks;
    private BottomNavigationItemView[] kt;
    private int ku;
    private int kv;
    private ColorStateList kw;
    private ColorStateList kx;
    private int ky;
    private int[] kz;

    public int getWindowAnimations() {
        return 0;
    }

    public BottomNavigationMenuView(Context context) {
        this(context, null);
    }

    public BottomNavigationMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ks = new k.c(5);
        this.kf = true;
        this.ku = 0;
        this.kv = 0;
        Resources resources = getResources();
        this.kn = resources.getDimensionPixelSize(android.support.design.a.d.design_bottom_navigation_item_max_width);
        this.ko = resources.getDimensionPixelSize(android.support.design.a.d.design_bottom_navigation_item_min_width);
        this.kp = resources.getDimensionPixelSize(android.support.design.a.d.design_bottom_navigation_active_item_max_width);
        this.kq = resources.getDimensionPixelSize(android.support.design.a.d.design_bottom_navigation_height);
        this.km = new AutoTransition();
        this.km.aT(0);
        this.km.g(115L);
        this.km.a(new android.support.v4.view.b.b());
        this.km.h(new g());
        this.kr = new AnonymousClass1();
        this.kz = new int[5];
    }

    /* JADX INFO: renamed from: android.support.design.internal.BottomNavigationMenuView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("BottomNavigationMenuView.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.design.internal.BottomNavigationMenuView$1", "android.view.View", "v", "", "void"), 93);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            l itemData = ((BottomNavigationItemView) view).getItemData();
            if (BottomNavigationMenuView.this.kB.a(itemData, BottomNavigationMenuView.this.kA, 0)) {
                return;
            }
            itemData.setChecked(true);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    @Override // android.support.v7.view.menu.s
    public void a(j jVar) {
        this.kB = jVar;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int childCount = getChildCount();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.kq, 1073741824);
        if (this.kf) {
            int i3 = childCount - 1;
            int iMin = Math.min(size - (this.ko * i3), this.kp);
            int i4 = size - iMin;
            int iMin2 = Math.min(i4 / i3, this.kn);
            int i5 = i4 - (i3 * iMin2);
            int i6 = 0;
            while (i6 < childCount) {
                this.kz[i6] = i6 == this.kv ? iMin : iMin2;
                if (i5 > 0) {
                    int[] iArr = this.kz;
                    iArr[i6] = iArr[i6] + 1;
                    i5--;
                }
                i6++;
            }
        } else {
            int iMin3 = Math.min(size / (childCount == 0 ? 1 : childCount), this.kp);
            int i7 = size - (iMin3 * childCount);
            for (int i8 = 0; i8 < childCount; i8++) {
                int[] iArr2 = this.kz;
                iArr2[i8] = iMin3;
                if (i7 > 0) {
                    iArr2[i8] = iArr2[i8] + 1;
                    i7--;
                }
            }
        }
        int measuredWidth = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.kz[i9], 1073741824), iMakeMeasureSpec);
                childAt.getLayoutParams().width = childAt.getMeasuredWidth();
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(measuredWidth, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), 0), View.resolveSizeAndState(this.kq, iMakeMeasureSpec, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                if (t.al(this) == 1) {
                    int i8 = i5 - measuredWidth;
                    childAt.layout(i8 - childAt.getMeasuredWidth(), 0, i8, i6);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i6);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.kw = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.kt;
        if (bottomNavigationItemViewArr == null) {
            return;
        }
        for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
            bottomNavigationItemView.setIconTintList(colorStateList);
        }
    }

    public ColorStateList getIconTintList() {
        return this.kw;
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.kx = colorStateList;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.kt;
        if (bottomNavigationItemViewArr == null) {
            return;
        }
        for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
            bottomNavigationItemView.setTextColor(colorStateList);
        }
    }

    public ColorStateList getItemTextColor() {
        return this.kx;
    }

    public void setItemBackgroundRes(int i) {
        this.ky = i;
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.kt;
        if (bottomNavigationItemViewArr == null) {
            return;
        }
        for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
            bottomNavigationItemView.setItemBackground(i);
        }
    }

    public int getItemBackgroundRes() {
        return this.ky;
    }

    public void setPresenter(BottomNavigationPresenter bottomNavigationPresenter) {
        this.kA = bottomNavigationPresenter;
    }

    public void bW() {
        removeAllViews();
        BottomNavigationItemView[] bottomNavigationItemViewArr = this.kt;
        if (bottomNavigationItemViewArr != null) {
            for (BottomNavigationItemView bottomNavigationItemView : bottomNavigationItemViewArr) {
                this.ks.o(bottomNavigationItemView);
            }
        }
        if (this.kB.size() == 0) {
            this.ku = 0;
            this.kv = 0;
            this.kt = null;
            return;
        }
        this.kt = new BottomNavigationItemView[this.kB.size()];
        this.kf = this.kB.size() > 3;
        for (int i = 0; i < this.kB.size(); i++) {
            this.kA.p(true);
            this.kB.getItem(i).setCheckable(true);
            this.kA.p(false);
            BottomNavigationItemView newItem = getNewItem();
            this.kt[i] = newItem;
            newItem.setIconTintList(this.kw);
            newItem.setTextColor(this.kx);
            newItem.setItemBackground(this.ky);
            newItem.setShiftingMode(this.kf);
            newItem.a((l) this.kB.getItem(i), 0);
            newItem.setItemPosition(i);
            newItem.setOnClickListener(this.kr);
            addView(newItem);
        }
        this.kv = Math.min(this.kB.size() - 1, this.kv);
        this.kB.getItem(this.kv).setChecked(true);
    }

    public void bX() {
        int size = this.kB.size();
        if (size != this.kt.length) {
            bW();
            return;
        }
        int i = this.ku;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.kB.getItem(i2);
            if (item.isChecked()) {
                this.ku = item.getItemId();
                this.kv = i2;
            }
        }
        if (i != this.ku) {
            ae.c(this, this.km);
        }
        for (int i3 = 0; i3 < size; i3++) {
            this.kA.p(true);
            this.kt[i3].a((l) this.kB.getItem(i3), 0);
            this.kA.p(false);
        }
    }

    private BottomNavigationItemView getNewItem() {
        BottomNavigationItemView bottomNavigationItemViewAP = this.ks.aP();
        return bottomNavigationItemViewAP == null ? new BottomNavigationItemView(getContext()) : bottomNavigationItemViewAP;
    }

    public int getSelectedItemId() {
        return this.ku;
    }

    void U(int i) {
        int size = this.kB.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.kB.getItem(i2);
            if (i == item.getItemId()) {
                this.ku = i;
                this.kv = i2;
                item.setChecked(true);
                return;
            }
        }
    }
}
