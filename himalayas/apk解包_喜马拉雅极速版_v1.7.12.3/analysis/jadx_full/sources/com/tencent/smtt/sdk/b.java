package com.tencent.smtt.sdk;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
class b implements com.tencent.smtt.export.external.interfaces.DownloadListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DownloadListener f3732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WebView f3733b;

    public b(WebView webView, DownloadListener downloadListener, boolean z) {
        this.f3732a = downloadListener;
        this.f3733b = webView;
    }

    @Override // com.tencent.smtt.export.external.interfaces.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        onDownloadStart(str, null, null, str2, str3, str4, j, null, null);
    }

    @Override // com.tencent.smtt.export.external.interfaces.DownloadListener
    public void onDownloadStart(String str, String str2, byte[] bArr, String str3, String str4, String str5, long j, String str6, String str7) {
        DownloadListener downloadListener = this.f3732a;
        if (downloadListener != null) {
            downloadListener.onDownloadStart(str, str3, str4, str5, j);
            return;
        }
        if (!QbSdk.canOpenMimeFileType(this.f3733b.getContext(), str5)) {
            ApplicationInfo applicationInfo = this.f3733b.getContext().getApplicationInfo();
            if (applicationInfo == null || !"com.tencent.mm".equals(applicationInfo.packageName)) {
                com.tencent.smtt.sdk.a.d.a(this.f3733b.getContext(), str, null, null);
                return;
            }
            return;
        }
        Intent intent = new Intent("com.tencent.QQBrowser.action.sdk.document");
        intent.setFlags(268435456);
        intent.putExtra("key_reader_sdk_url", str);
        intent.putExtra("key_reader_sdk_type", 1);
        intent.setData(Uri.parse(str));
        this.f3733b.getContext().startActivity(intent);
    }

    @Override // com.tencent.smtt.export.external.interfaces.DownloadListener
    public void onDownloadVideo(String str, long j, int i) {
    }
}
