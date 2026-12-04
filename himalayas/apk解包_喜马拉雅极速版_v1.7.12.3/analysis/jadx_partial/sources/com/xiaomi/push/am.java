package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class am extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ al f4501a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    am(al alVar, Looper looper) {
        super(looper);
        this.f4501a = alVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        al.b bVar = (al.b) message.obj;
        if (message.what == 0) {
            bVar.a();
        } else if (message.what == 1) {
            bVar.mo192c();
        }
        super.handleMessage(message);
    }
}
