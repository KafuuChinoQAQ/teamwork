package com.tencent.smtt.sdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
class bf extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TbsReaderPredownload f3753a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bf(TbsReaderPredownload tbsReaderPredownload, Looper looper) {
        super(looper);
        this.f3753a = tbsReaderPredownload;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 3 || this.f3753a.c.isEmpty() || this.f3753a.d) {
            return;
        }
        String strRemoveFirst = this.f3753a.c.removeFirst();
        TbsReaderPredownload tbsReaderPredownload = this.f3753a;
        tbsReaderPredownload.j = strRemoveFirst;
        if (tbsReaderPredownload.a(strRemoveFirst)) {
            return;
        }
        this.f3753a.a(-1);
    }
}
