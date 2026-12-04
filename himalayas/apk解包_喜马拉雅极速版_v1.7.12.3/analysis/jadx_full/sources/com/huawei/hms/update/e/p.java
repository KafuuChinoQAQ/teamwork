package com.huawei.hms.update.e;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class p extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f2939a;

    p(o oVar) {
        this.f2939a = oVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Bundle bundle = (Bundle) message.obj;
        switch (message.what) {
            case 101:
                this.f2939a.a(bundle);
                break;
            case 102:
                this.f2939a.b(bundle);
                break;
            case 103:
                this.f2939a.c(bundle);
                break;
        }
    }
}
