package com.sdk.mobile.handler.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.sdk.base.api.CallBack;
import com.sdk.base.framework.b.k;
import com.sdk.base.framework.bean.DataInfo;
import com.sdk.base.framework.d.f;
import com.sdk.base.framework.g.h.g;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f3086a = "com.sdk.mobile.handler.a.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f3087b = Boolean.valueOf(f.f3030b);
    private a<T>.d c;
    private Context d;
    private com.sdk.base.framework.b.f e;
    private int f;
    private CallBack<T> g;

    public final class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f3092a = new Handler(Looper.getMainLooper());

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3093b;

        d(long j) {
            this.f3093b = j;
        }

        public final void a() {
            this.f3092a.postDelayed(this, this.f3093b);
        }

        public final void b() {
            this.f3092a.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (a.this.e != null) {
                com.sdk.base.framework.b.a.c.c(a.f3086a, "超时，已取消请求", a.f3087b);
                a.this.e.a();
            }
            a.this.a(1, "超时", 101005, null, com.sdk.base.framework.g.g.b.b().a());
        }
    }

    public a(Context context, int i, CallBack<T> callBack) {
        this.d = context;
        this.g = callBack;
        i = i <= 0 ? 30 : i;
        this.f = i;
        this.c = new d(i * 1000);
        this.c.a();
        com.sdk.base.framework.g.g.b.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, String str) {
        String strA = com.sdk.base.framework.g.g.b.b().a();
        if (com.sdk.base.framework.b.a.c.a(strA).booleanValue()) {
            strA = com.sdk.base.framework.g.j.a.a(20);
        }
        a<T>.d dVar = this.c;
        if (dVar != null) {
            dVar.b();
        }
        CallBack<T> callBack = this.g;
        if (callBack != null) {
            callBack.onFailed(i, i2, str, strA);
            this.g = null;
        }
        com.sdk.base.framework.g.l.a.a(this.d, i2, str, strA, this.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, String str, int i2, T t, String str2) {
        if (com.sdk.base.framework.b.a.c.a(str2).booleanValue()) {
            str2 = com.sdk.base.framework.g.j.a.a(20);
        }
        a<T>.d dVar = this.c;
        if (dVar != null) {
            dVar.b();
        }
        CallBack<T> callBack = this.g;
        if (callBack != null) {
            callBack.onSuccess(i, str, i2, t, str2);
            this.g = null;
        }
        com.sdk.base.framework.g.l.a.a(this.d, i2, str, str2, this.f);
    }

    public final void a(int i) {
        String strB = com.sdk.base.framework.b.a.a.b(this.d, i, g.c.a());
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
            this.e = aVar.a(aVar.f3034b, "/dro/netm/v1.0/gctcbs", dataInfo, aVar.a(), 0, k.f3013b);
        }
    }

    public final void a(String str, String str2) {
        com.sdk.base.framework.b.a.a.b(this.d);
        new com.sdk.mobile.a.a();
        com.sdk.mobile.b.a aVar = new com.sdk.mobile.b.a(this.d, new c(this, str2));
        DataInfo dataInfo = new DataInfo();
        dataInfo.putData("accessCode", str);
        dataInfo.putData("mobile", str2);
        this.e = aVar.a(aVar.f3034b, "/dro/netm/v1.0/gmctc", dataInfo, aVar.a(), 0, k.f3013b);
    }
}
