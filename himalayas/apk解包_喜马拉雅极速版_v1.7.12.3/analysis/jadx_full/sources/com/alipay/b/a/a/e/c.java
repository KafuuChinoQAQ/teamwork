package com.alipay.b.a.a.e;

import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;

/* JADX INFO: loaded from: classes.dex */
class c implements Runnable {
    final /* synthetic */ DataReportRequest aCZ;
    final /* synthetic */ b aDa;

    c(b bVar, DataReportRequest dataReportRequest) {
        this.aDa = bVar;
        this.aCZ = dataReportRequest;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            DataReportResult unused = b.aCY = this.aDa.aCW.reportData(this.aCZ);
        } catch (Throwable th) {
            DataReportResult unused2 = b.aCY = new DataReportResult();
            b.aCY.success = false;
            b.aCY.resultCode = "static data rpc upload error, " + com.alipay.b.a.a.a.a.a(th);
            new StringBuilder("rpc failed:").append(com.alipay.b.a.a.a.a.a(th));
        }
    }
}
