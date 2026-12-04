package android.support.design.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.view.ab;
import android.support.v4.view.t;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    ab lG;
    private int oA;
    private boolean oB;
    private ValueAnimator oC;
    private long oD;
    private int oE;
    private AppBarLayout.a oF;
    int oG;
    private boolean ok;
    private int ol;
    private Toolbar om;
    private View on;
    private View oo;
    private int op;
    private int oq;
    private int or;
    private int ot;
    private final Rect ou;
    final g ov;
    private boolean ow;
    private boolean ox;
    private Drawable oy;
    Drawable oz;

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ok = true;
        this.ou = new Rect();
        this.oE = -1;
        p.E(context);
        this.ov = new g(this);
        this.ov.a(android.support.design.widget.a.lA);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.CollapsingToolbarLayout, i, android.support.design.a.j.Widget_Design_CollapsingToolbar);
        this.ov.an(typedArrayObtainStyledAttributes.getInt(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        this.ov.ao(typedArrayObtainStyledAttributes.getInt(android.support.design.a.k.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.ot = dimensionPixelSize;
        this.or = dimensionPixelSize;
        this.oq = dimensionPixelSize;
        this.op = dimensionPixelSize;
        if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleMarginStart)) {
            this.op = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleMarginStart, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleMarginEnd)) {
            this.or = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleMarginEnd, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleMarginTop)) {
            this.oq = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleMarginTop, 0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleMarginBottom)) {
            this.ot = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleMarginBottom, 0);
        }
        this.ow = typedArrayObtainStyledAttributes.getBoolean(android.support.design.a.k.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayObtainStyledAttributes.getText(android.support.design.a.k.CollapsingToolbarLayout_title));
        this.ov.aq(android.support.design.a.j.TextAppearance_Design_CollapsingToolbar_Expanded);
        this.ov.ap(android.support.v7.a.a.i.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleTextAppearance)) {
            this.ov.aq(typedArrayObtainStyledAttributes.getResourceId(android.support.design.a.k.CollapsingToolbarLayout_expandedTitleTextAppearance, 0));
        }
        if (typedArrayObtainStyledAttributes.hasValue(android.support.design.a.k.CollapsingToolbarLayout_collapsedTitleTextAppearance)) {
            this.ov.ap(typedArrayObtainStyledAttributes.getResourceId(android.support.design.a.k.CollapsingToolbarLayout_collapsedTitleTextAppearance, 0));
        }
        this.oE = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.design.a.k.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        this.oD = typedArrayObtainStyledAttributes.getInt(android.support.design.a.k.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(android.support.design.a.k.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(android.support.design.a.k.CollapsingToolbarLayout_statusBarScrim));
        this.ol = typedArrayObtainStyledAttributes.getResourceId(android.support.design.a.k.CollapsingToolbarLayout_toolbarId, -1);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        t.a(this, new android.support.v4.view.n() { // from class: android.support.design.widget.CollapsingToolbarLayout.1
            @Override // android.support.v4.view.n
            public ab a(View view, ab abVar) {
                return CollapsingToolbarLayout.this.c(abVar);
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object parent = getParent();
        if (parent instanceof AppBarLayout) {
            t.f(this, t.ax((View) parent));
            if (this.oF == null) {
                this.oF = new a();
            }
            ((AppBarLayout) parent).a(this.oF);
            t.aw(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.a aVar = this.oF;
        if (aVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).b(aVar);
        }
        super.onDetachedFromWindow();
    }

    ab c(ab abVar) {
        ab abVar2 = t.ax(this) ? abVar : null;
        if (!android.support.v4.f.i.equals(this.lG, abVar2)) {
            this.lG = abVar2;
            requestLayout();
        }
        return abVar.hU();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        cN();
        if (this.om == null && (drawable = this.oy) != null && this.oA > 0) {
            drawable.mutate().setAlpha(this.oA);
            this.oy.draw(canvas);
        }
        if (this.ow && this.ox) {
            this.ov.draw(canvas);
        }
        if (this.oz == null || this.oA <= 0) {
            return;
        }
        ab abVar = this.lG;
        int systemWindowInsetTop = abVar != null ? abVar.getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.oz.setBounds(0, -this.oG, getWidth(), systemWindowInsetTop - this.oG);
            this.oz.mutate().setAlpha(this.oA);
            this.oz.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        if (this.oy == null || this.oA <= 0 || !q(view)) {
            z = false;
        } else {
            this.oy.mutate().setAlpha(this.oA);
            this.oy.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.oy;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
        }
    }

    private void cN() {
        if (this.ok) {
            Toolbar toolbar = null;
            this.om = null;
            this.on = null;
            int i = this.ol;
            if (i != -1) {
                this.om = (Toolbar) findViewById(i);
                Toolbar toolbar2 = this.om;
                if (toolbar2 != null) {
                    this.on = r(toolbar2);
                }
            }
            if (this.om == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if (childAt instanceof Toolbar) {
                        toolbar = (Toolbar) childAt;
                        break;
                    }
                }
                this.om = toolbar;
            }
            cO();
            this.ok = false;
        }
    }

    private boolean q(View view) {
        View view2 = this.on;
        if (view2 == null || view2 == this) {
            if (view == this.om) {
                return true;
            }
        } else if (view == view2) {
            return true;
        }
        return false;
    }

    private View r(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    private void cO() {
        View view;
        if (!this.ow && (view = this.oo) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.oo);
            }
        }
        if (!this.ow || this.om == null) {
            return;
        }
        if (this.oo == null) {
            this.oo = new View(getContext());
        }
        if (this.oo.getParent() == null) {
            this.om.addView(this.oo, -1, -1);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        cN();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        ab abVar = this.lG;
        int systemWindowInsetTop = abVar != null ? abVar.getSystemWindowInsetTop() : 0;
        if (mode != 0 || systemWindowInsetTop <= 0) {
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + systemWindowInsetTop, 1073741824));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        int titleMarginStart;
        int titleMarginEnd;
        super.onLayout(z, i, i2, i3, i4);
        ab abVar = this.lG;
        if (abVar != null) {
            int systemWindowInsetTop = abVar.getSystemWindowInsetTop();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!t.ax(childAt) && childAt.getTop() < systemWindowInsetTop) {
                    t.t(childAt, systemWindowInsetTop);
                }
            }
        }
        if (this.ow && (view = this.oo) != null) {
            this.ox = t.aH(view) && this.oo.getVisibility() == 0;
            if (this.ox) {
                boolean z2 = t.al(this) == 1;
                View view2 = this.on;
                if (view2 == null) {
                    view2 = this.om;
                }
                int iU = u(view2);
                android.support.v4.widget.q.b(this, this.oo, this.ou);
                g gVar = this.ov;
                int i6 = this.ou.left;
                if (z2) {
                    titleMarginStart = this.om.getTitleMarginEnd();
                } else {
                    titleMarginStart = this.om.getTitleMarginStart();
                }
                int i7 = i6 + titleMarginStart;
                int titleMarginTop = this.ou.top + iU + this.om.getTitleMarginTop();
                int i8 = this.ou.right;
                if (z2) {
                    titleMarginEnd = this.om.getTitleMarginStart();
                } else {
                    titleMarginEnd = this.om.getTitleMarginEnd();
                }
                gVar.e(i7, titleMarginTop, i8 + titleMarginEnd, (this.ou.bottom + iU) - this.om.getTitleMarginBottom());
                this.ov.d(z2 ? this.or : this.op, this.ou.top + this.oq, (i3 - i) - (z2 ? this.op : this.or), (i4 - i2) - this.ot);
                this.ov.cK();
            }
        }
        int childCount2 = getChildCount();
        for (int i9 = 0; i9 < childCount2; i9++) {
            t(getChildAt(i9)).dX();
        }
        if (this.om != null) {
            if (this.ow && TextUtils.isEmpty(this.ov.getText())) {
                this.ov.setText(this.om.getTitle());
            }
            View view3 = this.on;
            if (view3 == null || view3 == this) {
                setMinimumHeight(s(this.om));
            } else {
                setMinimumHeight(s(view3));
            }
        }
        cQ();
    }

    private static int s(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            return view.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
        }
        return view.getHeight();
    }

    static q t(View view) {
        q qVar = (q) view.getTag(android.support.design.a.f.view_offset_helper);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(view);
        view.setTag(android.support.design.a.f.view_offset_helper, qVar2);
        return qVar2;
    }

    public void setTitle(CharSequence charSequence) {
        this.ov.setText(charSequence);
    }

    public CharSequence getTitle() {
        if (this.ow) {
            return this.ov.getText();
        }
        return null;
    }

    public void setTitleEnabled(boolean z) {
        if (z != this.ow) {
            this.ow = z;
            cO();
            requestLayout();
        }
    }

    public void setScrimsShown(boolean z) {
        setScrimsShown(z, t.aE(this) && !isInEditMode());
    }

    public void setScrimsShown(boolean z, boolean z2) {
        if (this.oB != z) {
            if (z2) {
                as(z ? 255 : 0);
            } else {
                setScrimAlpha(z ? 255 : 0);
            }
            this.oB = z;
        }
    }

    private void as(int i) {
        cN();
        ValueAnimator valueAnimator = this.oC;
        if (valueAnimator == null) {
            this.oC = new ValueAnimator();
            this.oC.setDuration(this.oD);
            this.oC.setInterpolator(i > this.oA ? android.support.design.widget.a.ly : android.support.design.widget.a.lz);
            this.oC.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: android.support.design.widget.CollapsingToolbarLayout.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                }
            });
        } else if (valueAnimator.isRunning()) {
            this.oC.cancel();
        }
        this.oC.setIntValues(this.oA, i);
        this.oC.start();
    }

    void setScrimAlpha(int i) {
        Toolbar toolbar;
        if (i != this.oA) {
            if (this.oy != null && (toolbar = this.om) != null) {
                t.aj(toolbar);
            }
            this.oA = i;
            t.aj(this);
        }
    }

    int getScrimAlpha() {
        return this.oA;
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.oy;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.oy = drawable != null ? drawable.mutate() : null;
            Drawable drawable3 = this.oy;
            if (drawable3 != null) {
                drawable3.setBounds(0, 0, getWidth(), getHeight());
                this.oy.setCallback(this);
                this.oy.setAlpha(this.oA);
            }
            t.aj(this);
        }
    }

    public void setContentScrimColor(int i) {
        setContentScrim(new ColorDrawable(i));
    }

    public void setContentScrimResource(int i) {
        setContentScrim(android.support.v4.content.a.k(getContext(), i));
    }

    public Drawable getContentScrim() {
        return this.oy;
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.oz;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.oz = drawable != null ? drawable.mutate() : null;
            Drawable drawable3 = this.oz;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.oz.setState(getDrawableState());
                }
                android.support.v4.a.a.a.b(this.oz, t.al(this));
                this.oz.setVisible(getVisibility() == 0, false);
                this.oz.setCallback(this);
                this.oz.setAlpha(this.oA);
            }
            t.aj(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.oz;
        boolean state = false;
        if (drawable != null && drawable.isStateful()) {
            state = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.oy;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        g gVar = this.ov;
        if (gVar != null) {
            state |= gVar.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.oy || drawable == this.oz;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        boolean z = i == 0;
        Drawable drawable = this.oz;
        if (drawable != null && drawable.isVisible() != z) {
            this.oz.setVisible(z, false);
        }
        Drawable drawable2 = this.oy;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.oy.setVisible(z, false);
    }

    public void setStatusBarScrimColor(int i) {
        setStatusBarScrim(new ColorDrawable(i));
    }

    public void setStatusBarScrimResource(int i) {
        setStatusBarScrim(android.support.v4.content.a.k(getContext(), i));
    }

    public Drawable getStatusBarScrim() {
        return this.oz;
    }

    public void setCollapsedTitleTextAppearance(int i) {
        this.ov.ap(i);
    }

    public void setCollapsedTitleTextColor(int i) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.ov.b(colorStateList);
    }

    public void setCollapsedTitleGravity(int i) {
        this.ov.ao(i);
    }

    public int getCollapsedTitleGravity() {
        return this.ov.cA();
    }

    public void setExpandedTitleTextAppearance(int i) {
        this.ov.aq(i);
    }

    public void setExpandedTitleColor(int i) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i));
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.ov.c(colorStateList);
    }

    public void setExpandedTitleGravity(int i) {
        this.ov.an(i);
    }

    public int getExpandedTitleGravity() {
        return this.ov.cz();
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.ov.a(typeface);
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.ov.cB();
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.ov.b(typeface);
    }

    public Typeface getExpandedTitleTypeface() {
        return this.ov.cC();
    }

    public void setExpandedTitleMargin(int i, int i2, int i3, int i4) {
        this.op = i;
        this.oq = i2;
        this.or = i3;
        this.ot = i4;
        requestLayout();
    }

    public int getExpandedTitleMarginStart() {
        return this.op;
    }

    public void setExpandedTitleMarginStart(int i) {
        this.op = i;
        requestLayout();
    }

    public int getExpandedTitleMarginTop() {
        return this.oq;
    }

    public void setExpandedTitleMarginTop(int i) {
        this.oq = i;
        requestLayout();
    }

    public int getExpandedTitleMarginEnd() {
        return this.or;
    }

    public void setExpandedTitleMarginEnd(int i) {
        this.or = i;
        requestLayout();
    }

    public int getExpandedTitleMarginBottom() {
        return this.ot;
    }

    public void setExpandedTitleMarginBottom(int i) {
        this.ot = i;
        requestLayout();
    }

    public void setScrimVisibleHeightTrigger(int i) {
        if (this.oE != i) {
            this.oE = i;
            cQ();
        }
    }

    public int getScrimVisibleHeightTrigger() {
        int i = this.oE;
        if (i >= 0) {
            return i;
        }
        ab abVar = this.lG;
        int systemWindowInsetTop = abVar != null ? abVar.getSystemWindowInsetTop() : 0;
        int iAq = t.aq(this);
        if (iAq > 0) {
            return Math.min((iAq * 2) + systemWindowInsetTop, getHeight());
        }
        return getHeight() / 3;
    }

    public void setScrimAnimationDuration(long j) {
        this.oD = j;
    }

    public long getScrimAnimationDuration() {
        return this.oD;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: cP, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends FrameLayout.LayoutParams {
        int oI;
        float oJ;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.oI = 0;
            this.oJ = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, android.support.design.a.k.CollapsingToolbarLayout_Layout);
            this.oI = typedArrayObtainStyledAttributes.getInt(android.support.design.a.k.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            p(typedArrayObtainStyledAttributes.getFloat(android.support.design.a.k.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.oI = 0;
            this.oJ = 0.5f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.oI = 0;
            this.oJ = 0.5f;
        }

        public void p(float f) {
            this.oJ = f;
        }
    }

    final void cQ() {
        if (this.oy == null && this.oz == null) {
            return;
        }
        setScrimsShown(getHeight() + this.oG < getScrimVisibleHeightTrigger());
    }

    final int u(View view) {
        return ((getHeight() - t(view).dZ()) - view.getHeight()) - ((LayoutParams) view.getLayoutParams()).bottomMargin;
    }

    private class a implements AppBarLayout.a {
        a() {
        }

        @Override // android.support.design.widget.AppBarLayout.a
        public void d(AppBarLayout appBarLayout, int i) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.oG = i;
            int systemWindowInsetTop = collapsingToolbarLayout.lG != null ? CollapsingToolbarLayout.this.lG.getSystemWindowInsetTop() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i2);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                q qVarT = CollapsingToolbarLayout.t(childAt);
                switch (layoutParams.oI) {
                    case 1:
                        qVarT.Z(android.support.v4.c.a.d(-i, 0, CollapsingToolbarLayout.this.u(childAt)));
                        break;
                    case 2:
                        qVarT.Z(Math.round((-i) * layoutParams.oJ));
                        break;
                }
            }
            CollapsingToolbarLayout.this.cQ();
            if (CollapsingToolbarLayout.this.oz != null && systemWindowInsetTop > 0) {
                t.aj(CollapsingToolbarLayout.this);
            }
            CollapsingToolbarLayout.this.ov.k(Math.abs(i) / ((CollapsingToolbarLayout.this.getHeight() - t.aq(CollapsingToolbarLayout.this)) - systemWindowInsetTop));
        }
    }
}
