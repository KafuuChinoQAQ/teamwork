package com.ximalaya.ting.android.tool.risk;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class RiskVerifyWebView extends FrameLayout {
    private String cYr;
    private b cYs;
    private Context mContext;
    private WebView mWebView;

    public interface b {
        void hi(String str);

        void onSuccess(String str);
    }

    public void setWebVerifyCallback(b bVar) {
        this.cYs = bVar;
    }

    public RiskVerifyWebView(Context context) {
        super(context);
        bP(context);
    }

    public RiskVerifyWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        bP(context);
    }

    public RiskVerifyWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        bP(context);
    }

    private void bP(Context context) {
        this.mContext = context;
        jf();
        setupWebSettings(this.mWebView);
    }

    private void jf() {
        setBackgroundColor(0);
        WebView webView = new WebView(getContext());
        addView(webView, new FrameLayout.LayoutParams(-1, -1));
        webView.setBackgroundColor(0);
        this.mWebView = webView;
    }

    private void setupWebSettings(WebView webView) {
        if (webView == null) {
            return;
        }
        WebSettings settings = webView.getSettings();
        settings.setBuiltInZoomControls(false);
        settings.setSaveFormData(false);
        settings.setSavePassword(false);
        settings.setSupportZoom(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setDatabaseEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (Build.VERSION.SDK_INT >= 21) {
            CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            WebView.setWebContentsDebuggingEnabled(g.arO().arP() != null ? g.arO().arP().isDebug : false);
        }
        webView.setScrollBarStyle(0);
        if (Build.VERSION.SDK_INT >= 11) {
            webView.removeJavascriptInterface("searchBoxJavaBridge_");
            webView.removeJavascriptInterface("accessibility");
            webView.removeJavascriptInterface("accessibilityTraversal");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        try {
            settings.setJavaScriptEnabled(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
        webView.setWebViewClient(new a());
    }

    public void destroy() {
        WebView webView = this.mWebView;
        if (webView != null) {
            try {
                removeView(webView);
                this.mWebView.loadUrl("about:blank");
                this.mWebView.setWebChromeClient(null);
                this.mWebView.setWebViewClient(null);
                this.mWebView.setDownloadListener(null);
                this.mWebView.destroy();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.mWebView = null;
    }

    private class a extends WebViewClient {
        private a() {
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            RiskVerifyWebView riskVerifyWebView = RiskVerifyWebView.this;
            riskVerifyWebView.aL(riskVerifyWebView.getContext(), str);
            return null;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (str != null && str.startsWith("iting://sync.xmly.captcha")) {
                Uri uri = Uri.parse(str);
                if (uri == null) {
                    return true;
                }
                String queryParameter = uri.getQueryParameter("code");
                String queryParameter2 = uri.getQueryParameter("token");
                if (com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT.equals(queryParameter)) {
                    if (RiskVerifyWebView.this.cYs == null) {
                        return true;
                    }
                    RiskVerifyWebView.this.cYs.onSuccess(queryParameter2);
                    return true;
                }
                if (RiskVerifyWebView.this.cYs == null) {
                    return true;
                }
                RiskVerifyWebView.this.cYs.hi("验证失败");
                return true;
            }
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        @TargetApi(21)
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (RiskVerifyWebView.this.cYs != null) {
                RiskVerifyWebView.this.cYs.hi("操作失败");
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (RiskVerifyWebView.this.cYs != null) {
                RiskVerifyWebView.this.cYs.hi("操作失败");
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
        }
    }

    public void loadUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        aL(getContext(), str);
        this.mWebView.loadUrl(str);
    }

    public void setCookies(String str) {
        this.cYr = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aL(Context context, String str) {
        String str2 = this.cYr;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (Build.VERSION.SDK_INT < 21) {
            CookieSyncManager.createInstance(context);
        }
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        if (Build.VERSION.SDK_INT < 21) {
            cookieManager.removeSessionCookie();
        } else {
            cookieManager.removeSessionCookies(null);
        }
        String str3 = ";domain=" + cp(str) + ";path=/;";
        if (!TextUtils.isEmpty(str2)) {
            for (String str4 : str2.split(";")) {
                if (!TextUtils.isEmpty(str4)) {
                    cookieManager.setCookie(str, str4 + str3);
                }
            }
        }
        if (Build.VERSION.SDK_INT < 21) {
            CookieSyncManager.getInstance().sync();
        } else {
            cookieManager.flush();
        }
    }

    public static String cp(String str) {
        try {
            String host = new URL(str).getHost();
            return TextUtils.isEmpty(host) ? ".ximalaya.com" : host;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return ".ximalaya.com";
        }
    }
}
