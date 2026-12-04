package com.cmgame.x5fit;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.cmcm.cmgame.activity.GameJs;
import com.cmcm.cmgame.activity.GameJs.GameJsInterface;
import com.cmcm.cmgame.activity.H5GameActivity;
import com.cmcm.cmgame.activity.RewardVideoJs;
import com.cmcm.cmgame.activity.RewardVideoJs.RewardVideoJsInterface;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.sdk.CookieManager;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;

/* JADX INFO: loaded from: classes.dex */
public class X5WebViewModule implements com.cmcm.cmgame.utils.a {
    private static final String TAG = "gamesdk_X5WebViewModule";
    private WebView mWebView;

    @Override // com.cmcm.cmgame.utils.a
    public void pauseWebView() {
    }

    public X5WebViewModule() {
        Log.d(TAG, "X5WebViewModule init");
    }

    public X5WebViewModule(WebView webView) {
        Log.d(TAG, "X5WebViewModule init with view");
        this.mWebView = webView;
    }

    @Override // com.cmcm.cmgame.utils.a
    public View getWebView() {
        return this.mWebView;
    }

    @Override // com.cmcm.cmgame.utils.a
    public void initView(H5GameActivity h5GameActivity) {
        WebView webView = this.mWebView;
        if (webView == null) {
            return;
        }
        webView.setLongClickable(true);
        this.mWebView.setScrollbarFadingEnabled(true);
        this.mWebView.setScrollBarStyle(0);
        this.mWebView.setDrawingCacheEnabled(true);
        this.mWebView.setWebViewClient(new c(h5GameActivity));
        WebView webView2 = this.mWebView;
        RewardVideoJs rewardVideoJs = new RewardVideoJs(h5GameActivity);
        rewardVideoJs.getClass();
        webView2.addJavascriptInterface(rewardVideoJs.new RewardVideoJsInterface(), "RewardVideo");
        WebView webView3 = this.mWebView;
        GameJs gameJs = new GameJs(h5GameActivity);
        gameJs.getClass();
        webView3.addJavascriptInterface(gameJs.new GameJsInterface(), "GameJs");
        initWebSettings(this.mWebView);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    @Override // com.cmcm.cmgame.utils.a
    public void reload() {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.reload();
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void setVisibility(int i) {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.setVisibility(i);
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void loadUrl(String str) {
        this.mWebView.loadUrl(str);
    }

    @Override // com.cmcm.cmgame.utils.a
    public void lowOnResume() {
        try {
            this.mWebView.getClass().getMethod("onResume", new Class[0]).invoke(this.mWebView, (Object[]) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void lowOnPause() {
        try {
            this.mWebView.getClass().getMethod("onResume", new Class[0]).invoke(this.mWebView, (Object[]) null);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void resumeWebview() {
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.onResume();
            this.mWebView.resumeTimers();
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void destroyWebView() throws Throwable {
        WebView webView = this.mWebView;
        if (webView != null) {
            ((ViewGroup) webView.getParent()).removeView(this.mWebView);
            this.mWebView.destroy();
            this.mWebView = null;
        }
    }

    @Override // com.cmcm.cmgame.utils.a
    public void androidCallJs(String str) {
        try {
            Log.d(TAG, str);
            if (this.mWebView != null) {
                if (Build.VERSION.SDK_INT >= 19) {
                    this.mWebView.evaluateJavascript(str, null);
                } else {
                    this.mWebView.loadUrl(str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void initWebSettings(WebView webView) {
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
        settings.setDisplayZoomControls(false);
        settings.setBuiltInZoomControls(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setCacheMode(-1);
    }

    @Override // com.cmcm.cmgame.utils.a
    public boolean isX5() {
        WebView webView = this.mWebView;
        return (webView == null || webView.getX5WebViewExtension() == null) ? false : true;
    }

    public IX5WebViewExtension getX5WebViewExtension() {
        WebView webView = this.mWebView;
        if (webView != null) {
            return webView.getX5WebViewExtension();
        }
        return null;
    }
}
