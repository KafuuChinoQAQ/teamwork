package com.cmcm.cmgame.utils;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.cmcm.cmgame.activity.GameJs;
import com.cmcm.cmgame.activity.GameJs.GameJsInterface;
import com.cmcm.cmgame.activity.H5GameActivity;
import com.cmcm.cmgame.activity.RewardVideoJs;
import com.cmcm.cmgame.activity.RewardVideoJs.RewardVideoJsInterface;

/* JADX INFO: loaded from: classes.dex */
public class k implements com.cmcm.cmgame.utils.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f2620a;

    @Override // com.cmcm.cmgame.utils.a
    public boolean isX5() {
        return false;
    }

    @Override // com.cmcm.cmgame.utils.a
    public void pauseWebView() {
    }

    public k(WebView webView) {
        this.f2620a = webView;
    }

    @Override // com.cmcm.cmgame.utils.a
    public View getWebView() {
        return this.f2620a;
    }

    @Override // com.cmcm.cmgame.utils.a
    public void initView(H5GameActivity h5GameActivity) {
        WebView webView = this.f2620a;
        if (webView == null) {
            return;
        }
        webView.setLongClickable(true);
        this.f2620a.setScrollbarFadingEnabled(true);
        this.f2620a.setScrollBarStyle(0);
        this.f2620a.setDrawingCacheEnabled(true);
        this.f2620a.setWebViewClient(new a(h5GameActivity));
        WebView webView2 = this.f2620a;
        RewardVideoJs rewardVideoJs = new RewardVideoJs(h5GameActivity);
        rewardVideoJs.getClass();
        webView2.addJavascriptInterface(rewardVideoJs.new RewardVideoJsInterface(), "RewardVideo");
        WebView webView3 = this.f2620a;
        GameJs gameJs = new GameJs(h5GameActivity);
        gameJs.getClass();
        webView3.addJavascriptInterface(gameJs.new GameJsInterface(), "GameJs");
        a(this.f2620a);
    }

    @Override // com.cmcm.cmgame.utils.a
    public void reload() {
        if (this.f2620a != null) {
            Log.i("gamesdk_WebViewModule", "reload");
            this.f2620a.reload();
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void setVisibility(int i) {
        WebView webView = this.f2620a;
        if (webView != null) {
            webView.setVisibility(i);
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void loadUrl(String str) {
        Log.i("gamesdk_WebViewModule", "mWebView code: " + this.f2620a.hashCode() + " loadUrl: " + str);
        this.f2620a.loadUrl(str);
    }

    @Override // com.cmcm.cmgame.utils.a
    public void lowOnResume() {
        try {
            this.f2620a.getClass().getMethod("onResume", new Class[0]).invoke(this.f2620a, (Object[]) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void lowOnPause() {
        try {
            this.f2620a.getClass().getMethod("onPause", new Class[0]).invoke(this.f2620a, (Object[]) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void resumeWebview() {
        WebView webView = this.f2620a;
        if (webView != null) {
            webView.onResume();
            this.f2620a.resumeTimers();
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void destroyWebView() {
        WebView webView = this.f2620a;
        if (webView != null) {
            ((ViewGroup) webView.getParent()).removeView(this.f2620a);
            this.f2620a.stopLoading();
            this.f2620a.removeAllViews();
            this.f2620a.destroy();
            this.f2620a = null;
            Log.i("gamesdk_WebViewModule", "destroyWebView all");
            return;
        }
        Log.i("gamesdk_WebViewModule", "destroyWebView mWebView is null");
    }

    @Override // com.cmcm.cmgame.utils.a
    public void androidCallJs(String str) {
        Log.d("gamesdk_WebViewModule", "androidCallJs jsMethod: " + str);
        try {
            if (this.f2620a != null) {
                if (Build.VERSION.SDK_INT >= 19) {
                    this.f2620a.evaluateJavascript(str, null);
                } else {
                    this.f2620a.loadUrl(str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void a(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setLoadsImagesAutomatically(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setSaveFormData(true);
        settings.setSupportZoom(true);
        settings.setSupportMultipleWindows(true);
        settings.setAppCacheEnabled(true);
        settings.setDatabaseEnabled(true);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        settings.setDefaultTextEncodingName("UTF-8");
        try {
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setDatabaseEnabled(true);
            settings.setDatabasePath(webView.getContext().getFilesDir().getParentFile().getPath() + "/databases/");
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
        settings.setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowFileAccessFromFileURLs(true);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            settings.setAllowUniversalAccessFromFileURLs(true);
        }
        if (Build.VERSION.SDK_INT > 11) {
            settings.setDisplayZoomControls(false);
        }
        settings.setBuiltInZoomControls(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setCacheMode(-1);
        Log.i("gamesdk_WebViewModule", "initWebSettings-10081530");
    }

    class a extends WebViewClient {
        private H5GameActivity aNl;
        private com.cmcm.cmgame.activity.d aPg = new com.cmcm.cmgame.activity.d();
        private String d;

        a(H5GameActivity h5GameActivity) {
            this.aNl = h5GameActivity;
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            Log.d("gamesdk_WebViewClientN", "onPageStarted");
            super.onPageStarted(webView, str, bitmap);
            Log.i("gamesdk_WebViewClientN", "onPageStarted is be called url is " + str);
            this.aNl.aZ(false);
            k.this.setVisibility(4);
            this.aPg.setStartTime(System.currentTimeMillis());
            if (!this.aNl.xJ() || TextUtils.equals(this.d, this.aNl.getGameId())) {
                return;
            }
            com.cmcm.cmgame.activity.k.c(this.aNl.xE(), str, false);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            Log.d("gamesdk_WebViewClientN", "onReceivedSslError");
            sslErrorHandler.proceed();
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            com.cmcm.cmgame.activity.k.a(webView, sslError, this.aNl.xE(), false);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (k.this.f2620a == null) {
                Log.i("gamesdk_WebViewClientN", "onPageFinished is be called and mWebView is null url is " + str);
                return;
            }
            String strXC = this.aNl.xC() != null ? this.aNl.xC() : "";
            if (!TextUtils.equals(this.d, this.aNl.getGameId())) {
                this.aPg.c(this.aNl.xE(), strXC, "pagefinish", false);
            }
            this.aNl.ba(true);
            if (!this.aNl.xw()) {
                this.aNl.xv();
            }
            Log.i("gamesdk_WebViewClientN", "onPageFinished is be called url is " + str);
            this.d = this.aNl.getGameId();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            Log.d("gamesdk_WebViewClientN", "onReceivedError");
            if (Build.VERSION.SDK_INT >= 23) {
                Log.i("gamesdk_WebViewClientN", "onReceivedError request url: " + webResourceRequest.getUrl().toString() + " code: " + webResourceError.getErrorCode() + " desc: " + ((Object) webResourceError.getDescription()));
            } else if (Build.VERSION.SDK_INT >= 21) {
                Log.i("gamesdk_WebViewClientN", "onReceivedError request url: " + webResourceRequest.getUrl().toString());
            }
            if (!b.aE(m.a())) {
                this.aNl.aY(true);
                this.aNl.xD().setRefreshText(com.cmcm.cmgame.l.g.cmgame_sdk_net_error_text);
                this.aNl.xD().setRefreshImage(com.cmcm.cmgame.l.c.cmgame_sdk_net_error_icon);
            }
            com.cmcm.cmgame.activity.k.a(webResourceRequest, webResourceError, this.aNl.xE(), false);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            Log.d("gamesdk_WebViewClientN", "onReceivedHttpError");
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            com.cmcm.cmgame.activity.k.a(webResourceRequest, webResourceResponse, this.aNl.xE(), false);
        }
    }
}
