package com.bytedance.sdk.openadsdk.c;

import android.os.Handler;
import android.os.Message;
import com.bytedance.sdk.openadsdk.c.i;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class b<T extends i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g<T> f1433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f1434b;
    private AtomicBoolean c;

    public b(e<T> eVar, com.bytedance.sdk.openadsdk.core.o<T> oVar, g.b bVar, g.a aVar) {
        this.f1433a = new g<>(eVar, oVar, bVar, aVar);
        this.c = new AtomicBoolean(false);
    }

    public b(e<T> eVar, com.bytedance.sdk.openadsdk.core.o<T> oVar, g.b bVar, g.a aVar, g<T> gVar) {
        this.f1433a = gVar;
        this.c = new AtomicBoolean(false);
    }

    b() {
    }

    public synchronized void a() {
        if ((this.c == null || !this.c.get()) && this.f1433a.getLooper() == null) {
            if (this.c != null && !this.c.get()) {
                this.f1433a.start();
                this.f1434b = new Handler(this.f1433a.getLooper(), this.f1433a);
                Message messageObtainMessage = this.f1434b.obtainMessage();
                messageObtainMessage.what = 5;
                this.f1434b.sendMessage(messageObtainMessage);
                this.c.set(true);
            }
        }
    }

    public void b() {
        this.c.set(false);
        this.f1433a.quit();
        this.f1434b.removeCallbacksAndMessages(null);
    }

    public void a(T t) {
        if (this.c.get()) {
            Message messageObtainMessage = this.f1434b.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = t;
            this.f1434b.sendMessage(messageObtainMessage);
        }
    }

    public static a c() {
        return a.e();
    }

    public static C0053b d() {
        return C0053b.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static class a extends b<com.bytedance.sdk.openadsdk.c.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static volatile a f1435a;

        @Override // com.bytedance.sdk.openadsdk.c.b
        public void a(com.bytedance.sdk.openadsdk.c.a aVar) {
        }

        @Override // com.bytedance.sdk.openadsdk.c.b
        public void b() {
        }

        public static a e() {
            if (f1435a == null) {
                synchronized (a.class) {
                    if (f1435a == null) {
                        f1435a = new a();
                    }
                }
            }
            return f1435a;
        }

        a() {
        }

        @Override // com.bytedance.sdk.openadsdk.c.b
        public synchronized void a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.c.b$b, reason: collision with other inner class name */
    public static class C0053b extends b<com.bytedance.sdk.openadsdk.f.b.c.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static volatile C0053b f1436a;

        @Override // com.bytedance.sdk.openadsdk.c.b
        public void a(com.bytedance.sdk.openadsdk.f.b.c.a aVar) {
        }

        @Override // com.bytedance.sdk.openadsdk.c.b
        public void b() {
        }

        public static C0053b e() {
            if (f1436a == null) {
                synchronized (C0053b.class) {
                    if (f1436a == null) {
                        f1436a = new C0053b();
                    }
                }
            }
            return f1436a;
        }

        C0053b() {
        }

        @Override // com.bytedance.sdk.openadsdk.c.b
        public synchronized void a() {
        }
    }
}
