package com.bytedance.sdk.openadsdk.core.c;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.i.l;
import com.bytedance.sdk.openadsdk.core.n;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f1633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f1634b;
    private static volatile long c;
    private Handler e;
    private final Queue<C0059a> d = new LinkedList();
    private final l f = n.h();

    private a() {
    }

    public static a a() {
        if (f1633a == null) {
            synchronized (a.class) {
                if (f1633a == null) {
                    f1633a = new a();
                }
            }
        }
        return f1633a;
    }

    private synchronized boolean b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iJ = this.f.j();
        long jI = this.f.i();
        if (this.d.size() > 0 && this.d.size() >= iJ) {
            long jAbs = Math.abs(jCurrentTimeMillis - this.d.peek().f1636a);
            if (jAbs <= jI) {
                b(jI - jAbs);
                return true;
            }
            this.d.poll();
            this.d.offer(new C0059a(jCurrentTimeMillis, str));
        } else {
            this.d.offer(new C0059a(jCurrentTimeMillis, str));
        }
        return false;
    }

    public synchronized boolean a(String str) {
        if (b(str)) {
            a(true);
            a(c);
        } else {
            a(false);
        }
        return f1634b;
    }

    private synchronized void a(long j) {
        if (this.e == null) {
            this.e = new Handler(Looper.getMainLooper());
        }
        this.e.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.c.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.a(false);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z) {
        f1634b = z;
    }

    public synchronized boolean b() {
        return f1634b;
    }

    private synchronized void b(long j) {
        c = j;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized String c() {
        String str;
        HashMap map = new HashMap();
        for (C0059a c0059a : this.d) {
            if (map.containsKey(c0059a.f1637b)) {
                map.put(c0059a.f1637b, Integer.valueOf(((Integer) map.get(c0059a.f1637b)).intValue() + 1));
            } else {
                map.put(c0059a.f1637b, 1);
            }
        }
        int i = Integer.MIN_VALUE;
        str = "";
        for (String str2 : map.keySet()) {
            int iIntValue = ((Integer) map.get(str2)).intValue();
            if (i < iIntValue) {
                str = str2;
                i = iIntValue;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.c.a$a, reason: collision with other inner class name */
    private static class C0059a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f1636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f1637b;

        private C0059a(long j, String str) {
            this.f1636a = j;
            this.f1637b = str;
        }
    }
}
