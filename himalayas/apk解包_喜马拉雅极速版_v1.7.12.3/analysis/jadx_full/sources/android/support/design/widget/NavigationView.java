package android.support.design.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.design.internal.ScrimInsetsFrameLayout;
import android.support.v4.view.AbsSavedState;
import android.support.v4.view.ab;
import android.support.v4.view.t;
import android.support.v7.widget.be;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class NavigationView extends ScrimInsetsFrameLayout {
    private static final int[] ka = {R.attr.state_checked};
    private static final int[] mq = {-16842910};
    private int cD;
    private MenuInflater mr;
    private final android.support.design.internal.d qA;
    a qB;
    private final android.support.design.internal.c qz;

    public interface a {
        boolean b(MenuItem menuItem);
    }

    public NavigationView(Context context) {
        this(context, null);
    }

    public NavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationView(Context context, AttributeSet attributeSet, int i) {
        ColorStateList colorStateListAg;
        boolean z;
        int resourceId;
        super(context, attributeSet, i);
        this.qA = new android.support.design.internal.d();
        p.E(context);
        this.qz = new android.support.design.internal.c(context);
        be beVarA = be.a(context, attributeSet, android.support.design.a.k.NavigationView, i, android.support.design.a.j.Widget_Design_NavigationView);
        t.setBackground(this, beVarA.getDrawable(android.support.design.a.k.NavigationView_android_background));
        if (beVarA.hasValue(android.support.design.a.k.NavigationView_elevation)) {
            t.f(this, beVarA.getDimensionPixelSize(android.support.design.a.k.NavigationView_elevation, 0));
        }
        t.f(this, beVarA.getBoolean(android.support.design.a.k.NavigationView_android_fitsSystemWindows, false));
        this.cD = beVarA.getDimensionPixelSize(android.support.design.a.k.NavigationView_android_maxWidth, 0);
        if (beVarA.hasValue(android.support.design.a.k.NavigationView_itemIconTint)) {
            colorStateListAg = beVarA.getColorStateList(android.support.design.a.k.NavigationView_itemIconTint);
        } else {
            colorStateListAg = ag(R.attr.textColorSecondary);
        }
        if (beVarA.hasValue(android.support.design.a.k.NavigationView_itemTextAppearance)) {
            resourceId = beVarA.getResourceId(android.support.design.a.k.NavigationView_itemTextAppearance, 0);
            z = true;
        } else {
            z = false;
            resourceId = 0;
        }
        ColorStateList colorStateList = beVarA.hasValue(android.support.design.a.k.NavigationView_itemTextColor) ? beVarA.getColorStateList(android.support.design.a.k.NavigationView_itemTextColor) : null;
        if (!z && colorStateList == null) {
            colorStateList = ag(R.attr.textColorPrimary);
        }
        Drawable drawable = beVarA.getDrawable(android.support.design.a.k.NavigationView_itemBackground);
        this.qz.a(new android.support.v7.view.menu.j.a() { // from class: android.support.design.widget.NavigationView.1
            @Override // android.support.v7.view.menu.j.a
            public void b(android.support.v7.view.menu.j jVar) {
            }

            @Override // android.support.v7.view.menu.j.a
            public boolean a(android.support.v7.view.menu.j jVar, MenuItem menuItem) {
                return NavigationView.this.qB != null && NavigationView.this.qB.b(menuItem);
            }
        });
        this.qA.setId(1);
        this.qA.a(context, this.qz);
        this.qA.setItemIconTintList(colorStateListAg);
        if (z) {
            this.qA.setItemTextAppearance(resourceId);
        }
        this.qA.setItemTextColor(colorStateList);
        this.qA.setItemBackground(drawable);
        this.qz.a(this.qA);
        addView((View) this.qA.d(this));
        if (beVarA.hasValue(android.support.design.a.k.NavigationView_menu)) {
            inflateMenu(beVarA.getResourceId(android.support.design.a.k.NavigationView_menu, 0));
        }
        if (beVarA.hasValue(android.support.design.a.k.NavigationView_headerLayout)) {
            W(beVarA.getResourceId(android.support.design.a.k.NavigationView_headerLayout, 0));
        }
        beVarA.recycle();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.qD = new Bundle();
        this.qz.q(savedState.qD);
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
        this.qz.r(savedState.qD);
    }

    public void setNavigationItemSelectedListener(a aVar) {
        this.qB = aVar;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.cD), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(this.cD, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.support.design.internal.ScrimInsetsFrameLayout
    protected void b(ab abVar) {
        this.qA.a(abVar);
    }

    public void inflateMenu(int i) {
        this.qA.p(true);
        getMenuInflater().inflate(i, this.qz);
        this.qA.p(false);
        this.qA.o(false);
    }

    public Menu getMenu() {
        return this.qz;
    }

    public View W(int i) {
        return this.qA.W(i);
    }

    public int getHeaderCount() {
        return this.qA.getHeaderCount();
    }

    public ColorStateList getItemIconTintList() {
        return this.qA.cc();
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.qA.setItemIconTintList(colorStateList);
    }

    public ColorStateList getItemTextColor() {
        return this.qA.getItemTextColor();
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.qA.setItemTextColor(colorStateList);
    }

    public Drawable getItemBackground() {
        return this.qA.getItemBackground();
    }

    public void setItemBackgroundResource(int i) {
        setItemBackground(android.support.v4.content.a.k(getContext(), i));
    }

    public void setItemBackground(Drawable drawable) {
        this.qA.setItemBackground(drawable);
    }

    public void setCheckedItem(int i) {
        MenuItem menuItemFindItem = this.qz.findItem(i);
        if (menuItemFindItem != null) {
            this.qA.a((android.support.v7.view.menu.l) menuItemFindItem);
        }
    }

    public void setItemTextAppearance(int i) {
        this.qA.setItemTextAppearance(i);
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

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.design.widget.NavigationView.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aE, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        public Bundle qD;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.qD = parcel.readBundle(classLoader);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.support.v4.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.qD);
        }
    }
}
