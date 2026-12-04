package com.alipay.sdk.widget;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class d extends Handler {
    final /* synthetic */ a aCC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d(a aVar, Looper looper) {
        super(looper);
        this.aCC = aVar;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        this.aCC.c();
    }
}
