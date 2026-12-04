package android.support.v7.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.ximalaya.ting.android.xmtrace.PluginAgent;

/* JADX INFO: loaded from: classes.dex */
public class bg implements aa {
    Window.Callback WP;
    private ActionMenuPresenter acU;
    private int asD;
    private View asE;
    private Drawable asF;
    private Drawable asG;
    private boolean asH;
    private CharSequence asI;
    boolean asJ;
    private int asK;
    private int asL;
    private Drawable asM;
    private CharSequence mSubtitle;
    CharSequence mTitle;
    Toolbar om;
    private Drawable rt;
    private View st;

    @Override // android.support.v7.widget.aa
    public void setHomeButtonEnabled(boolean z) {
    }

    public bg(Toolbar toolbar, boolean z) {
        this(toolbar, z, android.support.v7.a.a.h.abc_action_bar_up_description, android.support.v7.a.a.e.abc_ic_ab_back_material);
    }

    public bg(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.asK = 0;
        this.asL = 0;
        this.om = toolbar;
        this.mTitle = toolbar.getTitle();
        this.mSubtitle = toolbar.getSubtitle();
        this.asH = this.mTitle != null;
        this.asG = toolbar.getNavigationIcon();
        be beVarA = be.a(toolbar.getContext(), null, android.support.v7.a.a.j.ActionBar, android.support.v7.a.a.C0028a.actionBarStyle, 0);
        this.asM = beVarA.getDrawable(android.support.v7.a.a.j.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence text = beVarA.getText(android.support.v7.a.a.j.ActionBar_title);
            if (!TextUtils.isEmpty(text)) {
                setTitle(text);
            }
            CharSequence text2 = beVarA.getText(android.support.v7.a.a.j.ActionBar_subtitle);
            if (!TextUtils.isEmpty(text2)) {
                setSubtitle(text2);
            }
            Drawable drawable2 = beVarA.getDrawable(android.support.v7.a.a.j.ActionBar_logo);
            if (drawable2 != null) {
                setLogo(drawable2);
            }
            Drawable drawable3 = beVarA.getDrawable(android.support.v7.a.a.j.ActionBar_icon);
            if (drawable3 != null) {
                setIcon(drawable3);
            }
            if (this.asG == null && (drawable = this.asM) != null) {
                setNavigationIcon(drawable);
            }
            setDisplayOptions(beVarA.getInt(android.support.v7.a.a.j.ActionBar_displayOptions, 0));
            int resourceId = beVarA.getResourceId(android.support.v7.a.a.j.ActionBar_customNavigationLayout, 0);
            if (resourceId != 0) {
                setCustomView(LayoutInflater.from(this.om.getContext()).inflate(resourceId, (ViewGroup) this.om, false));
                setDisplayOptions(this.asD | 16);
            }
            int layoutDimension = beVarA.getLayoutDimension(android.support.v7.a.a.j.ActionBar_height, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = this.om.getLayoutParams();
                layoutParams.height = layoutDimension;
                this.om.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.ActionBar_contentInsetStart, -1);
            int dimensionPixelOffset2 = beVarA.getDimensionPixelOffset(android.support.v7.a.a.j.ActionBar_contentInsetEnd, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                this.om.setContentInsetsRelative(Math.max(dimensionPixelOffset, 0), Math.max(dimensionPixelOffset2, 0));
            }
            int resourceId2 = beVarA.getResourceId(android.support.v7.a.a.j.ActionBar_titleTextStyle, 0);
            if (resourceId2 != 0) {
                Toolbar toolbar2 = this.om;
                toolbar2.setTitleTextAppearance(toolbar2.getContext(), resourceId2);
            }
            int resourceId3 = beVarA.getResourceId(android.support.v7.a.a.j.ActionBar_subtitleTextStyle, 0);
            if (resourceId3 != 0) {
                Toolbar toolbar3 = this.om;
                toolbar3.setSubtitleTextAppearance(toolbar3.getContext(), resourceId3);
            }
            int resourceId4 = beVarA.getResourceId(android.support.v7.a.a.j.ActionBar_popupTheme, 0);
            if (resourceId4 != 0) {
                this.om.setPopupTheme(resourceId4);
            }
        } else {
            this.asD = qY();
        }
        beVarA.recycle();
        eW(i);
        this.asI = this.om.getNavigationContentDescription();
        this.om.setNavigationOnClickListener(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: android.support.v7.widget.bg$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final android.support.v7.view.menu.a asN;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("ToolbarWidgetWrapper.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "android.support.v7.widget.ToolbarWidgetWrapper$1", "android.view.View", "v", "", "void"), 186);
        }

        AnonymousClass1() {
            this.asN = new android.support.v7.view.menu.a(bg.this.om.getContext(), 0, R.id.home, 0, 0, bg.this.mTitle);
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            if (bg.this.WP == null || !bg.this.asJ) {
                return;
            }
            bg.this.WP.onMenuItemSelected(0, anonymousClass1.asN);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new bh(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public void eW(int i) {
        if (i == this.asL) {
            return;
        }
        this.asL = i;
        if (TextUtils.isEmpty(this.om.getNavigationContentDescription())) {
            setNavigationContentDescription(this.asL);
        }
    }

    private int qY() {
        if (this.om.getNavigationIcon() == null) {
            return 11;
        }
        this.asM = this.om.getNavigationIcon();
        return 15;
    }

    @Override // android.support.v7.widget.aa
    public ViewGroup nj() {
        return this.om;
    }

    @Override // android.support.v7.widget.aa
    public Context getContext() {
        return this.om.getContext();
    }

    @Override // android.support.v7.widget.aa
    public boolean hasExpandedActionView() {
        return this.om.hasExpandedActionView();
    }

    @Override // android.support.v7.widget.aa
    public void collapseActionView() {
        this.om.collapseActionView();
    }

    @Override // android.support.v7.widget.aa
    public void setWindowCallback(Window.Callback callback) {
        this.WP = callback;
    }

    @Override // android.support.v7.widget.aa
    public void setWindowTitle(CharSequence charSequence) {
        if (this.asH) {
            return;
        }
        x(charSequence);
    }

    @Override // android.support.v7.widget.aa
    public CharSequence getTitle() {
        return this.om.getTitle();
    }

    public void setTitle(CharSequence charSequence) {
        this.asH = true;
        x(charSequence);
    }

    private void x(CharSequence charSequence) {
        this.mTitle = charSequence;
        if ((this.asD & 8) != 0) {
            this.om.setTitle(charSequence);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        this.mSubtitle = charSequence;
        if ((this.asD & 8) != 0) {
            this.om.setSubtitle(charSequence);
        }
    }

    @Override // android.support.v7.widget.aa
    public void nk() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // android.support.v7.widget.aa
    public void nl() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // android.support.v7.widget.aa
    public void setIcon(int i) {
        setIcon(i != 0 ? android.support.v7.c.a.b.k(getContext(), i) : null);
    }

    @Override // android.support.v7.widget.aa
    public void setIcon(Drawable drawable) {
        this.rt = drawable;
        qZ();
    }

    @Override // android.support.v7.widget.aa
    public void setLogo(int i) {
        setLogo(i != 0 ? android.support.v7.c.a.b.k(getContext(), i) : null);
    }

    public void setLogo(Drawable drawable) {
        this.asF = drawable;
        qZ();
    }

    private void qZ() {
        Drawable drawable;
        int i = this.asD;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.asF) == null) {
            drawable = this.rt;
        }
        this.om.setLogo(drawable);
    }

    @Override // android.support.v7.widget.aa
    public boolean mf() {
        return this.om.mf();
    }

    @Override // android.support.v7.widget.aa
    public boolean isOverflowMenuShowing() {
        return this.om.isOverflowMenuShowing();
    }

    @Override // android.support.v7.widget.aa
    public boolean mg() {
        return this.om.mg();
    }

    @Override // android.support.v7.widget.aa
    public boolean showOverflowMenu() {
        return this.om.showOverflowMenu();
    }

    @Override // android.support.v7.widget.aa
    public boolean hideOverflowMenu() {
        return this.om.hideOverflowMenu();
    }

    @Override // android.support.v7.widget.aa
    public void setMenuPrepared() {
        this.asJ = true;
    }

    @Override // android.support.v7.widget.aa
    public void setMenu(Menu menu, android.support.v7.view.menu.r.a aVar) {
        if (this.acU == null) {
            this.acU = new ActionMenuPresenter(this.om.getContext());
            this.acU.setId(android.support.v7.a.a.f.action_menu_presenter);
        }
        this.acU.a(aVar);
        this.om.setMenu((android.support.v7.view.menu.j) menu, this.acU);
    }

    @Override // android.support.v7.widget.aa
    public void dismissPopupMenus() {
        this.om.dismissPopupMenus();
    }

    @Override // android.support.v7.widget.aa
    public int getDisplayOptions() {
        return this.asD;
    }

    @Override // android.support.v7.widget.aa
    public void setDisplayOptions(int i) {
        View view;
        int i2 = this.asD ^ i;
        this.asD = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    rb();
                }
                ra();
            }
            if ((i2 & 3) != 0) {
                qZ();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.om.setTitle(this.mTitle);
                    this.om.setSubtitle(this.mSubtitle);
                } else {
                    this.om.setTitle((CharSequence) null);
                    this.om.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.st) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.om.addView(view);
            } else {
                this.om.removeView(view);
            }
        }
    }

    @Override // android.support.v7.widget.aa
    public void a(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.asE;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.om;
            if (parent == toolbar) {
                toolbar.removeView(this.asE);
            }
        }
        this.asE = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.asK != 2) {
            return;
        }
        this.om.addView(this.asE, 0);
        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.asE.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.gravity = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    @Override // android.support.v7.widget.aa
    public void setCollapsible(boolean z) {
        this.om.setCollapsible(z);
    }

    @Override // android.support.v7.widget.aa
    public int getNavigationMode() {
        return this.asK;
    }

    public void setCustomView(View view) {
        View view2 = this.st;
        if (view2 != null && (this.asD & 16) != 0) {
            this.om.removeView(view2);
        }
        this.st = view;
        if (view == null || (this.asD & 16) == 0) {
            return;
        }
        this.om.addView(this.st);
    }

    @Override // android.support.v7.widget.aa
    public android.support.v4.view.x d(final int i, long j) {
        return android.support.v4.view.t.ar(this.om).B(i == 0 ? 1.0f : 0.0f).l(j).a(new android.support.v4.view.z() { // from class: android.support.v7.widget.bg.2
            private boolean wT = false;

            @Override // android.support.v4.view.z, android.support.v4.view.y
            public void aO(View view) {
                bg.this.om.setVisibility(0);
            }

            @Override // android.support.v4.view.z, android.support.v4.view.y
            public void aP(View view) {
                if (this.wT) {
                    return;
                }
                bg.this.om.setVisibility(i);
            }

            @Override // android.support.v4.view.z, android.support.v4.view.y
            public void aQ(View view) {
                this.wT = true;
            }
        });
    }

    public void setNavigationIcon(Drawable drawable) {
        this.asG = drawable;
        ra();
    }

    private void ra() {
        if ((this.asD & 4) != 0) {
            Toolbar toolbar = this.om;
            Drawable drawable = this.asG;
            if (drawable == null) {
                drawable = this.asM;
            }
            toolbar.setNavigationIcon(drawable);
            return;
        }
        this.om.setNavigationIcon((Drawable) null);
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        this.asI = charSequence;
        rb();
    }

    public void setNavigationContentDescription(int i) {
        setNavigationContentDescription(i == 0 ? null : getContext().getString(i));
    }

    private void rb() {
        if ((this.asD & 4) != 0) {
            if (TextUtils.isEmpty(this.asI)) {
                this.om.setNavigationContentDescription(this.asL);
            } else {
                this.om.setNavigationContentDescription(this.asI);
            }
        }
    }

    @Override // android.support.v7.widget.aa
    public void setVisibility(int i) {
        this.om.setVisibility(i);
    }

    @Override // android.support.v7.widget.aa
    public void setMenuCallbacks(android.support.v7.view.menu.r.a aVar, android.support.v7.view.menu.j.a aVar2) {
        this.om.setMenuCallbacks(aVar, aVar2);
    }

    @Override // android.support.v7.widget.aa
    public Menu getMenu() {
        return this.om.getMenu();
    }
}
