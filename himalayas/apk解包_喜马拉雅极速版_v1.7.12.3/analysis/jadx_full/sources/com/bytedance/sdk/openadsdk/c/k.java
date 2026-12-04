package com.bytedance.sdk.openadsdk.c;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile k f1449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f1450b;
    private final Handler c;
    private final Executor d = Executors.newCachedThreadPool();
    private b e = b.a();
    private Map<String, Object> f;

    public static k a() {
        if (f1449a == null) {
            synchronized (k.class) {
                if (f1449a == null) {
                    f1449a = new k();
                }
            }
        }
        return f1449a;
    }

    private k() {
        if (this.f1450b == null) {
            this.f1450b = new HandlerThread("OpenAppSuccEvent_HandlerThread", 10);
            this.f1450b.start();
        }
        this.c = new Handler(this.f1450b.getLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.c.k.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 100) {
                    return true;
                }
                a aVar = null;
                if (message.obj != null && (message.obj instanceof a)) {
                    aVar = (a) message.obj;
                }
                if (aVar == null) {
                    return true;
                }
                k.this.b(aVar);
                return true;
            }
        });
    }

    public void a(com.bytedance.sdk.openadsdk.core.e.k kVar, String str) {
        Message messageObtainMessage = this.c.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = a.a(kVar, str, this.f);
        messageObtainMessage.sendToTarget();
    }

    private void a(a aVar) {
        if (aVar == null) {
            return;
        }
        aVar.b();
        if (aVar.a() * this.e.f1454a > this.e.f1455b) {
            c(aVar.a(false));
            return;
        }
        Message messageObtainMessage = this.c.obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.obj = aVar;
        this.c.sendMessageDelayed(messageObtainMessage, this.e.f1454a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(a aVar) {
        if (aVar == null) {
            return;
        }
        Context contextA = com.bytedance.sdk.openadsdk.core.n.a();
        if (ah.d(contextA, contextA.getPackageName())) {
            a(aVar);
        } else {
            c(aVar.a(true));
        }
    }

    private void c(a aVar) {
        if (aVar == null) {
            return;
        }
        this.d.execute(aVar);
    }

    private static class a implements Serializable, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f1452a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicBoolean f1453b = new AtomicBoolean(false);
        public com.bytedance.sdk.openadsdk.core.e.k c;
        public String d;
        public Map<String, Object> e;

        public static a a(com.bytedance.sdk.openadsdk.core.e.k kVar, String str, Map<String, Object> map) {
            return new a(kVar, str, map);
        }

        public a() {
        }

        public a(com.bytedance.sdk.openadsdk.core.e.k kVar, String str, Map<String, Object> map) {
            this.c = kVar;
            this.d = str;
            this.e = map;
        }

        public a a(boolean z) {
            this.f1453b.set(z);
            return this;
        }

        public int a() {
            return this.f1452a.get();
        }

        public void b() {
            this.f1452a.incrementAndGet();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c == null || TextUtils.isEmpty(this.d)) {
                t.a("materialMeta or eventTag is null, pls check");
            } else {
                d.p(com.bytedance.sdk.openadsdk.core.n.a(), this.c, this.d, this.f1453b.get() ? "dpl_success" : "dpl_failed", this.e);
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1454a = 500;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1455b = 5000;

        public static b a() {
            return new b();
        }
    }
}
