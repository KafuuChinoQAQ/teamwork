package com.alipay.sdk.app;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Handler;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.alipay.sdk.i.o;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class c extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f1136a;
    private com.alipay.sdk.widget.a aBm;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1137b;
    private Handler c;
    private boolean e;

    public c(Activity activity) {
        this.f1136a = activity;
        this.c = new Handler(this.f1136a.getMainLooper());
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        this.e = true;
        super.onReceivedError(webView, i, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.f1136a;
        if (activity == null) {
            return;
        }
        com.alipay.sdk.app.a.a.a("net", "SSLError", "1" + sslError);
        if (this.f1137b) {
            sslErrorHandler.proceed();
            this.f1137b = false;
        } else {
            activity.runOnUiThread(new d(this, activity, sslErrorHandler));
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return o.a(webView, str, this.f1136a);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Activity activity = this.f1136a;
        if (this.c != null && activity != null && !activity.isFinishing()) {
            c();
            this.c.postDelayed(new a(this), com.umeng.commonsdk.proguard.c.d);
        }
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Activity activity = this.f1136a;
        if (this.c == null || activity == null || activity.isFinishing()) {
            return;
        }
        d();
        this.c.removeCallbacksAndMessages(null);
    }

    private void c() {
        Activity activity = this.f1136a;
        if (activity == null) {
            return;
        }
        if (this.aBm == null) {
            this.aBm = new com.alipay.sdk.widget.a(activity, "正在加载");
            this.aBm.a(true);
        }
        this.aBm.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.alipay.sdk.widget.a aVar = this.aBm;
        if (aVar != null) {
            aVar.c();
        }
        this.aBm = null;
    }

    private static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<c> f1138a;

        a(c cVar) {
            this.f1138a = new WeakReference<>(cVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            c cVar = this.f1138a.get();
            if (cVar != null) {
                cVar.d();
            }
        }
    }

    public void a() {
        this.c = null;
        this.f1136a = null;
    }

    public boolean b() {
        return this.e;
    }
}
