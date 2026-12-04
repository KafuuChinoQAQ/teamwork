package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;

/* JADX INFO: loaded from: classes.dex */
class bc implements com.tencent.smtt.utils.n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TbsLogReport f3749a;

    bc(TbsLogReport tbsLogReport) {
        this.f3749a = tbsLogReport;
    }

    @Override // com.tencent.smtt.utils.n.a
    public void a(int i) {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportDownloadStat] onHttpResponseCode:" + i);
        if (i < 300) {
            this.f3749a.c();
        }
    }
}
