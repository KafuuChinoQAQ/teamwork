package com.tencent.smtt.sdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class al extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ak f3716a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    al(ak akVar, Looper looper) {
        super(looper);
        this.f3716a = akVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) throws Throwable {
        if (message.what == 150) {
            this.f3716a.m();
        }
    }
}
