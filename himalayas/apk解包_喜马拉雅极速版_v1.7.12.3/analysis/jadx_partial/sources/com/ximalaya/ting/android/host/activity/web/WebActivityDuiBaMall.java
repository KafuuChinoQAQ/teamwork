package com.ximalaya.ting.android.host.activity.web;

import android.R;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.a.f;
import com.ximalaya.ting.android.host.manager.a.c;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.xmtrace.AutoTraceHelper;
import com.ximalaya.ting.android.xmtrace.PluginAgent;
import java.util.Stack;

/* JADX INFO: loaded from: classes2.dex */
public class WebActivityDuiBaMall extends Activity {
    private static String bEB;
    private static Stack<WebActivityDuiBaMall> bEC;
    public static a bED;
    protected String bEE;
    protected String bEF;
    protected String bEG;
    protected String bEJ;
    protected String bEK;
    protected Long bEL;
    protected LinearLayout bEM;
    protected RelativeLayout bEN;
    protected TextView bEO;
    protected TextView bEP;
    protected TextView bEQ;
    protected View bER;
    private ProgressBar bET;
    protected WebView mWebView;
    protected String shareUrl;
    protected String url;
    protected Boolean bEH = false;
    protected Boolean bEI = false;
    private int bES = 100;

    public interface a {
        void a(WebView webView, String str, String str2, String str3, String str4);

        void f(WebView webView, String str);

        void g(WebView webView, String str);

        void h(WebView webView, String str);
    }

    public Activity getActivity() {
        return bEC.peek();
    }

    @Override // android.app.Activity
    @SuppressLint({"NewApi"})
    @TargetApi(11)
    protected void onCreate(Bundle bundle) {
        ActionBar actionBar;
        super.onCreate(bundle);
        setRequestedOrientation(1);
        this.url = getIntent().getStringExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        if (this.url == null) {
            throw new RuntimeException("url can't be blank");
        }
        if (bEC == null) {
            bEC = new Stack<>();
        }
        bEC.push(this);
        this.bEK = getIntent().getStringExtra("titleColor");
        StringBuilder sb = new StringBuilder();
        sb.append("0xff");
        String str = this.bEK;
        sb.append(str.substring(1, str.length()));
        Long lValueOf = Long.valueOf(Long.parseLong(sb.toString().substring(2), 16));
        this.bEL = lValueOf;
        this.bEJ = getIntent().getStringExtra("navColor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("0xff");
        String str2 = this.bEJ;
        sb2.append(str2.substring(1, str2.length()));
        Long lValueOf2 = Long.valueOf(Long.parseLong(sb2.toString().substring(2), 16));
        initView();
        setContentView(this.bEM);
        if (Build.VERSION.SDK_INT >= 11 && (actionBar = getActionBar()) != null) {
            actionBar.hide();
        }
        this.bEO.setTextColor(lValueOf.intValue());
        this.bEN.setBackgroundColor(lValueOf2.intValue());
        this.bEP.setClickable(true);
        this.bEP.setOnClickListener(new AnonymousClass1());
        AutoTraceHelper.d(this.bEP, "");
        TextView textView = this.bEQ;
        if (textView != null) {
            textView.setOnClickListener(new AnonymousClass2());
            AutoTraceHelper.d(this.bEQ, "");
        }
        Nd();
        this.mWebView.addJavascriptInterface(new Object() { // from class: com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall.3
            @JavascriptInterface
            public void login() {
                if (WebActivityDuiBaMall.this.mWebView != null) {
                    WebActivityDuiBaMall.this.mWebView.post(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebActivityDuiBaMall.bED == null || WebActivityDuiBaMall.this.mWebView == null) {
                                return;
                            }
                            WebActivityDuiBaMall.bED.f(WebActivityDuiBaMall.this.mWebView, WebActivityDuiBaMall.this.mWebView.getUrl());
                        }
                    });
                }
            }

            @JavascriptInterface
            public void copyCode(final String str3) {
                if (WebActivityDuiBaMall.this.mWebView != null) {
                    WebActivityDuiBaMall.this.mWebView.post(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebActivityDuiBaMall.bED == null || WebActivityDuiBaMall.this.mWebView == null) {
                                return;
                            }
                            WebActivityDuiBaMall.bED.g(WebActivityDuiBaMall.this.mWebView, str3);
                        }
                    });
                }
            }

            @JavascriptInterface
            public void localRefresh(final String str3) {
                if (WebActivityDuiBaMall.this.mWebView != null) {
                    WebActivityDuiBaMall.this.mWebView.post(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall.3.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (WebActivityDuiBaMall.bED == null || WebActivityDuiBaMall.this.mWebView == null) {
                                return;
                            }
                            WebActivityDuiBaMall.bED.h(WebActivityDuiBaMall.this.mWebView, str3);
                        }
                    });
                }
            }
        }, "duiba_app");
        if (bEB == null) {
            bEB = this.mWebView.getSettings().getUserAgentString() + " Duiba/1.0.7";
        }
        this.mWebView.getSettings().setUserAgentString(bEB);
        this.mWebView.setWebChromeClient(new WebChromeClient() { // from class: com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall.4
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str3) {
                WebActivityDuiBaMall.this.onReceivedTitle(webView, str3);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (WebActivityDuiBaMall.this.bET != null) {
                    if (i >= 100) {
                        WebActivityDuiBaMall.this.bET.setVisibility(8);
                    } else {
                        WebActivityDuiBaMall.this.bET.setProgress(i);
                    }
                }
            }
        });
        this.mWebView.setWebViewClient(new WebViewClient() { // from class: com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall.5
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str3) {
                return WebActivityDuiBaMall.this.e(webView, str3);
            }
        });
        this.mWebView.loadUrl(this.url);
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("WebActivityDuiBaMall.java", AnonymousClass1.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall$1", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.STARTDOWNLOAD_6);
        }

        AnonymousClass1() {
        }

        static final void a(AnonymousClass1 anonymousClass1, View view, org.a.a.a aVar) {
            WebActivityDuiBaMall.this.MY();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new com.ximalaya.ting.android.host.activity.web.a(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        private static final org.a.a.a.InterfaceC0333a ajc$tjp_0 = null;

        static {
            ajc$preClinit();
        }

        private static void ajc$preClinit() {
            org.a.b.b.b bVar = new org.a.b.b.b("WebActivityDuiBaMall.java", AnonymousClass2.class);
            ajc$tjp_0 = bVar.a("method-execution", bVar.b("1", "onClick", "com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall$2", "android.view.View", "view", "", "void"), TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3);
        }

        AnonymousClass2() {
        }

        static final void a(AnonymousClass2 anonymousClass2, View view, org.a.a.a aVar) {
            if (WebActivityDuiBaMall.bED != null) {
                WebActivityDuiBaMall.bED.a(WebActivityDuiBaMall.this.mWebView, WebActivityDuiBaMall.this.shareUrl, WebActivityDuiBaMall.this.bEE, WebActivityDuiBaMall.this.bEF, WebActivityDuiBaMall.this.bEG);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Throwable {
            org.a.a.a aVarA = org.a.b.b.b.a(ajc$tjp_0, this, this, view);
            PluginAgent.aspectOf().onClick(aVarA);
            f.Hn().b(new b(new Object[]{this, view, aVarA}).linkClosureAndJoinPoint(69648));
        }
    }

    protected void MY() {
        Stack<WebActivityDuiBaMall> stack = bEC;
        if (stack != null && stack.size() == 1) {
            if (bED != null) {
                bED = null;
            }
            if (bEC.get(0) != null) {
                bEC.get(0).finish();
            }
            bEC = null;
        }
        setResult(99, new Intent());
        A(this);
    }

    protected void initView() {
        this.bEM = new LinearLayout(this);
        this.bEM.setBackgroundColor(-7829368);
        this.bEM.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.bEM.setOrientation(1);
        int iF = f(this, 50.0f);
        Na();
        this.bEM.addView(this.bEN, new LinearLayout.LayoutParams(-1, iF));
        int iF2 = f(this, 2.0f);
        MZ();
        this.bEM.addView(this.bET, new LinearLayout.LayoutParams(-1, iF2));
        Ba();
        this.bEM.addView(this.mWebView);
    }

    private void MZ() {
        this.bET = new ProgressBar(getActivity(), null, R.attr.progressBarStyleHorizontal);
        this.bET.setProgressDrawable(android.support.v4.content.a.k(getApplicationContext(), com.ximalaya.ting.android.host.a.d.host_progress_play));
        this.bET.setMax(100);
        this.bET.setProgress(0);
        this.bET.setSecondaryProgress(100);
    }

    protected void Na() {
        int iF = f(this, 200.0f);
        int iF2 = f(this, 20.0f);
        int iF3 = f(this, 10.0f);
        this.bEN = new RelativeLayout(this);
        this.bEN.setLayoutParams(new ViewGroup.LayoutParams(-1, iF2));
        this.bEO = new TextView(this);
        this.bEO.setMaxWidth(iF);
        this.bEO.setLines(1);
        this.bEO.setTextSize(18.0f);
        this.bEN.addView(this.bEO);
        ((RelativeLayout.LayoutParams) this.bEO.getLayoutParams()).addRule(13);
        this.bEP = new TextView(this);
        this.bEP.setGravity(16);
        this.bEP.setText("");
        this.bEP.setTextSize(15.0f);
        this.bEP.setTextColor(getResources().getColor(com.ximalaya.ting.android.host.a.b.host_orange));
        this.bEP.setCompoundDrawablePadding(f(this, 5.0f));
        this.bEP.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(com.ximalaya.ting.android.host.a.d.host_btn_orange_back_selector), (Drawable) null, (Drawable) null, (Drawable) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, f(this, 25.0f));
        layoutParams.addRule(15, -1);
        layoutParams.addRule(9);
        layoutParams.setMargins(f(this, 17.0f), 0, 0, 0);
        this.bEN.addView(this.bEP, layoutParams);
        this.bEQ = new TextView(this);
        this.bEQ.setLines(1);
        this.bEQ.setTextSize(20.0f);
        this.bEQ.setText("分享");
        this.bEQ.setPadding(0, 0, iF3, 0);
        this.bEQ.setTextColor(this.bEL.intValue());
        this.bEN.addView(this.bEQ);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.bEQ.getLayoutParams();
        layoutParams2.addRule(15, -1);
        layoutParams2.addRule(11);
        this.bEQ.setVisibility(4);
        this.bEQ.setClickable(false);
        this.bER = new View(this);
        this.bER.setBackgroundColor(Color.rgb(TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK));
        this.bER.setLayoutParams(new RelativeLayout.LayoutParams(-1, f(this, 1.0f)));
        this.bEN.addView(this.bER);
        ((RelativeLayout.LayoutParams) this.bER.getLayoutParams()).addRule(12);
    }

    protected void Ba() {
        this.mWebView = new WebView(this);
        this.mWebView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSaveFormData(true);
        settings.setSupportZoom(true);
        CookieManager.getInstance().setAcceptCookie(true);
        settings.setSupportMultipleWindows(true);
        this.mWebView.setLongClickable(true);
        this.mWebView.setScrollbarFadingEnabled(true);
        this.mWebView.setScrollBarStyle(0);
        this.mWebView.setDrawingCacheEnabled(true);
        settings.setAppCacheEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
    }

    protected void onReceivedTitle(WebView webView, String str) {
        this.bEO.setText(str);
    }

    protected boolean e(WebView webView, String str) {
        WebView webView2;
        Uri uri = Uri.parse(str);
        if (this.url.equals(str)) {
            webView.loadUrl(str);
            return true;
        }
        if (str.startsWith(com.tencent.smtt.sdk.WebView.SCHEME_TEL)) {
            startActivity(new Intent("android.intent.action.DIAL", uri));
            return true;
        }
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            return false;
        }
        if ("/client/dbshare".equals(uri.getPath())) {
            String queryParameter = uri.getQueryParameter("content");
            if (bED != null && queryParameter != null) {
                String[] strArrSplit = queryParameter.split("\\|");
                if (strArrSplit.length == 4) {
                    g(strArrSplit[0], strArrSplit[1], strArrSplit[2], strArrSplit[3]);
                    this.bEQ.setVisibility(0);
                    this.bEQ.setClickable(true);
                }
            }
            return true;
        }
        if ("/client/dblogin".equals(uri.getPath())) {
            if (bED != null && (webView2 = this.mWebView) != null) {
                webView2.post(new Runnable() { // from class: com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall.6
                    @Override // java.lang.Runnable
                    public void run() {
                        WebActivityDuiBaMall.bED.f(WebActivityDuiBaMall.this.mWebView, WebActivityDuiBaMall.this.mWebView.getUrl());
                    }
                });
            }
            return true;
        }
        if (str.contains("dbnewopen")) {
            Intent intent = new Intent();
            intent.setClass(this, getClass());
            intent.putExtra("navColor", this.bEJ);
            intent.putExtra("titleColor", this.bEK);
            intent.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, str.replace("dbnewopen", "none"));
            startActivityForResult(intent, this.bES);
        } else if (str.contains("dbbackrefresh")) {
            String strReplace = str.replace("dbbackrefresh", "none");
            Intent intent2 = new Intent();
            intent2.putExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, strReplace);
            intent2.putExtra("navColor", this.bEJ);
            intent2.putExtra("titleColor", this.bEK);
            setResult(this.bES, intent2);
            A(this);
        } else if (str.contains("dbbackrootrefresh")) {
            str.replace("dbbackrootrefresh", "none");
            Stack<WebActivityDuiBaMall> stack = bEC;
            if (stack != null) {
                if (stack.size() == 1) {
                    A(this);
                } else {
                    bEC.get(0).bEH = true;
                    Nb();
                }
            }
        } else if (str.contains("dbbackroot")) {
            str.replace("dbbackroot", "none");
            Stack<WebActivityDuiBaMall> stack2 = bEC;
            if (stack2 != null && stack2.size() == 1) {
                A(this);
            } else {
                Nb();
            }
        } else if (str.contains("dbback")) {
            str.replace("dbback", "none");
            A(this);
        } else {
            if (str.endsWith(".apk") || str.contains(".apk?")) {
                try {
                    l.j(this, new Intent("android.intent.action.VIEW", uri));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return true;
            }
            if (bEC != null && str.contains("autologin") && bEC.size() >= 1) {
                Nc();
            }
            webView.loadUrl(str);
        }
        return true;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i2 != 100 || intent.getStringExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL) == null) {
            return;
        }
        this.url = intent.getStringExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        this.mWebView.loadUrl(this.url);
        this.bEH = false;
    }

    @Override // android.app.Activity
    @SuppressLint({"NewApi"})
    protected void onResume() {
        super.onResume();
        if (this.bEH.booleanValue()) {
            this.url = getIntent().getStringExtra(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
            this.mWebView.loadUrl(this.url);
            this.bEH = false;
        } else if (this.bEI.booleanValue()) {
            this.mWebView.reload();
            this.bEI = false;
        } else if (c.SI()) {
            if (Build.VERSION.SDK_INT >= 19) {
                this.mWebView.evaluateJavascript("if(window.onDBNewOpenBack){onDBNewOpenBack()}", new ValueCallback<String>() { // from class: com.ximalaya.ting.android.host.activity.web.WebActivityDuiBaMall.7
                    @Override // android.webkit.ValueCallback
                    /* JADX INFO: renamed from: ga, reason: merged with bridge method [inline-methods] */
                    public void onReceiveValue(String str) {
                    }
                });
            } else {
                this.mWebView.loadUrl("javascript:if(window.onDBNewOpenBack){onDBNewOpenBack()}");
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            MY();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    protected void g(String str, String str2, String str3, String str4) {
        this.shareUrl = str;
        this.bEE = str2;
        this.bEG = str4;
        this.bEF = str3;
    }

    public void Nb() {
        int size = bEC.size();
        for (int i = 0; i < size - 1; i++) {
            bEC.pop().finish();
        }
    }

    public void A(Activity activity) {
        if (activity != null) {
            Stack<WebActivityDuiBaMall> stack = bEC;
            if (stack != null) {
                stack.remove(activity);
            }
            activity.finish();
        }
    }

    public void Nc() {
        int size = bEC.size();
        for (int i = 0; i < size; i++) {
            if (bEC.get(i) != this) {
                bEC.get(i).bEI = true;
            }
        }
    }

    public static int f(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void Nd() {
        try {
            if (this.mWebView != null) {
                this.mWebView.removeJavascriptInterface("searchBoxJavaBridge_");
                this.mWebView.removeJavascriptInterface("accessibility");
                this.mWebView.removeJavascriptInterface("accessibilityTraversal");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
