package com.ximalaya.ting.android.hybridview;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class x extends WebViewClient {
    private l cFF;

    public x(l lVar) {
        this.cFF = lVar;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!"iting://inject.component.oxm".equals(str)) {
            return false;
        }
        com.ximalaya.ting.android.hybridview.h.d.f(webView);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Set<q> lifeCycleListeners;
        super.onPageStarted(webView, str, bitmap);
        if ((str.startsWith("file://") || str.contains("//component.xm") || ((str.startsWith("http") && !str.endsWith(".apk")) || str.startsWith("about:blank"))) && (lifeCycleListeners = this.cFF.getLifeCycleListeners()) != null) {
            try {
                Iterator<q> it = lifeCycleListeners.iterator();
                while (it.hasNext()) {
                    it.next().b(this.cFF);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
