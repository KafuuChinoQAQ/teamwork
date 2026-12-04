package android.support.v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v7.view.menu.ActionMenuItemView;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class ActionMenuPresenter extends android.support.v7.view.menu.c implements android.support.v4.view.b.a {
    d adT;
    private Drawable adU;
    private boolean adV;
    private boolean adW;
    private boolean adX;
    private int adY;
    private int adZ;
    private int aea;
    private boolean aeb;
    private boolean aec;
    private boolean aed;
    private boolean aee;
    private int aef;
    private final SparseBooleanArray aeg;
    private View aeh;
    e aei;
    a aej;
    c aek;
    private b ael;
    final f aem;
    int aen;

    public ActionMenuPresenter(Context context) {
        super(context, android.support.v7.a.a.g.abc_action_menu_layout, android.support.v7.a.a.g.abc_action_menu_item_layout);
        this.aeg = new SparseBooleanArray();
        this.aem = new f();
    }

    @Override // android.support.v7.view.menu.c, android.support.v7.view.menu.r
    public void a(Context context, android.support.v7.view.menu.j jVar) {
        super.a(context, jVar);
        Resources resources = context.getResources();
        android.support.v7.view.a aVarS = android.support.v7.view.a.S(context);
        if (!this.adX) {
            this.adW = aVarS.kG();
        }
        if (!this.aed) {
            this.adY = aVarS.kH();
        }
        if (!this.aeb) {
            this.aea = aVarS.kF();
        }
        int measuredWidth = this.adY;
        if (this.adW) {
            if (this.adT == null) {
                this.adT = new d(this.aaH);
                if (this.adV) {
                    this.adT.setImageDrawable(this.adU);
                    this.adU = null;
                    this.adV = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.adT.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.adT.getMeasuredWidth();
        } else {
            this.adT = null;
        }
        this.adZ = measuredWidth;
        this.aef = (int) (resources.getDisplayMetrics().density * 56.0f);
        this.aeh = null;
    }

    public void onConfigurationChanged(Configuration configuration) {
        if (!this.aeb) {
            this.aea = android.support.v7.view.a.S(this.mContext).kF();
        }
        if (this.kB != null) {
            this.kB.q(true);
        }
    }

    public void ay(boolean z) {
        this.adW = z;
        this.adX = true;
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.aee = z;
    }

    public void setOverflowIcon(Drawable drawable) {
        d dVar = this.adT;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.adV = true;
            this.adU = drawable;
        }
    }

    public Drawable getOverflowIcon() {
        d dVar = this.adT;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.adV) {
            return this.adU;
        }
        return null;
    }

    @Override // android.support.v7.view.menu.c
    public android.support.v7.view.menu.s d(ViewGroup viewGroup) {
        android.support.v7.view.menu.s sVar = this.aaL;
        android.support.v7.view.menu.s sVarD = super.d(viewGroup);
        if (sVar != sVarD) {
            ((ActionMenuView) sVarD).setPresenter(this);
        }
        return sVarD;
    }

    @Override // android.support.v7.view.menu.c
    public View a(android.support.v7.view.menu.l lVar, View view, ViewGroup viewGroup) {
        View actionView = lVar.getActionView();
        if (actionView == null || lVar.lN()) {
            actionView = super.a(lVar, view, viewGroup);
        }
        actionView.setVisibility(lVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // android.support.v7.view.menu.c
    public void a(android.support.v7.view.menu.l lVar, android.support.v7.view.menu.s.a aVar) {
        aVar.a(lVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.aaL);
        if (this.ael == null) {
            this.ael = new b();
        }
        actionMenuItemView.setPopupCallback(this.ael);
    }

    @Override // android.support.v7.view.menu.c
    public boolean a(int i, android.support.v7.view.menu.l lVar) {
        return lVar.lJ();
    }

    @Override // android.support.v7.view.menu.c, android.support.v7.view.menu.r
    public void o(boolean z) {
        super.o(z);
        ((View) this.aaL).requestLayout();
        boolean z2 = false;
        if (this.kB != null) {
            ArrayList<android.support.v7.view.menu.l> arrayListLv = this.kB.lv();
            int size = arrayListLv.size();
            for (int i = 0; i < size; i++) {
                android.support.v4.view.b bVarGI = arrayListLv.get(i).gI();
                if (bVarGI != null) {
                    bVarGI.a(this);
                }
            }
        }
        ArrayList<android.support.v7.view.menu.l> arrayListLw = this.kB != null ? this.kB.lw() : null;
        if (this.adW && arrayListLw != null) {
            int size2 = arrayListLw.size();
            if (size2 == 1) {
                z2 = !arrayListLw.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.adT == null) {
                this.adT = new d(this.aaH);
            }
            ViewGroup viewGroup = (ViewGroup) this.adT.getParent();
            if (viewGroup != this.aaL) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.adT);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.aaL;
                actionMenuView.addView(this.adT, actionMenuView.mm());
            }
        } else {
            d dVar = this.adT;
            if (dVar != null && dVar.getParent() == this.aaL) {
                ((ViewGroup) this.aaL).removeView(this.adT);
            }
        }
        ((ActionMenuView) this.aaL).setOverflowReserved(this.adW);
    }

    @Override // android.support.v7.view.menu.c
    public boolean c(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.adT) {
            return false;
        }
        return super.c(viewGroup, i);
    }

    @Override // android.support.v7.view.menu.c, android.support.v7.view.menu.r
    public boolean a(android.support.v7.view.menu.x xVar) {
        boolean z = false;
        if (!xVar.hasVisibleItems()) {
            return false;
        }
        android.support.v7.view.menu.x xVar2 = xVar;
        while (xVar2.lS() != this.kB) {
            xVar2 = (android.support.v7.view.menu.x) xVar2.lS();
        }
        View viewH = h(xVar2.getItem());
        if (viewH == null) {
            return false;
        }
        this.aen = xVar.getItem().getItemId();
        int size = xVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = xVar.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
        }
        this.aej = new a(this.mContext, xVar, viewH);
        this.aej.setForceShowIcon(z);
        this.aej.show();
        super.a(xVar);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View h(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.aaL;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof android.support.v7.view.menu.s.a) && ((android.support.v7.view.menu.s.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean showOverflowMenu() {
        if (!this.adW || isOverflowMenuShowing() || this.kB == null || this.aaL == null || this.aek != null || this.kB.lw().isEmpty()) {
            return false;
        }
        this.aek = new c(new e(this.mContext, this.kB, this.adT, true));
        ((View) this.aaL).post(this.aek);
        super.a((android.support.v7.view.menu.x) null);
        return true;
    }

    public boolean hideOverflowMenu() {
        if (this.aek != null && this.aaL != null) {
            ((View) this.aaL).removeCallbacks(this.aek);
            this.aek = null;
            return true;
        }
        e eVar = this.aei;
        if (eVar == null) {
            return false;
        }
        eVar.dismiss();
        return true;
    }

    public boolean mh() {
        return hideOverflowMenu() | mi();
    }

    public boolean mi() {
        a aVar = this.aej;
        if (aVar == null) {
            return false;
        }
        aVar.dismiss();
        return true;
    }

    public boolean isOverflowMenuShowing() {
        e eVar = this.aei;
        return eVar != null && eVar.isShowing();
    }

    public boolean mg() {
        return this.aek != null || isOverflowMenuShowing();
    }

    @Override // android.support.v7.view.menu.c, android.support.v7.view.menu.r
    public boolean bY() {
        ArrayList<android.support.v7.view.menu.l> arrayListLt;
        int size;
        int i;
        int iJ;
        int i2;
        boolean z;
        ActionMenuPresenter actionMenuPresenter = this;
        int i3 = 0;
        if (actionMenuPresenter.kB != null) {
            arrayListLt = actionMenuPresenter.kB.lt();
            size = arrayListLt.size();
        } else {
            arrayListLt = null;
            size = 0;
        }
        int i4 = actionMenuPresenter.aea;
        int i5 = actionMenuPresenter.adZ;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.aaL;
        int i6 = i4;
        boolean z2 = false;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            android.support.v7.view.menu.l lVar = arrayListLt.get(i9);
            if (lVar.lL()) {
                i7++;
            } else if (lVar.lK()) {
                i8++;
            } else {
                z2 = true;
            }
            if (actionMenuPresenter.aee && lVar.isActionViewExpanded()) {
                i6 = 0;
            }
        }
        if (actionMenuPresenter.adW && (z2 || i8 + i7 > i6)) {
            i6--;
        }
        int i10 = i6 - i7;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.aeg;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.aec) {
            int i11 = actionMenuPresenter.aef;
            iJ = i5 / i11;
            i = i11 + ((i5 % i11) / iJ);
        } else {
            i = 0;
            iJ = 0;
        }
        int i12 = i5;
        int i13 = 0;
        int i14 = 0;
        while (i13 < size) {
            android.support.v7.view.menu.l lVar2 = arrayListLt.get(i13);
            if (lVar2.lL()) {
                View viewA = actionMenuPresenter.a(lVar2, actionMenuPresenter.aeh, viewGroup);
                if (actionMenuPresenter.aeh == null) {
                    actionMenuPresenter.aeh = viewA;
                }
                if (actionMenuPresenter.aec) {
                    iJ -= ActionMenuView.j(viewA, i, iJ, iMakeMeasureSpec, i3);
                } else {
                    viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewA.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i14 != 0) {
                    measuredWidth = i14;
                }
                int groupId = lVar2.getGroupId();
                if (groupId != 0) {
                    z = true;
                    sparseBooleanArray.put(groupId, true);
                } else {
                    z = true;
                }
                lVar2.aw(z);
                i2 = size;
                i14 = measuredWidth;
            } else if (lVar2.lK()) {
                int groupId2 = lVar2.getGroupId();
                boolean z3 = sparseBooleanArray.get(groupId2);
                boolean z4 = (i10 > 0 || z3) && i12 > 0 && (!actionMenuPresenter.aec || iJ > 0);
                if (z4) {
                    boolean z5 = z4;
                    View viewA2 = actionMenuPresenter.a(lVar2, actionMenuPresenter.aeh, viewGroup);
                    i2 = size;
                    if (actionMenuPresenter.aeh == null) {
                        actionMenuPresenter.aeh = viewA2;
                    }
                    if (actionMenuPresenter.aec) {
                        int iJ2 = ActionMenuView.j(viewA2, i, iJ, iMakeMeasureSpec, 0);
                        iJ -= iJ2;
                        if (iJ2 == 0) {
                            z5 = false;
                        }
                    } else {
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    int measuredWidth2 = viewA2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i14 == 0) {
                        i14 = measuredWidth2;
                    }
                    z4 = actionMenuPresenter.aec ? z5 & (i12 >= 0) : z5 & (i12 + i14 > 0);
                } else {
                    i2 = size;
                }
                if (z4 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z3) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i15 = 0; i15 < i13; i15++) {
                        android.support.v7.view.menu.l lVar3 = arrayListLt.get(i15);
                        if (lVar3.getGroupId() == groupId2) {
                            if (lVar3.lJ()) {
                                i10++;
                            }
                            lVar3.aw(false);
                        }
                    }
                }
                if (z4) {
                    i10--;
                }
                lVar2.aw(z4);
            } else {
                i2 = size;
                lVar2.aw(false);
            }
            i13++;
            size = i2;
            actionMenuPresenter = this;
            i3 = 0;
        }
        return true;
    }

    @Override // android.support.v7.view.menu.c, android.support.v7.view.menu.r
    public void a(android.support.v7.view.menu.j jVar, boolean z) {
        mh();
        super.a(jVar, z);
    }

    @Override // android.support.v7.view.menu.r
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState();
        savedState.aet = this.aen;
        return savedState;
    }

    @Override // android.support.v7.view.menu.r
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (parcelable instanceof SavedState) {
            SavedState savedState = (SavedState) parcelable;
            if (savedState.aet <= 0 || (menuItemFindItem = this.kB.findItem(savedState.aet)) == null) {
                return;
            }
            a((android.support.v7.view.menu.x) menuItemFindItem.getSubMenu());
        }
    }

    @Override // android.support.v4.view.b.a
    public void W(boolean z) {
        if (z) {
            super.a((android.support.v7.view.menu.x) null);
        } else if (this.kB != null) {
            this.kB.ar(false);
        }
    }

    public void a(ActionMenuView actionMenuView) {
        this.aaL = actionMenuView;
        actionMenuView.a(this.kB);
    }

    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: android.support.v7.widget.ActionMenuPresenter.SavedState.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: do, reason: not valid java name and merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        public int aet;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.aet = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.aet);
        }
    }

    private class d extends AppCompatImageView implements ActionMenuView.a {
        private final float[] aeq;

        @Override // android.support.v7.widget.ActionMenuView.a
        public boolean kZ() {
            return false;
        }

        @Override // android.support.v7.widget.ActionMenuView.a
        public boolean la() {
            return false;
        }

        public d(Context context) {
            super(context, null, android.support.v7.a.a.C0028a.actionOverflowButtonStyle);
            this.aeq = new float[2];
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            bi.a(this, getContentDescription());
            setOnTouchListener(new ah(this) { // from class: android.support.v7.widget.ActionMenuPresenter.d.1
                @Override // android.support.v7.widget.ah
                public android.support.v7.view.menu.v lb() {
                    if (ActionMenuPresenter.this.aei == null) {
                        return null;
                    }
                    return ActionMenuPresenter.this.aei.lP();
                }

                @Override // android.support.v7.widget.ah
                public boolean lc() {
                    ActionMenuPresenter.this.showOverflowMenu();
                    return true;
                }

                @Override // android.support.v7.widget.ah
                public boolean mj() {
                    if (ActionMenuPresenter.this.aek != null) {
                        return false;
                    }
                    ActionMenuPresenter.this.hideOverflowMenu();
                    return true;
                }
            });
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.showOverflowMenu();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                android.support.v4.a.a.a.a(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    private class e extends android.support.v7.view.menu.q {
        public e(Context context, android.support.v7.view.menu.j jVar, View view, boolean z) {
            super(context, jVar, view, z, android.support.v7.a.a.C0028a.actionOverflowMenuStyle);
            setGravity(8388613);
            c(ActionMenuPresenter.this.aem);
        }

        @Override // android.support.v7.view.menu.q
        protected void onDismiss() {
            if (ActionMenuPresenter.this.kB != null) {
                ActionMenuPresenter.this.kB.close();
            }
            ActionMenuPresenter.this.aei = null;
            super.onDismiss();
        }
    }

    private class a extends android.support.v7.view.menu.q {
        public a(Context context, android.support.v7.view.menu.x xVar, View view) {
            super(context, xVar, view, false, android.support.v7.a.a.C0028a.actionOverflowMenuStyle);
            if (!((android.support.v7.view.menu.l) xVar.getItem()).lJ()) {
                setAnchorView(ActionMenuPresenter.this.adT == null ? (View) ActionMenuPresenter.this.aaL : ActionMenuPresenter.this.adT);
            }
            c(ActionMenuPresenter.this.aem);
        }

        @Override // android.support.v7.view.menu.q
        protected void onDismiss() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.aej = null;
            actionMenuPresenter.aen = 0;
            super.onDismiss();
        }
    }

    private class f implements android.support.v7.view.menu.r.a {
        f() {
        }

        @Override // android.support.v7.view.menu.r.a
        public boolean d(android.support.v7.view.menu.j jVar) {
            if (jVar == null) {
                return false;
            }
            ActionMenuPresenter.this.aen = ((android.support.v7.view.menu.x) jVar).getItem().getItemId();
            android.support.v7.view.menu.r.a aVarLd = ActionMenuPresenter.this.ld();
            if (aVarLd != null) {
                return aVarLd.d(jVar);
            }
            return false;
        }

        @Override // android.support.v7.view.menu.r.a
        public void a(android.support.v7.view.menu.j jVar, boolean z) {
            if (jVar instanceof android.support.v7.view.menu.x) {
                jVar.lA().ar(false);
            }
            android.support.v7.view.menu.r.a aVarLd = ActionMenuPresenter.this.ld();
            if (aVarLd != null) {
                aVarLd.a(jVar, z);
            }
        }
    }

    private class c implements Runnable {
        private e aep;

        public c(e eVar) {
            this.aep = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ActionMenuPresenter.this.kB != null) {
                ActionMenuPresenter.this.kB.lq();
            }
            View view = (View) ActionMenuPresenter.this.aaL;
            if (view != null && view.getWindowToken() != null && this.aep.lQ()) {
                ActionMenuPresenter.this.aei = this.aep;
            }
            ActionMenuPresenter.this.aek = null;
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // android.support.v7.view.menu.ActionMenuItemView.b
        public android.support.v7.view.menu.v lb() {
            if (ActionMenuPresenter.this.aej != null) {
                return ActionMenuPresenter.this.aej.lP();
            }
            return null;
        }
    }
}
