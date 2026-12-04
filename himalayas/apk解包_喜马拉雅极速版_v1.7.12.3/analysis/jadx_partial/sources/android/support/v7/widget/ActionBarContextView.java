package android.support.v7.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends a {
    private TextView Uf;
    private View adk;
    private LinearLayout adl;
    private TextView adm;
    private int adn;
    private int ado;
    private boolean adp;
    private int adq;
    private CharSequence mSubtitle;
    private CharSequence mTitle;
    private View st;

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.support.v7.widget.a
    public /* bridge */ /* synthetic */ android.support.v4.view.x d(int i, long j) {
        return super.d(i, j);
    }

    @Override // android.support.v7.widget.a
    public /* bridge */ /* synthetic */ int getAnimatedVisibility() {
        return super.getAnimatedVisibility();
    }

    @Override // android.support.v7.widget.a
    public /* bridge */ /* synthetic */ int getContentHeight() {
        return super.getContentHeight();
    }

    @Override // android.support.v7.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onHoverEvent(MotionEvent motionEvent) {
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.support.v7.widget.a, android.view.View
    public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.support.v7.widget.a, android.view.View
    public /* bridge */ /* synthetic */ void setVisibility(int i) {
        super.setVisibility(i);
    }

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.support.v7.a.a.C0028a.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        be beVarA = be.a(context, attributeSet, android.support.v7.a.a.j.ActionMode, i, 0);
        android.support.v4.view.t.setBackground(this, beVarA.getDrawable(android.support.v7.a.a.j.ActionMode_background));
        this.adn = beVarA.getResourceId(android.support.v7.a.a.j.ActionMode_titleTextStyle, 0);
        this.ado = beVarA.getResourceId(android.support.v7.a.a.j.ActionMode_subtitleTextStyle, 0);
        this.acV = beVarA.getLayoutDimension(android.support.v7.a.a.j.ActionMode_height, 0);
        this.adq = beVarA.getResourceId(android.support.v7.a.a.j.ActionMode_closeItemLayout, android.support.v7.a.a.g.abc_action_mode_close_item_material);
        beVarA.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.acU != null) {
            this.acU.hideOverflowMenu();
            this.acU.mi();
        }
    }

    @Override // android.support.v7.widget.a
    public void setContentHeight(int i) {
        this.acV = i;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.st;
        if (view2 != null) {
            removeView(view2);
        }
        this.st = view;
        if (view != null && (linearLayout = this.adl) != null) {
            removeView(linearLayout);
            this.adl = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setTitle(CharSequence charSequence) {
        this.mTitle = charSequence;
        lU();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.mSubtitle = charSequence;
        lU();
    }

    public CharSequence getTitle() {
        return this.mTitle;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitle;
    }

    private void lU() {
        if (this.adl == null) {
            LayoutInflater.from(getContext()).inflate(android.support.v7.a.a.g.abc_action_bar_title_item, this);
            this.adl = (LinearLayout) getChildAt(getChildCount() - 1);
            this.Uf = (TextView) this.adl.findViewById(android.support.v7.a.a.f.action_bar_title);
            this.adm = (TextView) this.adl.findViewById(android.support.v7.a.a.f.action_bar_subtitle);
            if (this.adn != 0) {
                this.Uf.setTextAppearance(getContext(), this.adn);
            }
            if (this.ado != 0) {
                this.adm.setTextAppearance(getContext(), this.ado);
            }
        }
        this.Uf.setText(this.mTitle);
        this.adm.setText(this.mSubtitle);
        boolean z = !TextUtils.isEmpty(this.mTitle);
        boolean z2 = !TextUtils.isEmpty(this.mSubtitle);
        int i = 0;
        this.adm.setVisibility(z2 ? 0 : 8);
        LinearLayout linearLayout = this.adl;
        if (!z && !z2) {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (this.adl.getParent() == null) {
            addView(this.adl);
        }
    }

    public void e(android.support.v7.view.b bVar) {
        View view = this.adk;
        if (view == null) {
            this.adk = LayoutInflater.from(getContext()).inflate(this.adq, (ViewGroup) this, false);
            addView(this.adk);
        } else if (view.getParent() == null) {
            addView(this.adk);
        }
        this.adk.findViewById(android.support.v7.a.a.f.action_mode_close_button).setOnClickListener(new AnonymousClass1(bVar));
        android.support.v7.view.menu.j jVar = (android.support.v7.view.menu.j) bVar.getMenu();
        if (this.acU != null) {
            this.acU.mh();
        }
        this.acU = new ActionMenuPresenter(getContext());
        this.acU.ay(true);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        jVar.a(this.acU, this.acS);
        this.acT = (ActionMenuView) this.acU.d(this);
        android.support.v4.view.t.setBackground(this.acT, null);
        addView(this.acT, layoutParams);
    }

    /* JADX INFO: renamed from: android.support.v7.widget.ActionBarContextView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ android.support.v7.view.b adr;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ActionBarContextView.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v7.widget.ActionBarContextView$1", "android.view.View", "v", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2);
        }

        AnonymousClass1(android.support.v7.view.b bVar) {
            this.adr = bVar;
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            anonymousClass1.adr.finish();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new d(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void lV() {
        if (this.adk == null) {
            lW();
        }
    }

    public void lW() {
        removeAllViews();
        this.st = null;
        this.acT = null;
    }

    @Override // android.support.v7.widget.a
    public boolean showOverflowMenu() {
        if (this.acU != null) {
            return this.acU.showOverflowMenu();
        }
        return false;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if (View.MeasureSpec.getMode(i2) == 0) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.acV > 0 ? this.acV : View.MeasureSpec.getSize(i2);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingTop;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.adk;
        if (view != null) {
            int iA = a(view, paddingLeft, iMakeMeasureSpec, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.adk.getLayoutParams();
            paddingLeft = iA - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        if (this.acT != null && this.acT.getParent() == this) {
            paddingLeft = a(this.acT, paddingLeft, iMakeMeasureSpec, 0);
        }
        LinearLayout linearLayout = this.adl;
        if (linearLayout != null && this.st == null) {
            if (this.adp) {
                this.adl.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.adl.getMeasuredWidth();
                boolean z = measuredWidth <= paddingLeft;
                if (z) {
                    paddingLeft -= measuredWidth;
                }
                this.adl.setVisibility(z ? 0 : 8);
            } else {
                paddingLeft = a(linearLayout, paddingLeft, iMakeMeasureSpec, 0);
            }
        }
        View view2 = this.st;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i3 = layoutParams.width != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (layoutParams.width >= 0) {
                paddingLeft = Math.min(layoutParams.width, paddingLeft);
            }
            int i4 = layoutParams.height == -2 ? Integer.MIN_VALUE : 1073741824;
            if (layoutParams.height >= 0) {
                iMin = Math.min(layoutParams.height, iMin);
            }
            this.st.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i3), View.MeasureSpec.makeMeasureSpec(iMin, i4));
        }
        if (this.acV <= 0) {
            int childCount = getChildCount();
            int i5 = 0;
            for (int i6 = 0; i6 < childCount; i6++) {
                int measuredHeight = getChildAt(i6).getMeasuredHeight() + paddingTop;
                if (measuredHeight > i5) {
                    i5 = measuredHeight;
                }
            }
            setMeasuredDimension(size, i5);
            return;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iC;
        boolean zCN = bo.cN(this);
        int paddingRight = zCN ? (i3 - i) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i4 - i2) - getPaddingTop()) - getPaddingBottom();
        View view = this.adk;
        if (view == null || view.getVisibility() == 8) {
            iC = paddingRight;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.adk.getLayoutParams();
            int i5 = zCN ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i6 = zCN ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int iC2 = c(paddingRight, i5, zCN);
            iC = c(iC2 + a(this.adk, iC2, paddingTop, paddingTop2, zCN), i6, zCN);
        }
        LinearLayout linearLayout = this.adl;
        int iA = (linearLayout == null || this.st != null || linearLayout.getVisibility() == 8) ? iC : iC + a(this.adl, iC, paddingTop, paddingTop2, zCN);
        View view2 = this.st;
        if (view2 != null) {
            a(view2, iA, paddingTop, paddingTop2, zCN);
        }
        int paddingLeft = zCN ? getPaddingLeft() : (i3 - i) - getPaddingRight();
        if (this.acT != null) {
            a(this.acT, paddingLeft, paddingTop, paddingTop2, !zCN);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (accessibilityEvent.getEventType() == 32) {
            accessibilityEvent.setSource(this);
            accessibilityEvent.setClassName(getClass().getName());
            accessibilityEvent.setPackageName(getContext().getPackageName());
            accessibilityEvent.setContentDescription(this.mTitle);
            return;
        }
        super.onInitializeAccessibilityEvent(accessibilityEvent);
    }

    public void setTitleOptional(boolean z) {
        if (z != this.adp) {
            requestLayout();
        }
        this.adp = z;
    }

    public boolean isTitleOptional() {
        return this.adp;
    }
}
