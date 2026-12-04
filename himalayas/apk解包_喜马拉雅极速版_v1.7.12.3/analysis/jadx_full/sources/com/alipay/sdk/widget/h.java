package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Context;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class h extends g {
    private com.alipay.sdk.app.c aCD;
    private WebView aCE;

    public h(Activity activity) {
        super(activity);
        this.aCE = new WebView(activity);
        a(this.aCE, activity);
        addView(this.aCE);
        this.aCD = new com.alipay.sdk.app.c(activity);
        this.aCE.setWebViewClient(this.aCD);
    }

    @Override // com.alipay.sdk.widget.g
    public boolean b() {
        if (this.aCE.canGoBack()) {
            if (!this.aCD.b()) {
                return true;
            }
            com.alipay.sdk.app.l lVarFe = com.alipay.sdk.app.l.fe(com.alipay.sdk.app.l.NETWORK_ERROR.a());
            com.alipay.sdk.app.k.a(com.alipay.sdk.app.k.a(lVarFe.a(), lVarFe.b(), ""));
            this.f1173a.finish();
            return true;
        }
        com.alipay.sdk.app.k.a(com.alipay.sdk.app.k.c());
        this.f1173a.finish();
        return true;
    }

    @Override // com.alipay.sdk.widget.g
    public void a() {
        this.aCD.a();
        removeAllViews();
    }

    private void a(WebView webView, Context context) {
        WebSettings settings = this.aCE.getSettings();
        settings.setUserAgentString(settings.getUserAgentString() + com.alipay.sdk.i.o.c(context));
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setSupportMultipleWindows(true);
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setMinimumFontSize(settings.getMinimumFontSize() + 8);
        settings.setAllowFileAccess(false);
        settings.setTextSize(WebSettings.TextSize.NORMAL);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(1);
        this.aCE.resumeTimers();
        this.aCE.setVerticalScrollbarOverlay(true);
        this.aCE.setDownloadListener(new i(this));
        try {
            try {
                this.aCE.removeJavascriptInterface("searchBoxJavaBridge_");
                this.aCE.removeJavascriptInterface("accessibility");
                this.aCE.removeJavascriptInterface("accessibilityTraversal");
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            Method method = this.aCE.getClass().getMethod("removeJavascriptInterface", new Class[0]);
            if (method != null) {
                method.invoke(this.aCE, "searchBoxJavaBridge_");
                method.invoke(this.aCE, "accessibility");
                method.invoke(this.aCE, "accessibilityTraversal");
            }
        }
    }

    @Override // com.alipay.sdk.widget.g
    public void a(String str) {
        this.aCE.loadUrl(str);
    }
}
