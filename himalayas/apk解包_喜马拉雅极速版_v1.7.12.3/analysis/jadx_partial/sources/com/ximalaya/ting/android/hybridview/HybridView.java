package com.ximalaya.ting.android.hybridview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.coloros.mcssdk.mode.Message;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.hybridview.component.CompPage;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class HybridView extends HybridContainerView {
    public static final String TAG = "HybridView";
    private Component cEA;
    private String cEB;
    private String cEC;
    private com.ximalaya.ting.android.hybridview.view.i cED;
    protected boolean cEE;
    protected boolean cEF;
    private boolean cEG;
    private boolean cEH;
    private boolean cEI;
    private boolean cEJ;
    private boolean cEK;
    private boolean cEL;
    public com.ximalaya.ting.android.hybridview.d.a cEM;
    private e cEN;
    private WebViewClient cEO;
    private boolean cEP;
    private j cEQ;
    private q cER;
    private d cES;
    private c cET;
    private String cEx;
    private String cEy;
    private String cEz;
    private WebView mWebView;

    public interface c {
        void gN(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aja() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ajb() {
    }

    public HybridView(Context context) {
        super(context);
        this.cEE = false;
        this.cEF = false;
        this.cEG = true;
        this.cEH = false;
        this.cEI = false;
        this.cEJ = false;
        this.cEK = false;
        this.cEL = false;
        this.cEM = new com.ximalaya.ting.android.hybridview.d.a();
        this.cEN = null;
        this.cEO = null;
        this.cEP = true;
        this.cER = new q.a() { // from class: com.ximalaya.ting.android.hybridview.HybridView.1
            private long cEU = -1;

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onPause() {
                try {
                    if (HybridView.this.mWebView != null) {
                        FragmentActivity attachActivity = HybridView.this.getAttachActivity();
                        if (!ae.eR(HybridView.this.mWebView.getContext()) || attachActivity == null || !attachActivity.isFinishing()) {
                            if (Build.VERSION.SDK_INT >= 11) {
                                HybridView.this.mWebView.onPause();
                            } else {
                                HybridView.this.mWebView.getClass().getMethod("onPause", new Class[0]).invoke(HybridView.this.mWebView, (Object[]) null);
                            }
                        }
                    }
                } catch (Exception e2) {
                    Log.e(HybridView.TAG, "暂停webView失败");
                    e2.printStackTrace();
                }
                HybridView.this.ajb();
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onResume() {
                try {
                    if (HybridView.this.mWebView != null) {
                        if (Build.VERSION.SDK_INT >= 11) {
                            HybridView.this.mWebView.onResume();
                        } else {
                            HybridView.this.mWebView.getClass().getMethod("onResume", new Class[0]).invoke(HybridView.this.mWebView, (Object[]) null);
                        }
                    }
                } catch (Exception unused) {
                    Log.e(HybridView.TAG, "恢复webView失败");
                }
                HybridView.this.aja();
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onStart() {
                this.cEU = SystemClock.elapsedRealtime();
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onStop() {
                try {
                    if (HybridView.this.cEA != null) {
                        com.ximalaya.ting.android.hybridview.a.b.ajv().c(HybridView.this.cEA);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void b(l lVar) {
                com.ximalaya.ting.android.hybridview.view.h titleView;
                super.b(lVar);
                if (lVar == null || !(lVar instanceof p) || (titleView = ((p) lVar).getTitleView()) == null) {
                    return;
                }
                titleView.setTitle("");
                titleView.Ql().setTag(null);
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public boolean Qi() {
                if (HybridView.this.cEL) {
                    HybridView.this.cEL = false;
                    WebBackForwardList webBackForwardListCopyBackForwardList = HybridView.this.mWebView.copyBackForwardList();
                    if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getSize() > 0 && webBackForwardListCopyBackForwardList.getCurrentIndex() >= 0) {
                        HybridView.this.getTipView().dJ(300);
                        return true;
                    }
                }
                return super.Qi();
            }
        };
        this.cES = null;
        init();
    }

    public HybridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.cEE = false;
        this.cEF = false;
        this.cEG = true;
        this.cEH = false;
        this.cEI = false;
        this.cEJ = false;
        this.cEK = false;
        this.cEL = false;
        this.cEM = new com.ximalaya.ting.android.hybridview.d.a();
        this.cEN = null;
        this.cEO = null;
        this.cEP = true;
        this.cER = new q.a() { // from class: com.ximalaya.ting.android.hybridview.HybridView.1
            private long cEU = -1;

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onPause() {
                try {
                    if (HybridView.this.mWebView != null) {
                        FragmentActivity attachActivity = HybridView.this.getAttachActivity();
                        if (!ae.eR(HybridView.this.mWebView.getContext()) || attachActivity == null || !attachActivity.isFinishing()) {
                            if (Build.VERSION.SDK_INT >= 11) {
                                HybridView.this.mWebView.onPause();
                            } else {
                                HybridView.this.mWebView.getClass().getMethod("onPause", new Class[0]).invoke(HybridView.this.mWebView, (Object[]) null);
                            }
                        }
                    }
                } catch (Exception e2) {
                    Log.e(HybridView.TAG, "暂停webView失败");
                    e2.printStackTrace();
                }
                HybridView.this.ajb();
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onResume() {
                try {
                    if (HybridView.this.mWebView != null) {
                        if (Build.VERSION.SDK_INT >= 11) {
                            HybridView.this.mWebView.onResume();
                        } else {
                            HybridView.this.mWebView.getClass().getMethod("onResume", new Class[0]).invoke(HybridView.this.mWebView, (Object[]) null);
                        }
                    }
                } catch (Exception unused) {
                    Log.e(HybridView.TAG, "恢复webView失败");
                }
                HybridView.this.aja();
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onStart() {
                this.cEU = SystemClock.elapsedRealtime();
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onStop() {
                try {
                    if (HybridView.this.cEA != null) {
                        com.ximalaya.ting.android.hybridview.a.b.ajv().c(HybridView.this.cEA);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void b(l lVar) {
                com.ximalaya.ting.android.hybridview.view.h titleView;
                super.b(lVar);
                if (lVar == null || !(lVar instanceof p) || (titleView = ((p) lVar).getTitleView()) == null) {
                    return;
                }
                titleView.setTitle("");
                titleView.Ql().setTag(null);
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public boolean Qi() {
                if (HybridView.this.cEL) {
                    HybridView.this.cEL = false;
                    WebBackForwardList webBackForwardListCopyBackForwardList = HybridView.this.mWebView.copyBackForwardList();
                    if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getSize() > 0 && webBackForwardListCopyBackForwardList.getCurrentIndex() >= 0) {
                        HybridView.this.getTipView().dJ(300);
                        return true;
                    }
                }
                return super.Qi();
            }
        };
        this.cES = null;
        init();
    }

    public HybridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.cEE = false;
        this.cEF = false;
        this.cEG = true;
        this.cEH = false;
        this.cEI = false;
        this.cEJ = false;
        this.cEK = false;
        this.cEL = false;
        this.cEM = new com.ximalaya.ting.android.hybridview.d.a();
        this.cEN = null;
        this.cEO = null;
        this.cEP = true;
        this.cER = new q.a() { // from class: com.ximalaya.ting.android.hybridview.HybridView.1
            private long cEU = -1;

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onPause() {
                try {
                    if (HybridView.this.mWebView != null) {
                        FragmentActivity attachActivity = HybridView.this.getAttachActivity();
                        if (!ae.eR(HybridView.this.mWebView.getContext()) || attachActivity == null || !attachActivity.isFinishing()) {
                            if (Build.VERSION.SDK_INT >= 11) {
                                HybridView.this.mWebView.onPause();
                            } else {
                                HybridView.this.mWebView.getClass().getMethod("onPause", new Class[0]).invoke(HybridView.this.mWebView, (Object[]) null);
                            }
                        }
                    }
                } catch (Exception e2) {
                    Log.e(HybridView.TAG, "暂停webView失败");
                    e2.printStackTrace();
                }
                HybridView.this.ajb();
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onResume() {
                try {
                    if (HybridView.this.mWebView != null) {
                        if (Build.VERSION.SDK_INT >= 11) {
                            HybridView.this.mWebView.onResume();
                        } else {
                            HybridView.this.mWebView.getClass().getMethod("onResume", new Class[0]).invoke(HybridView.this.mWebView, (Object[]) null);
                        }
                    }
                } catch (Exception unused) {
                    Log.e(HybridView.TAG, "恢复webView失败");
                }
                HybridView.this.aja();
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onStart() {
                this.cEU = SystemClock.elapsedRealtime();
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void onStop() {
                try {
                    if (HybridView.this.cEA != null) {
                        com.ximalaya.ting.android.hybridview.a.b.ajv().c(HybridView.this.cEA);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public void b(l lVar) {
                com.ximalaya.ting.android.hybridview.view.h titleView;
                super.b(lVar);
                if (lVar == null || !(lVar instanceof p) || (titleView = ((p) lVar).getTitleView()) == null) {
                    return;
                }
                titleView.setTitle("");
                titleView.Ql().setTag(null);
            }

            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public boolean Qi() {
                if (HybridView.this.cEL) {
                    HybridView.this.cEL = false;
                    WebBackForwardList webBackForwardListCopyBackForwardList = HybridView.this.mWebView.copyBackForwardList();
                    if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getSize() > 0 && webBackForwardListCopyBackForwardList.getCurrentIndex() >= 0) {
                        HybridView.this.getTipView().dJ(300);
                        return true;
                    }
                }
                return super.Qi();
            }
        };
        this.cES = null;
        init();
    }

    private void init() {
        jf();
        setupWebSettings(this.mWebView);
        com.ximalaya.ting.android.hybridview.a.b.ajv().o(this);
    }

    public void setThirdWebChromeClient(e eVar) {
        this.cEN = eVar;
    }

    public void setThirdWebViewClient(WebViewClient webViewClient) {
        this.cEO = webViewClient;
    }

    protected void jf() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        this.cED = new com.ximalaya.ting.android.hybridview.view.i(getContext());
        if (this.cED.akL() != null) {
            linearLayout.addView(this.cED.akL(), new LinearLayout.LayoutParams(-1, com.ximalaya.ting.android.hybridview.h.j.M(getContext(), 35)));
        }
        ScrollWebView scrollWebView = new ScrollWebView(getContext());
        linearLayout.addView(scrollWebView, new FrameLayout.LayoutParams(-1, -1));
        addView(linearLayout, layoutParams);
        this.mWebView = scrollWebView;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    @TargetApi(19)
    protected void setupWebSettings(WebView webView) {
        if (webView == null) {
            return;
        }
        WebSettings settings = webView.getSettings();
        if (this.cEx == null) {
            this.cEx = settings.getUserAgentString();
        }
        settings.setBuiltInZoomControls(false);
        settings.setSaveFormData(false);
        settings.setSavePassword(false);
        settings.setJavaScriptEnabled(true);
        settings.setSupportZoom(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDatabaseEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        }
        settings.setUserAgentString(this.cEx + " " + f.getUserAgent());
        webView.setScrollBarStyle(0);
        if (Build.VERSION.SDK_INT >= 11) {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        }
        if (f.isDebug() && Build.VERSION.SDK_INT >= 19) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        WebChromeClient webChromeClientAiY = aiY();
        if (webChromeClientAiY != null) {
            webView.setWebChromeClient(webChromeClientAiY);
        }
        WebViewClient webViewClientAiZ = aiZ();
        if (webViewClientAiZ != null) {
            webView.setWebViewClient(webViewClientAiZ);
        }
    }

    private WebChromeClient aiY() {
        return new b();
    }

    private WebViewClient aiZ() {
        return new a();
    }

    @Override // com.ximalaya.ting.android.hybridview.p, com.ximalaya.ting.android.hybridview.l
    public WebView getWebView() {
        return this.mWebView;
    }

    @Override // com.ximalaya.ting.android.hybridview.HybridContainerView
    public void a(Fragment fragment, com.ximalaya.ting.android.hybridview.c.b bVar) {
        if (this.cEF) {
            g.r(this);
            Log.i(TAG, "timeline inject js interface completely on attach");
            this.cEE = true;
            this.cEF = false;
        }
        super.a(fragment, bVar);
        a(this.cER);
    }

    class d {
        int progress;
        String url;

        d() {
        }
    }

    private class b extends WebChromeClient {
        private q cER = new q.a() { // from class: com.ximalaya.ting.android.hybridview.HybridView.b.2
            @Override // com.ximalaya.ting.android.hybridview.q.a, com.ximalaya.ting.android.hybridview.q
            public boolean Qi() {
                if (b.this.cFk == null || b.this.cFl == null) {
                    return false;
                }
                b.this.onHideCustomView();
                return true;
            }
        };
        private w cFj;
        private WebChromeClient.CustomViewCallback cFk;
        private View cFl;
        private Drawable cFm;

        public b() {
            this.cFj = new w(HybridView.this);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
            if (HybridView.this.cEN != null) {
                HybridView.this.cEN.onReceivedTitle(webView, str);
            }
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            if (HybridView.this.cEN != null) {
                HybridView.this.cEN.onShowFileChooser(webView, valueCallback, fileChooserParams);
                return true;
            }
            return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            String str = consoleMessage.message() + ",source:" + consoleMessage.sourceId() + "(" + consoleMessage.lineNumber() + ")";
            if (consoleMessage.messageLevel() == ConsoleMessage.MessageLevel.ERROR) {
                HashMap map = new HashMap();
                map.put("note", str);
                HybridView.this.b("h5consoleinfo", (HashMap<String, Object>) map);
            }
            if (!f.isDebug()) {
                return true;
            }
            String str2 = "[console]" + str;
            switch (AnonymousClass6.cFd[consoleMessage.messageLevel().ordinal()]) {
                case 1:
                    Log.e(HybridView.TAG, str2);
                    break;
                case 2:
                    Log.w(HybridView.TAG, str2);
                    break;
                default:
                    Log.d(HybridView.TAG, str2);
                    break;
            }
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onConsoleMessage(String str, int i, String str2) {
            String str3 = str + ",source:" + str2 + "(" + i + ")";
            HashMap map = new HashMap();
            map.put("note", str3);
            HybridView.this.b("h5consoleinfo", (HashMap<String, Object>) map);
            String str4 = "[console]" + str3;
            if (f.isDebug()) {
                Log.d(HybridView.TAG, str4);
            }
            super.onConsoleMessage(str, i, str2);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            if (!com.ximalaya.ting.android.hybridview.c.L(HybridView.this.getAttachFragment())) {
                return true;
            }
            if (HybridView.this.cEN == null || !HybridView.this.cEN.onJsAlert(webView, str, str2, jsResult)) {
                return super.onJsAlert(webView, str, str2, jsResult);
            }
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            if (com.ximalaya.ting.android.hybridview.b.aiP() != null) {
                com.ximalaya.ting.android.hybridview.b.aiP().aiQ();
            }
            return this.cFj.onJsPrompt(webView, str, str2, str3, jsPromptResult) || super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }

        @Override // android.webkit.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(final String str, final GeolocationPermissions.Callback callback) {
            FragmentActivity activityContext = HybridView.this.getActivityContext();
            if (activityContext == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 23 && android.support.v4.content.a.o(activityContext.getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION") != 0 && android.support.v4.content.a.o(activityContext.getApplicationContext(), "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                if (HybridView.this.cEQ != null) {
                    HybridView.this.cEQ.a(activityContext, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}, 100, new j.a() { // from class: com.ximalaya.ting.android.hybridview.HybridView.b.1
                    });
                    return;
                }
                return;
            }
            callback.invoke(str, true, false);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (f.isDebug()) {
                Log.i(HybridView.TAG, "onProgressChanged 加载进度条：" + i + Constants.ACCEPT_TIME_SEPARATOR_SP + webView.getUrl());
            }
            if (HybridView.this.cEG && !HybridView.this.cEE && i > 10) {
                boolean zEP = HybridView.this.eP(false);
                if (!zEP) {
                    if (!HybridView.this.aiT()) {
                        HybridView.this.cEF = true;
                        Log.i(HybridView.TAG, "timeline inject js interface wait for attach" + i);
                    } else {
                        g.r(HybridView.this);
                        HybridView.this.cEE = true;
                        Log.i(HybridView.TAG, "timeline inject js interface completely on progress " + i);
                    }
                }
                HybridView.this.eP(zEP);
            }
            if (HybridView.this.getTitleView() != null && HybridView.this.getTitleView().getProgressBar() != null) {
                HybridView.this.getTitleView().getProgressBar().setProgress(i);
            }
            if (HybridView.this.cEN != null) {
                HybridView.this.cEN.onProgressChanged(webView, i);
            }
            if (!TextUtils.isEmpty(webView.getUrl())) {
                if (HybridView.this.cES != null && HybridView.this.cES.url.equals(webView.getUrl())) {
                    if (HybridView.this.cES.progress > i) {
                        HybridView.this.eP(true);
                    } else {
                        HybridView.this.cES.progress = i;
                    }
                } else {
                    HybridView hybridView = HybridView.this;
                    hybridView.cES = hybridView.new d();
                    HybridView.this.cES.url = webView.getUrl();
                    HybridView.this.cES.progress = i;
                }
            }
            super.onProgressChanged(webView, i);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            WebChromeClient.CustomViewCallback customViewCallback2 = this.cFk;
            if (customViewCallback2 != null) {
                customViewCallback2.onCustomViewHidden();
                this.cFk = null;
                this.cFl = null;
                return;
            }
            if (com.ximalaya.ting.android.hybridview.c.L(HybridView.this.getAttachFragment())) {
                FragmentActivity activityContext = HybridView.this.getActivityContext();
                ViewGroup viewGroup = (ViewGroup) HybridView.this.mWebView.getParent();
                ViewGroup.LayoutParams layoutParams = HybridView.this.mWebView.getLayoutParams();
                HybridView.this.mWebView.setVisibility(8);
                viewGroup.addView(view, layoutParams);
                this.cFm = viewGroup.getBackground();
                viewGroup.setBackgroundColor(com.tencent.smtt.sdk.WebView.NIGHT_MODE_COLOR);
                this.cFl = view;
                this.cFk = customViewCallback;
                Window window = activityContext.getWindow();
                activityContext.setRequestedOrientation(0);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.flags |= WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
                window.setAttributes(attributes);
                window.addFlags(WXMediaMessage.TITLE_LENGTH_LIMIT);
                HybridView.this.a(this.cER);
                HybridView.this.getTitleView().setTitleViewVisible(false);
            }
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            if (this.cFl != null) {
                if (!HybridView.this.aiU()) {
                    return;
                }
                FragmentActivity activityContext = HybridView.this.getActivityContext();
                activityContext.setRequestedOrientation(1);
                ViewGroup viewGroup = (ViewGroup) this.cFl.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(this.cFl);
                    if (this.cFm != null) {
                        if (Build.VERSION.SDK_INT >= 16) {
                            viewGroup.setBackground(this.cFm);
                        } else {
                            viewGroup.setBackgroundDrawable(this.cFm);
                        }
                        this.cFm = null;
                    }
                }
                HybridView.this.mWebView.setVisibility(0);
                this.cFl = null;
                Window window = activityContext.getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.flags &= -1025;
                window.setAttributes(attributes);
                window.clearFlags(WXMediaMessage.TITLE_LENGTH_LIMIT);
                WebChromeClient.CustomViewCallback customViewCallback = this.cFk;
                if (customViewCallback != null) {
                    customViewCallback.onCustomViewHidden();
                }
            }
            this.cFk = null;
            HybridView.this.getTitleView().setTitleViewVisible(true);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.hybridview.HybridView$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] cFd = new int[ConsoleMessage.MessageLevel.values().length];

        static {
            try {
                cFd[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                cFd[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                cFd[ConsoleMessage.MessageLevel.TIP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                cFd[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                cFd[ConsoleMessage.MessageLevel.LOG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class e extends WebChromeClient {
        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
        }

        @Override // android.webkit.WebChromeClient
        public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            return super.onShowFileChooser(webView, valueCallback, fileChooserParams);
        }
    }

    private class a extends WebViewClient {
        private x cFh;
        private long cFe = 0;
        private long cFf = 0;
        private boolean cFg = false;
        private String cFi = "";

        public a() {
            this.cFh = new x(HybridView.this);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            String str2;
            x xVar = this.cFh;
            if (xVar != null) {
                xVar.onPageStarted(webView, str, bitmap);
            }
            if (HybridView.this.cEO != null) {
                HybridView.this.cEO.onPageStarted(webView, str, bitmap);
            }
            this.cFg = false;
            HybridView.this.cEL = false;
            this.cFe = SystemClock.uptimeMillis();
            if (f.isDebug()) {
                Log.i(HybridView.TAG, "WEB: " + str);
            }
            Uri uri = Uri.parse(str);
            if (uri.isOpaque() || !"file".equals(uri.getScheme())) {
                HybridView.this.cEC = str;
                HybridView.this.cEA = null;
                HybridView.this.cEB = null;
                HybridView.this.cEy = str;
            } else if (HybridView.this.cEA == null) {
                String queryParameter = uri.getQueryParameter("compId");
                String queryParameter2 = uri.getQueryParameter("compPage");
                if (!TextUtils.isEmpty(queryParameter)) {
                    HybridView.this.cEA = com.ximalaya.ting.android.hybridview.a.b.ajv().kD(queryParameter);
                }
                HybridView hybridView = HybridView.this;
                if (hybridView.cEA == null) {
                    queryParameter2 = null;
                }
                hybridView.cEB = queryParameter2;
                HybridView hybridView2 = HybridView.this;
                if (hybridView2.cEA == null) {
                    str2 = str;
                } else {
                    str2 = "iting://component.xm?" + uri.getEncodedQuery();
                }
                hybridView2.cEy = str2;
                HybridView.this.cEC = null;
            }
            if (str.startsWith("file://") || str.contains("//component.xm") || ((str.startsWith("http") && !str.endsWith(".apk")) || str.startsWith("about:blank"))) {
                HybridView.this.cEH = false;
            }
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            View viewQl;
            HybridView.this.cES = null;
            if (HybridView.this.cEO != null) {
                HybridView.this.cEO.onPageFinished(webView, str);
            }
            if (HybridView.this.aiU()) {
                if (HybridView.this.getTitleView() != null && HybridView.this.getTitleView().getProgressBar() != null) {
                    HybridView.this.getTitleView().getProgressBar().setVisibility(8);
                }
                long jUptimeMillis = SystemClock.uptimeMillis() - this.cFf;
                if (jUptimeMillis <= 0 || jUptimeMillis >= 200) {
                    com.ximalaya.ting.android.hybridview.view.h titleView = HybridView.this.getTitleView();
                    boolean z = false;
                    if (titleView != null && webView != null && (viewQl = titleView.Ql()) != null && viewQl.getTag() == null) {
                        if (!this.cFg) {
                            titleView.setTitle(webView.getTitle());
                        } else {
                            this.cFg = false;
                        }
                    }
                    if (HybridView.this.cEG) {
                        if (HybridView.this.eP(false) || (!HybridView.this.cEE && !HybridView.this.cEF)) {
                            z = true;
                        }
                        if (z) {
                            g.r(HybridView.this);
                            HybridView.this.cEE = true;
                            Log.i(HybridView.TAG, "timeline inject js interface completely on pagefinish");
                        }
                    }
                    HybridView.this.eP(z);
                    if (!TextUtils.isEmpty(str) && str.toLowerCase().startsWith("http")) {
                        HybridView.this.ajd();
                        HybridView.this.getTipView().dJ(200);
                        if (HybridView.this.cED != null) {
                            HybridView.this.cED.akN();
                        }
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - this.cFe;
                    Log.i(HybridView.TAG, "WEB ELAPSE: " + jUptimeMillis2 + "ms");
                    super.onPageFinished(webView, str);
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
            super.doUpdateVisitedHistory(webView, str, z);
            if (HybridView.this.cEO != null) {
                HybridView.this.cEO.doUpdateVisitedHistory(webView, str, z);
            }
            HybridView.this.cEJ = webView.canGoBack();
            HybridView.this.cEK = webView.canGoForward();
            if (!TextUtils.isEmpty(this.cFi)) {
                WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
                if (this.cFi.equals(str) && webView.canGoBack() && webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getSize() == 2) {
                    return;
                }
            }
            this.cFi = str;
            com.ximalaya.ting.android.hybridview.view.h titleView = HybridView.this.getTitleView();
            if (HybridView.this.cEJ) {
                if (titleView != null) {
                    titleView.setShowClose();
                }
            } else if (titleView != null) {
                titleView.Qm();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            if (HybridView.this.cEO != null) {
                HybridView.this.cEO.onReceivedError(webView, i, str, str2);
            }
            if (HybridView.this.aiU()) {
                super.onReceivedError(webView, i, str, str2);
                this.cFf = SystemClock.uptimeMillis();
                this.cFg = true;
                HybridView.this.getTipView().j("加载失败(" + i + Constants.COLON_SEPARATOR + str + ")", 1, -1);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            x xVar = this.cFh;
            if (xVar != null && xVar.shouldOverrideUrlLoading(webView, str)) {
                return true;
            }
            if (HybridView.this.cEO != null ? HybridView.this.cEO.shouldOverrideUrlLoading(webView, str) : false) {
                return true;
            }
            if (ks(str)) {
                return false;
            }
            if (!HybridView.this.aiU() || str.startsWith("about:blank")) {
                return true;
            }
            if (str.startsWith("file://")) {
                HybridView.this.eP(true);
                HybridView.this.kr(str);
                return true;
            }
            if (!str.startsWith("http://") && !str.startsWith("https://")) {
                kt(str);
                return true;
            }
            if (str.startsWith("http://maps.google.com/") || str.startsWith("http://www.youtube.com/") || str.toLowerCase().startsWith("http://market.android.com/") || str.endsWith(".apk")) {
                kt(str);
                return true;
            }
            if (str.contains("&tag=external") || str.contains("?tag=external")) {
                kt(str);
                return true;
            }
            if (str.startsWith("http://") || str.startsWith("https://")) {
                HybridView.this.kq(str);
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        private boolean ks(String str) {
            try {
                if (Build.VERSION.SDK_INT == 19 && str.startsWith("http")) {
                    return str.startsWith("http://wx.tenpay.com") || str.startsWith("https://wx.tenpay.com") || str.contains("&loadtag=webview") || str.contains("?loadtag=webview");
                }
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (HybridView.this.cEO != null) {
                HybridView.this.cEO.onReceivedSslError(webView, sslErrorHandler, sslError);
            } else {
                sslErrorHandler.proceed();
            }
        }

        private void kt(String str) {
            try {
                Uri uri = Uri.parse(str);
                if ("component.xm".equals(uri.getHost())) {
                    HybridView.this.kq(str);
                } else {
                    HybridView.this.n(new Intent("android.intent.action.VIEW", uri));
                }
            } catch (Exception unused) {
                Toast.makeText(HybridView.this.getContext(), "无法打开链接\n" + str, 0).show();
            }
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            WebResourceResponse webResourceResponseC = com.ximalaya.ting.android.hybridview.f.a.c(HybridView.this.cEA, str);
            return (webResourceResponseC != null || HybridView.this.cEO == null) ? webResourceResponseC : HybridView.this.cEO.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            WebResourceResponse webResourceResponseA = com.ximalaya.ting.android.hybridview.f.a.a(HybridView.this.cEA, webResourceRequest);
            return (webResourceResponseA != null || HybridView.this.cEO == null) ? webResourceResponseA : HybridView.this.cEO.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.HybridContainerView
    protected void reload() {
        getPageSpeedMonitor().reset();
        if (this.cEL) {
            aD(this.cEy, this.cEz);
        } else {
            this.mWebView.reload();
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public void kq(String str) {
        getPageSpeedMonitor().reset();
        eP(true);
        aD(str, null);
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public String getWebViewLoadedUrl() {
        return getWebView().getUrl();
    }

    public void eO(boolean z) {
        this.cEP = z;
    }

    @TargetApi(11)
    public void aD(String str, String str2) {
        if (aiU()) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("url is null");
            }
            if (f.isDebug()) {
                Log.d(TAG, "load url:" + str + ", compId:" + str2);
            }
            this.cEy = str;
            this.cEz = str2;
            Uri uri = Uri.parse(str);
            if (!uri.isOpaque()) {
                String scheme = uri.getScheme();
                if (!((!"http".equals(scheme)) & (!"https".equals(scheme)) & (!"component.xm".equals(uri.getHost())))) {
                    if (!str.toLowerCase().startsWith("http")) {
                        com.ximalaya.ting.android.hybridview.view.i iVar = this.cED;
                        if (iVar != null) {
                            iVar.akK();
                        }
                        String queryParameter = uri.getQueryParameter("compId");
                        String queryParameter2 = uri.getQueryParameter("compPage");
                        String queryParameter3 = uri.getQueryParameter("degradeUrl");
                        String queryParameter4 = uri.getQueryParameter(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
                        if (TextUtils.isEmpty(queryParameter) || TextUtils.isEmpty(queryParameter2)) {
                            if (!TextUtils.isEmpty(queryParameter4)) {
                                aD(queryParameter4, queryParameter);
                                return;
                            } else {
                                b(TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX, "compId or compPage is null", 0, queryParameter3);
                                return;
                            }
                        }
                        if (TextUtils.isEmpty(queryParameter3)) {
                            queryParameter3 = com.ximalaya.ting.android.hybridview.a.b.ajv().kI(queryParameter);
                        }
                        n(queryParameter, queryParameter2, queryParameter3);
                        return;
                    }
                    aE(str2, str);
                    return;
                }
            }
            n(new Intent("android.intent.action.VIEW", uri));
            String webViewLoadedUrl = getWebViewLoadedUrl();
            if (TextUtils.isEmpty(webViewLoadedUrl) || "about:blank".equals(webViewLoadedUrl)) {
                eN(false);
            }
        }
    }

    private void aE(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("url is null");
        }
        if (this.cEP) {
            getTipView().showLoading();
        }
        TextUtils.isEmpty(str);
        this.cEC = str2;
        this.cEB = null;
        kr(str2);
    }

    private void n(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new IllegalArgumentException("compId or compPage is null");
        }
        if (this.cEP) {
            getTipView().showLoading();
        }
        a(new com.ximalaya.ting.android.hybridview.component.a(), str, str2, str3);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.hybridview.HybridView$2, reason: invalid class name */
    class AnonymousClass2 implements com.ximalaya.ting.android.hybridview.component.a.InterfaceC0269a {
        boolean cEW = false;
        final /* synthetic */ String cEX;

        AnonymousClass2(String str) {
            this.cEX = str;
        }

        @Override // com.ximalaya.ting.android.hybridview.component.a.InterfaceC0269a
        public void a(Component component, CompPage compPage, int i, int i2, long j, long j2) {
            int i3;
            if (!HybridView.this.aiU() || this.cEW) {
                return;
            }
            int i4 = 0;
            if (i != 1) {
                HybridView.this.getPageSpeedMonitor().eR(false);
            }
            switch (i) {
                case 1:
                    HybridView.this.getTipView().aiV();
                    if (HybridView.this.cEP) {
                        HybridView.this.getTipView().showLoading();
                    }
                    HybridView.this.a(component, compPage, this.cEX);
                    this.cEW = true;
                    i3 = 1;
                    break;
                case 2:
                    HybridView.this.getTipView().n(i2, j2);
                    i3 = 1;
                    break;
                case 4:
                    HybridView.this.getTipView().n(i2, j2);
                    i3 = 1;
                    break;
                case 8:
                    i3 = 0;
                    i4 = TbsListener.ErrorCode.INFO_DISABLE_X5;
                    break;
                case 32:
                    i4 = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE;
                    i3 = 1;
                    break;
                case 64:
                    i4 = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE;
                    i3 = 1;
                    break;
                case TbsListener.ErrorCode.DOWNLOAD_INTERRUPT /* 128 */:
                    i4 = TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS;
                    i3 = 1;
                    break;
                case 256:
                    i4 = TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON;
                    i3 = 1;
                    break;
                case WXMediaMessage.TITLE_LENGTH_LIMIT /* 512 */:
                    HybridView.this.getTipView().a(component, compPage, new AnonymousClass1(component, compPage));
                    HybridView.this.getTipView().n(i2, j2);
                    i3 = 1;
                    break;
                case WXMediaMessage.DESCRIPTION_LENGTH_LIMIT /* 1024 */:
                    i4 = TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH;
                    i3 = 1;
                    break;
                case 2048:
                    i4 = TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX;
                    i3 = 1;
                    break;
                case Message.MESSAGE_BASE /* 4096 */:
                    i4 = TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD;
                    i3 = 1;
                    break;
                case 8192:
                    i4 = TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5;
                    i3 = 1;
                    break;
                case WXMediaMessage.THUMB_LENGTH_LIMIT /* 32768 */:
                    Toast.makeText(HybridView.this.getContext(), "更新失败，进入旧版页面...", 0).show();
                    HybridView.this.a(component, compPage, this.cEX);
                    i3 = 1;
                    break;
                default:
                    i4 = TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX;
                    i3 = 1;
                    break;
            }
            if (i4 > 0) {
                HybridView.this.cEL = true;
                HybridView.this.b(i4, "页面有些问题，请稍后再试", i3, this.cEX);
            }
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.android.hybridview.HybridView$2$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;
            final /* synthetic */ Component cEY;
            final /* synthetic */ CompPage cEZ;

            static {
                ajc$preClinit();
            }

            private static void ajc$preClinit() {
                org.a.b.b.b bVar = new org.a.b.b.b("HybridView.java", AnonymousClass1.class);
                ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.hybridview.HybridView$3$1", "android.view.View", "v", "", "void"), 1159);
            }

            AnonymousClass1(Component component, CompPage compPage) {
                this.cEY = component;
                this.cEZ = compPage;
            }

            static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
                HybridView.this.getTipView().aiV();
                HybridView.this.getTipView().showLoading();
                HybridView.this.a(anonymousClass1.cEY, anonymousClass1.cEZ, AnonymousClass2.this.cEX);
                AnonymousClass2.this.cEW = true;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) throws Throwable {
                org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
                PluginAgent.aspectOf().onClick(aVarA);
                com.ximalaya.a.f.Hn().b(new h(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
            }
        }
    }

    private void a(com.ximalaya.ting.android.hybridview.component.a aVar, String str, String str2, String str3) {
        aVar.a(str, str2, new AnonymousClass2(str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Component component, CompPage compPage, String str) {
        String str2;
        if (aiU()) {
            if (component == null || compPage == null) {
                b(TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX, "页面有些问题，请稍后再试", 1, str);
                return;
            }
            this.cEA = component;
            this.cEB = compPage.getName();
            this.cEC = null;
            final String str3 = compPage.ajP() + "?" + Uri.parse(this.cEy).getEncodedQuery();
            if (this.cEA != null) {
                Log.i("domain", "Stoken set cookie when comp is load");
                WebView webView = getWebView();
                if (webView != null) {
                    WebSettings settings = webView.getSettings();
                    StringBuilder sb = new StringBuilder();
                    if (this.cEA.ajZ()) {
                        str2 = " ";
                    } else {
                        str2 = this.cEx + " ";
                    }
                    sb.append(str2);
                    sb.append(f.getUserAgent());
                    settings.setUserAgentString(sb.toString());
                }
            }
            if (compPage.ajR() && !com.ximalaya.ting.android.hybridview.b.QM()) {
                try {
                    if (com.ximalaya.ting.android.hybridview.b.aiP() != null) {
                        com.ximalaya.ting.android.hybridview.b.aiP().aiQ();
                    }
                    s.ajf().a(this, "account", "login", null, new com.ximalaya.ting.android.hybridview.e.d.a() { // from class: com.ximalaya.ting.android.hybridview.HybridView.3
                        @Override // com.ximalaya.ting.android.hybridview.e.d.a
                        public void c(z zVar) {
                            JSONObject jSONObject;
                            if (zVar.ajo() == 0) {
                                try {
                                    Object data = zVar.getData();
                                    if (data != null) {
                                        if (data instanceof JSONObject) {
                                            jSONObject = (JSONObject) data;
                                        } else {
                                            jSONObject = new JSONObject(data.toString().trim());
                                        }
                                        if (jSONObject.getBoolean(com.ximalaya.ting.android.host.xdcs.a.b.IS_LOGIN)) {
                                            HybridView.this.setE2EStartTime(System.currentTimeMillis());
                                            HybridView.this.kr(str3);
                                            return;
                                        }
                                    }
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                            HybridView.this.ajc();
                        }
                    });
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    ajc();
                    return;
                }
            }
            kr(str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ajc() {
        if (aiU()) {
            String webViewLoadedUrl = getWebViewLoadedUrl();
            if (!TextUtils.isEmpty(webViewLoadedUrl) && !"about:blank".equals(webViewLoadedUrl)) {
                getTipView().dJ(200);
            } else {
                eN(false);
            }
        }
    }

    public void a(c cVar) {
        this.cET = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kr(String str) {
        if (aiU()) {
            c cVar = this.cET;
            if (cVar != null) {
                cVar.gN(str);
            }
            if (!TextUtils.isEmpty(this.cEB)) {
                getPageSpeedMonitor().b(getComp(), this.cEB);
            } else if (!TextUtils.isEmpty(this.cEC)) {
                getPageSpeedMonitor().b(null, this.cEC);
            }
            if (getTitleView() != null && getTitleView().getProgressBar() != null) {
                getTitleView().getProgressBar().setVisibility(0);
            }
            this.mWebView.stopLoading();
            this.cEH = false;
            this.cEE = false;
            if (str.toLowerCase().startsWith("http")) {
                this.cEA = null;
                String url = "";
                WebBackForwardList webBackForwardListCopyBackForwardList = this.mWebView.copyBackForwardList();
                if (webBackForwardListCopyBackForwardList != null && webBackForwardListCopyBackForwardList.getCurrentItem() != null) {
                    url = webBackForwardListCopyBackForwardList.getCurrentItem().getUrl();
                }
                if (!TextUtils.isEmpty(url) && url.startsWith("http")) {
                    HashMap map = new HashMap();
                    map.put("Referer", url);
                    this.mWebView.loadUrl(str, map);
                    return;
                }
                this.mWebView.loadUrl(str);
                return;
            }
            HashMap map2 = new HashMap();
            map2.put("Referer", "http://m.ximalaya.com");
            this.mWebView.loadUrl(str, map2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i, String str, int i2, String str2) {
        if (aiU()) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("scheme", this.cEy);
            map.put("type", Integer.valueOf(i));
            map.put("note", str);
            if (!TextUtils.isEmpty(str2)) {
                map.put("redirect", 1);
            }
            b("hybridpagefail", map);
            if (!TextUtils.isEmpty(str2)) {
                getPageSpeedMonitor().reset();
                aD(str2, null);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" (");
            sb.append(i);
            sb.append(")");
            String string = sb.toString();
            getTipView().j(string, i2, i);
            sb.delete(0, string.length());
        }
    }

    public void setJSBridgeStatus(boolean z) {
        m(z, false);
    }

    private void m(boolean z, boolean z2) {
        if (this.cEH || z2) {
            if (z) {
                s.ajf().c(this, "javascript:window.YA._setStatus(true)");
            } else {
                s.ajf().c(this, "javascript:window.YA._setStatus(false)");
            }
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public void setJsReady() {
        this.cEH = true;
        setJsReady(true);
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public void ajd() {
        getPageSpeedMonitor().end();
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public Component getComp() {
        return this.cEA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean eP(boolean z) {
        boolean z2 = this.cEI;
        this.cEI = z;
        return z2;
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public String getCompPage() {
        if (!TextUtils.isEmpty(this.cEB)) {
            return this.cEB;
        }
        return this.cEC;
    }

    public void destroy() {
        setJSBridgeStatus(false);
        final WebView webView = this.mWebView;
        if (webView != null) {
            webView.stopLoading();
            this.mWebView.setWebViewClient(new WebViewClient() { // from class: com.ximalaya.ting.android.hybridview.HybridView.4
                @Override // android.webkit.WebViewClient
                public void onPageFinished(WebView webView2, String str) {
                    if (ae.eR(webView.getContext()) && !TextUtils.isEmpty(str) && str.contains("about:blank")) {
                        try {
                            webView.destroy();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
            });
            this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: com.ximalaya.ting.android.hybridview.HybridView.5
                @Override // android.webkit.WebChromeClient
                public boolean onJsPrompt(WebView webView2, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                    jsPromptResult.confirm(z.ajr().toString());
                    return true;
                }
            });
            this.mWebView.removeAllViews();
            try {
                this.mWebView.loadUrl("about:blank");
                if (!ae.eR(this.mWebView.getContext())) {
                    this.mWebView.destroy();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            this.mWebView = null;
        }
        removeAllViews();
        q qVar = this.cER;
        if (qVar != null) {
            b(qVar);
        }
        com.ximalaya.ting.android.hybridview.a.b.ajv().p(this);
    }

    public void setHybridSystemPermissionRequest(j jVar) {
        this.cEQ = jVar;
    }

    public boolean aje() {
        return this.cEJ && getWebView() != null && getWebView().canGoBack();
    }

    public void goBack() {
        WebView webView;
        if (!aje() || (webView = this.mWebView) == null) {
            return;
        }
        this.cEA = null;
        this.cEH = false;
        webView.goBack();
    }

    public void setOnScrollListener(ScrollWebView.a aVar) {
        WebView webView = this.mWebView;
        if (webView == null || !(webView instanceof ScrollWebView)) {
            return;
        }
        ((ScrollWebView) webView).setOnScrollListener(aVar);
    }

    public void setE2EStartTime(long j) {
        getPageSpeedMonitor().aY(j);
    }

    public com.ximalaya.ting.android.hybridview.d.a getPageSpeedMonitor() {
        return this.cEM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str, HashMap<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (getComp() != null && !TextUtils.isEmpty(this.cEB)) {
            map.put("compid", getComp().getID());
            map.put("pageid", this.cEB);
            map.put("compv", getComp().getVersion());
        } else if (!TextUtils.isEmpty(this.cEC)) {
            map.put("pageid", this.cEC);
        }
        map.put("jsv", com.ximalaya.ting.android.hybridview.b.aiR());
        com.ximalaya.ting.android.hybridview.g.b.akv().l(str, map);
    }

    @Override // com.ximalaya.ting.android.hybridview.p
    public String getWebViewLastLoadUrl() {
        return this.cEy;
    }
}
