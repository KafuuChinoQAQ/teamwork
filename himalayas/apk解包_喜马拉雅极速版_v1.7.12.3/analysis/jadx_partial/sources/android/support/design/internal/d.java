package android.support.design.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.view.ab;
import android.support.v4.view.t;
import android.support.v7.view.menu.l;
import android.support.v7.view.menu.r;
import android.support.v7.view.menu.s;
import android.support.v7.view.menu.x;
import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d implements r {
    android.support.v7.view.menu.j kB;
    private int kF;
    ColorStateList kS;
    private NavigationMenuView kX;
    LinearLayout kY;
    private r.a kZ;
    final View.OnClickListener kr = new AnonymousClass1();
    b la;
    LayoutInflater lb;
    int lc;
    boolean ld;
    ColorStateList le;
    Drawable lf;
    private int lg;
    int lh;

    /* JADX INFO: renamed from: android.support.design.internal.d$d, reason: collision with other inner class name */
    private interface InterfaceC0008d {
    }

    @Override // android.support.v7.view.menu.r
    public boolean a(android.support.v7.view.menu.j jVar, l lVar) {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public boolean a(x xVar) {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public boolean b(android.support.v7.view.menu.j jVar, l lVar) {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public boolean bY() {
        return false;
    }

    @Override // android.support.v7.view.menu.r
    public void a(Context context, android.support.v7.view.menu.j jVar) {
        this.lb = LayoutInflater.from(context);
        this.kB = jVar;
        this.lh = context.getResources().getDimensionPixelOffset(android.support.design.a.d.design_navigation_separator_vertical_padding);
    }

    public s d(ViewGroup viewGroup) {
        if (this.kX == null) {
            this.kX = (NavigationMenuView) this.lb.inflate(android.support.design.a.h.design_navigation_menu, viewGroup, false);
            if (this.la == null) {
                this.la = new b();
            }
            this.kY = (LinearLayout) this.lb.inflate(android.support.design.a.h.design_navigation_item_header, (ViewGroup) this.kX, false);
            this.kX.setAdapter(this.la);
        }
        return this.kX;
    }

    @Override // android.support.v7.view.menu.r
    public void o(boolean z) {
        b bVar = this.la;
        if (bVar != null) {
            bVar.update();
        }
    }

    @Override // android.support.v7.view.menu.r
    public void a(r.a aVar) {
        this.kZ = aVar;
    }

    @Override // android.support.v7.view.menu.r
    public void a(android.support.v7.view.menu.j jVar, boolean z) {
        r.a aVar = this.kZ;
        if (aVar != null) {
            aVar.a(jVar, z);
        }
    }

    @Override // android.support.v7.view.menu.r
    public int getId() {
        return this.kF;
    }

    public void setId(int i2) {
        this.kF = i2;
    }

    @Override // android.support.v7.view.menu.r
    public Parcelable onSaveInstanceState() {
        if (Build.VERSION.SDK_INT < 11) {
            return null;
        }
        Bundle bundle = new Bundle();
        if (this.kX != null) {
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            this.kX.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        b bVar = this.la;
        if (bVar != null) {
            bundle.putBundle("android:menu:adapter", bVar.ce());
        }
        if (this.kY != null) {
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            this.kY.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray2);
        }
        return bundle;
    }

    @Override // android.support.v7.view.menu.r
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.kX.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                this.la.d(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray2 != null) {
                this.kY.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    public void a(l lVar) {
        this.la.a(lVar);
    }

    public View W(int i2) {
        View viewInflate = this.lb.inflate(i2, (ViewGroup) this.kY, false);
        addHeaderView(viewInflate);
        return viewInflate;
    }

    public void addHeaderView(View view) {
        this.kY.addView(view);
        NavigationMenuView navigationMenuView = this.kX;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    public int getHeaderCount() {
        return this.kY.getChildCount();
    }

    public ColorStateList cc() {
        return this.kS;
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.kS = colorStateList;
        o(false);
    }

    public ColorStateList getItemTextColor() {
        return this.le;
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.le = colorStateList;
        o(false);
    }

    public void setItemTextAppearance(int i2) {
        this.lc = i2;
        this.ld = true;
        o(false);
    }

    public Drawable getItemBackground() {
        return this.lf;
    }

    public void setItemBackground(Drawable drawable) {
        this.lf = drawable;
        o(false);
    }

    public void p(boolean z) {
        b bVar = this.la;
        if (bVar != null) {
            bVar.p(z);
        }
    }

    public void a(ab abVar) {
        int systemWindowInsetTop = abVar.getSystemWindowInsetTop();
        if (this.lg != systemWindowInsetTop) {
            this.lg = systemWindowInsetTop;
            if (this.kY.getChildCount() == 0) {
                NavigationMenuView navigationMenuView = this.kX;
                navigationMenuView.setPadding(0, this.lg, 0, navigationMenuView.getPaddingBottom());
            }
        }
        t.b(this.kY, abVar);
    }

    private static abstract class j extends RecyclerView.v {
        public j(View view) {
            super(view);
        }
    }

    private static class g extends j {
        public g(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(android.support.design.a.h.design_navigation_item, viewGroup, false));
            this.itemView.setOnClickListener(onClickListener);
        }
    }

    private static class i extends j {
        public i(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(android.support.design.a.h.design_navigation_item_subheader, viewGroup, false));
        }
    }

    private static class h extends j {
        public h(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(android.support.design.a.h.design_navigation_item_separator, viewGroup, false));
        }
    }

    private static class a extends j {
        public a(View view) {
            super(view);
        }
    }

    /* JADX INFO: renamed from: android.support.design.internal.d$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("NavigationMenuPresenter.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.design.internal.NavigationMenuPresenter$1", "android.view.View", "v", "", "void"), 339);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            d.this.p(true);
            l itemData = ((NavigationMenuItemView) view).getItemData();
            boolean zA = d.this.kB.a(itemData, d.this, 0);
            if (itemData != null && itemData.isCheckable() && zA) {
                d.this.la.a(itemData);
            }
            d.this.p(false);
            d.this.o(false);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new android.support.design.internal.e(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    private class b extends RecyclerView.a<j> {
        private boolean kE;
        private final ArrayList<InterfaceC0008d> lj = new ArrayList<>();
        private l lk;

        @Override // android.support.v7.widget.RecyclerView.a
        public long getItemId(int i) {
            return i;
        }

        b() {
            cd();
        }

        @Override // android.support.v7.widget.RecyclerView.a
        public int getItemCount() {
            return this.lj.size();
        }

        @Override // android.support.v7.widget.RecyclerView.a
        public int getItemViewType(int i) {
            InterfaceC0008d interfaceC0008d = this.lj.get(i);
            if (interfaceC0008d instanceof e) {
                return 2;
            }
            if (interfaceC0008d instanceof c) {
                return 3;
            }
            if (interfaceC0008d instanceof f) {
                return ((f) interfaceC0008d).cf().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // android.support.v7.widget.RecyclerView.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j onCreateViewHolder(ViewGroup viewGroup, int i) {
            switch (i) {
                case 0:
                    return new g(d.this.lb, viewGroup, d.this.kr);
                case 1:
                    return new i(d.this.lb, viewGroup);
                case 2:
                    return new h(d.this.lb, viewGroup);
                case 3:
                    return new a(d.this.kY);
                default:
                    return null;
            }
        }

        @Override // android.support.v7.widget.RecyclerView.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(j jVar, int i) {
            switch (getItemViewType(i)) {
                case 0:
                    NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) jVar.itemView;
                    navigationMenuItemView.setIconTintList(d.this.kS);
                    if (d.this.ld) {
                        navigationMenuItemView.setTextAppearance(d.this.lc);
                    }
                    if (d.this.le != null) {
                        navigationMenuItemView.setTextColor(d.this.le);
                    }
                    t.setBackground(navigationMenuItemView, d.this.lf != null ? d.this.lf.getConstantState().newDrawable() : null);
                    f fVar = (f) this.lj.get(i);
                    navigationMenuItemView.setNeedsEmptyIcon(fVar.lm);
                    navigationMenuItemView.a(fVar.cf(), 0);
                    break;
                case 1:
                    ((TextView) jVar.itemView).setText(((f) this.lj.get(i)).cf().getTitle());
                    break;
                case 2:
                    e eVar = (e) this.lj.get(i);
                    jVar.itemView.setPadding(0, eVar.getPaddingTop(), 0, eVar.getPaddingBottom());
                    break;
            }
        }

        @Override // android.support.v7.widget.RecyclerView.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(j jVar) {
            if (jVar instanceof g) {
                ((NavigationMenuItemView) jVar.itemView).recycle();
            }
        }

        public void update() {
            cd();
            notifyDataSetChanged();
        }

        private void cd() {
            if (this.kE) {
                return;
            }
            this.kE = true;
            this.lj.clear();
            this.lj.add(new c());
            int size = d.this.kB.lt().size();
            int i = -1;
            boolean z = false;
            int size2 = 0;
            for (int i2 = 0; i2 < size; i2++) {
                l lVar = d.this.kB.lt().get(i2);
                if (lVar.isChecked()) {
                    a(lVar);
                }
                if (lVar.isCheckable()) {
                    lVar.at(false);
                }
                if (lVar.hasSubMenu()) {
                    SubMenu subMenu = lVar.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i2 != 0) {
                            this.lj.add(new e(d.this.lh, 0));
                        }
                        this.lj.add(new f(lVar));
                        int size3 = this.lj.size();
                        int size4 = subMenu.size();
                        boolean z2 = false;
                        for (int i3 = 0; i3 < size4; i3++) {
                            l lVar2 = (l) subMenu.getItem(i3);
                            if (lVar2.isVisible()) {
                                if (!z2 && lVar2.getIcon() != null) {
                                    z2 = true;
                                }
                                if (lVar2.isCheckable()) {
                                    lVar2.at(false);
                                }
                                if (lVar.isChecked()) {
                                    a(lVar);
                                }
                                this.lj.add(new f(lVar2));
                            }
                        }
                        if (z2) {
                            m(size3, this.lj.size());
                        }
                    }
                } else {
                    int groupId = lVar.getGroupId();
                    if (groupId != i) {
                        size2 = this.lj.size();
                        boolean z3 = lVar.getIcon() != null;
                        if (i2 != 0) {
                            size2++;
                            this.lj.add(new e(d.this.lh, d.this.lh));
                            z = z3;
                        } else {
                            z = z3;
                        }
                    } else if (!z && lVar.getIcon() != null) {
                        m(size2, this.lj.size());
                        z = true;
                    }
                    f fVar = new f(lVar);
                    fVar.lm = z;
                    this.lj.add(fVar);
                    i = groupId;
                }
            }
            this.kE = false;
        }

        private void m(int i, int i2) {
            while (i < i2) {
                ((f) this.lj.get(i)).lm = true;
                i++;
            }
        }

        public void a(l lVar) {
            if (this.lk == lVar || !lVar.isCheckable()) {
                return;
            }
            l lVar2 = this.lk;
            if (lVar2 != null) {
                lVar2.setChecked(false);
            }
            this.lk = lVar;
            lVar.setChecked(true);
        }

        public Bundle ce() {
            Bundle bundle = new Bundle();
            l lVar = this.lk;
            if (lVar != null) {
                bundle.putInt("android:menu:checked", lVar.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.lj.size();
            for (int i = 0; i < size; i++) {
                InterfaceC0008d interfaceC0008d = this.lj.get(i);
                if (interfaceC0008d instanceof f) {
                    l lVarCf = ((f) interfaceC0008d).cf();
                    View actionView = lVarCf != null ? lVarCf.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(lVarCf.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray("android:menu:action_views", sparseArray);
            return bundle;
        }

        public void d(Bundle bundle) {
            l lVarCf;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            l lVarCf2;
            int i = bundle.getInt("android:menu:checked", 0);
            if (i != 0) {
                this.kE = true;
                int size = this.lj.size();
                for (int i2 = 0; i2 < size; i2++) {
                    InterfaceC0008d interfaceC0008d = this.lj.get(i2);
                    if ((interfaceC0008d instanceof f) && (lVarCf2 = ((f) interfaceC0008d).cf()) != null && lVarCf2.getItemId() == i) {
                        a(lVarCf2);
                        break;
                    }
                }
                this.kE = false;
                cd();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:action_views");
            if (sparseParcelableArray != null) {
                int size2 = this.lj.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    InterfaceC0008d interfaceC0008d2 = this.lj.get(i3);
                    if ((interfaceC0008d2 instanceof f) && (lVarCf = ((f) interfaceC0008d2).cf()) != null && (actionView = lVarCf.getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(lVarCf.getItemId())) != null) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        public void p(boolean z) {
            this.kE = z;
        }
    }

    private static class f implements InterfaceC0008d {
        private final l ll;
        boolean lm;

        f(l lVar) {
            this.ll = lVar;
        }

        public l cf() {
            return this.ll;
        }
    }

    private static class e implements InterfaceC0008d {
        private final int iY;
        private final int ja;

        public e(int i, int i2) {
            this.iY = i;
            this.ja = i2;
        }

        public int getPaddingTop() {
            return this.iY;
        }

        public int getPaddingBottom() {
            return this.ja;
        }
    }

    private static class c implements InterfaceC0008d {
        c() {
        }
    }
}
