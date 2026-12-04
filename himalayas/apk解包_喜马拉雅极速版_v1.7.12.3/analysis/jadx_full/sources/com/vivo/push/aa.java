package com.vivo.push;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public abstract class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Context f4239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4240b = new Object();
    private Handler c;

    public abstract void b(Message message);

    public aa() {
        HandlerThread handlerThread = new HandlerThread(getClass().getSimpleName(), 1);
        handlerThread.start();
        this.c = new a(handlerThread.getLooper());
    }

    public final void a(Context context) {
        this.f4239a = context;
    }

    public final void a(Message message) {
        synchronized (this.f4240b) {
            if (this.c == null) {
                String str = "Dead worker dropping a message: " + message.what;
                com.vivo.push.util.o.e(getClass().getSimpleName(), str + " (Thread " + Thread.currentThread().getId() + ")");
            } else {
                this.c.sendMessage(message);
            }
        }
    }

    class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            aa.this.b(message);
        }
    }
}
