package com.ximalaya.ting.android.host.hybrid;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.widget.FrameLayout;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.ximalaya.ting.android.framework.c.m;
import com.ximalaya.ting.android.framework.view.SlideView;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.b.f;
import com.ximalaya.ting.android.host.fragment.BaseFragment2;
import com.ximalaya.ting.android.host.fragment.ImageMultiPickFragment;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.bundleframework.route.a.i;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.view.other.AutoSorbImageView;
import com.ximalaya.ting.android.hybridview.HybridView;
import com.ximalaya.ting.android.hybridview.ScrollWebView;
import com.ximalaya.ting.android.hybridview.o;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.q;
import com.ximalaya.ting.android.hybridview.view.h;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class HybridFragment extends HybridBaseFragment implements f, o {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private PullToRefreshHybridView bMA;
    private boolean bMB;
    private boolean bMC;
    private boolean bMD;
    protected boolean bME;
    protected boolean bMF;
    protected String bMG;
    private HybridView bMt;
    private boolean bMu;
    private Set<q> bMv;
    private p.a bMw;
    private boolean bMx;
    private AutoSorbImageView bMy;
    private String bMz;
    protected com.ximalaya.ting.android.firework.a.d bqN;
    private boolean bsj;
    private long startTime;
    private Uri uri;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("HybridFragment.java", HybridFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", "inflate", "android.view.LayoutInflater", "int:android.view.ViewGroup", "resource:root", "", "android.view.View"), 466);
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment
    public boolean IE() {
        return true;
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected String IQ() {
        return "HybridFragment";
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    protected void Pe() {
    }

    protected int Pu() {
        return 86888888;
    }

    public HybridFragment() {
        this.bMt = null;
        this.bMu = false;
        this.bMv = new HashSet();
        this.startTime = -1L;
        this.bMB = true;
        this.bMC = false;
        this.bMD = false;
        this.bME = false;
        this.bMF = false;
        this.bsj = false;
    }

    @SuppressLint({"ValidFragment"})
    public HybridFragment(boolean z, int i, SlideView.a aVar, boolean z2) {
        super(z, i, aVar, z2);
        this.bMt = null;
        this.bMu = false;
        this.bMv = new HashSet();
        this.startTime = -1L;
        this.bMB = true;
        this.bMC = false;
        this.bMD = false;
        this.bME = false;
        this.bMF = false;
        this.bsj = false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (this.bMq) {
            Pp();
        } else {
            if (this.bMg == null || !this.bMg.Po() || this.bMt.getWebView() == null || !(this.bMt.getWebView() instanceof ScrollWebView)) {
                return;
            }
            ((ScrollWebView) this.bMt.getWebView()).setOnScrollListener(new ScrollWebView.a() { // from class: com.ximalaya.ting.android.host.hybrid.HybridFragment.1
                @Override // com.ximalaya.ting.android.hybridview.ScrollWebView.a
                public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
                }

                @Override // com.ximalaya.ting.android.hybridview.ScrollWebView.a
                public void onScrollChanged(int i, int i2, int i3, int i4) {
                    float f;
                    int height = ((int) (HybridFragment.this.eY().getResources().getDisplayMetrics().widthPixels * 0.594f)) - HybridFragment.this.bMg.getHeight();
                    float f2 = i2 < 0 ? 0.0f : i2;
                    float f3 = height;
                    if (f2 >= f3) {
                        f = 1.0f;
                        if (!HybridFragment.this.bMC) {
                            m.c(HybridFragment.this.getWindow(), true);
                            HybridFragment.this.bMC = true;
                            HybridFragment.this.bMD = false;
                        }
                    } else {
                        f = f2 / f3;
                        if (!HybridFragment.this.bMD) {
                            m.c(HybridFragment.this.getWindow(), HybridFragment.this.bMB);
                            HybridFragment.this.bMC = false;
                            HybridFragment.this.bMD = true;
                        }
                    }
                    HybridFragment.this.bMg.ad(f);
                }
            });
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.uri = (Uri) arguments.getParcelable("loadUrl");
        this.startTime = arguments.getLong(com.ximalaya.ting.android.host.xdcs.a.b.START_TIME, -1L);
        boolean z = arguments.getBoolean("fadeActionBar", false);
        this.bMl = arguments.getBoolean("fullscreen", false);
        this.bMm = arguments.getBoolean("fullScreenWithStatusBar", false);
        this.bMs = arguments.getBoolean("transparent", false);
        this.bMn = arguments.getBoolean("embedded", false);
        this.bMG = arguments.getString("webBackgroundColor");
        this.bMz = arguments.getString("overlay");
        dE(z);
        if (this.uri == null) {
            String string = arguments.getString("extra_url");
            if (!TextUtils.isEmpty(string)) {
                this.uri = Uri.parse(string);
            }
        }
        Uri uri = this.uri;
        if (uri != null) {
            try {
                if ("landscape".equals(uri.getQueryParameter("_orientation"))) {
                    this.bMp = true;
                    this.bMl = true;
                }
                if ("1".equals(this.uri.getQueryParameter("_fullscreen"))) {
                    this.bMl = true;
                }
                if ("1".equals(this.uri.getQueryParameter("_full_with_bar"))) {
                    this.bMm = true;
                }
                if ("1".equals(this.uri.getQueryParameter("_transparent"))) {
                    this.bMs = true;
                }
                if ("1".equals(this.uri.getQueryParameter("_config_backup"))) {
                    this.bME = true;
                }
                if ("1".equals(this.uri.getQueryParameter("_fix_keyboard"))) {
                    this.bMF = true;
                }
                if ("1".equals(this.uri.getQueryParameter("_full_with_transparent_bar"))) {
                    this.bMn = true;
                }
                if ("light".equals(this.uri.getQueryParameter("_status_bar_mode"))) {
                    this.bMB = false;
                }
                if (this.uri.getQueryParameter("_nav_bgcolor") != null) {
                    String queryParameter = this.uri.getQueryParameter("_nav_bgcolor");
                    if (!queryParameter.startsWith("#")) {
                        queryParameter = "#" + queryParameter;
                    }
                    try {
                        this.bMo = Color.parseColor(queryParameter);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                if (this.uri.getQueryParameter("_web_bgcolor") != null) {
                    String queryParameter2 = this.uri.getQueryParameter("_web_bgcolor");
                    if (!queryParameter2.startsWith("#")) {
                        queryParameter2 = "#" + queryParameter2;
                    }
                    this.bMG = queryParameter2;
                }
            } catch (UnsupportedOperationException e2) {
                e2.printStackTrace();
                com.ximalaya.ting.android.framework.c.o.O("UriError", "UnsupportedOperationException " + this.uri.toString());
                this.bMq = true;
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean LN() {
        return this.bMB;
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (TextUtils.isEmpty(this.bMz)) {
            return;
        }
        Pr();
    }

    protected final void r(Uri uri) {
        if (uri == null || uri.getHost() == null || !uri.getHost().contains("ximalaya.com")) {
            return;
        }
        CookieSyncManager.createInstance(getContext());
        CookieManager cookieManager = CookieManager.getInstance();
        if (Build.VERSION.SDK_INT < 21) {
            cookieManager.removeExpiredCookie();
        }
        cookieManager.setAcceptCookie(true);
        try {
            String strReplace = CommonRequestM.getInstanse().getCookieForH5(uri).replace(";domain=.ximalaya.com;path=/;", "");
            if (!TextUtils.isEmpty(strReplace)) {
                for (String str : strReplace.split(";")) {
                    if (!TextUtils.isEmpty(str)) {
                        cookieManager.setCookie(uri.toString(), str + ";domain=.ximalaya.com;path=/;");
                    }
                }
            }
            if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                return;
            }
            cookieManager.setCookie(uri.toString(), "_token=null;domain=.ximalaya.com;path=/;");
        } catch (com.ximalaya.ting.android.opensdk.httputil.m e) {
            e.printStackTrace();
        }
    }

    void Pr() {
        AutoSorbImageView autoSorbImageView = this.bMy;
        if (autoSorbImageView != null) {
            if (autoSorbImageView.getVisibility() != 0) {
                this.bMy.setVisibility(0);
                return;
            }
            return;
        }
        this.bMy = new AutoSorbImageView(eY());
        this.bMy.setId(com.ximalaya.ting.android.host.a.e.host_home_bottom_ad);
        this.bMy.setImageResource(com.ximalaya.ting.android.host.a.d.component_game_float_btn);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(0, 0);
        if (getView() instanceof FrameLayout) {
            marginLayoutParams = new FrameLayout.LayoutParams(-2, -2);
            ((FrameLayout.LayoutParams) marginLayoutParams).gravity = 8388691;
        }
        marginLayoutParams.bottomMargin = com.ximalaya.ting.android.framework.g.b.d(getContext(), 60.0f);
        this.bMy.setLayoutParams(marginLayoutParams);
        if (getView() instanceof ViewGroup) {
            ((ViewGroup) getView()).addView(this.bMy);
        }
        this.bMy.setOnClickListener(new AnonymousClass2());
        AutoTraceHelper.d(this.bMy, "");
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.HybridFragment$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("HybridFragment.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.hybrid.HybridFragment$2", "android.view.View", "view", "", "void"), 301);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (TextUtils.isEmpty(HybridFragment.this.bMz)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(HybridFragment.this.bMz);
                jSONObject.optString("imgUrl");
                String strOptString = jSONObject.optString("uri");
                Intent intent = new Intent();
                Uri uri = Uri.parse(strOptString);
                String queryParameter = uri.getQueryParameter("_fullscreen");
                if (!TextUtils.isEmpty(queryParameter) && queryParameter.equals("1")) {
                    intent.putExtra("fullscreen", true);
                }
                intent.setData(uri);
                HybridFragment.this.n(intent);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            com.ximalaya.a.f.Hn().b(new a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public PullToRefreshHybridView Ps() {
        return this.bMA;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridBaseFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        super.B(bundle);
        this.bMA = (PullToRefreshHybridView) findViewById(com.ximalaya.ting.android.host.a.e.rootview);
        this.bMA.setMode(PullToRefreshBase.Mode.DISABLED);
        this.bMt = this.bMA.getRefreshableView();
        long j = this.startTime;
        if (j > 0) {
            this.bMt.setE2EStartTime(j);
            this.startTime = -1L;
        }
        if (this.bMs) {
            jX(Color.parseColor("#00000000"));
            this.bMt.eO(false);
        } else if (!TextUtils.isEmpty(this.bMG)) {
            try {
                jX(Color.parseColor(this.bMG));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.bMt.a(new HybridView.c() { // from class: com.ximalaya.ting.android.host.hybrid.HybridFragment.3
            @Override // com.ximalaya.ting.android.hybridview.HybridView.c
            public void gN(String str) {
                if (!TextUtils.isEmpty(str) && str.startsWith("http")) {
                    HybridFragment.this.r(Uri.parse(str));
                }
            }
        });
        a(this, this.bMt, new com.ximalaya.ting.android.hybridview.c.b() { // from class: com.ximalaya.ting.android.host.hybrid.HybridFragment.4
            @Override // com.ximalaya.ting.android.hybridview.c.b
            public void a(String str, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.c.a aVar) {
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public void dH(boolean z) {
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public z k(String str, JSONObject jSONObject) {
                return null;
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public boolean dF(boolean z) {
                return HybridFragment.this.dF(z);
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public boolean c(boolean z, String str) {
                return HybridFragment.this.c(z, str);
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public void close() {
                HybridFragment.this.close();
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public void a(Intent intent, p.a aVar) {
                HybridFragment.this.a(intent, aVar);
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public z n(Intent intent) {
                return HybridFragment.this.n(intent);
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public void a(q qVar) {
                HybridFragment.this.bMv.add(qVar);
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public void b(q qVar) {
                if (HybridFragment.this.bMv.isEmpty()) {
                    return;
                }
                HybridFragment.this.bMv.remove(qVar);
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public Set<q> getLifeCycleListeners() {
                return HybridFragment.this.bMv;
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public h getTitleView() {
                return HybridFragment.this.Po() ? HybridFragment.this.bMg : HybridFragment.this.bMf;
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public View getContentView() {
                return HybridFragment.this.getView();
            }

            @Override // com.ximalaya.ting.android.hybridview.c.b
            public void eA(String str) {
                HybridFragment.this.eA(str);
            }
        });
    }

    protected void jX(int i) {
        this.brW.setBackgroundColor(i);
        if (this.brW instanceof SlideView) {
            ((SlideView) this.brW).getContentView().setBackgroundColor(i);
        }
        this.bMt.getWebView().setBackgroundColor(i);
        this.bMr.setBackgroundColor(i);
    }

    public final h getTitleView() {
        return Po() ? this.bMg : this.bMf;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void loadData() {
        try {
            if (this.uri != null) {
                ad(this.uri.toString(), null);
            }
        } catch (Exception e) {
            com.ximalaya.ting.android.xmutil.d.e("hybridFragment", "isDetach : " + e.getMessage());
        }
    }

    static final View a(HybridFragment hybridFragment, LayoutInflater layoutInflater, int i, ViewGroup viewGroup, org.a.a.a aVar) {
        return layoutInflater.inflate(i, viewGroup);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridBaseFragment
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int iAC = com.ximalaya.ting.android.hybridview.f.aC("hybrid_main", "layout");
        return (View) com.ximalaya.a.c.Hm().a(new b(new Object[]{this, layoutInflater, org.a.b.a.b.pc(iAC), null, org.a.b.b.b.a(ajc$tjp_0, this, layoutInflater, org.a.b.a.b.pc(iAC), null)}).linkClosureAndJoinPoint(Event.PageShowStack.PageState.PAGE_SHOWING));
    }

    public void a(Fragment fragment, HybridView hybridView, com.ximalaya.ting.android.hybridview.c.b bVar) {
        hybridView.a(fragment, bVar);
        this.bMu = true;
    }

    public HybridView Pt() {
        return this.bMt;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        Set<q> set = this.bMv;
        if (set != null) {
            Iterator<q> it = set.iterator();
            while (it.hasNext()) {
                it.next().onPause();
            }
        }
        super.onPause();
    }

    @Override // android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        Set<q> set = this.bMv;
        if (set != null) {
            Iterator<q> it = set.iterator();
            while (it.hasNext()) {
                it.next().onStart();
            }
        }
        if (eY() == null || !this.bMp) {
            return;
        }
        eY().setRequestedOrientation(0);
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        this.bGy = Pu();
        super.IJ();
        Set<q> set = this.bMv;
        if (set != null) {
            Iterator<q> it = set.iterator();
            while (it.hasNext()) {
                it.next().onResume();
            }
        }
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Set<q> set = this.bMv;
        if (set != null) {
            Iterator<q> it = set.iterator();
            while (it.hasNext()) {
                it.next().onConfigurationChanged(configuration);
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onStop() {
        Set<q> set = this.bMv;
        if (set != null) {
            Iterator<q> it = set.iterator();
            while (it.hasNext()) {
                it.next().onStop();
            }
        }
        try {
            Pq();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.onStop();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        this.bMu = false;
        Set<q> set = this.bMv;
        if (set != null) {
            try {
                Iterator<q> it = set.iterator();
                while (it.hasNext()) {
                    it.next().a(this.bMt);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        HybridView hybridView = this.bMt;
        if (hybridView != null) {
            hybridView.destroy();
        }
        this.bMv.clear();
        this.bMv = null;
        if (eY() != null && this.bMp) {
            eY().setRequestedOrientation(1);
        }
        super.onDestroy();
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        HybridView hybridView = this.bMt;
        if (hybridView != null) {
            if (z) {
                if (hybridView.getWebView() != null) {
                    this.bMt.getWebView().onResume();
                }
            } else if (hybridView.getWebView() != null) {
                this.bMt.getWebView().onPause();
            }
        }
        Set<q> set = this.bMv;
        if (set != null && this.bsj != z) {
            Iterator<q> it = set.iterator();
            while (it.hasNext()) {
                it.next().dK(z);
            }
        }
        this.bsj = z;
    }

    public void ad(String str, String str2) throws Exception {
        if (this.bMu) {
            this.bMt.aD(str, str2);
            return;
        }
        throw new Exception("should invoke attach function first !");
    }

    public z n(Intent intent) {
        return b(intent, (p.a) null);
    }

    public boolean dF(boolean z) {
        if (dG(z)) {
            return false;
        }
        close();
        return true;
    }

    public boolean c(boolean z, String str) {
        if (TextUtils.isEmpty(str)) {
            return dF(z);
        }
        return com.ximalaya.ting.android.hybridview.e.f.d.kS(str) == 0;
    }

    @Override // com.ximalaya.ting.android.hybridview.o
    public void Pv() {
        this.bGu = null;
        close();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public boolean jE() {
        if (!this.bMx && dG(true)) {
            return true;
        }
        Pe();
        return false;
    }

    public void close() {
        this.bMx = true;
        com.ximalaya.ting.android.hybridview.e.f.d.M(this);
        com.ximalaya.ting.android.firework.a.d dVar = this.bqN;
        if (dVar != null) {
            dVar.z(this);
            return;
        }
        if (eY() != null && !eY().getClass().getName().contains("MainActivity")) {
            ID();
        } else if (this.bMs) {
            ((MainActivity) this.mActivity).onBackPressed();
        } else {
            finish();
        }
    }

    private boolean dG(boolean z) {
        if (z && !this.bMv.isEmpty()) {
            Iterator<q> it = this.bMv.iterator();
            while (it.hasNext()) {
                if (it.next().Qi()) {
                    return true;
                }
            }
        }
        HybridView hybridView = this.bMt;
        if (hybridView == null || !hybridView.aje()) {
            return false;
        }
        this.bMt.goBack();
        return true;
    }

    @Override // com.ximalaya.ting.android.host.b.f
    public void a(Class<?> cls, int i, Object... objArr) {
        p.a aVar = this.bMw;
        if (aVar != null) {
            if (objArr != null && objArr.length > 0) {
                aVar.a(z.bp(objArr[0]));
            } else {
                this.bMw.a(z.g(-1L, "request has been canceled"));
            }
            this.bMw = null;
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Set<q> set = this.bMv;
        if (set != null) {
            Iterator<q> it = set.iterator();
            while (it.hasNext()) {
                it.next().onActivityResult(i, i2, intent);
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    public void a(Intent intent, p.a aVar) {
        String stringExtra = intent.getStringExtra("_fragment_name");
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = "";
        }
        switch (stringExtra) {
            case "qrcode":
                this.bMw = aVar;
                Serializable serializableExtra = intent.getSerializableExtra("_fragment");
                try {
                    if (serializableExtra instanceof Class) {
                        BaseFragment2 baseFragment2 = (BaseFragment2) ((Class) serializableExtra).newInstance();
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("fromJs", true);
                        baseFragment2.setArguments(bundle);
                        baseFragment2.a((f) this);
                        d(baseFragment2, -1, -1);
                    }
                    break;
                } catch (Exception e) {
                    com.ximalaya.ting.android.xmutil.d.e("start_page", e.getMessage());
                }
                break;
            case "selectImage":
                this.bMw = aVar;
                try {
                    int intExtra = intent.getIntExtra("_max_select", 1);
                    ImageMultiPickFragment imageMultiPickFragmentA = ImageMultiPickFragment.a(intExtra, intExtra, intExtra == 1, (String) null);
                    imageMultiPickFragmentA.a((f) this);
                    d(imageMultiPickFragmentA, -1, -1);
                    break;
                } catch (Exception e2) {
                    com.ximalaya.ting.android.xmutil.d.e("start_page", e2.getMessage());
                    return;
                }
                break;
            default:
                z zVarB = b(intent, aVar);
                if (aVar != null && zVarB.ajo() != 0) {
                    aVar.a(zVarB);
                    break;
                }
                break;
        }
    }

    private z b(Intent intent, p.a aVar) {
        Uri data = intent.getData();
        if (data == null) {
            return z.ajr();
        }
        if (!data.isOpaque()) {
            String scheme = data.getScheme();
            if ("component.xm".equals(data.getHost()) || "http".equals(scheme) || "https".equals(scheme)) {
                String stringExtra = intent.getStringExtra(com.ximalaya.ting.android.hybridview.e.a.KEY);
                String stringExtra2 = intent.getStringExtra("overlay");
                boolean booleanExtra = intent.getBooleanExtra("fullscreen", false);
                Bundle bundle = new Bundle();
                bundle.putParcelable("loadUrl", data);
                bundle.putString("extra_url", data.toString());
                bundle.putString("overlay", stringExtra2);
                bundle.putBoolean("fullscreen", booleanExtra);
                NativeHybridFragment nativeHybridFragment = new NativeHybridFragment();
                nativeHybridFragment.setArguments(bundle);
                if (!TextUtils.isEmpty(stringExtra) || !com.ximalaya.ting.android.hybridview.e.f.d.akq()) {
                    com.ximalaya.ting.android.hybridview.e.f.d.a(nativeHybridFragment, data, stringExtra);
                }
                if (aVar != null) {
                    this.bMw = aVar;
                    nativeHybridFragment.a((f) this);
                }
                String stringExtra3 = intent.getStringExtra("direction");
                d(nativeHybridFragment, "btt".equals(stringExtra3) ? com.ximalaya.ting.android.host.a.C0195a.host_slide_in_bottom : com.ximalaya.ting.android.host.a.C0195a.host_slide_in_right, "btt".equals(stringExtra3) ? com.ximalaya.ting.android.host.a.C0195a.host_slide_out_bottom : com.ximalaya.ting.android.host.a.C0195a.host_slide_out_right);
                return z.ajq();
            }
            if ("iting".equals(data.getScheme())) {
                try {
                    if (i.UU().UF().b(eY(), data)) {
                        return z.ajq();
                    }
                } catch (Exception unused) {
                }
            }
        }
        startActivity(intent);
        return z.ajq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eA(String str) {
        h(str);
    }
}
