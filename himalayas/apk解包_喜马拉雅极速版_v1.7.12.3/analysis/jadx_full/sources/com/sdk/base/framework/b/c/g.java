package com.sdk.base.framework.b.c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
final class g extends Handler {
    private g() {
        super(Looper.getMainLooper());
    }

    /* synthetic */ g(byte b2) {
        this();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        f fVar = (f) message.obj;
        switch (message.what) {
            case 1:
                c cVar = fVar.f2993a;
                Object obj = fVar.f2994b[0];
                cVar.f.get();
                break;
            case 2:
                fVar.f2993a.a((Object[]) fVar.f2994b);
                break;
        }
    }
}
