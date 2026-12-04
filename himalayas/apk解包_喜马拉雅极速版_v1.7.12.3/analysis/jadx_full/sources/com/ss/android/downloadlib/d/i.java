package com.ss.android.downloadlib.d;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class i extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    WeakReference<a> f3204a;

    public interface a {
        void a(Message message);
    }

    public i(Looper looper, a aVar) {
        super(looper);
        this.f3204a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = this.f3204a.get();
        if (aVar == null || message == null) {
            return;
        }
        aVar.a(message);
    }
}
