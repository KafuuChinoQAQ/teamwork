package com.tencent.smtt.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class m implements TbsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f3804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ QbSdk.PreInitCallback f3805b;

    m(Context context, QbSdk.PreInitCallback preInitCallback) {
        this.f3804a = context;
        this.f3805b = preInitCallback;
    }

    @Override // com.tencent.smtt.sdk.TbsListener
    public void onDownloadFinish(int i) {
    }

    @Override // com.tencent.smtt.sdk.TbsListener
    public void onDownloadProgress(int i) {
    }

    @Override // com.tencent.smtt.sdk.TbsListener
    public void onInstallFinish(int i) {
        QbSdk.preInit(this.f3804a, this.f3805b);
    }
}
