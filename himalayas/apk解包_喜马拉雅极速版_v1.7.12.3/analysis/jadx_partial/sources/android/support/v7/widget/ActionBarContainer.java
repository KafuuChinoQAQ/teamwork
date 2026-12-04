package android.support.v7.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {
    Drawable aby;
    private boolean adb;
    private View adc;
    private View ade;
    private View adf;
    Drawable adg;
    Drawable adh;
    boolean adi;
    boolean adj;
    private int mHeight;

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        android.support.v4.view.t.setBackground(this, Build.VERSION.SDK_INT >= 21 ? new c(this) : new b(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.v7.a.a.j.ActionBar);
        this.aby = typedArrayObtainStyledAttributes.getDrawable(android.support.v7.a.a.j.ActionBar_background);
        this.adg = typedArrayObtainStyledAttributes.getDrawable(android.support.v7.a.a.j.ActionBar_backgroundStacked);
        this.mHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.a.a.j.ActionBar_height, -1);
        if (getId() == android.support.v7.a.a.f.split_action_bar) {
            this.adi = true;
            this.adh = typedArrayObtainStyledAttributes.getDrawable(android.support.v7.a.a.j.ActionBar_backgroundSplit);
        }
        typedArrayObtainStyledAttributes.recycle();
        boolean z = false;
        if (!this.adi ? !(this.aby != null || this.adg != null) : this.adh == null) {
            z = true;
        }
        setWillNotDraw(z);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.ade = findViewById(android.support.v7.a.a.f.action_bar);
        this.adf = findViewById(android.support.v7.a.a.f.action_context_bar);
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.aby;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.aby);
        }
        this.aby = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.ade;
            if (view != null) {
                this.aby.setBounds(view.getLeft(), this.ade.getTop(), this.ade.getRight(), this.ade.getBottom());
            }
        }
        boolean z = true;
        if (!this.adi ? this.aby != null || this.adg != null : this.adh != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.adg;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.adg);
        }
        this.adg = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.adj && (drawable2 = this.adg) != null) {
                drawable2.setBounds(this.adc.getLeft(), this.adc.getTop(), this.adc.getRight(), this.adc.getBottom());
            }
        }
        boolean z = true;
        if (!this.adi ? this.aby != null || this.adg != null : this.adh != null) {
            z = false;
        }
        setWillNotDraw(z);
        invalidate();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.adh;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.adh);
        }
        this.adh = drawable;
        boolean z = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.adi && (drawable2 = this.adh) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!this.adi ? !(this.aby != null || this.adg != null) : this.adh == null) {
            z = true;
        }
        setWillNotDraw(z);
        invalidate();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.aby;
        if (drawable != null) {
            drawable.setVisible(z, false);
        }
        Drawable drawable2 = this.adg;
        if (drawable2 != null) {
            drawable2.setVisible(z, false);
        }
        Drawable drawable3 = this.adh;
        if (drawable3 != null) {
            drawable3.setVisible(z, false);
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return (drawable == this.aby && !this.adi) || (drawable == this.adg && this.adj) || ((drawable == this.adh && this.adi) || super.verifyDrawable(drawable));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.aby;
        if (drawable != null && drawable.isStateful()) {
            this.aby.setState(getDrawableState());
        }
        Drawable drawable2 = this.adg;
        if (drawable2 != null && drawable2.isStateful()) {
            this.adg.setState(getDrawableState());
        }
        Drawable drawable3 = this.adh;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.adh.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.aby;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.adg;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.adh;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    public void setTransitioning(boolean z) {
        this.adb = z;
        setDescendantFocusability(z ? 393216 : 262144);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.adb || super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.adc;
        if (view != null) {
            removeView(view);
        }
        this.adc = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public View getTabContainer() {
        return this.adc;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i) {
        if (i != 0) {
            return super.startActionModeForChild(view, callback, i);
        }
        return null;
    }

    private boolean bz(View view) {
        return view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0;
    }

    private int bA(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int iBA;
        int i3;
        if (this.ade == null && View.MeasureSpec.getMode(i2) == Integer.MIN_VALUE && (i3 = this.mHeight) >= 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
        if (this.ade == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        View view = this.adc;
        if (view == null || view.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        if (!bz(this.ade)) {
            iBA = bA(this.ade);
        } else {
            iBA = !bz(this.adf) ? bA(this.adf) : 0;
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(iBA + bA(this.adc), mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i2) : Integer.MAX_VALUE));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Drawable drawable;
        super.onLayout(z, i, i2, i3, i4);
        View view = this.adc;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = (view == null || view.getVisibility() == 8) ? false : true;
        if (view != null && view.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            view.layout(i, (measuredHeight - view.getMeasuredHeight()) - layoutParams.bottomMargin, i3, measuredHeight - layoutParams.bottomMargin);
        }
        if (this.adi) {
            Drawable drawable2 = this.adh;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z2 = false;
            }
        } else {
            if (this.aby != null) {
                if (this.ade.getVisibility() == 0) {
                    this.aby.setBounds(this.ade.getLeft(), this.ade.getTop(), this.ade.getRight(), this.ade.getBottom());
                } else {
                    View view2 = this.adf;
                    if (view2 != null && view2.getVisibility() == 0) {
                        this.aby.setBounds(this.adf.getLeft(), this.adf.getTop(), this.adf.getRight(), this.adf.getBottom());
                    } else {
                        this.aby.setBounds(0, 0, 0, 0);
                    }
                }
                z3 = true;
            }
            this.adj = z4;
            if (!z4 || (drawable = this.adg) == null) {
                z2 = z3;
            } else {
                drawable.setBounds(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
        }
        if (z2) {
            invalidate();
        }
    }
}
