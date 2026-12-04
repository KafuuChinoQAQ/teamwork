package com.bytedance.sdk.a.e;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class j extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<a> f1306a;

    public interface a {
        void a(Message message);
    }

    public j(Looper looper, a aVar) {
        super(looper);
        this.f1306a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = this.f1306a.get();
        if (aVar == null || message == null) {
            return;
        }
        aVar.a(message);
    }
}
