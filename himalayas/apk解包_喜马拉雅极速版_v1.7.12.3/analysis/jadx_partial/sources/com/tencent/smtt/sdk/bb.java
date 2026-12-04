package com.tencent.smtt.sdk;

import com.tencent.smtt.utils.TbsLog;

/* JADX INFO: loaded from: classes.dex */
class bb implements com.tencent.smtt.utils.n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TbsLogReport f3748a;

    bb(TbsLogReport tbsLogReport) {
        this.f3748a = tbsLogReport;
    }

    @Override // com.tencent.smtt.utils.n.a
    public void a(int i) {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportTbsLog] httpResponseCode=" + i);
    }
}
