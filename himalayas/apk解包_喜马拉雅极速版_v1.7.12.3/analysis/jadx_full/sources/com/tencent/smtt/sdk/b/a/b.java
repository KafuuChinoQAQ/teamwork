package com.tencent.smtt.sdk.b.a;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a f3736a;

    b(a aVar) {
        this.f3736a = aVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        this.f3736a.b();
    }
}
