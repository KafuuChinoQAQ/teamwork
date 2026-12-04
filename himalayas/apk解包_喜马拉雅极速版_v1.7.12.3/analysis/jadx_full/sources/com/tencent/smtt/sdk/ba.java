package com.tencent.smtt.sdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class ba extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TbsLogReport f3747a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ba(TbsLogReport tbsLogReport, Looper looper) {
        super(looper);
        this.f3747a = tbsLogReport;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 600) {
            if (message.what == 601) {
                this.f3747a.b();
            }
        } else if (message.obj instanceof TbsLogReport.TbsLogInfo) {
            try {
                TbsLogReport.TbsLogInfo tbsLogInfo = (TbsLogReport.TbsLogInfo) message.obj;
                this.f3747a.a(message.arg1, tbsLogInfo);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
