package com.tencent.smtt.sdk;

import android.content.pm.ApplicationInfo;

/* JADX INFO: loaded from: classes.dex */
class bu implements android.webkit.DownloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ DownloadListener f3774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ WebView f3775b;

    bu(WebView webView, DownloadListener downloadListener) {
        this.f3775b = webView;
        this.f3774a = downloadListener;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        DownloadListener downloadListener = this.f3774a;
        if (downloadListener != null) {
            downloadListener.onDownloadStart(str, str2, str3, str4, j);
            return;
        }
        ApplicationInfo applicationInfo = this.f3775b.i == null ? null : this.f3775b.i.getApplicationInfo();
        if (applicationInfo == null || !"com.tencent.mm".equals(applicationInfo.packageName)) {
            com.tencent.smtt.sdk.a.d.a(this.f3775b.i, str, null, null);
        }
    }
}
