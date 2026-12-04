package android.support.design.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.support.v4.view.t;
import android.support.v4.widget.m;
import android.support.v7.view.menu.l;
import android.support.v7.view.menu.s;
import android.support.v7.widget.LinearLayoutCompat;
import android.support.v7.widget.bi;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements s.a {
    private static final int[] ka = {R.attr.state_checked};
    private final int kN;
    private boolean kO;
    boolean kP;
    private final CheckedTextView kQ;
    private FrameLayout kR;
    private ColorStateList kS;
    private boolean kT;
    private Drawable kU;
    private final android.support.v4.view.a kV;
    private l kk;

    @Override // android.support.v7.view.menu.s.a
    public boolean bV() {
        return false;
    }

    public void setShortcut(boolean z, char c) {
    }

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.kV = new android.support.v4.view.a() { // from class: android.support.design.internal.NavigationMenuItemView.1
            @Override // android.support.v4.view.a
            public void a(View view, android.support.v4.view.a.b bVar) {
                super.a(view, bVar);
                bVar.setCheckable(NavigationMenuItemView.this.kP);
            }
        };
        setOrientation(0);
        LayoutInflater.from(context).inflate(android.support.design.a.h.design_navigation_menu_item, (ViewGroup) this, true);
        this.kN = context.getResources().getDimensionPixelSize(android.support.design.a.d.design_navigation_icon_size);
        this.kQ = (CheckedTextView) findViewById(android.support.design.a.f.design_menu_item_text);
        this.kQ.setDuplicateParentStateEnabled(true);
        t.a(this.kQ, this.kV);
    }

    @Override // android.support.v7.view.menu.s.a
    public void a(l lVar, int i) {
        this.kk = lVar;
        setVisibility(lVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            t.setBackground(this, cb());
        }
        setCheckable(lVar.isCheckable());
        setChecked(lVar.isChecked());
        setEnabled(lVar.isEnabled());
        setTitle(lVar.getTitle());
        setIcon(lVar.getIcon());
        setActionView(lVar.getActionView());
        setContentDescription(lVar.getContentDescription());
        bi.a(this, lVar.getTooltipText());
        ca();
    }

    private boolean bZ() {
        return this.kk.getTitle() == null && this.kk.getIcon() == null && this.kk.getActionView() != null;
    }

    private void ca() {
        if (bZ()) {
            this.kQ.setVisibility(8);
            FrameLayout frameLayout = this.kR;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                layoutParams.width = -1;
                this.kR.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.kQ.setVisibility(0);
        FrameLayout frameLayout2 = this.kR;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            layoutParams2.width = -2;
            this.kR.setLayoutParams(layoutParams2);
        }
    }

    public void recycle() {
        FrameLayout frameLayout = this.kR;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.kQ.setCompoundDrawables(null, null, null, null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.kR == null) {
                this.kR = (FrameLayout) ((ViewStub) findViewById(android.support.design.a.f.design_menu_item_action_area_stub)).inflate();
            }
            this.kR.removeAllViews();
            this.kR.addView(view);
        }
    }

    private StateListDrawable cb() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(android.support.v7.a.a.C0028a.colorControlHighlight, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(ka, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    @Override // android.support.v7.view.menu.s.a
    public l getItemData() {
        return this.kk;
    }

    public void setTitle(CharSequence charSequence) {
        this.kQ.setText(charSequence);
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.kP != z) {
            this.kP = z;
            this.kV.sendAccessibilityEvent(this.kQ, 2048);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.kQ.setChecked(z);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.kT) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = android.support.v4.a.a.a.k(drawable).mutate();
                android.support.v4.a.a.a.a(drawable, this.kS);
            }
            int i = this.kN;
            drawable.setBounds(0, 0, i, i);
        } else if (this.kO) {
            if (this.kU == null) {
                this.kU = android.support.v4.content.a.b.b(getResources(), android.support.design.a.e.navigation_empty_icon, getContext().getTheme());
                Drawable drawable2 = this.kU;
                if (drawable2 != null) {
                    int i2 = this.kN;
                    drawable2.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.kU;
        }
        m.a(this.kQ, drawable, null, null, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        l lVar = this.kk;
        if (lVar != null && lVar.isCheckable() && this.kk.isChecked()) {
            mergeDrawableStates(iArrOnCreateDrawableState, ka);
        }
        return iArrOnCreateDrawableState;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.kS = colorStateList;
        this.kT = this.kS != null;
        l lVar = this.kk;
        if (lVar != null) {
            setIcon(lVar.getIcon());
        }
    }

    public void setTextAppearance(int i) {
        m.b(this.kQ, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.kQ.setTextColor(colorStateList);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.kO = z;
    }
}
