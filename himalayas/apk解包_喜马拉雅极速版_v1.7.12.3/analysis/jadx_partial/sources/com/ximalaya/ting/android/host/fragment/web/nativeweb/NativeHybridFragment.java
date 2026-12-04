package com.ximalaya.ting.android.host.fragment.web.nativeweb;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.AdapterView;
import com.handmark.pulltorefresh.library.PullToRefreshBase;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.framework.service.DownloadService;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.activity.web.WebActivity;
import com.ximalaya.ting.android.host.b.j;
import com.ximalaya.ting.android.host.b.n;
import com.ximalaya.ting.android.host.fragment.other.web.js.JSInterface;
import com.ximalaya.ting.android.host.hybrid.HybridFragment;
import com.ximalaya.ting.android.host.hybrid.providerSdk.jsinterface.JsSdkInterface;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.u;
import com.ximalaya.ting.android.hybridview.ScrollWebView;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NativeHybridFragment extends HybridFragment implements View.OnLongClickListener, DownloadListener, com.ximalaya.ting.android.host.b.i, com.ximalaya.ting.android.host.fragment.web.a, com.ximalaya.ting.android.host.fragment.web.a.e {
    private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
    private boolean bLA;
    b bLB;
    c bLC;
    private WebViewClient bLD;
    private com.ximalaya.ting.android.opensdk.player.service.c bLE;
    a bLF;
    d bLG;
    private boolean bLH;
    private String bLI;
    private String bLJ;
    private com.ximalaya.ting.android.host.fragment.other.web.c bLK;
    private boolean bLL;
    private boolean bLM;
    private boolean bLN;
    private com.ximalaya.ting.android.host.fragment.other.web.b bLO;
    private com.ximalaya.ting.android.host.util.e.f.a bLP;
    private boolean bLQ;
    private int bLR;
    private j bLw;
    private f bLx;
    private JSInterface bLy;
    public com.ximalaya.ting.android.host.manager.share.d bLz;
    private WebView mWebView;
    private String url;

    static {
        ajc$preClinit();
    }

    private static void ajc$preClinit() {
        org.a.b.b.b bVar = new org.a.b.b.b("NativeHybridFragment.java", NativeHybridFragment.class);
        ajc$tjp_0 = bVar.a("method-call", bVar.b("1", com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, "com.ximalaya.ting.android.host.view.BaseBottomDialog", "", "", "", "void"), 1363);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Ni() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nj() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean Nq() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.e
    public /* synthetic */ Activity getActivity() {
        return super.eY();
    }

    public static class a {
        private boolean bLW;
        private boolean bLX;
        n bLl;
    }

    private static BaseFragment a(Bundle bundle, a aVar) {
        BaseFragment baseFragmentHk = null;
        try {
            String string = bundle.getString("extra_url");
            if (!TextUtils.isEmpty(string)) {
                baseFragmentHk = com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UP().Uz().hk(string);
                if (baseFragmentHk != null) {
                    bundle.putAll(baseFragmentHk.getArguments());
                    baseFragmentHk.setArguments(bundle);
                    if (aVar != null && (baseFragmentHk instanceof NativeHybridFragment)) {
                        ((NativeHybridFragment) baseFragmentHk).a(aVar);
                    }
                } else {
                    bundle.putString("extra_url", string.replace("no_hybrid=true", ""));
                }
            }
        } catch (Exception unused) {
        }
        if (baseFragmentHk != null) {
            return baseFragmentHk;
        }
        NativeHybridFragment nativeHybridFragment = new NativeHybridFragment(aVar);
        nativeHybridFragment.setArguments(bundle);
        return nativeHybridFragment;
    }

    public void a(a aVar) {
        this.bLF = aVar;
    }

    public static BaseFragment f(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("extra_url", str);
        bundle.putBoolean("show_title", z);
        return H(bundle);
    }

    public static BaseFragment H(Bundle bundle) {
        return a(bundle, (a) null);
    }

    public static void a(MainActivity mainActivity, String str, boolean z) {
        if (mainActivity == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (gH(str)) {
            try {
                com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(mainActivity, Uri.parse(gI(str)));
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        mainActivity.F(f(str, z));
    }

    public static boolean gH(String str) {
        return (TextUtils.isEmpty(str) || !str.startsWith("iting://") || "component.xm".equals(Uri.parse(str).getHost())) ? false : true;
    }

    private static String gI(String str) {
        return (!TextUtils.isEmpty(str) && str.startsWith("iting")) ? str.replaceFirst("iting", "uting") : str;
    }

    @SuppressLint({"ValidFragment"})
    public NativeHybridFragment(a aVar) {
        super(true, 1, null, false);
        this.bLA = false;
        this.bLH = false;
        this.bLL = false;
        this.bLM = true;
        this.bLN = true;
        this.bLQ = false;
        this.bLR = 0;
        a(aVar);
        this.bLB = new b();
        this.bLC = new c();
        StringBuilder sb = new StringBuilder();
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            sb.append(com.ximalaya.ting.android.host.manager.a.c.getToken());
            sb.append(com.ximalaya.ting.android.host.manager.a.c.getUid());
        }
        this.bLG = new d(this);
    }

    public NativeHybridFragment() {
        this(null);
    }

    private com.ximalaya.ting.android.host.fragment.other.web.e OX() {
        if (this.bLw == null) {
            this.bLw = new com.ximalaya.ting.android.host.fragment.other.web.e(OY());
        }
        return (com.ximalaya.ting.android.host.fragment.other.web.e) this.bLw;
    }

    f OY() {
        if (this.bLx == null) {
            this.bLx = new f(this);
        }
        return this.bLx;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.putString("extra_url", str);
        }
    }

    com.ximalaya.ting.android.host.b.f OZ() {
        return this.bGu;
    }

    public JSInterface Os() {
        if (this.bLy == null) {
            this.bLy = new JSInterface(new com.ximalaya.ting.android.host.fragment.web.nativeweb.c(this));
        }
        return this.bLy;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment
    public void IJ() {
        super.IJ();
        if (getWebView() != null) {
            getWebView().onResume();
            getWebView().requestFocus();
        }
        if (eY() instanceof MainActivity) {
            ((MainActivity) eY()).a(OX());
        }
        com.ximalaya.ting.android.host.manager.share.d dVar = this.bLz;
        if (dVar != null) {
            dVar.C(4, Os().NW().getSourceId());
        }
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (getWebView() != null) {
            getWebView().onPause();
        }
        this.bLA = com.ximalaya.ting.android.host.manager.a.c.SI();
        Pa();
        super.onPause();
    }

    public void Pa() {
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).c(this.bLE);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.host.hybrid.HybridBaseFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void B(Bundle bundle) {
        FragmentActivity fragmentActivityEY;
        if (this.bMq) {
            return;
        }
        this.bLO = new com.ximalaya.ting.android.host.fragment.other.web.b(this);
        super.B(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey("extra_url")) {
                this.url = arguments.getString("extra_url");
            }
            if (arguments.containsKey("extra_data")) {
                this.bLI = arguments.getString("extra_data");
                this.bLB.isExternalUrl = false;
            }
            if (arguments.containsKey("extra_data_base_url")) {
                this.bLJ = arguments.getString("extra_data_base_url");
            }
            if (arguments.containsKey("fit_soft_keyboard")) {
                this.bMF = arguments.getBoolean("fit_soft_keyboard");
            }
            if (this.bMF && (fragmentActivityEY = eY()) != null) {
                com.ximalaya.ting.android.host.util.b.J(fragmentActivityEY);
            }
            if (TextUtils.isEmpty(this.url)) {
                if (!TextUtils.isEmpty(this.bLI)) {
                    e(getWebView());
                    return;
                } else {
                    finish();
                    return;
                }
            }
            if (!arguments.getBoolean("is_scan_code_url", false)) {
                u.aA(getContext(), this.url);
            }
            if (!TextUtils.isEmpty(this.url) && ((this.url.contains("koudaitong.com") || this.url.contains("youzan.com") || this.url.contains("kdt.im")) && eY() != null)) {
                Intent intent = new Intent(eY(), (Class<?>) WebActivity.class);
                intent.putExtras(arguments);
                eY().startActivity(intent);
                ID();
                return;
            }
            if (!arguments.containsKey("is_external_url")) {
                if (!this.url.contains("ximalaya.com")) {
                    if (this.url.contains("_ext=")) {
                        this.bLB.isExternalUrl = this.url.contains("_ext=1");
                    }
                } else {
                    this.bLB.isExternalUrl = false;
                }
            } else {
                this.bLB.isExternalUrl = arguments.getBoolean("is_external_url", false);
            }
            if (!arguments.containsKey("show_share_btn")) {
                if (arguments.containsKey("web_view_type")) {
                    this.bLC.bMb = arguments.getInt("web_view_type") == 8;
                }
            } else {
                this.bLC.bMb = arguments.getBoolean("show_share_btn", false);
            }
            if (arguments.containsKey("share_cover_path")) {
                this.bLC.bMc = arguments.getString("share_cover_path");
            }
            if (arguments.containsKey("share_content")) {
                this.bLC.aYI = arguments.getString("share_content");
            }
            if (arguments.containsKey("share_title")) {
                this.bLC.bMd = arguments.getString("share_title");
            }
            if (arguments.containsKey("share_url")) {
                this.bLC.bMe = arguments.getString("share_url");
            }
            if (arguments.containsKey("custom_share_button") && arguments.getBoolean("custom_share_button", false)) {
                this.bLO.jT(4);
            }
            if (arguments.containsKey("force_remove_cookie")) {
                this.bLB.bLY = arguments.getBoolean("force_remove_cookie", false);
            }
            this.bLC.Uo = arguments.getBoolean("show_title", true);
            this.bLB.bLZ = arguments.getBoolean("login_from_oauth_sdk", false);
            this.bLC.isLandScape = arguments.getBoolean("is_landscape", false);
            if (TextUtils.equals(com.ximalaya.ting.android.host.util.b.e.aad().acF(), this.url)) {
                this.bLB.bMa = true;
            }
            this.bLA = com.ximalaya.ting.android.host.manager.a.c.SI();
            if (getWindow() != null) {
                getWindow().setSoftInputMode(19);
            }
            if (this.bLC.bMb) {
                this.bLO.jT(1);
            }
            Pg();
            if (getWebView() == null) {
                finish();
                com.ximalaya.ting.android.framework.g.g.fz("初始化网页出现异常，请稍后重试");
                return;
            } else {
                e(getWebView());
                cO(false);
                this.mWebView.setOnLongClickListener(this);
                return;
            }
        }
        finish();
    }

    private void e(WebView webView) {
        if (webView != null) {
            try {
                webView.removeJavascriptInterface("searchBoxJavaBridge_");
                webView.removeJavascriptInterface("accessibility");
                webView.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        WebSettings settings = webView.getSettings();
        String str = settings.getUserAgentString() + " kdtUnion_iting/" + com.ximalaya.ting.android.host.util.a.c.getVersion(this.mContext) + " ";
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(this.mWebView, true);
        }
        int i = Build.VERSION.SDK_INT;
        if (i > 16) {
            try {
                settings.setMediaPlaybackRequiresUserGesture(false);
                if (i > 21) {
                    settings.setMixedContentMode(0);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        settings.setDomStorageEnabled(true);
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        settings.setSavePassword(false);
        settings.setUserAgentString(str);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setBlockNetworkLoads(false);
        settings.setAppCacheEnabled(true);
        settings.setAppCachePath(eY().getDir("cache", 0).getPath());
        settings.setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT >= 26) {
            webView.setDefaultFocusHighlightEnabled(false);
        }
        com.ximalaya.ting.android.host.fragment.web.nativeweb.b bVar = new com.ximalaya.ting.android.host.fragment.web.nativeweb.b(this);
        this.bLK = new com.ximalaya.ting.android.host.fragment.other.web.c(this, OS(), this.bLD);
        if (Pt() != null) {
            Pt().setThirdWebChromeClient(bVar);
            Pt().setThirdWebViewClient(this.bLK);
            webView.setDownloadListener(this);
        }
        if (com.ximalaya.ting.android.hybridview.b.aiP() != null) {
            com.ximalaya.ting.android.hybridview.b.aiP().aiQ();
        }
        if (!this.bLB.isExternalUrl) {
            getWebView().addJavascriptInterface(Os(), "jscall");
        }
        com.ximalaya.ting.android.host.manager.a.c.SH().a(this);
        getWebView().addJavascriptInterface(new JsSdkInterface(Pt()), "xmJsBridge");
        if (webView == null || !(webView instanceof ScrollWebView)) {
            return;
        }
        ((ScrollWebView) webView).setOnScrollListener(new ScrollWebView.a() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment.1
            @Override // com.ximalaya.ting.android.hybridview.ScrollWebView.a
            public void onOverScrolled(int i2, int i3, boolean z, boolean z2) {
            }

            @Override // com.ximalaya.ting.android.hybridview.ScrollWebView.a
            public void onScrollChanged(int i2, int i3, int i4, int i5) {
                NativeHybridFragment.this.bLR = i3;
                if (NativeHybridFragment.this.bLQ) {
                    if (i3 >= 10) {
                        NativeHybridFragment.this.Ps().setMode(PullToRefreshBase.Mode.DISABLED);
                    } else {
                        NativeHybridFragment.this.Ps().setMode(PullToRefreshBase.Mode.PULL_FROM_START);
                    }
                }
            }
        });
    }

    public void a(ValueCallback valueCallback, int i) {
        OY().c(valueCallback);
        OY().jV(1);
    }

    private void am(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean z = false;
        try {
            if (Uri.parse(str).getHost().contains("ximalaya.com")) {
                this.bLH = true;
                z = true;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        CookieSyncManager.createInstance(context);
        CookieManager cookieManager = CookieManager.getInstance();
        if (Build.VERSION.SDK_INT < 21) {
            cookieManager.removeExpiredCookie();
        }
        cookieManager.setAcceptCookie(true);
        b bVar = this.bLB;
        if (bVar != null && bVar.bLY) {
            cookieManager.removeSessionCookie();
        }
        r(Uri.parse(str));
        if (Build.VERSION.SDK_INT >= 21) {
            cookieManager.flush();
        } else {
            CookieSyncManager.getInstance().sync();
        }
        dB(z);
    }

    private void dB(boolean z) {
        if (!com.ximalaya.ting.android.host.manager.a.c.SI() || this.bLB.isExternalUrl || z) {
            return;
        }
        com.ximalaya.ting.android.host.manager.login.c.a(com.ximalaya.ting.android.host.manager.a.c.SH().SL(), com.ximalaya.ting.android.host.manager.a.c.getUid(), new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment.2
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
            }
        }, true);
    }

    public void eO(String str) {
        try {
            com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().a(eY(), Uri.parse(gI(str)));
            if (this.bqN != null) {
                this.bqN.A(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.host.fragment.BaseFragment2
    protected boolean LO() {
        return this.bMl;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.framework.fragment.BaseFragment
    protected void loadData() {
        b bVar;
        if (this.bMq) {
            return;
        }
        if (!TextUtils.isEmpty(this.bLI)) {
            Pb();
            return;
        }
        if (OY() != null) {
            OY().p(null);
        }
        if (TextUtils.isEmpty(this.url)) {
            return;
        }
        if (this.url.startsWith("iting://")) {
            if ("component.xm".equals(Uri.parse(this.url).getHost())) {
                try {
                    ad(this.url, null);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    finish();
                    return;
                }
            }
            eO(this.url);
            return;
        }
        if (!this.url.startsWith("javascript:") && (bVar = this.bLB) != null && !bVar.isExternalUrl) {
            this.url = gJ(this.url);
        }
        gK(this.url);
        g(this.url, true);
    }

    private void Pb() {
        this.mWebView.stopLoading();
        if (!this.bLH) {
            am(this.mContext, this.bLJ);
        }
        if (!TextUtils.isEmpty(this.bLI)) {
            this.mWebView.loadDataWithBaseURL(this.bLJ, this.bLI, "text/html", "charset=UTF-8", null);
            setTitle("玩命加载中...");
        } else {
            finish();
        }
    }

    private String gJ(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iIndexOf = str.indexOf("#");
        String strSubstring = "";
        if (iIndexOf > 0) {
            strSubstring = str.substring(iIndexOf, str.length());
            str = str.substring(0, iIndexOf);
        }
        boolean zContains = str.contains("explore/subject_detail?id=");
        if (!str.contains("?")) {
            str = str + "?app=iting&version=" + com.ximalaya.ting.android.framework.g.u.cA(eY());
        } else {
            Map<String, String> mapJL = null;
            try {
                uri = Uri.parse(str);
            } catch (Exception unused) {
                uri = null;
            }
            if (uri != null) {
                mapJL = l.jL(uri.getQuery());
                if (zContains && mapJL != null) {
                    String str2 = mapJL.get("id");
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            aC(Long.valueOf(str2).longValue());
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
            if (mapJL != null && !mapJL.containsKey("app")) {
                str = str + "&app=iting";
            }
            if (mapJL != null && !mapJL.containsKey(com.ximalaya.ting.android.hybridview.e.a.cHK)) {
                str = str + "&version=" + com.ximalaya.ting.android.framework.g.u.cA(eY());
            }
        }
        return str + strSubstring;
    }

    private void gK(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String queryParameter = Uri.parse(str).getQueryParameter("_slide");
        if (TextUtils.isEmpty(queryParameter)) {
            return;
        }
        try {
            if (Integer.valueOf(queryParameter).intValue() == 1) {
                cO(true);
                setFullSlideAble(false);
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
    }

    private boolean gL(String str) {
        return !TextUtils.isEmpty(str) && str.contains("audiobook-supermarket-web/m");
    }

    @TargetApi(19)
    private void Pc() {
        if (getWebView() == null) {
            return;
        }
        getWebView().evaluateJavascript("nativeCall.pageWillDestroy()", new ValueCallback<String>() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment.3
            @Override // android.webkit.ValueCallback
            /* JADX INFO: renamed from: ga, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) {
                try {
                    String strReplace = str.replace("\\", "");
                    JSONObject jSONObject = new JSONObject(strReplace.substring(1, strReplace.length() - 1));
                    long jOptLong = jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID);
                    double dOptDouble = jSONObject.optDouble("position") * 1000.0d;
                    long jOptLong2 = jSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.TRACK_ID);
                    int i = (int) dOptDouble;
                    com.ximalaya.ting.android.opensdk.player.a.eS(NativeHybridFragment.this.getContext()).h(jOptLong2, i);
                    if (com.ximalaya.ting.android.host.util.c.d.eJ(NativeHybridFragment.this.getContext()) == jOptLong2) {
                        com.ximalaya.ting.android.opensdk.player.a.eS(NativeHybridFragment.this.getContext()).seekTo(i);
                    }
                    com.ximalaya.ting.android.host.util.c.d.a(NativeHybridFragment.this.getContext(), jOptLong2, jOptLong, (View) null, 0, false);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void Pd() {
        if (getWebView() != null && gL(getWebView().getUrl()) && Build.VERSION.SDK_INT >= 19) {
            Pc();
        }
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridFragment
    protected void Pe() {
        Pd();
    }

    private void gM(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String queryParameter = Uri.parse(str).getQueryParameter("_sonic");
        if (str.startsWith("https") || com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(queryParameter)) {
            this.bLN = false;
        }
    }

    public final boolean Pf() {
        return this.bLN;
    }

    public void g(String str, boolean z) {
        if (TextUtils.isEmpty(str) || getWebView() == null) {
            finish();
            return;
        }
        if (!str.startsWith("javascript:") && !str.contains("://")) {
            str = "http://" + str;
        }
        if (!this.bLH) {
            am(this.mContext, str);
        }
        getWebView().stopLoading();
        Pt().eO(false);
        gM(str);
        Pt().aD(str, null);
        getTitleView().setTitle("玩命加载中...");
    }

    public void NV() {
        this.bLG.sendEmptyMessage(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
    }

    public void a(View.OnClickListener onClickListener) {
        Message messageObtainMessage = this.bLG.obtainMessage(WXMediaMessage.TITLE_LENGTH_LIMIT);
        messageObtainMessage.obj = onClickListener;
        this.bLG.sendMessage(messageObtainMessage);
    }

    private void Pg() {
        a aVar = this.bLF;
        int i = (aVar == null || !aVar.bLX) ? 0 : 4;
        a aVar2 = this.bLF;
        if ((aVar2 != null && !aVar2.bLW) || !this.bLC.Uo) {
            i += 32;
        }
        if (this.bLC.bMb) {
            i += 16;
        }
        if (this.bLB.bMa) {
            i += 64;
        }
        if (i != 0) {
            this.bLG.sendEmptyMessage(i);
        }
    }

    public void Ph() {
        if (this.bLP != null) {
            Message messageObtainMessage = this.bLG.obtainMessage(TbsListener.ErrorCode.DOWNLOAD_INTERRUPT);
            messageObtainMessage.obj = this.bLP;
            this.bLG.sendMessage(messageObtainMessage);
        }
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridFragment, com.ximalaya.ting.android.host.fragment.BaseFragment2, com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (getWindow() != null) {
            getWindow().setSoftInputMode(35);
        }
        JSInterface jSInterface = this.bLy;
        if (jSInterface != null) {
            jSInterface.clear();
        }
        this.bLy = null;
        d dVar = this.bLG;
        if (dVar != null) {
            dVar.removeCallbacksAndMessages(null);
        }
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.setOnLongClickListener(null);
        }
        if (this.bMF && eY() != null) {
            com.ximalaya.ting.android.host.util.b.K(eY());
        }
        com.ximalaya.ting.android.host.fragment.other.web.b bVar = this.bLO;
        if (bVar != null) {
            bVar.onDestroy();
        }
        super.onDestroy();
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (eY() == null) {
            return;
        }
        if (getWebView() != null) {
            getWebView().onResume();
            if (this.bLA != com.ximalaya.ting.android.host.manager.a.c.SI() && com.ximalaya.ting.android.host.manager.a.c.SI() && !this.bLL) {
                try {
                    getWebView().reload();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        String str = this.url;
        if (!((str == null || Uri.parse(str) == null || !"component.xm".equals(Uri.parse(this.url).getHost())) ? false : true) && this.bLM) {
            Pi();
        }
        if (eY() == null || !this.bLC.isLandScape) {
            return;
        }
        eY().setRequestedOrientation(4);
    }

    public void Pi() {
        if (this.bLE == null) {
            this.bLE = new com.ximalaya.ting.android.host.fragment.web.c(this);
        }
        com.ximalaya.ting.android.opensdk.player.a.eS(eY()).b(this.bLE);
    }

    public void Pj() {
        if (getTitleView() != null) {
            this.bLG.sendEmptyMessage(16);
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (OY() != null && OY().OU()) {
            u.t(OY().OV());
        }
        if (com.ximalaya.ting.android.host.manager.a.b.dc(this.mContext) != null) {
            com.ximalaya.ting.android.host.manager.a.b.dc(this.mContext).a((com.ximalaya.ting.android.host.manager.a.b.a) null);
        }
        if (eY() instanceof MainActivity) {
            ((MainActivity) eY()).b(OX());
        }
        WebView webView = getWebView() != null ? getWebView() : null;
        this.bLN = true;
        if (webView != null) {
            webView.loadUrl("about:blank");
            webView.removeJavascriptInterface("jscall");
            webView.getSettings().setJavaScriptEnabled(false);
        }
        a aVar = this.bLF;
        if (aVar != null && aVar.bLl != null) {
            this.bLF.bLl = null;
        }
        com.ximalaya.ting.android.host.manager.a.c.SH().b(this);
        if (this.bGx != null) {
            this.bGx.release();
        }
        if (eY() != null && this.bLC.isLandScape) {
            eY().setRequestedOrientation(1);
        }
        com.ximalaya.ting.android.host.fragment.other.web.c cVar = this.bLK;
        if (cVar != null) {
            cVar.onDestroy();
            this.bLK = null;
        }
        if (this.bLD != null) {
            this.bLD = null;
        }
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew) {
        if (getWebView() != null) {
            am(this.mContext, this.url);
        }
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void b(LoginInfoModelNew loginInfoModelNew) {
        if (getWebView() != null) {
            am(this.mContext, this.url);
        }
    }

    @Override // com.ximalaya.ting.android.host.b.i
    public void a(LoginInfoModelNew loginInfoModelNew, LoginInfoModelNew loginInfoModelNew2) {
        if (getWebView() != null) {
            am(this.mContext, this.url);
        }
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        if (!isAdded() || TextUtils.isEmpty(str)) {
            return;
        }
        if ("application/vnd.android.package-archive".equals(str4) || str.contains(".apk")) {
            try {
                String strDecode = "";
                if (!TextUtils.isEmpty(str3)) {
                    for (String str5 : str3.split(";")) {
                        if (str5.contains("filename=\"")) {
                            strDecode = URLDecoder.decode(str5.substring(str5.indexOf("filename=\"") + 10, str5.length() - 1), "utf-8");
                            break;
                        }
                    }
                }
                Intent intent = new Intent(eY().getApplicationContext(), (Class<?>) DownloadService.class);
                intent.putExtra("download_url", str);
                intent.putExtra("file_name", strDecode);
                intent.putExtra("isAutoNotifyInstall", true);
                eY().getApplicationContext().startService(intent);
                if (getWebView() == null) {
                    return;
                }
                if (str.equals(getWebView().getUrl()) || !getWebView().canGoBack()) {
                    finish();
                    if (eY() instanceof WebActivity) {
                        eY().finish();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ximalaya.ting.android.host.hybrid.HybridFragment, android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 10) {
            if (OY() == null || OY().Oz() == null) {
                return;
            }
            if (i2 == -1) {
                OX().b(OX().NU(), true);
                return;
            } else {
                OY().q(null);
                return;
            }
        }
        if (i == 11) {
            if (OY().Oz() == null) {
                return;
            }
            if (i2 == -1 && intent != null) {
                OX().b(u.h(this.mContext, intent.getData()), false);
                return;
            } else {
                OY().q(null);
                return;
            }
        }
        if (i != 1001 || OY() == null || OY().Oz() == null) {
            return;
        }
        if (i2 == -1 && intent != null && OY().Oz() != null) {
            Uri uriH = u.h(this.mContext, intent.getData());
            if (uriH == null) {
                uriH = Uri.parse(g(getContext(), intent.getData()));
            }
            if (Build.VERSION.SDK_INT >= 21) {
                OY().Oz().onReceiveValue(new Uri[]{uriH});
            } else {
                OY().Oz().onReceiveValue(uriH);
            }
            OY().c(null);
            return;
        }
        OY().Oz().onReceiveValue(null);
        OY().c(null);
    }

    private static String g(Context context, Uri uri) {
        int columnIndex;
        String string = null;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        if (scheme == null) {
            return uri.getPath();
        }
        if ("file".equals(scheme)) {
            return uri.getPath();
        }
        if (!"content".equals(scheme)) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 24 && uri.getHost().contains("com.ximalaya.ting.lite.fileprovider")) {
            return com.ximalaya.ting.android.framework.g.f.Ku().e(context, uri);
        }
        Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
        if (cursorQuery == null) {
            return null;
        }
        if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_data")) > -1) {
            string = cursorQuery.getString(columnIndex);
        }
        cursorQuery.close();
        return string;
    }

    @Override // com.ximalaya.ting.android.host.fragment.web.a.e
    public WebView getWebView() {
        if (this.mWebView == null) {
            this.mWebView = Pt() == null ? null : Pt().getWebView();
        }
        return this.mWebView;
    }

    class c {
        private boolean Uo;
        String aYI;
        private boolean bMb = false;
        String bMc;
        String bMd;
        String bMe;
        private boolean isLandScape;

        c() {
        }
    }

    class b {
        private boolean isExternalUrl = true;
        private boolean bLY = false;
        boolean bLZ = false;
        private boolean bMa = false;

        b() {
        }

        boolean Pm() {
            return this.isExternalUrl;
        }
    }

    private void aC(long j) {
        Os().NW().Ox();
        HashMap map = new HashMap();
        map.put("sourcePage", "4");
        String str = j + "";
        Os().NW().setSourceId(str);
        map.put("sourceId", str);
        try {
            com.ximalaya.ting.android.host.manager.bundleframework.route.a.i.UU().UF().f(map, new com.ximalaya.ting.android.opensdk.b.c<List<Advertis>>() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment.4
                @Override // com.ximalaya.ting.android.opensdk.b.c
                /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                public void onSuccess(List<Advertis> list) {
                    if (l.c(list) || !NativeHybridFragment.this.IX()) {
                        NativeHybridFragment.this.Os().NW().Ox();
                        return;
                    }
                    final Advertis advertis = list.get(0);
                    NativeHybridFragment.this.Os().NW().setAdvertis(advertis);
                    if (advertis != null) {
                        if (!TextUtils.isEmpty(advertis.getImageUrl())) {
                            m.fr(NativeHybridFragment.this.mContext).aQ("key_ad_downloaded_img_data", advertis.getImageUrl());
                            com.ximalaya.ting.android.framework.c.h.bZ(NativeHybridFragment.this.getContext()).a(advertis.getImageUrl(), new com.ximalaya.ting.android.framework.c.h.a() { // from class: com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment.4.1
                                @Override // com.ximalaya.ting.android.framework.c.h.a
                                public void e(String str2, Bitmap bitmap) {
                                    if (NativeHybridFragment.this.bLz != null) {
                                        NativeHybridFragment.this.bLz.a(advertis, 4, NativeHybridFragment.this.Os().NW().getSourceId());
                                    }
                                }
                            }, true);
                        } else {
                            NativeHybridFragment.this.Os().NW().Ox();
                        }
                    }
                }

                @Override // com.ximalaya.ting.android.opensdk.b.c
                public void onError(int i, String str2) {
                    NativeHybridFragment.this.Os().NW().Ox();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.framework.fragment.BaseActivityLikeFragment
    public void onNewIntent(Intent intent) {
        String stringExtra = intent.getStringExtra("extra_url");
        if (TextUtils.isEmpty(stringExtra) || Pt() == null) {
            return;
        }
        gM(stringExtra);
        Pt().aD(stringExtra, null);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        WebView.HitTestResult hitTestResult = this.mWebView.getHitTestResult();
        if (hitTestResult == null || !(hitTestResult.getType() == 5 || hitTestResult.getType() == 8)) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.ximalaya.ting.android.host.model.j.a(com.ximalaya.ting.android.host.a.d.host_theme_ic_title_bar_download_pressed, "保存到手机", 0));
        AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.mActivity, arrayList, hitTestResult);
        org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, anonymousClass5);
        try {
            anonymousClass5.show();
            return true;
        } finally {
            PluginAgent.aspectOf().afterDialogShow(aVarA);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment$5, reason: invalid class name */
    class AnonymousClass5 extends com.ximalaya.ting.android.host.view.a {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
        final /* synthetic */ WebView.HitTestResult bLV;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("NativeHybridFragment.java", AnonymousClass5.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onItemClick", "com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment$5", "android.widget.AdapterView:android.view.View:int:long", "parent:view:position:id", "", "void"), 1351);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass5(Context context, List list, WebView.HitTestResult hitTestResult) {
            super(context, (List<com.ximalaya.ting.android.host.model.j.a>) list);
            this.bLV = hitTestResult;
        }

        static final void a(AnonymousClass5 anonymousClass5, AdapterView adapterView, View view, int i, long j, org.a.a.a aVar) {
            anonymousClass5.dismiss();
            if (i != 0 || NativeHybridFragment.this.bLy == null || NativeHybridFragment.this.bLy.NX() == null || TextUtils.isEmpty(anonymousClass5.bLV.getExtra())) {
                return;
            }
            new com.ximalaya.ting.android.host.xdcs.a.b().setSrcPageId(anonymousClass5.bLV.getExtra()).setItem(com.ximalaya.ting.android.host.xdcs.a.b.ITEM_BUTTON).setItemId("保存图片").statIting("lite-event", "pageClick");
            NativeHybridFragment.this.bLy.NX().saveImage(anonymousClass5.bLV.getExtra());
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, (Object) this, (Object) this, new Object[]{adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j)});
            PluginAgent.aspectOf().onItemLick(aVarA);
            com.ximalaya.a.f.Hn().c(new i(new Object[]{this, adapterView, view, org.a.b.a.b.pc(i), org.a.b.a.b.cr(j), aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    public com.ximalaya.ting.android.firework.a.d Pk() {
        return this.bqN;
    }

    public void dC(boolean z) {
        this.bLL = z;
    }

    public void dD(boolean z) {
        this.bLM = z;
    }

    public n Ou() {
        a aVar = this.bLF;
        if (aVar == null || aVar.bLl == null) {
            return null;
        }
        return this.bLF.bLl;
    }

    public void a(boolean z, boolean z2, int i) {
        this.bLQ = z;
        if (z) {
            if (this.bLR <= 10) {
                Ps().setMode(PullToRefreshBase.Mode.PULL_FROM_START);
                Ps().setAllHeaderViewColor(z2 ? -1 : com.tencent.smtt.sdk.WebView.NIGHT_MODE_COLOR);
                if (i != -1) {
                    Ps().setBackgroundColor(i);
                    return;
                }
                return;
            }
            return;
        }
        Ps().onRefreshComplete();
        Ps().setMode(PullToRefreshBase.Mode.DISABLED);
    }

    public com.ximalaya.ting.android.host.fragment.other.web.b Pl() {
        return this.bLO;
    }

    public com.ximalaya.ting.android.host.fragment.web.a.c OS() {
        return new h(this);
    }
}
