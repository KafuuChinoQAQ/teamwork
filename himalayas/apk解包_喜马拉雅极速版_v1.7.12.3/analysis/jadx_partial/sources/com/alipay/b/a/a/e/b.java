package com.alipay.b.a.a.e;

import android.content.Context;
import com.alipay.android.phone.mrpc.core.aa;
import com.alipay.android.phone.mrpc.core.h;
import com.alipay.android.phone.mrpc.core.w;
import com.alipay.tscenter.biz.rpc.deviceFp.BugTrackMessageService;
import com.alipay.tscenter.biz.rpc.report.general.DataReportService;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportRequest;
import com.alipay.tscenter.biz.rpc.report.general.model.DataReportResult;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b implements a {
    private static b aCX;
    private static DataReportResult aCY;
    private w aCU;
    private BugTrackMessageService aCV;
    private DataReportService aCW;

    private b(Context context, String str) {
        this.aCU = null;
        this.aCV = null;
        this.aCW = null;
        aa aaVar = new aa();
        aaVar.a(str);
        this.aCU = new h(context);
        this.aCV = (BugTrackMessageService) this.aCU.a(BugTrackMessageService.class, aaVar);
        this.aCW = (DataReportService) this.aCU.a(DataReportService.class, aaVar);
    }

    public static synchronized b y(Context context, String str) {
        if (aCX == null) {
            aCX = new b(context, str);
        }
        return aCX;
    }

    @Override // com.alipay.b.a.a.e.a
    public DataReportResult a(DataReportRequest dataReportRequest) throws InterruptedException {
        if (dataReportRequest == null) {
            return null;
        }
        if (this.aCW != null) {
            aCY = null;
            new Thread(new c(this, dataReportRequest)).start();
            for (int i = 300000; aCY == null && i >= 0; i -= 50) {
                Thread.sleep(50L);
            }
        }
        return aCY;
    }

    @Override // com.alipay.b.a.a.e.a
    public boolean a(String str) {
        BugTrackMessageService bugTrackMessageService;
        if (com.alipay.b.a.a.a.a.a(str) || (bugTrackMessageService = this.aCV) == null) {
            return false;
        }
        String strLogCollect = null;
        try {
            strLogCollect = bugTrackMessageService.logCollect(com.alipay.b.a.a.a.a.f(str));
        } catch (Throwable unused) {
        }
        if (com.alipay.b.a.a.a.a.a(strLogCollect)) {
            return false;
        }
        return ((Boolean) new JSONObject(strLogCollect).get("success")).booleanValue();
    }
}
