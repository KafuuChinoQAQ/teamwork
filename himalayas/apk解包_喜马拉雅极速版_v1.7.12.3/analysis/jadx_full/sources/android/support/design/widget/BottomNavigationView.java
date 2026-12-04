package android.support.design.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.design.internal.BottomNavigationMenuView;
import android.support.design.internal.BottomNavigationPresenter;
import android.support.v4.view.AbsSavedState;
import android.support.v4.view.t;
import android.support.v7.widget.be;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationView extends FrameLayout {
    private static final int[] ka = {R.attr.state_checked};
    private static final int[] mq = {-16842910};
    private final BottomNavigationPresenter kA;
    private final android.support.v7.view.menu.j kB;
    private final BottomNavigationMenuView kD;
    private MenuInflater mr;
    private b ms;
    private a mt;

    public interface a {
        void a(MenuItem menuItem);
    }

    public interface b {
        boolean b(MenuItem menuItem);
    }

    public int getMaxItemCount() {
        return 5;
    }

    public BottomNavigationView(Context context) {
        this(context, null);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.kA = new BottomNavigationPresenter();
        p.E(context);
        this.kB = new android.support.design.internal.a(context);
        this.kD = new BottomNavigationMenuView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.kD.setLayoutParams(layoutParams);
        this.kA.c(this.kD);
        this.kA.setId(1);
        this.kD.setPresenter(this.kA);
        this.kB.a(this.kA);
        this.kA.a(getContext(), this.kB);
        be beVarA = be.a(context, attributeSet, android.support.design.a.k.BottomNavigationView, i, android.support.design.a.j.Widget_Design_BottomNavigationView);
        if (beVarA.hasValue(android.support.design.a.k.BottomNavigationView_itemIconTint)) {
            this.kD.setIconTintList(beVarA.getColorStateList(android.support.design.a.k.BottomNavigationView_itemIconTint));
        } else {
            this.kD.setIconTintList(ag(R.attr.textColorSecondary));
        }
        if (beVarA.hasValue(android.support.design.a.k.BottomNavigationView_itemTextColor)) {
            this.kD.setItemTextColor(beVarA.getColorStateList(android.support.design.a.k.BottomNavigationView_itemTextColor));
        } else {
            this.kD.setItemTextColor(ag(R.attr.textColorSecondary));
        }
        if (beVarA.hasValue(android.support.design.a.k.BottomNavigationView_elevation)) {
            t.f(this, beVarA.getDimensionPixelSize(android.support.design.a.k.BottomNavigationView_elevation, 0));
        }
        this.kD.setItemBackgroundRes(beVarA.getResourceId(android.support.design.a.k.BottomNavigationView_itemBackground, 0));
        if (beVarA.hasValue(android.support.design.a.k.BottomNavigationView_menu)) {
            inflateMenu(beVarA.getResourceId(android.support.design.a.k.BottomNavigationView_menu, 0));
        }
        beVarA.recycle();
        addView(this.kD, layoutParams);
        if (Build.VERSION.SDK_INT < 21) {
            D(context);
        }
        this.kB.a(new android.support.v7.view.menu.j.a() { // from class: android.support.design.widget.BottomNavigationView.1
            @Override // android.support.v7.view.menu.j.a
            public void b(android.support.v7.view.menu.j jVar) {
            }

            @Override // android.support.v7.view.menu.j.a
            public boolean a(android.support.v7.view.menu.j jVar, MenuItem menuItem) {
                if (BottomNavigationView.this.mt == null || menuItem.getItemId() != BottomNavigationView.this.getSelectedItemId()) {
                    return (BottomNavigationView.this.ms == null || BottomNavigationView.this.ms.b(menuItem)) ? false : true;
                }
                BottomNavigationView.this.mt.a(menuItem);
                return true;
            }
        });
    }

    public void setOnNavigationItemSelectedListener(b bVar) {
        this.ms = bVar;
    }

    public void setOnNavigationItemReselectedListener(a aVar) {
        this.mt = aVar;
    }

    public Menu getMenu() {
        return this.kB;
    }

    public void inflateMenu(int i) {
        this.kA.p(true);
        getMenuInflater().inflate(i, this.kB);
        this.kA.p(false);
        this.kA.o(true);
    }

    public ColorStateList getItemIconTintList() {
        return this.kD.getIconTintList();
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.kD.setIconTintList(colorStateList);
    }

    public ColorStateList getItemTextColor() {
        return this.kD.getItemTextColor();
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.kD.setItemTextColor(colorStateList);
    }

    public int getItemBackgroundResource() {
        return this.kD.getItemBackgroundRes();
    }

    public void setItemBackgroundResource(int i) {
        this.kD.setItemBackgroundRes(i);
    }

    public int getSelectedItemId() {
        return this.kD.getSelectedItemId();
    }

    public void setSelectedItemId(int i) {
        MenuItem menuItemFindItem = this.kB.findItem(i);
        if (menuItemFindItem == null || this.kB.a(menuItemFindItem, this.kA, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    private void D(Context context) {
        View view = new View(context);
        view.setBackgroundColor(android.support.v4.content.a.m(context, android.support.design.a.c.design_bottom_navigation_shadow_color));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(android.support.design.a.d.design_bottom_navigation_shadow_height)));
        addView(view);
    }

    private MenuInflater getMenuInflater() {
        if (this.mr == null) {
            this.mr = new android.support.v7.view.g(getContext());
        }
        return this.mr;
    }

    private ColorStateList ag(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListL = android.support.v7.c.a.b.l(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(android.support.v7.a.a.C0028a.colorPrimary, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateListL.getDefaultColor();
        return new ColorStateList(new int[][]{mq, ka, EMPTY_STATE_SET}, new int[]{colorStateListL.getColorForState(mq, defaultColor), i2, defaultColor});
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.mv = new Bundle();
        this.kB.q(savedState.mv);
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
        this.kB.r(savedState.mv);
    }

    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.BottomNavigationView.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: ah, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        Bundle mv;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            readFromParcel(parcel, classLoader);
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.mv);
        }

        private void readFromParcel(Parcel parcel, ClassLoader classLoader) {
            this.mv = parcel.readBundle(classLoader);
        }
    }
}
