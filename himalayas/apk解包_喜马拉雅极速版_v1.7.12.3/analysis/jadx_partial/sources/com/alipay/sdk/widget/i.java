package com.alipay.sdk.widget;

import android.content.Intent;
import android.net.Uri;
import android.webkit.DownloadListener;

/* JADX INFO: loaded from: classes.dex */
class i implements DownloadListener {
    final /* synthetic */ h aCF;

    i(h hVar) {
        this.aCF = hVar;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.setFlags(268435456);
            this.aCF.f1173a.startActivity(intent);
        } catch (Throwable unused) {
        }
    }
}
