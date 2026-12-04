package com.cmgame.x5fit;

import com.cmcm.cmgame.report.h;
import com.tencent.smtt.export.external.interfaces.SslError;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.export.external.interfaces.WebResourceResponse;
import com.tencent.smtt.sdk.WebView;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static void h(String str, String str2, boolean z) {
        h.a(1, str, str2, z);
    }

    static void a(WebView webView, SslError sslError, String str, boolean z) {
        try {
            c(4, str, webView.getUrl(), "", String.valueOf(sslError.getPrimaryError()), z);
        } catch (Exception unused) {
        }
    }

    static void a(WebResourceRequest webResourceRequest, WebResourceError webResourceError, String str, boolean z) {
        try {
            String strValueOf = String.valueOf(webResourceError.getErrorCode());
            c(3, str, webResourceRequest.getUrl().toString(), webResourceError.getDescription().toString(), strValueOf, z);
        } catch (Exception unused) {
        }
    }

    public static void a(WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse, String str, boolean z) {
        try {
            c(5, str, webResourceRequest.getUrl().toString(), "", String.valueOf(webResourceResponse.getStatusCode()), z);
        } catch (Exception unused) {
        }
    }

    private static void c(int i, String str, String str2, String str3, String str4, boolean z) {
        if (com.cmcm.cmgame.utils.b.isNetworkAvailable(X5CmGameSdk.mApplication)) {
            h.b(i, str, str2, str3, str4, z);
        }
    }
}
