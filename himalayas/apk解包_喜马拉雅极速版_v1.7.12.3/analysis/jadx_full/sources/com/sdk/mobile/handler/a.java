package com.sdk.mobile.handler;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.sdk.base.api.CallBack;
import com.sdk.base.framework.b.k;
import com.sdk.base.framework.bean.DataInfo;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3084a = "com.sdk.mobile.handler.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f3085b = Boolean.valueOf(com.sdk.base.framework.d.f.f3030b);
    private CallBack<T> c;
    private Context d;
    private a<T>.e e;
    private com.sdk.base.framework.b.f f;
    private int g;

    public final class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f3103a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3104b;

        e(long j) {
            this.f3104b = j;
        }

        public final void a() {
            this.f3103a.postDelayed(this, this.f3104b);
        }

        public final void b() {
            this.f3103a.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (a.this.f != null) {
                com.sdk.base.framework.b.a.c.c(a.f3084a, "超时，已取消请求", a.f3085b);
                a.this.f.a();
            }
            a.this.a(1, "超时", 101005, null, com.sdk.base.framework.g.g.b.b().a());
        }
    }

    public a(Context context, int i, CallBack<T> callBack) {
        this.c = callBack;
        this.d = context;
        i = i <= 0 ? 30 : i;
        this.g = i;
        this.e = new e(i * 1000);
        this.e.a();
        com.sdk.base.framework.g.g.b.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, String str) {
        String strA = com.sdk.base.framework.g.g.b.b().a();
        if (com.sdk.base.framework.b.a.c.a(strA).booleanValue()) {
            strA = com.sdk.base.framework.g.j.a.a(20);
        }
        a<T>.e eVar = this.e;
        if (eVar != null) {
            eVar.b();
        }
        CallBack<T> callBack = this.c;
        if (callBack != null) {
            callBack.onFailed(i, i2, str, strA);
            this.c = null;
        }
        com.sdk.base.framework.g.l.a.a(this.d, i2, str, strA, this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, int i2, T t, String str2) {
        if (com.sdk.base.framework.b.a.c.a(str2).booleanValue()) {
            str2 = com.sdk.base.framework.g.j.a.a(20);
        }
        a<T>.e eVar = this.e;
        if (eVar != null) {
            eVar.b();
        }
        CallBack<T> callBack = this.c;
        if (callBack != null) {
            callBack.onSuccess(i, str, i2, t, str2);
            this.c = null;
        }
        com.sdk.base.framework.g.l.a.a(this.d, i2, str, str2, this.g);
    }

    public final void a(int i) {
        String strB = com.sdk.base.framework.b.a.a.b(this.d, i, com.sdk.base.framework.g.h.g.f3060b.a());
        if (com.sdk.base.framework.b.a.c.b(strB).booleanValue()) {
            a(0, "成功", 100, com.sdk.base.framework.b.a.a.a(strB), com.sdk.base.framework.b.a.a.b(strB));
        } else {
            if (!com.sdk.base.framework.g.j.b.a(this.d)) {
                a(1, 201001, "操作频繁请,稍后再试");
                return;
            }
            new com.sdk.mobile.a.a();
            com.sdk.mobile.b.a aVar = new com.sdk.mobile.b.a(this.d, new b(this, i));
            DataInfo dataInfo = new DataInfo();
            dataInfo.putData("serviceType", Integer.valueOf(i));
            dataInfo.putData("privateIp", com.sdk.base.framework.g.a.a.a());
            dataInfo.putData("newVersion", "1");
            this.f = aVar.a(aVar.f3034b, "/dro/netm/v1.0/qc", dataInfo, aVar.a(), 0, k.f3013b);
        }
    }

    public final void a(String str) {
        com.sdk.base.framework.b.a.a.a(this.d);
        new com.sdk.mobile.a.a();
        this.f = com.sdk.mobile.a.a.a(this.d, str, null, new d(this));
    }

    public final void a(String str, String str2) {
        com.sdk.base.framework.b.a.a.b(this.d);
        new com.sdk.mobile.a.a();
        this.f = com.sdk.mobile.a.a.a(this.d, str, str2, new c(this));
    }
}
