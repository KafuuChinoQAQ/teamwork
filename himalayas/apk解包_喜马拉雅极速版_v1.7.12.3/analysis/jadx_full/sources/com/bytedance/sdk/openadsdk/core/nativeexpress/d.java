package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.w;
import com.bytedance.sdk.openadsdk.utils.t;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes.dex */
public class d extends com.bytedance.sdk.openadsdk.core.widget.webview.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f1797a;

    public d(Context context, w wVar, k kVar) {
        super(context, wVar, kVar.J(), null);
        this.f1797a = kVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            return shouldInterceptRequest(webView, webResourceRequest.getUrl().toString());
        } catch (Throwable th) {
            t.c("ExpressClient", "shouldInterceptRequest error1", th);
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        try {
            WebResourceResponse webResourceResponseA = a(webView, str);
            if (webResourceResponseA != null) {
                return webResourceResponseA;
            }
        } catch (Throwable th) {
            t.c("ExpressClient", "shouldInterceptRequest error2", th);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.f = false;
        super.onPageFinished(webView, str);
    }

    @Override // com.bytedance.sdk.openadsdk.core.widget.webview.c, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.g = false;
        super.onPageStarted(webView, str, bitmap);
    }

    private WebResourceResponse a(WebView webView, String str) {
        com.bytedance.sdk.openadsdk.core.e.j jVar = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a aVarA = com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a(str);
        if (aVarA != com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a.IMAGE) {
            for (com.bytedance.sdk.openadsdk.core.e.j jVar2 : this.f1797a.C()) {
                if (!TextUtils.isEmpty(jVar2.a()) && !TextUtils.isEmpty(str)) {
                    String strA = jVar2.a();
                    if (strA.startsWith("https")) {
                        strA = strA.replaceFirst("https", "http");
                    }
                    if ((str.startsWith("https") ? str.replaceFirst("https", "http") : str).equals(strA)) {
                        jVar = jVar2;
                        break;
                    }
                }
            }
        }
        if (aVarA == com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a.IMAGE || jVar != null) {
            return a(str);
        }
        return com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a(str, aVarA);
    }

    private WebResourceResponse a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            File fileA = com.bytedance.sdk.openadsdk.g.a.a.a().a(com.bytedance.sdk.openadsdk.g.a.a.a().a(str, 0, 0, null));
            if (fileA == null || !fileA.exists() || fileA.length() <= 0) {
                return null;
            }
            return new WebResourceResponse(com.bytedance.sdk.openadsdk.core.widget.webview.a.e.a.IMAGE.a(), "utf-8", new FileInputStream(fileA));
        } catch (Throwable th) {
            t.c("ExpressClient", "get image WebResourceResponse error", th);
            return null;
        }
    }
}
