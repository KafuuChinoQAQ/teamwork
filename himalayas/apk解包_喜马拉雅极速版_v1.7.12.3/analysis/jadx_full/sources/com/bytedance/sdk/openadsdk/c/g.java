package com.bytedance.sdk.openadsdk.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.bytedance.sdk.openadsdk.c.i;
import com.bytedance.sdk.openadsdk.utils.r;
import com.bytedance.sdk.openadsdk.utils.t;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g<T extends i> extends HandlerThread implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f1440a = "AdEventThread";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f1441b = "ttad_bk";
    public final e<T> c;
    public com.bytedance.sdk.openadsdk.core.o<T> d;
    public final List<T> e;
    public long f;
    public boolean g;
    public int h;
    public Handler i;
    public final a j;
    public final b k;

    public interface a {
        boolean a();
    }

    public g(e<T> eVar, com.bytedance.sdk.openadsdk.core.o<T> oVar, b bVar, a aVar) {
        super(f1441b);
        this.k = bVar;
        this.j = aVar;
        this.c = eVar;
        this.d = oVar;
        this.e = Collections.synchronizedList(new LinkedList());
    }

    public g(String str, String str2, e<T> eVar, com.bytedance.sdk.openadsdk.core.o<T> oVar, b bVar, a aVar) {
        super(str);
        f1440a = str2;
        this.k = bVar;
        this.j = aVar;
        this.c = eVar;
        this.d = oVar;
        this.e = Collections.synchronizedList(new LinkedList());
    }

    @Override // android.os.HandlerThread
    protected void onLooperPrepared() {
        this.f = System.currentTimeMillis();
        this.i = new Handler(getLooper(), this);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                a((i) message.obj);
                break;
            case 2:
                d();
                break;
            case 3:
                c();
                break;
            case 4:
                b();
                break;
            case 5:
                a();
                break;
        }
        return true;
    }

    private void a() {
        this.c.a(this.k.d, this.k.e);
        this.g = this.c.b();
        this.h = this.c.c();
        if (this.g) {
            a("onHandleInitEvent serverBusy, retryCount = " + this.h);
            h();
            return;
        }
        b(this.c.a());
        a("onHandleInitEvent cacheData count = " + this.e.size());
        e();
    }

    private void b(List<T> list) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    HashSet hashSet = new HashSet();
                    Iterator<T> it = this.e.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next().b());
                    }
                    for (T t : list) {
                        if (!hashSet.contains(t.b())) {
                            this.e.add(t);
                        }
                    }
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        a("reloadCacheList adEventList is empty======");
    }

    private void b() {
        if (!this.j.a()) {
            a(4, this.k.c);
            a("onHandleServerBusyRetryEvent, no net");
            return;
        }
        List<T> listA = this.c.a();
        if (r.a(listA)) {
            a("onHandleServerBusyRetryEvent, empty list start routine");
            n();
            j();
            return;
        }
        h hVarA = a(listA);
        if (hVarA != null) {
            if (hVarA.f1444a) {
                a("onHandleServerBusyRetryEvent, success");
                g();
                f();
                return;
            }
            if (a(hVarA)) {
                this.h++;
                this.c.a(this.h);
                this.c.a(listA, this.k.d, this.k.e);
                h();
                a("onHandleServerBusyRetryEvent, serverbusy, count = " + this.h);
                return;
            }
            if (b(hVarA)) {
                g();
                f();
            } else {
                i();
                a("onHandleServerBusyRetryEvent, net fail");
            }
        }
    }

    public h a(List<T> list) {
        if (this.d == null) {
            com.bytedance.sdk.openadsdk.core.n.f();
        }
        com.bytedance.sdk.openadsdk.core.o<T> oVar = this.d;
        if (oVar == null) {
            return null;
        }
        return oVar.a(list);
    }

    private void c() {
        if (this.g) {
            return;
        }
        a("onHandleRoutineRetryEvent");
        e();
    }

    private void d() {
        if (this.g) {
            return;
        }
        a("onHandleRoutineUploadEvent");
        e();
    }

    private void a(T t) {
        this.c.a(t);
        if (this.g) {
            return;
        }
        a("onHandleReceivedAdEvent");
        this.e.add(t);
        if (m()) {
            a("onHandleReceivedAdEvent upload");
            e();
        }
    }

    private void e() {
        this.i.removeMessages(3);
        this.i.removeMessages(2);
        if (r.a(this.e)) {
            this.f = System.currentTimeMillis();
            j();
            return;
        }
        if (!this.j.a()) {
            a("doRoutineUpload no net, wait retry");
            i();
            return;
        }
        h hVarA = a(this.e);
        if (hVarA != null) {
            if (hVarA.f1444a) {
                a("doRoutineUpload success");
                g();
                f();
            } else if (a(hVarA)) {
                a("doRoutineUpload serverbusy");
                k();
            } else if (b(hVarA)) {
                g();
                f();
            } else {
                if (this.g) {
                    return;
                }
                i();
                a("doRoutineUpload net fail retry");
            }
        }
    }

    private void f() {
        this.f = System.currentTimeMillis();
        n();
        j();
    }

    private void g() {
        this.c.a(this.e);
        this.e.clear();
    }

    private void h() {
        a(4, l());
    }

    private void i() {
        a(3, this.k.c);
    }

    private void j() {
        a(2, this.k.f1443b);
    }

    private void a(int i, long j) {
        Message messageObtainMessage = this.i.obtainMessage();
        messageObtainMessage.what = i;
        this.i.sendMessageDelayed(messageObtainMessage, j);
    }

    private void k() {
        this.g = true;
        this.c.a(true);
        this.e.clear();
        this.i.removeMessages(3);
        this.i.removeMessages(2);
        h();
    }

    private long l() {
        return ((long) ((this.h % 3) + 1)) * this.k.f;
    }

    private static boolean a(h hVar) {
        return hVar.f1445b == 509;
    }

    private static boolean b(h hVar) {
        return hVar.d;
    }

    private boolean m() {
        return !this.g && (this.e.size() >= this.k.f1442a || System.currentTimeMillis() - this.f >= this.k.f1443b);
    }

    private void n() {
        this.g = false;
        this.c.a(false);
        this.h = 0;
        this.c.a(0);
        this.i.removeMessages(4);
    }

    private void a(String str) {
        t.c(f1440a, str);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f1442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f1443b;
        final long c;
        final int d;
        final long e;
        final long f;

        b(int i, long j, long j2, int i2, long j3, long j4) {
            this.f1442a = i;
            this.f1443b = j;
            this.c = j2;
            this.d = i2;
            this.e = j3;
            this.f = j4;
        }

        public static b a() {
            return new b(1, 120000L, 15000L, 5, 172800000L, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }

        public static b b() {
            return new b(3, 120000L, 15000L, 5, 172800000L, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
    }
}
