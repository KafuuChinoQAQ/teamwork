package com.ximalaya.ting.android.hybridview.h;

import android.os.Build;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    public static void m(WebView webView, String str) {
        if (webView != null) {
            if (Build.VERSION.SDK_INT >= 19) {
                try {
                    webView.evaluateJavascript(str, null);
                    return;
                } catch (IllegalStateException e) {
                    e.printStackTrace();
                    webView.loadUrl(str);
                    return;
                }
            }
            webView.loadUrl(str);
        }
    }
}
