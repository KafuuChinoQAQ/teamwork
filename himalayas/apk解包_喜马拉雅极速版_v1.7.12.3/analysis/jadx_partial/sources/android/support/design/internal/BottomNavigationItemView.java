package android.support.design.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.v4.view.r;
import android.support.v4.view.t;
import android.support.v7.view.menu.l;
import android.support.v7.view.menu.s;
import android.support.v7.widget.bi;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationItemView extends FrameLayout implements s.a {
    private static final int[] ka = {R.attr.state_checked};
    private final int kb;
    private final int kc;
    private final float kd;
    private final float ke;
    private boolean kf;
    private ImageView kg;
    private final TextView kh;
    private final TextView ki;
    private int kj;
    private l kk;
    private ColorStateList kl;

    @Override // android.support.v7.view.menu.s.a
    public boolean bV() {
        return false;
    }

    public void setShortcut(boolean z, char c) {
    }

    public BottomNavigationItemView(Context context) {
        this(context, null);
    }

    public BottomNavigationItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BottomNavigationItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.kj = -1;
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(android.support.design.a.d.design_bottom_navigation_text_size);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(android.support.design.a.d.design_bottom_navigation_active_text_size);
        this.kb = resources.getDimensionPixelSize(android.support.design.a.d.design_bottom_navigation_margin);
        this.kc = dimensionPixelSize - dimensionPixelSize2;
        float f = dimensionPixelSize2;
        float f2 = dimensionPixelSize;
        this.kd = (f * 1.0f) / f2;
        this.ke = (f2 * 1.0f) / f;
        LayoutInflater.from(context).inflate(android.support.design.a.h.design_bottom_navigation_item, (ViewGroup) this, true);
        setBackgroundResource(android.support.design.a.e.design_bottom_navigation_item_background);
        this.kg = (ImageView) findViewById(android.support.design.a.f.icon);
        this.kh = (TextView) findViewById(android.support.design.a.f.smallLabel);
        this.ki = (TextView) findViewById(android.support.design.a.f.largeLabel);
    }

    @Override // android.support.v7.view.menu.s.a
    public void a(l lVar, int i) {
        this.kk = lVar;
        setCheckable(lVar.isCheckable());
        setChecked(lVar.isChecked());
        setEnabled(lVar.isEnabled());
        setIcon(lVar.getIcon());
        setTitle(lVar.getTitle());
        setId(lVar.getItemId());
        setContentDescription(lVar.getContentDescription());
        bi.a(this, lVar.getTooltipText());
    }

    public void setItemPosition(int i) {
        this.kj = i;
    }

    public int getItemPosition() {
        return this.kj;
    }

    public void setShiftingMode(boolean z) {
        this.kf = z;
    }

    @Override // android.support.v7.view.menu.s.a
    public l getItemData() {
        return this.kk;
    }

    public void setTitle(CharSequence charSequence) {
        this.kh.setText(charSequence);
        this.ki.setText(charSequence);
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        TextView textView = this.ki;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.ki;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.kh;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.kh;
        textView4.setPivotY(textView4.getBaseline());
        if (this.kf) {
            if (z) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.kg.getLayoutParams();
                layoutParams.gravity = 49;
                layoutParams.topMargin = this.kb;
                this.kg.setLayoutParams(layoutParams);
                this.ki.setVisibility(0);
                this.ki.setScaleX(1.0f);
                this.ki.setScaleY(1.0f);
            } else {
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.kg.getLayoutParams();
                layoutParams2.gravity = 17;
                layoutParams2.topMargin = this.kb;
                this.kg.setLayoutParams(layoutParams2);
                this.ki.setVisibility(4);
                this.ki.setScaleX(0.5f);
                this.ki.setScaleY(0.5f);
            }
            this.kh.setVisibility(4);
        } else if (z) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.kg.getLayoutParams();
            layoutParams3.gravity = 49;
            layoutParams3.topMargin = this.kb + this.kc;
            this.kg.setLayoutParams(layoutParams3);
            this.ki.setVisibility(0);
            this.kh.setVisibility(4);
            this.ki.setScaleX(1.0f);
            this.ki.setScaleY(1.0f);
            this.kh.setScaleX(this.kd);
            this.kh.setScaleY(this.kd);
        } else {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.kg.getLayoutParams();
            layoutParams4.gravity = 49;
            layoutParams4.topMargin = this.kb;
            this.kg.setLayoutParams(layoutParams4);
            this.ki.setVisibility(4);
            this.kh.setVisibility(0);
            this.ki.setScaleX(this.ke);
            this.ki.setScaleY(this.ke);
            this.kh.setScaleX(1.0f);
            this.kh.setScaleY(1.0f);
        }
        refreshDrawableState();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.kh.setEnabled(z);
        this.ki.setEnabled(z);
        this.kg.setEnabled(z);
        if (z) {
            t.a(this, r.n(getContext(), 1002));
        } else {
            t.a(this, (r) null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        l lVar = this.kk;
        if (lVar != null && lVar.isCheckable() && this.kk.isChecked()) {
            mergeDrawableStates(iArrOnCreateDrawableState, ka);
        }
        return iArrOnCreateDrawableState;
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = android.support.v4.a.a.a.k(drawable).mutate();
            android.support.v4.a.a.a.a(drawable, this.kl);
        }
        this.kg.setImageDrawable(drawable);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.kl = colorStateList;
        l lVar = this.kk;
        if (lVar != null) {
            setIcon(lVar.getIcon());
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.kh.setTextColor(colorStateList);
        this.ki.setTextColor(colorStateList);
    }

    public void setItemBackground(int i) {
        t.setBackground(this, i == 0 ? null : android.support.v4.content.a.k(getContext(), i));
    }
}
