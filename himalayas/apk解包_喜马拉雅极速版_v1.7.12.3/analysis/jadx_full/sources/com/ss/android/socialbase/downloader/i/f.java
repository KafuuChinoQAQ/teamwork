package com.ss.android.socialbase.downloader.i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<a> f3310a;

    public interface a {
        void a(Message message);
    }

    public f(Looper looper, a aVar) {
        super(looper);
        this.f3310a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = this.f3310a.get();
        if (aVar == null || message == null) {
            return;
        }
        aVar.a(message);
    }
}
