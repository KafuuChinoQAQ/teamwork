package com.tencent.smtt.sdk;

/* JADX INFO: loaded from: classes.dex */
class ai implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ah f3711a;

    ai(ah ahVar) {
        this.f3711a = ahVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (TbsShareManager.forceLoadX5FromTBSDemo(this.f3711a.f3702b.getContext()) || !TbsDownloader.needDownload(this.f3711a.f3702b.getContext(), false)) {
            return;
        }
        TbsDownloader.startDownload(this.f3711a.f3702b.getContext());
    }
}
