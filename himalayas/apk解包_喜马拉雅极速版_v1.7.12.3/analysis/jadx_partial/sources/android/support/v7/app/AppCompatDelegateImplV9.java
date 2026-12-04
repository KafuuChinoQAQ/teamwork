package android.support.v7.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.app.u;
import android.support.v4.view.ab;
import android.support.v4.view.t;
import android.support.v4.view.x;
import android.support.v4.view.y;
import android.support.v7.view.menu.r;
import android.support.v7.view.menu.s;
import android.support.v7.widget.ActionBarContextView;
import android.support.v7.widget.ContentFrameLayout;
import android.support.v7.widget.ViewStubCompat;
import android.support.v7.widget.ag;
import android.support.v7.widget.bl;
import android.support.v7.widget.bo;
import android.support.v7.widget.z;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
class AppCompatDelegateImplV9 extends g implements android.support.v7.view.menu.j.a, LayoutInflater.Factory2 {
    private static final boolean VJ;
    private TextView Uf;
    private z VK;
    private a VL;
    private d VM;
    android.support.v7.view.b VN;
    ActionBarContextView VO;
    PopupWindow VP;
    Runnable VQ;
    x VR;
    private boolean VS;
    private ViewGroup VT;
    private View VU;
    private boolean VV;
    private boolean VW;
    private boolean VX;
    private PanelFeatureState[] VY;
    private PanelFeatureState VZ;
    private boolean Wa;
    boolean Wb;
    int Wc;
    private final Runnable Wd;
    private boolean We;
    private AppCompatViewInflater Wf;
    private Rect qv;
    private Rect qw;

    void r(ViewGroup viewGroup) {
    }

    static {
        VJ = Build.VERSION.SDK_INT < 21;
    }

    AppCompatDelegateImplV9(Context context, Window window, e eVar) {
        super(context, window, eVar);
        this.VR = null;
        this.Wd = new Runnable() { // from class: android.support.v7.app.AppCompatDelegateImplV9.1
            @Override // java.lang.Runnable
            public void run() {
                if ((AppCompatDelegateImplV9.this.Wc & 1) != 0) {
                    AppCompatDelegateImplV9.this.cN(0);
                }
                if ((AppCompatDelegateImplV9.this.Wc & Message.MESSAGE_BASE) != 0) {
                    AppCompatDelegateImplV9.this.cN(108);
                }
                AppCompatDelegateImplV9 appCompatDelegateImplV9 = AppCompatDelegateImplV9.this;
                appCompatDelegateImplV9.Wb = false;
                appCompatDelegateImplV9.Wc = 0;
            }
        };
    }

    @Override // android.support.v7.app.f
    public void onCreate(Bundle bundle) {
        if (!(this.Vj instanceof Activity) || u.j((Activity) this.Vj) == null) {
            return;
        }
        ActionBar actionBarJq = jq();
        if (actionBarJq == null) {
            this.We = true;
        } else {
            actionBarJq.af(true);
        }
    }

    @Override // android.support.v7.app.f
    public void onPostCreate(Bundle bundle) {
        jz();
    }

    @Override // android.support.v7.app.g
    public void jp() {
        jz();
        if (this.Vn && this.Vm == null) {
            if (this.Vj instanceof Activity) {
                this.Vm = new q((Activity) this.Vj, this.Vo);
            } else if (this.Vj instanceof Dialog) {
                this.Vm = new q((Dialog) this.Vj);
            }
            if (this.Vm != null) {
                this.Vm.af(this.We);
            }
        }
    }

    @Override // android.support.v7.app.f
    public <T extends View> T findViewById(int i) {
        jz();
        return (T) this.TH.findViewById(i);
    }

    @Override // android.support.v7.app.f
    public void onConfigurationChanged(Configuration configuration) {
        ActionBar actionBarJh;
        if (this.Vn && this.VS && (actionBarJh = jh()) != null) {
            actionBarJh.onConfigurationChanged(configuration);
        }
        android.support.v7.widget.k.mP().T(this.mContext);
        jm();
    }

    @Override // android.support.v7.app.g, android.support.v7.app.f
    public void onStop() {
        ActionBar actionBarJh = jh();
        if (actionBarJh != null) {
            actionBarJh.ag(false);
        }
    }

    @Override // android.support.v7.app.f
    public void onPostResume() {
        ActionBar actionBarJh = jh();
        if (actionBarJh != null) {
            actionBarJh.ag(true);
        }
    }

    @Override // android.support.v7.app.f
    public void setContentView(View view) {
        jz();
        ViewGroup viewGroup = (ViewGroup) this.VT.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.Vj.onContentChanged();
    }

    @Override // android.support.v7.app.f
    public void setContentView(int i) {
        jz();
        ViewGroup viewGroup = (ViewGroup) this.VT.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.mContext).inflate(i, viewGroup);
        this.Vj.onContentChanged();
    }

    @Override // android.support.v7.app.f
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        jz();
        ViewGroup viewGroup = (ViewGroup) this.VT.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.Vj.onContentChanged();
    }

    @Override // android.support.v7.app.f
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        jz();
        ((ViewGroup) this.VT.findViewById(R.id.content)).addView(view, layoutParams);
        this.Vj.onContentChanged();
    }

    @Override // android.support.v7.app.g, android.support.v7.app.f
    public void onDestroy() {
        if (this.Wb) {
            this.TH.getDecorView().removeCallbacks(this.Wd);
        }
        super.onDestroy();
        if (this.Vm != null) {
            this.Vm.onDestroy();
        }
    }

    private void jz() {
        if (this.VS) {
            return;
        }
        this.VT = jA();
        CharSequence title = getTitle();
        if (!TextUtils.isEmpty(title)) {
            p(title);
        }
        jB();
        r(this.VT);
        this.VS = true;
        PanelFeatureState panelFeatureStateO = o(0, false);
        if (isDestroyed()) {
            return;
        }
        if (panelFeatureStateO == null || panelFeatureStateO.Wo == null) {
            invalidatePanelMenu(108);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private ViewGroup jA() {
        ViewGroup viewGroup;
        Context dVar;
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(android.support.v7.a.a.j.AppCompatTheme);
        if (!typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTheme_windowActionBar)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.AppCompatTheme_windowNoTitle, false)) {
            requestWindowFeature(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.AppCompatTheme_windowActionBar, false)) {
            requestWindowFeature(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.AppCompatTheme_windowActionBarOverlay, false)) {
            requestWindowFeature(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.AppCompatTheme_windowActionModeOverlay, false)) {
            requestWindowFeature(10);
        }
        this.Vq = typedArrayObtainStyledAttributes.getBoolean(android.support.v7.a.a.j.AppCompatTheme_android_windowIsFloating, false);
        typedArrayObtainStyledAttributes.recycle();
        this.TH.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        if (!this.Vr) {
            if (this.Vq) {
                viewGroup = (ViewGroup) layoutInflaterFrom.inflate(android.support.v7.a.a.g.abc_dialog_title_material, (ViewGroup) null);
                this.Vo = false;
                this.Vn = false;
            } else if (this.Vn) {
                TypedValue typedValue = new TypedValue();
                this.mContext.getTheme().resolveAttribute(android.support.v7.a.a.C0028a.actionBarTheme, typedValue, true);
                if (typedValue.resourceId != 0) {
                    dVar = new android.support.v7.view.d(this.mContext, typedValue.resourceId);
                } else {
                    dVar = this.mContext;
                }
                viewGroup = (ViewGroup) LayoutInflater.from(dVar).inflate(android.support.v7.a.a.g.abc_screen_toolbar, (ViewGroup) null);
                this.VK = (z) viewGroup.findViewById(android.support.v7.a.a.f.decor_content_parent);
                this.VK.setWindowCallback(jt());
                if (this.Vo) {
                    this.VK.dn(109);
                }
                if (this.VV) {
                    this.VK.dn(2);
                }
                if (this.VW) {
                    this.VK.dn(5);
                }
            } else {
                viewGroup = null;
            }
        } else {
            if (this.Vp) {
                viewGroup = (ViewGroup) layoutInflaterFrom.inflate(android.support.v7.a.a.g.abc_screen_simple_overlay_action_mode, (ViewGroup) null);
            } else {
                viewGroup = (ViewGroup) layoutInflaterFrom.inflate(android.support.v7.a.a.g.abc_screen_simple, (ViewGroup) null);
            }
            if (Build.VERSION.SDK_INT >= 21) {
                t.a(viewGroup, new android.support.v4.view.n() { // from class: android.support.v7.app.AppCompatDelegateImplV9.2
                    @Override // android.support.v4.view.n
                    public ab a(View view, ab abVar) {
                        int systemWindowInsetTop = abVar.getSystemWindowInsetTop();
                        int iCO = AppCompatDelegateImplV9.this.cO(systemWindowInsetTop);
                        if (systemWindowInsetTop != iCO) {
                            abVar = abVar.j(abVar.getSystemWindowInsetLeft(), iCO, abVar.getSystemWindowInsetRight(), abVar.getSystemWindowInsetBottom());
                        }
                        return t.a(view, abVar);
                    }
                });
            } else {
                ((ag) viewGroup).setOnFitSystemWindowsListener(new ag.a() { // from class: android.support.v7.app.AppCompatDelegateImplV9.3
                    @Override // android.support.v7.widget.ag.a
                    public void g(Rect rect) {
                        rect.top = AppCompatDelegateImplV9.this.cO(rect.top);
                    }
                });
            }
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.Vn + ", windowActionBarOverlay: " + this.Vo + ", android:windowIsFloating: " + this.Vq + ", windowActionModeOverlay: " + this.Vp + ", windowNoTitle: " + this.Vr + " }");
        }
        if (this.VK == null) {
            this.Uf = (TextView) viewGroup.findViewById(android.support.v7.a.a.f.title);
        }
        bo.cO(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(android.support.v7.a.a.f.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.TH.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.TH.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new ContentFrameLayout.a() { // from class: android.support.v7.app.AppCompatDelegateImplV9.4
            @Override // android.support.v7.widget.ContentFrameLayout.a
            public void jH() {
            }

            @Override // android.support.v7.widget.ContentFrameLayout.a
            public void onDetachedFromWindow() {
                AppCompatDelegateImplV9.this.jG();
            }
        });
        return viewGroup;
    }

    private void jB() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.VT.findViewById(R.id.content);
        View decorView = this.TH.getDecorView();
        contentFrameLayout.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.mContext.obtainStyledAttributes(android.support.v7.a.a.j.AppCompatTheme);
        typedArrayObtainStyledAttributes.getValue(android.support.v7.a.a.j.AppCompatTheme_windowMinWidthMajor, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(android.support.v7.a.a.j.AppCompatTheme_windowMinWidthMinor, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTheme_windowFixedWidthMajor)) {
            typedArrayObtainStyledAttributes.getValue(android.support.v7.a.a.j.AppCompatTheme_windowFixedWidthMajor, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTheme_windowFixedWidthMinor)) {
            typedArrayObtainStyledAttributes.getValue(android.support.v7.a.a.j.AppCompatTheme_windowFixedWidthMinor, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTheme_windowFixedHeightMajor)) {
            typedArrayObtainStyledAttributes.getValue(android.support.v7.a.a.j.AppCompatTheme_windowFixedHeightMajor, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(android.support.v7.a.a.j.AppCompatTheme_windowFixedHeightMinor)) {
            typedArrayObtainStyledAttributes.getValue(android.support.v7.a.a.j.AppCompatTheme_windowFixedHeightMinor, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    @Override // android.support.v7.app.f
    public boolean requestWindowFeature(int i) {
        int iCP = cP(i);
        if (this.Vr && iCP == 108) {
            return false;
        }
        if (this.Vn && iCP == 1) {
            this.Vn = false;
        }
        switch (iCP) {
            case 1:
                jF();
                this.Vr = true;
                return true;
            case 2:
                jF();
                this.VV = true;
                return true;
            case 5:
                jF();
                this.VW = true;
                return true;
            case 10:
                jF();
                this.Vp = true;
                return true;
            case 108:
                jF();
                this.Vn = true;
                return true;
            case 109:
                jF();
                this.Vo = true;
                return true;
            default:
                return this.TH.requestFeature(iCP);
        }
    }

    @Override // android.support.v7.app.g
    void p(CharSequence charSequence) {
        z zVar = this.VK;
        if (zVar != null) {
            zVar.setWindowTitle(charSequence);
            return;
        }
        if (jq() != null) {
            jq().setWindowTitle(charSequence);
            return;
        }
        TextView textView = this.Uf;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.support.v7.app.g
    void onPanelClosed(int i, Menu menu) {
        if (i == 108) {
            ActionBar actionBarJh = jh();
            if (actionBarJh != null) {
                actionBarJh.ah(false);
                return;
            }
            return;
        }
        if (i == 0) {
            PanelFeatureState panelFeatureStateO = o(i, true);
            if (panelFeatureStateO.St) {
                a(panelFeatureStateO, false);
            }
        }
    }

    @Override // android.support.v7.app.g
    boolean onMenuOpened(int i, Menu menu) {
        if (i != 108) {
            return false;
        }
        ActionBar actionBarJh = jh();
        if (actionBarJh != null) {
            actionBarJh.ah(true);
        }
        return true;
    }

    @Override // android.support.v7.view.menu.j.a
    public boolean a(android.support.v7.view.menu.j jVar, MenuItem menuItem) {
        PanelFeatureState panelFeatureStateC;
        Window.Callback callbackJt = jt();
        if (callbackJt == null || isDestroyed() || (panelFeatureStateC = c((Menu) jVar.lA())) == null) {
            return false;
        }
        return callbackJt.onMenuItemSelected(panelFeatureStateC.Wk, menuItem);
    }

    @Override // android.support.v7.view.menu.j.a
    public void b(android.support.v7.view.menu.j jVar) {
        b(jVar, true);
    }

    public android.support.v7.view.b d(android.support.v7.view.b.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        android.support.v7.view.b bVar = this.VN;
        if (bVar != null) {
            bVar.finish();
        }
        b bVar2 = new b(aVar);
        ActionBar actionBarJh = jh();
        if (actionBarJh != null) {
            this.VN = actionBarJh.a(bVar2);
            if (this.VN != null && this.Vl != null) {
                this.Vl.a(this.VN);
            }
        }
        if (this.VN == null) {
            this.VN = c(bVar2);
        }
        return this.VN;
    }

    @Override // android.support.v7.app.f
    public void invalidateOptionsMenu() {
        ActionBar actionBarJh = jh();
        if (actionBarJh == null || !actionBarJh.jc()) {
            invalidatePanelMenu(0);
        }
    }

    @Override // android.support.v7.app.g
    android.support.v7.view.b c(android.support.v7.view.b.a aVar) {
        android.support.v7.view.b bVarB;
        Context dVar;
        jD();
        android.support.v7.view.b bVar = this.VN;
        if (bVar != null) {
            bVar.finish();
        }
        if (!(aVar instanceof b)) {
            aVar = new b(aVar);
        }
        if (this.Vl == null || isDestroyed()) {
            bVarB = null;
        } else {
            try {
                bVarB = this.Vl.b(aVar);
            } catch (AbstractMethodError unused) {
                bVarB = null;
            }
        }
        if (bVarB != null) {
            this.VN = bVarB;
        } else {
            if (this.VO == null) {
                if (this.Vq) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.mContext.getTheme();
                    theme.resolveAttribute(android.support.v7.a.a.C0028a.actionBarTheme, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.mContext.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new android.support.v7.view.d(this.mContext, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.mContext;
                    }
                    this.VO = new ActionBarContextView(dVar);
                    this.VP = new PopupWindow(dVar, (AttributeSet) null, android.support.v7.a.a.C0028a.actionModePopupWindowStyle);
                    android.support.v4.widget.l.a(this.VP, 2);
                    this.VP.setContentView(this.VO);
                    this.VP.setWidth(-1);
                    dVar.getTheme().resolveAttribute(android.support.v7.a.a.C0028a.actionBarSize, typedValue, true);
                    this.VO.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.VP.setHeight(-2);
                    this.VQ = new Runnable() { // from class: android.support.v7.app.AppCompatDelegateImplV9.5
                        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

                        static {
                            ajc$preClinit();
                        }

                        private static void ajc$preClinit() {
                            org.a.b.b.b bVar2 = new org.a.b.b.b("AppCompatDelegateImplV9.java", AnonymousClass5.class);
                            ajc$tjp_0 = bVar2.a("method-call", bVar2.b("1", "showAtLocation", "android.widget.PopupWindow", "android.view.View:int:int:int", "parent:gravity:x:y", "", "void"), 781);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            PopupWindow popupWindow = AppCompatDelegateImplV9.this.VP;
                            ActionBarContextView actionBarContextView = AppCompatDelegateImplV9.this.VO;
                            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) popupWindow, new Object[]{actionBarContextView, org.a.b.a.b.pc(55), org.a.b.a.b.pc(0), org.a.b.a.b.pc(0)});
                            try {
                                popupWindow.showAtLocation(actionBarContextView, 55, 0, 0);
                                PluginAgent.aspectOf().afterShowAtLocation(aVarA);
                                AppCompatDelegateImplV9.this.jD();
                                if (AppCompatDelegateImplV9.this.jC()) {
                                    AppCompatDelegateImplV9.this.VO.setAlpha(0.0f);
                                    AppCompatDelegateImplV9 appCompatDelegateImplV9 = AppCompatDelegateImplV9.this;
                                    appCompatDelegateImplV9.VR = t.ar(appCompatDelegateImplV9.VO).B(1.0f);
                                    AppCompatDelegateImplV9.this.VR.a(new android.support.v4.view.z() { // from class: android.support.v7.app.AppCompatDelegateImplV9.5.1
                                        @Override // android.support.v4.view.z, android.support.v4.view.y
                                        public void aO(View view) {
                                            AppCompatDelegateImplV9.this.VO.setVisibility(0);
                                        }

                                        @Override // android.support.v4.view.z, android.support.v4.view.y
                                        public void aP(View view) {
                                            AppCompatDelegateImplV9.this.VO.setAlpha(1.0f);
                                            AppCompatDelegateImplV9.this.VR.a((y) null);
                                            AppCompatDelegateImplV9.this.VR = null;
                                        }
                                    });
                                    return;
                                }
                                AppCompatDelegateImplV9.this.VO.setAlpha(1.0f);
                                AppCompatDelegateImplV9.this.VO.setVisibility(0);
                            } catch (Throwable th) {
                                PluginAgent.aspectOf().afterShowAtLocation(aVarA);
                                throw th;
                            }
                        }
                    };
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.VT.findViewById(android.support.v7.a.a.f.action_mode_bar_stub);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(jr()));
                        this.VO = (ActionBarContextView) viewStubCompat.inflate();
                    }
                }
            }
            if (this.VO != null) {
                jD();
                this.VO.lW();
                android.support.v7.view.e eVar = new android.support.v7.view.e(this.VO.getContext(), this.VO, aVar, this.VP == null);
                if (aVar.a(eVar, eVar.getMenu())) {
                    eVar.invalidate();
                    this.VO.e(eVar);
                    this.VN = eVar;
                    if (jC()) {
                        this.VO.setAlpha(0.0f);
                        this.VR = t.ar(this.VO).B(1.0f);
                        this.VR.a(new android.support.v4.view.z() { // from class: android.support.v7.app.AppCompatDelegateImplV9.6
                            @Override // android.support.v4.view.z, android.support.v4.view.y
                            public void aO(View view) {
                                AppCompatDelegateImplV9.this.VO.setVisibility(0);
                                AppCompatDelegateImplV9.this.VO.sendAccessibilityEvent(32);
                                if (AppCompatDelegateImplV9.this.VO.getParent() instanceof View) {
                                    t.aw((View) AppCompatDelegateImplV9.this.VO.getParent());
                                }
                            }

                            @Override // android.support.v4.view.z, android.support.v4.view.y
                            public void aP(View view) {
                                AppCompatDelegateImplV9.this.VO.setAlpha(1.0f);
                                AppCompatDelegateImplV9.this.VR.a((y) null);
                                AppCompatDelegateImplV9.this.VR = null;
                            }
                        });
                    } else {
                        this.VO.setAlpha(1.0f);
                        this.VO.setVisibility(0);
                        this.VO.sendAccessibilityEvent(32);
                        if (this.VO.getParent() instanceof View) {
                            t.aw((View) this.VO.getParent());
                        }
                    }
                    if (this.VP != null) {
                        this.TH.getDecorView().post(this.VQ);
                    }
                } else {
                    this.VN = null;
                }
            }
        }
        if (this.VN != null && this.Vl != null) {
            this.Vl.a(this.VN);
        }
        return this.VN;
    }

    final boolean jC() {
        ViewGroup viewGroup;
        return this.VS && (viewGroup = this.VT) != null && t.aE(viewGroup);
    }

    void jD() {
        x xVar = this.VR;
        if (xVar != null) {
            xVar.cancel();
        }
    }

    boolean jE() {
        android.support.v7.view.b bVar = this.VN;
        if (bVar != null) {
            bVar.finish();
            return true;
        }
        ActionBar actionBarJh = jh();
        return actionBarJh != null && actionBarJh.collapseActionView();
    }

    @Override // android.support.v7.app.g
    boolean onKeyShortcut(int i, KeyEvent keyEvent) {
        ActionBar actionBarJh = jh();
        if (actionBarJh != null && actionBarJh.onKeyShortcut(i, keyEvent)) {
            return true;
        }
        PanelFeatureState panelFeatureState = this.VZ;
        if (panelFeatureState != null && a(panelFeatureState, keyEvent.getKeyCode(), keyEvent, 1)) {
            PanelFeatureState panelFeatureState2 = this.VZ;
            if (panelFeatureState2 != null) {
                panelFeatureState2.Ws = true;
            }
            return true;
        }
        if (this.VZ == null) {
            PanelFeatureState panelFeatureStateO = o(0, true);
            b(panelFeatureStateO, keyEvent);
            boolean zA = a(panelFeatureStateO, keyEvent.getKeyCode(), keyEvent, 1);
            panelFeatureStateO.Wr = false;
            if (zA) {
                return true;
            }
        }
        return false;
    }

    @Override // android.support.v7.app.g
    boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 82 && this.Vj.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? onKeyDown(keyCode, keyEvent) : onKeyUp(keyCode, keyEvent);
    }

    boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 4) {
            boolean z = this.Wa;
            this.Wa = false;
            PanelFeatureState panelFeatureStateO = o(0, false);
            if (panelFeatureStateO != null && panelFeatureStateO.St) {
                if (!z) {
                    a(panelFeatureStateO, true);
                }
                return true;
            }
            if (jE()) {
                return true;
            }
        } else if (i == 82) {
            d(0, keyEvent);
            return true;
        }
        return false;
    }

    boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.Wa = (keyEvent.getFlags() & TbsListener.ErrorCode.DOWNLOAD_INTERRUPT) != 0;
        } else if (i == 82) {
            c(0, keyEvent);
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View b(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        boolean zA = false;
        if (this.Wf == null) {
            String string = this.mContext.obtainStyledAttributes(android.support.v7.a.a.j.AppCompatTheme).getString(android.support.v7.a.a.j.AppCompatTheme_viewInflaterClass);
            if (string == null || AppCompatViewInflater.class.getName().equals(string)) {
                this.Wf = new AppCompatViewInflater();
            } else {
                try {
                    this.Wf = (AppCompatViewInflater) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.Wf = new AppCompatViewInflater();
                }
            }
        }
        if (VJ) {
            if (attributeSet instanceof XmlPullParser) {
                if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zA = true;
                }
            } else {
                zA = a((ViewParent) view);
            }
            z = zA;
        } else {
            z = false;
        }
        return this.Wf.a(view, str, context, attributeSet, z, VJ, true, bl.re());
    }

    private boolean a(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.TH.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || t.aH((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    @Override // android.support.v7.app.f
    public void jl() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.mContext);
        if (layoutInflaterFrom.getFactory() == null) {
            android.support.v4.view.d.b(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof AppCompatDelegateImplV9) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewA = a(view, str, context, attributeSet);
        return viewA != null ? viewA : b(view, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    View a(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView;
        if (!(this.Vj instanceof LayoutInflater.Factory) || (viewOnCreateView = ((LayoutInflater.Factory) this.Vj).onCreateView(str, context, attributeSet)) == null) {
            return null;
        }
        return viewOnCreateView;
    }

    private void a(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        int i;
        ViewGroup.LayoutParams layoutParams;
        if (panelFeatureState.St || isDestroyed()) {
            return;
        }
        if (panelFeatureState.Wk == 0) {
            if ((this.mContext.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackJt = jt();
        if (callbackJt != null && !callbackJt.onMenuOpened(panelFeatureState.Wk, panelFeatureState.Wo)) {
            a(panelFeatureState, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        if (windowManager != null && b(panelFeatureState, keyEvent)) {
            if (panelFeatureState.Wl == null || panelFeatureState.Wu) {
                if (panelFeatureState.Wl == null) {
                    if (!a(panelFeatureState) || panelFeatureState.Wl == null) {
                        return;
                    }
                } else if (panelFeatureState.Wu && panelFeatureState.Wl.getChildCount() > 0) {
                    panelFeatureState.Wl.removeAllViews();
                }
                if (!c(panelFeatureState) || !panelFeatureState.jI()) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = panelFeatureState.Wm.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new ViewGroup.LayoutParams(-2, -2);
                }
                panelFeatureState.Wl.setBackgroundResource(panelFeatureState.background);
                ViewParent parent = panelFeatureState.Wm.getParent();
                if (parent != null && (parent instanceof ViewGroup)) {
                    ((ViewGroup) parent).removeView(panelFeatureState.Wm);
                }
                panelFeatureState.Wl.addView(panelFeatureState.Wm, layoutParams2);
                if (!panelFeatureState.Wm.hasFocus()) {
                    panelFeatureState.Wm.requestFocus();
                }
            } else {
                if (panelFeatureState.Wn != null && (layoutParams = panelFeatureState.Wn.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                }
                panelFeatureState.Ws = false;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i, -2, panelFeatureState.x, panelFeatureState.y, 1002, 8519680, -3);
                layoutParams3.gravity = panelFeatureState.gravity;
                layoutParams3.windowAnimations = panelFeatureState.windowAnimations;
                windowManager.addView(panelFeatureState.Wl, layoutParams3);
                panelFeatureState.St = true;
            }
            i = -2;
            panelFeatureState.Ws = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i, -2, panelFeatureState.x, panelFeatureState.y, 1002, 8519680, -3);
            layoutParams4.gravity = panelFeatureState.gravity;
            layoutParams4.windowAnimations = panelFeatureState.windowAnimations;
            windowManager.addView(panelFeatureState.Wl, layoutParams4);
            panelFeatureState.St = true;
        }
    }

    private boolean a(PanelFeatureState panelFeatureState) {
        panelFeatureState.Q(jr());
        panelFeatureState.Wl = new c(panelFeatureState.Wq);
        panelFeatureState.gravity = 81;
        return true;
    }

    private void b(android.support.v7.view.menu.j jVar, boolean z) {
        z zVar = this.VK;
        if (zVar != null && zVar.mf() && (!ViewConfiguration.get(this.mContext).hasPermanentMenuKey() || this.VK.mg())) {
            Window.Callback callbackJt = jt();
            if (!this.VK.isOverflowMenuShowing() || !z) {
                if (callbackJt == null || isDestroyed()) {
                    return;
                }
                if (this.Wb && (this.Wc & 1) != 0) {
                    this.TH.getDecorView().removeCallbacks(this.Wd);
                    this.Wd.run();
                }
                PanelFeatureState panelFeatureStateO = o(0, true);
                if (panelFeatureStateO.Wo == null || panelFeatureStateO.Wv || !callbackJt.onPreparePanel(0, panelFeatureStateO.Wn, panelFeatureStateO.Wo)) {
                    return;
                }
                callbackJt.onMenuOpened(108, panelFeatureStateO.Wo);
                this.VK.showOverflowMenu();
                return;
            }
            this.VK.hideOverflowMenu();
            if (isDestroyed()) {
                return;
            }
            callbackJt.onPanelClosed(108, o(0, true).Wo);
            return;
        }
        PanelFeatureState panelFeatureStateO2 = o(0, true);
        panelFeatureStateO2.Wu = true;
        a(panelFeatureStateO2, false);
        a(panelFeatureStateO2, (KeyEvent) null);
    }

    private boolean b(PanelFeatureState panelFeatureState) {
        Context context = this.mContext;
        if ((panelFeatureState.Wk == 0 || panelFeatureState.Wk == 108) && this.VK != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(android.support.v7.a.a.C0028a.actionBarTheme, typedValue, true);
            Resources.Theme themeNewTheme = null;
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(android.support.v7.a.a.C0028a.actionBarWidgetTheme, typedValue, true);
            } else {
                theme.resolveAttribute(android.support.v7.a.a.C0028a.actionBarWidgetTheme, typedValue, true);
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                android.support.v7.view.d dVar = new android.support.v7.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        android.support.v7.view.menu.j jVar = new android.support.v7.view.menu.j(context);
        jVar.a(this);
        panelFeatureState.e(jVar);
        return true;
    }

    private boolean c(PanelFeatureState panelFeatureState) {
        if (panelFeatureState.Wn != null) {
            panelFeatureState.Wm = panelFeatureState.Wn;
            return true;
        }
        if (panelFeatureState.Wo == null) {
            return false;
        }
        if (this.VM == null) {
            this.VM = new d();
        }
        panelFeatureState.Wm = (View) panelFeatureState.b(this.VM);
        return panelFeatureState.Wm != null;
    }

    private boolean b(PanelFeatureState panelFeatureState, KeyEvent keyEvent) {
        z zVar;
        z zVar2;
        z zVar3;
        if (isDestroyed()) {
            return false;
        }
        if (panelFeatureState.Wr) {
            return true;
        }
        PanelFeatureState panelFeatureState2 = this.VZ;
        if (panelFeatureState2 != null && panelFeatureState2 != panelFeatureState) {
            a(panelFeatureState2, false);
        }
        Window.Callback callbackJt = jt();
        if (callbackJt != null) {
            panelFeatureState.Wn = callbackJt.onCreatePanelView(panelFeatureState.Wk);
        }
        boolean z = panelFeatureState.Wk == 0 || panelFeatureState.Wk == 108;
        if (z && (zVar3 = this.VK) != null) {
            zVar3.setMenuPrepared();
        }
        if (panelFeatureState.Wn == null && (!z || !(jq() instanceof n))) {
            if (panelFeatureState.Wo == null || panelFeatureState.Wv) {
                if (panelFeatureState.Wo == null && (!b(panelFeatureState) || panelFeatureState.Wo == null)) {
                    return false;
                }
                if (z && this.VK != null) {
                    if (this.VL == null) {
                        this.VL = new a();
                    }
                    this.VK.setMenu(panelFeatureState.Wo, this.VL);
                }
                panelFeatureState.Wo.lr();
                if (!callbackJt.onCreatePanelMenu(panelFeatureState.Wk, panelFeatureState.Wo)) {
                    panelFeatureState.e(null);
                    if (z && (zVar = this.VK) != null) {
                        zVar.setMenu(null, this.VL);
                    }
                    return false;
                }
                panelFeatureState.Wv = false;
            }
            panelFeatureState.Wo.lr();
            if (panelFeatureState.Ww != null) {
                panelFeatureState.Wo.t(panelFeatureState.Ww);
                panelFeatureState.Ww = null;
            }
            if (!callbackJt.onPreparePanel(0, panelFeatureState.Wn, panelFeatureState.Wo)) {
                if (z && (zVar2 = this.VK) != null) {
                    zVar2.setMenu(null, this.VL);
                }
                panelFeatureState.Wo.ls();
                return false;
            }
            panelFeatureState.Wt = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            panelFeatureState.Wo.setQwertyMode(panelFeatureState.Wt);
            panelFeatureState.Wo.ls();
        }
        panelFeatureState.Wr = true;
        panelFeatureState.Ws = false;
        this.VZ = panelFeatureState;
        return true;
    }

    void c(android.support.v7.view.menu.j jVar) {
        if (this.VX) {
            return;
        }
        this.VX = true;
        this.VK.jG();
        Window.Callback callbackJt = jt();
        if (callbackJt != null && !isDestroyed()) {
            callbackJt.onPanelClosed(108, jVar);
        }
        this.VX = false;
    }

    void closePanel(int i) {
        a(o(i, true), true);
    }

    void a(PanelFeatureState panelFeatureState, boolean z) {
        z zVar;
        if (z && panelFeatureState.Wk == 0 && (zVar = this.VK) != null && zVar.isOverflowMenuShowing()) {
            c(panelFeatureState.Wo);
            return;
        }
        WindowManager windowManager = (WindowManager) this.mContext.getSystemService("window");
        if (windowManager != null && panelFeatureState.St && panelFeatureState.Wl != null) {
            windowManager.removeView(panelFeatureState.Wl);
            if (z) {
                a(panelFeatureState.Wk, panelFeatureState, (Menu) null);
            }
        }
        panelFeatureState.Wr = false;
        panelFeatureState.Ws = false;
        panelFeatureState.St = false;
        panelFeatureState.Wm = null;
        panelFeatureState.Wu = true;
        if (this.VZ == panelFeatureState) {
            this.VZ = null;
        }
    }

    private boolean c(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        PanelFeatureState panelFeatureStateO = o(i, true);
        if (panelFeatureStateO.St) {
            return false;
        }
        return b(panelFeatureStateO, keyEvent);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    private boolean d(int i, KeyEvent keyEvent) {
        boolean zHideOverflowMenu;
        boolean zB;
        z zVar;
        if (this.VN != null) {
            return false;
        }
        PanelFeatureState panelFeatureStateO = o(i, true);
        if (i == 0 && (zVar = this.VK) != null && zVar.mf() && !ViewConfiguration.get(this.mContext).hasPermanentMenuKey()) {
            if (!this.VK.isOverflowMenuShowing()) {
                if (isDestroyed() || !b(panelFeatureStateO, keyEvent)) {
                    zHideOverflowMenu = false;
                } else {
                    zHideOverflowMenu = this.VK.showOverflowMenu();
                }
            } else {
                zHideOverflowMenu = this.VK.hideOverflowMenu();
            }
        } else if (panelFeatureStateO.St || panelFeatureStateO.Ws) {
            zHideOverflowMenu = panelFeatureStateO.St;
            a(panelFeatureStateO, true);
        } else if (panelFeatureStateO.Wr) {
            if (panelFeatureStateO.Wv) {
                panelFeatureStateO.Wr = false;
                zB = b(panelFeatureStateO, keyEvent);
            } else {
                zB = true;
            }
            if (zB) {
                a(panelFeatureStateO, keyEvent);
                zHideOverflowMenu = true;
            } else {
                zHideOverflowMenu = false;
            }
        } else {
            zHideOverflowMenu = false;
        }
        if (zHideOverflowMenu) {
            AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
            } else {
                Log.w("AppCompatDelegate", "Couldn't get audio manager");
            }
        }
        return zHideOverflowMenu;
    }

    void a(int i, PanelFeatureState panelFeatureState, Menu menu) {
        if (menu == null) {
            if (panelFeatureState == null && i >= 0) {
                PanelFeatureState[] panelFeatureStateArr = this.VY;
                if (i < panelFeatureStateArr.length) {
                    panelFeatureState = panelFeatureStateArr[i];
                }
            }
            if (panelFeatureState != null) {
                menu = panelFeatureState.Wo;
            }
        }
        if ((panelFeatureState == null || panelFeatureState.St) && !isDestroyed()) {
            this.Vj.onPanelClosed(i, menu);
        }
    }

    PanelFeatureState c(Menu menu) {
        PanelFeatureState[] panelFeatureStateArr = this.VY;
        int length = panelFeatureStateArr != null ? panelFeatureStateArr.length : 0;
        for (int i = 0; i < length; i++) {
            PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
            if (panelFeatureState != null && panelFeatureState.Wo == menu) {
                return panelFeatureState;
            }
        }
        return null;
    }

    protected PanelFeatureState o(int i, boolean z) {
        PanelFeatureState[] panelFeatureStateArr = this.VY;
        if (panelFeatureStateArr == null || panelFeatureStateArr.length <= i) {
            PanelFeatureState[] panelFeatureStateArr2 = new PanelFeatureState[i + 1];
            if (panelFeatureStateArr != null) {
                System.arraycopy(panelFeatureStateArr, 0, panelFeatureStateArr2, 0, panelFeatureStateArr.length);
            }
            this.VY = panelFeatureStateArr2;
            panelFeatureStateArr = panelFeatureStateArr2;
        }
        PanelFeatureState panelFeatureState = panelFeatureStateArr[i];
        if (panelFeatureState != null) {
            return panelFeatureState;
        }
        PanelFeatureState panelFeatureState2 = new PanelFeatureState(i);
        panelFeatureStateArr[i] = panelFeatureState2;
        return panelFeatureState2;
    }

    private boolean a(PanelFeatureState panelFeatureState, int i, KeyEvent keyEvent, int i2) {
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((panelFeatureState.Wr || b(panelFeatureState, keyEvent)) && panelFeatureState.Wo != null) {
            zPerformShortcut = panelFeatureState.Wo.performShortcut(i, keyEvent, i2);
        }
        if (zPerformShortcut && (i2 & 1) == 0 && this.VK == null) {
            a(panelFeatureState, true);
        }
        return zPerformShortcut;
    }

    private void invalidatePanelMenu(int i) {
        this.Wc = (1 << i) | this.Wc;
        if (this.Wb) {
            return;
        }
        t.postOnAnimation(this.TH.getDecorView(), this.Wd);
        this.Wb = true;
    }

    void cN(int i) {
        PanelFeatureState panelFeatureStateO;
        PanelFeatureState panelFeatureStateO2 = o(i, true);
        if (panelFeatureStateO2.Wo != null) {
            Bundle bundle = new Bundle();
            panelFeatureStateO2.Wo.s(bundle);
            if (bundle.size() > 0) {
                panelFeatureStateO2.Ww = bundle;
            }
            panelFeatureStateO2.Wo.lr();
            panelFeatureStateO2.Wo.clear();
        }
        panelFeatureStateO2.Wv = true;
        panelFeatureStateO2.Wu = true;
        if ((i != 108 && i != 0) || this.VK == null || (panelFeatureStateO = o(0, false)) == null) {
            return;
        }
        panelFeatureStateO.Wr = false;
        b(panelFeatureStateO, (KeyEvent) null);
    }

    int cO(int i) {
        boolean z;
        boolean z2;
        ActionBarContextView actionBarContextView = this.VO;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.VO.getLayoutParams();
            if (this.VO.isShown()) {
                if (this.qv == null) {
                    this.qv = new Rect();
                    this.qw = new Rect();
                }
                Rect rect = this.qv;
                Rect rect2 = this.qw;
                rect.set(0, i, 0, 0);
                bo.a(this.VT, rect, rect2);
                if (marginLayoutParams.topMargin != (rect2.top == 0 ? i : 0)) {
                    marginLayoutParams.topMargin = i;
                    View view = this.VU;
                    if (view == null) {
                        this.VU = new View(this.mContext);
                        this.VU.setBackgroundColor(this.mContext.getResources().getColor(android.support.v7.a.a.c.abc_input_method_navigation_guard));
                        this.VT.addView(this.VU, -1, new ViewGroup.LayoutParams(-1, i));
                    } else {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams.height != i) {
                            layoutParams.height = i;
                            this.VU.setLayoutParams(layoutParams);
                        }
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                z = this.VU != null;
                if (!this.Vp && z) {
                    i = 0;
                }
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z2 = true;
                z = false;
            } else {
                z2 = false;
                z = false;
            }
            if (z2) {
                this.VO.setLayoutParams(marginLayoutParams);
            }
        }
        View view2 = this.VU;
        if (view2 != null) {
            view2.setVisibility(z ? 0 : 8);
        }
        return i;
    }

    private void jF() {
        if (this.VS) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private int cP(int i) {
        if (i == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i != 9) {
            return i;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    void jG() {
        z zVar = this.VK;
        if (zVar != null) {
            zVar.jG();
        }
        if (this.VP != null) {
            this.TH.getDecorView().removeCallbacks(this.VQ);
            if (this.VP.isShowing()) {
                try {
                    this.VP.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.VP = null;
        }
        jD();
        PanelFeatureState panelFeatureStateO = o(0, false);
        if (panelFeatureStateO == null || panelFeatureStateO.Wo == null) {
            return;
        }
        panelFeatureStateO.Wo.close();
    }

    class b implements android.support.v7.view.b.a {
        private android.support.v7.view.b.a Wi;

        public b(android.support.v7.view.b.a aVar) {
            this.Wi = aVar;
        }

        @Override // android.support.v7.view.b.a
        public boolean a(android.support.v7.view.b bVar, Menu menu) {
            return this.Wi.a(bVar, menu);
        }

        @Override // android.support.v7.view.b.a
        public boolean b(android.support.v7.view.b bVar, Menu menu) {
            return this.Wi.b(bVar, menu);
        }

        @Override // android.support.v7.view.b.a
        public boolean a(android.support.v7.view.b bVar, MenuItem menuItem) {
            return this.Wi.a(bVar, menuItem);
        }

        @Override // android.support.v7.view.b.a
        public void c(android.support.v7.view.b bVar) {
            this.Wi.c(bVar);
            if (AppCompatDelegateImplV9.this.VP != null) {
                AppCompatDelegateImplV9.this.TH.getDecorView().removeCallbacks(AppCompatDelegateImplV9.this.VQ);
            }
            if (AppCompatDelegateImplV9.this.VO != null) {
                AppCompatDelegateImplV9.this.jD();
                AppCompatDelegateImplV9 appCompatDelegateImplV9 = AppCompatDelegateImplV9.this;
                appCompatDelegateImplV9.VR = t.ar(appCompatDelegateImplV9.VO).B(0.0f);
                AppCompatDelegateImplV9.this.VR.a(new android.support.v4.view.z() { // from class: android.support.v7.app.AppCompatDelegateImplV9.b.1
                    @Override // android.support.v4.view.z, android.support.v4.view.y
                    public void aP(View view) {
                        AppCompatDelegateImplV9.this.VO.setVisibility(8);
                        if (AppCompatDelegateImplV9.this.VP != null) {
                            AppCompatDelegateImplV9.this.VP.dismiss();
                        } else if (AppCompatDelegateImplV9.this.VO.getParent() instanceof View) {
                            t.aw((View) AppCompatDelegateImplV9.this.VO.getParent());
                        }
                        AppCompatDelegateImplV9.this.VO.removeAllViews();
                        AppCompatDelegateImplV9.this.VR.a((y) null);
                        AppCompatDelegateImplV9.this.VR = null;
                    }
                });
            }
            if (AppCompatDelegateImplV9.this.Vl != null) {
                AppCompatDelegateImplV9.this.Vl.b(AppCompatDelegateImplV9.this.VN);
            }
            AppCompatDelegateImplV9.this.VN = null;
        }
    }

    private final class d implements r.a {
        d() {
        }

        @Override // android.support.v7.view.menu.r.a
        public void a(android.support.v7.view.menu.j jVar, boolean z) {
            android.support.v7.view.menu.j jVarLA = jVar.lA();
            boolean z2 = jVarLA != jVar;
            AppCompatDelegateImplV9 appCompatDelegateImplV9 = AppCompatDelegateImplV9.this;
            if (z2) {
                jVar = jVarLA;
            }
            PanelFeatureState panelFeatureStateC = appCompatDelegateImplV9.c((Menu) jVar);
            if (panelFeatureStateC != null) {
                if (z2) {
                    AppCompatDelegateImplV9.this.a(panelFeatureStateC.Wk, panelFeatureStateC, jVarLA);
                    AppCompatDelegateImplV9.this.a(panelFeatureStateC, true);
                } else {
                    AppCompatDelegateImplV9.this.a(panelFeatureStateC, z);
                }
            }
        }

        @Override // android.support.v7.view.menu.r.a
        public boolean d(android.support.v7.view.menu.j jVar) {
            Window.Callback callbackJt;
            if (jVar != null || !AppCompatDelegateImplV9.this.Vn || (callbackJt = AppCompatDelegateImplV9.this.jt()) == null || AppCompatDelegateImplV9.this.isDestroyed()) {
                return true;
            }
            callbackJt.onMenuOpened(108, jVar);
            return true;
        }
    }

    private final class a implements r.a {
        a() {
        }

        @Override // android.support.v7.view.menu.r.a
        public boolean d(android.support.v7.view.menu.j jVar) {
            Window.Callback callbackJt = AppCompatDelegateImplV9.this.jt();
            if (callbackJt == null) {
                return true;
            }
            callbackJt.onMenuOpened(108, jVar);
            return true;
        }

        @Override // android.support.v7.view.menu.r.a
        public void a(android.support.v7.view.menu.j jVar, boolean z) {
            AppCompatDelegateImplV9.this.c(jVar);
        }
    }

    protected static final class PanelFeatureState {
        boolean St;
        int Wk;
        ViewGroup Wl;
        View Wm;
        View Wn;
        android.support.v7.view.menu.j Wo;
        android.support.v7.view.menu.h Wp;
        Context Wq;
        boolean Wr;
        boolean Ws;
        public boolean Wt;
        boolean Wu = false;
        boolean Wv;
        Bundle Ww;
        int background;
        int gravity;
        int windowAnimations;
        int x;
        int y;

        PanelFeatureState(int i) {
            this.Wk = i;
        }

        public boolean jI() {
            if (this.Wm == null) {
                return false;
            }
            return this.Wn != null || this.Wp.getAdapter().getCount() > 0;
        }

        void Q(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(android.support.v7.a.a.C0028a.actionBarPopupTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            themeNewTheme.resolveAttribute(android.support.v7.a.a.C0028a.panelMenuListTheme, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            } else {
                themeNewTheme.applyStyle(android.support.v7.a.a.i.Theme_AppCompat_CompactMenu, true);
            }
            android.support.v7.view.d dVar = new android.support.v7.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.Wq = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(android.support.v7.a.a.j.AppCompatTheme);
            this.background = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AppCompatTheme_panelBackground, 0);
            this.windowAnimations = typedArrayObtainStyledAttributes.getResourceId(android.support.v7.a.a.j.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        void e(android.support.v7.view.menu.j jVar) {
            android.support.v7.view.menu.h hVar;
            android.support.v7.view.menu.j jVar2 = this.Wo;
            if (jVar == jVar2) {
                return;
            }
            if (jVar2 != null) {
                jVar2.b(this.Wp);
            }
            this.Wo = jVar;
            if (jVar == null || (hVar = this.Wp) == null) {
                return;
            }
            jVar.a(hVar);
        }

        s b(r.a aVar) {
            if (this.Wo == null) {
                return null;
            }
            if (this.Wp == null) {
                this.Wp = new android.support.v7.view.menu.h(this.Wq, android.support.v7.a.a.g.abc_list_menu_item_layout);
                this.Wp.a(aVar);
                this.Wo.a(this.Wp);
            }
            return this.Wp.d(this.Wl);
        }

        private static class SavedState implements Parcelable {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: android.support.v7.app.AppCompatDelegateImplV9.PanelFeatureState.SavedState.1
                @Override // android.os.Parcelable.ClassLoaderCreator
                /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return SavedState.l(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public SavedState createFromParcel(Parcel parcel) {
                    return SavedState.l(parcel, null);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: cQ, reason: merged with bridge method [inline-methods] */
                public SavedState[] newArray(int i) {
                    return new SavedState[i];
                }
            };
            boolean St;
            int Wk;
            Bundle qD;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            SavedState() {
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.Wk);
                parcel.writeInt(this.St ? 1 : 0);
                if (this.St) {
                    parcel.writeBundle(this.qD);
                }
            }

            static SavedState l(Parcel parcel, ClassLoader classLoader) {
                SavedState savedState = new SavedState();
                savedState.Wk = parcel.readInt();
                savedState.St = parcel.readInt() == 1;
                if (savedState.St) {
                    savedState.qD = parcel.readBundle(classLoader);
                }
                return savedState;
            }
        }
    }

    private class c extends ContentFrameLayout {
        public c(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return AppCompatDelegateImplV9.this.dispatchKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0 && R((int) motionEvent.getX(), (int) motionEvent.getY())) {
                AppCompatDelegateImplV9.this.closePanel(0);
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i) {
            setBackgroundDrawable(android.support.v7.c.a.b.k(getContext(), i));
        }

        private boolean R(int i, int i2) {
            return i < -5 || i2 < -5 || i > getWidth() + 5 || i2 > getHeight() + 5;
        }
    }
}
