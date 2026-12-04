package com.tencent.smtt.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
final class n implements TbsDownloader.TbsDownloaderCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f3806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ QbSdk.PreInitCallback f3807b;

    n(Context context, QbSdk.PreInitCallback preInitCallback) {
        this.f3806a = context;
        this.f3807b = preInitCallback;
    }

    @Override // com.tencent.smtt.sdk.TbsDownloader.TbsDownloaderCallback
    public void onNeedDownloadFinish(boolean z, int i) throws Throwable {
        if (TbsShareManager.findCoreForThirdPartyApp(this.f3806a) == 0 && !TbsShareManager.getCoreDisabled()) {
            TbsShareManager.forceToLoadX5ForThirdApp(this.f3806a, false);
        }
        if (QbSdk.i && TbsShareManager.isThirdPartyApp(this.f3806a)) {
            TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(this.f3806a);
        }
        QbSdk.preInit(this.f3806a, this.f3807b);
    }
}
