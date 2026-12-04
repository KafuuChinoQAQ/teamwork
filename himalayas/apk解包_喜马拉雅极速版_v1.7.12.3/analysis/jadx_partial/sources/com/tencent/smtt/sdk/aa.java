package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
class aa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f3688a;

    aa(z zVar) {
        this.f3688a = zVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (TbsShareManager.forceLoadX5FromTBSDemo(this.f3688a.f3824b.getContext()) || !TbsDownloader.needDownload(this.f3688a.f3824b.getContext(), false)) {
            return;
        }
        TbsDownloader.startDownload(this.f3688a.f3824b.getContext());
    }
}
