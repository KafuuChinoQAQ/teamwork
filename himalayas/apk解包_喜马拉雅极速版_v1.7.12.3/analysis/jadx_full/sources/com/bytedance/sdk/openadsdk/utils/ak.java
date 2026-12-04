package com.bytedance.sdk.openadsdk.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class ak extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<a> f2309a;

    public interface a {
        void a(Message message);
    }

    public ak(a aVar) {
        this.f2309a = new WeakReference<>(aVar);
    }

    public ak(Looper looper, a aVar) {
        super(looper);
        this.f2309a = new WeakReference<>(aVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        a aVar = this.f2309a.get();
        if (aVar == null || message == null) {
            return;
        }
        aVar.a(message);
    }
}
