package android.support.v7.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.support.v4.view.t;
import android.support.v4.view.x;
import android.support.v4.view.y;
import android.support.v4.view.z;
import android.support.v7.widget.ActionBarContainer;
import android.support.v7.widget.ActionBarContextView;
import android.support.v7.widget.ActionBarOverlayLayout;
import android.support.v7.widget.ScrollingTabContainerView;
import android.support.v7.widget.Toolbar;
import android.support.v7.widget.aa;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class q extends ActionBar implements ActionBarOverlayLayout.a {
    static final /* synthetic */ boolean XH = !q.class.desiredAssertionStatus();
    private static final Interpolator Xh = new AccelerateInterpolator();
    private static final Interpolator Xi = new DecelerateInterpolator();
    private Dialog BO;
    aa WO;
    private boolean WR;
    android.support.v7.view.h XB;
    private boolean XC;
    boolean XD;
    private Context Xj;
    ActionBarOverlayLayout Xk;
    ActionBarContainer Xl;
    ActionBarContextView Xm;
    View Xn;
    ScrollingTabContainerView Xo;
    private boolean Xq;
    a Xr;
    android.support.v7.view.b Xs;
    android.support.v7.view.b.a Xt;
    private boolean Xu;
    boolean Xx;
    boolean Xy;
    private boolean Xz;
    private Activity mActivity;
    Context mContext;
    private ArrayList<Object> rw = new ArrayList<>();
    private int Xp = -1;
    private ArrayList<ActionBar.a> WS = new ArrayList<>();
    private int Xv = 0;
    boolean Xw = true;
    private boolean XA = true;
    final y XE = new z() { // from class: android.support.v7.app.q.1
        @Override // android.support.v4.view.z, android.support.v4.view.y
        public void aP(View view) {
            if (q.this.Xw && q.this.Xn != null) {
                q.this.Xn.setTranslationY(0.0f);
                q.this.Xl.setTranslationY(0.0f);
            }
            q.this.Xl.setVisibility(8);
            q.this.Xl.setTransitioning(false);
            q qVar = q.this;
            qVar.XB = null;
            qVar.jN();
            if (q.this.Xk != null) {
                t.aw(q.this.Xk);
            }
        }
    };
    final y XF = new z() { // from class: android.support.v7.app.q.2
        @Override // android.support.v4.view.z, android.support.v4.view.y
        public void aP(View view) {
            q qVar = q.this;
            qVar.XB = null;
            qVar.Xl.requestLayout();
        }
    };
    final android.support.v4.view.aa XG = new android.support.v4.view.aa() { // from class: android.support.v7.app.q.3
        @Override // android.support.v4.view.aa
        public void aR(View view) {
            ((View) q.this.Xl.getParent()).invalidate();
        }
    };

    static boolean c(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    @Override // android.support.v7.widget.ActionBarOverlayLayout.a
    public void jU() {
    }

    public q(Activity activity, boolean z) {
        this.mActivity = activity;
        View decorView = activity.getWindow().getDecorView();
        bv(decorView);
        if (z) {
            return;
        }
        this.Xn = decorView.findViewById(R.id.content);
    }

    public q(Dialog dialog) {
        this.BO = dialog;
        bv(dialog.getWindow().getDecorView());
    }

    private void bv(View view) {
        this.Xk = (ActionBarOverlayLayout) view.findViewById(android.support.v7.a.a.f.decor_content_parent);
        ActionBarOverlayLayout actionBarOverlayLayout = this.Xk;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.WO = bw(view.findViewById(android.support.v7.a.a.f.action_bar));
        this.Xm = (ActionBarContextView) view.findViewById(android.support.v7.a.a.f.action_context_bar);
        this.Xl = (ActionBarContainer) view.findViewById(android.support.v7.a.a.f.action_bar_container);
        aa aaVar = this.WO;
        if (aaVar == null || this.Xm == null || this.Xl == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.mContext = aaVar.getContext();
        boolean z = (this.WO.getDisplayOptions() & 4) != 0;
        if (z) {
            this.Xq = true;
        }
        android.support.v7.view.a aVarS = android.support.v7.view.a.S(this.mContext);
        setHomeButtonEnabled(aVarS.kK() || z);
        ai(aVarS.kI());
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(null, android.support.v7.a.a.j.ActionBar, android.support.v7.a.a.C0028a.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.ActionBar_hideOnContentScroll, false)) {
            setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(android.support.v7.a.a.j.ActionBar_elevation, 0);
        if (dimensionPixelSize != 0) {
            setElevation(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private aa bw(View view) {
        if (view instanceof aa) {
            return (aa) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view);
        throw new IllegalStateException(sb.toString() != null ? view.getClass().getSimpleName() : "null");
    }

    @Override // android.support.v7.app.ActionBar
    public void setElevation(float f) {
        t.f(this.Xl, f);
    }

    @Override // android.support.v7.app.ActionBar
    public void onConfigurationChanged(Configuration configuration) {
        ai(android.support.v7.view.a.S(this.mContext).kI());
    }

    private void ai(boolean z) {
        this.Xu = z;
        if (!this.Xu) {
            this.WO.a(null);
            this.Xl.setTabContainer(this.Xo);
        } else {
            this.Xl.setTabContainer(null);
            this.WO.a(this.Xo);
        }
        boolean z2 = getNavigationMode() == 2;
        ScrollingTabContainerView scrollingTabContainerView = this.Xo;
        if (scrollingTabContainerView != null) {
            if (z2) {
                scrollingTabContainerView.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.Xk;
                if (actionBarOverlayLayout != null) {
                    t.aw(actionBarOverlayLayout);
                }
            } else {
                scrollingTabContainerView.setVisibility(8);
            }
        }
        this.WO.setCollapsible(!this.Xu && z2);
        this.Xk.setHasNonEmbeddedTabs(!this.Xu && z2);
    }

    void jN() {
        android.support.v7.view.b.a aVar = this.Xt;
        if (aVar != null) {
            aVar.c(this.Xs);
            this.Xs = null;
            this.Xt = null;
        }
    }

    @Override // android.support.v7.widget.ActionBarOverlayLayout.a
    public void onWindowVisibilityChanged(int i) {
        this.Xv = i;
    }

    @Override // android.support.v7.app.ActionBar
    public void ag(boolean z) {
        android.support.v7.view.h hVar;
        this.XC = z;
        if (z || (hVar = this.XB) == null) {
            return;
        }
        hVar.cancel();
    }

    @Override // android.support.v7.app.ActionBar
    public void ah(boolean z) {
        if (z == this.WR) {
            return;
        }
        this.WR = z;
        int size = this.WS.size();
        for (int i = 0; i < size; i++) {
            this.WS.get(i).onMenuVisibilityChanged(z);
        }
    }

    public void setDisplayHomeAsUpEnabled(boolean z) {
        setDisplayOptions(z ? 4 : 0, 4);
    }

    @Override // android.support.v7.app.ActionBar
    public void setHomeButtonEnabled(boolean z) {
        this.WO.setHomeButtonEnabled(z);
    }

    @Override // android.support.v7.app.ActionBar
    public void setWindowTitle(CharSequence charSequence) {
        this.WO.setWindowTitle(charSequence);
    }

    public void setDisplayOptions(int i, int i2) {
        int displayOptions = this.WO.getDisplayOptions();
        if ((i2 & 4) != 0) {
            this.Xq = true;
        }
        this.WO.setDisplayOptions((i & i2) | ((i2 ^ (-1)) & displayOptions));
    }

    public int getNavigationMode() {
        return this.WO.getNavigationMode();
    }

    @Override // android.support.v7.app.ActionBar
    public int getDisplayOptions() {
        return this.WO.getDisplayOptions();
    }

    @Override // android.support.v7.app.ActionBar
    public android.support.v7.view.b a(android.support.v7.view.b.a aVar) {
        a aVar2 = this.Xr;
        if (aVar2 != null) {
            aVar2.finish();
        }
        this.Xk.setHideOnContentScrollEnabled(false);
        this.Xm.lW();
        a aVar3 = new a(this.Xm.getContext(), aVar);
        if (!aVar3.jV()) {
            return null;
        }
        this.Xr = aVar3;
        aVar3.invalidate();
        this.Xm.e(aVar3);
        an(true);
        this.Xm.sendAccessibilityEvent(32);
        return aVar3;
    }

    @Override // android.support.v7.widget.ActionBarOverlayLayout.a
    public void aj(boolean z) {
        this.Xw = z;
    }

    private void jO() {
        if (this.Xz) {
            return;
        }
        this.Xz = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.Xk;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        ak(false);
    }

    @Override // android.support.v7.widget.ActionBarOverlayLayout.a
    public void jP() {
        if (this.Xy) {
            this.Xy = false;
            ak(true);
        }
    }

    private void jQ() {
        if (this.Xz) {
            this.Xz = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.Xk;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            ak(false);
        }
    }

    @Override // android.support.v7.widget.ActionBarOverlayLayout.a
    public void jR() {
        if (this.Xy) {
            return;
        }
        this.Xy = true;
        ak(true);
    }

    @Override // android.support.v7.app.ActionBar
    public void setHideOnContentScrollEnabled(boolean z) {
        if (z && !this.Xk.lX()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.XD = z;
        this.Xk.setHideOnContentScrollEnabled(z);
    }

    private void ak(boolean z) {
        if (c(this.Xx, this.Xy, this.Xz)) {
            if (this.XA) {
                return;
            }
            this.XA = true;
            al(z);
            return;
        }
        if (this.XA) {
            this.XA = false;
            am(z);
        }
    }

    public void al(boolean z) {
        View view;
        View view2;
        android.support.v7.view.h hVar = this.XB;
        if (hVar != null) {
            hVar.cancel();
        }
        this.Xl.setVisibility(0);
        if (this.Xv == 0 && (this.XC || z)) {
            this.Xl.setTranslationY(0.0f);
            float f = -this.Xl.getHeight();
            if (z) {
                int[] iArr = {0, 0};
                this.Xl.getLocationInWindow(iArr);
                f -= iArr[1];
            }
            this.Xl.setTranslationY(f);
            android.support.v7.view.h hVar2 = new android.support.v7.view.h();
            x xVarC = t.ar(this.Xl).C(0.0f);
            xVarC.a(this.XG);
            hVar2.a(xVarC);
            if (this.Xw && (view2 = this.Xn) != null) {
                view2.setTranslationY(f);
                hVar2.a(t.ar(this.Xn).C(0.0f));
            }
            hVar2.d(Xi);
            hVar2.o(250L);
            hVar2.b(this.XF);
            this.XB = hVar2;
            hVar2.start();
        } else {
            this.Xl.setAlpha(1.0f);
            this.Xl.setTranslationY(0.0f);
            if (this.Xw && (view = this.Xn) != null) {
                view.setTranslationY(0.0f);
            }
            this.XF.aP(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.Xk;
        if (actionBarOverlayLayout != null) {
            t.aw(actionBarOverlayLayout);
        }
    }

    public void am(boolean z) {
        View view;
        android.support.v7.view.h hVar = this.XB;
        if (hVar != null) {
            hVar.cancel();
        }
        if (this.Xv == 0 && (this.XC || z)) {
            this.Xl.setAlpha(1.0f);
            this.Xl.setTransitioning(true);
            android.support.v7.view.h hVar2 = new android.support.v7.view.h();
            float f = -this.Xl.getHeight();
            if (z) {
                int[] iArr = {0, 0};
                this.Xl.getLocationInWindow(iArr);
                f -= iArr[1];
            }
            x xVarC = t.ar(this.Xl).C(f);
            xVarC.a(this.XG);
            hVar2.a(xVarC);
            if (this.Xw && (view = this.Xn) != null) {
                hVar2.a(t.ar(view).C(f));
            }
            hVar2.d(Xh);
            hVar2.o(250L);
            hVar2.b(this.XE);
            this.XB = hVar2;
            hVar2.start();
            return;
        }
        this.XE.aP(null);
    }

    public void an(boolean z) {
        x xVarD;
        x xVarD2;
        if (z) {
            jO();
        } else {
            jQ();
        }
        if (!jS()) {
            if (z) {
                this.WO.setVisibility(4);
                this.Xm.setVisibility(0);
                return;
            } else {
                this.WO.setVisibility(0);
                this.Xm.setVisibility(8);
                return;
            }
        }
        if (z) {
            xVarD2 = this.WO.d(4, 100L);
            xVarD = this.Xm.d(0, 200L);
        } else {
            xVarD = this.WO.d(0, 200L);
            xVarD2 = this.Xm.d(8, 100L);
        }
        android.support.v7.view.h hVar = new android.support.v7.view.h();
        hVar.a(xVarD2, xVarD);
        hVar.start();
    }

    private boolean jS() {
        return t.aE(this.Xl);
    }

    @Override // android.support.v7.app.ActionBar
    public Context getThemedContext() {
        if (this.Xj == null) {
            TypedValue typedValue = new TypedValue();
            this.mContext.getTheme().resolveAttribute(android.support.v7.a.a.C0028a.actionBarWidgetTheme, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.Xj = new ContextThemeWrapper(this.mContext, i);
            } else {
                this.Xj = this.mContext;
            }
        }
        return this.Xj;
    }

    @Override // android.support.v7.widget.ActionBarOverlayLayout.a
    public void jT() {
        android.support.v7.view.h hVar = this.XB;
        if (hVar != null) {
            hVar.cancel();
            this.XB = null;
        }
    }

    @Override // android.support.v7.app.ActionBar
    public boolean collapseActionView() {
        aa aaVar = this.WO;
        if (aaVar == null || !aaVar.hasExpandedActionView()) {
            return false;
        }
        this.WO.collapseActionView();
        return true;
    }

    public class a extends android.support.v7.view.b implements android.support.v7.view.menu.j.a {
        private final Context XJ;
        private android.support.v7.view.b.a XK;
        private WeakReference<View> XL;
        private final android.support.v7.view.menu.j kB;

        public a(Context context, android.support.v7.view.b.a aVar) {
            this.XJ = context;
            this.XK = aVar;
            this.kB = new android.support.v7.view.menu.j(context).dh(1);
            this.kB.a(this);
        }

        @Override // android.support.v7.view.b
        public MenuInflater getMenuInflater() {
            return new android.support.v7.view.g(this.XJ);
        }

        @Override // android.support.v7.view.b
        public Menu getMenu() {
            return this.kB;
        }

        @Override // android.support.v7.view.b
        public void finish() {
            if (q.this.Xr != this) {
                return;
            }
            if (!q.c(q.this.Xx, q.this.Xy, false)) {
                q qVar = q.this;
                qVar.Xs = this;
                qVar.Xt = this.XK;
            } else {
                this.XK.c(this);
            }
            this.XK = null;
            q.this.an(false);
            q.this.Xm.lV();
            q.this.WO.nj().sendAccessibilityEvent(32);
            q.this.Xk.setHideOnContentScrollEnabled(q.this.XD);
            q.this.Xr = null;
        }

        @Override // android.support.v7.view.b
        public void invalidate() {
            if (q.this.Xr != this) {
                return;
            }
            this.kB.lr();
            try {
                this.XK.b(this, this.kB);
            } finally {
                this.kB.ls();
            }
        }

        public boolean jV() {
            this.kB.lr();
            try {
                return this.XK.a(this, this.kB);
            } finally {
                this.kB.ls();
            }
        }

        @Override // android.support.v7.view.b
        public void setCustomView(View view) {
            q.this.Xm.setCustomView(view);
            this.XL = new WeakReference<>(view);
        }

        @Override // android.support.v7.view.b
        public void setSubtitle(CharSequence charSequence) {
            q.this.Xm.setSubtitle(charSequence);
        }

        @Override // android.support.v7.view.b
        public void setTitle(CharSequence charSequence) {
            q.this.Xm.setTitle(charSequence);
        }

        @Override // android.support.v7.view.b
        public void setTitle(int i) {
            setTitle(q.this.mContext.getResources().getString(i));
        }

        @Override // android.support.v7.view.b
        public void setSubtitle(int i) {
            setSubtitle(q.this.mContext.getResources().getString(i));
        }

        @Override // android.support.v7.view.b
        public CharSequence getTitle() {
            return q.this.Xm.getTitle();
        }

        @Override // android.support.v7.view.b
        public CharSequence getSubtitle() {
            return q.this.Xm.getSubtitle();
        }

        @Override // android.support.v7.view.b
        public void setTitleOptionalHint(boolean z) {
            super.setTitleOptionalHint(z);
            q.this.Xm.setTitleOptional(z);
        }

        @Override // android.support.v7.view.b
        public boolean isTitleOptional() {
            return q.this.Xm.isTitleOptional();
        }

        @Override // android.support.v7.view.b
        public View getCustomView() {
            WeakReference<View> weakReference = this.XL;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // android.support.v7.view.menu.j.a
        public boolean a(android.support.v7.view.menu.j jVar, MenuItem menuItem) {
            android.support.v7.view.b.a aVar = this.XK;
            if (aVar != null) {
                return aVar.a(this, menuItem);
            }
            return false;
        }

        @Override // android.support.v7.view.menu.j.a
        public void b(android.support.v7.view.menu.j jVar) {
            if (this.XK == null) {
                return;
            }
            invalidate();
            q.this.Xm.showOverflowMenu();
        }
    }

    @Override // android.support.v7.app.ActionBar
    public void af(boolean z) {
        if (this.Xq) {
            return;
        }
        setDisplayHomeAsUpEnabled(z);
    }

    @Override // android.support.v7.app.ActionBar
    public boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        Menu menu;
        a aVar = this.Xr;
        if (aVar == null || (menu = aVar.getMenu()) == null) {
            return false;
        }
        menu.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menu.performShortcut(i, keyEvent, 0);
    }
}
