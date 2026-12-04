package com.alipay.sdk.widget;

import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
class s extends WebChromeClient {
    final /* synthetic */ WebViewWindow aCK;

    s(WebViewWindow webViewWindow) {
        this.aCK = webViewWindow;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        if (i == 100) {
            this.aCK.aCu.setVisibility(4);
            return;
        }
        if (4 == this.aCK.aCu.getVisibility()) {
            this.aCK.aCu.setVisibility(0);
        }
        this.aCK.aCu.setProgress(i);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return this.aCK.aCw.a(this.aCK, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        this.aCK.aCw.a(this.aCK, str);
    }
}
