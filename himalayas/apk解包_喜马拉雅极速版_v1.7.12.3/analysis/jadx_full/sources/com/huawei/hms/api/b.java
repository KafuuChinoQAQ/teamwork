package com.huawei.hms.api;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class b implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ HuaweiApiClientImpl f2810a;

    b(HuaweiApiClientImpl huaweiApiClientImpl) {
        this.f2810a = huaweiApiClientImpl;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message == null || message.what != 2) {
            return false;
        }
        com.huawei.hms.support.log.a.d("HuaweiApiClientImpl", "In connect, bind core service time out");
        if (this.f2810a.f.get() == 5) {
            this.f2810a.a(1);
            if (this.f2810a.l != null) {
                this.f2810a.l.onConnectionFailed(new ConnectionResult(6));
            }
        }
        return true;
    }
}
