package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public class ha {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f4722a = fb.PING_RTT.a();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static Hashtable<Integer, Long> f4723a = new Hashtable<>();
    }

    public static void a() {
        a(0, f4722a);
    }

    public static void a(int i) {
        fc fcVarM352a = gy.m350a().m352a();
        fcVarM352a.a(fb.CHANNEL_STATS_COUNTER.a());
        fcVarM352a.c(i);
        gy.m350a().a(fcVarM352a);
    }

    public static synchronized void a(int i, int i2) {
        try {
            if (i2 < 16777215) {
                a.f4723a.put(Integer.valueOf((i << 24) | i2), Long.valueOf(System.currentTimeMillis()));
            } else {
                com.xiaomi.channel.commonutils.logger.b.d("stats key should less than 16777215");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void a(int i, int i2, int i3, String str, int i4) {
        fc fcVarM352a = gy.m350a().m352a();
        fcVarM352a.a((byte) i);
        fcVarM352a.a(i2);
        fcVarM352a.b(i3);
        fcVarM352a.b(str);
        fcVarM352a.c(i4);
        gy.m350a().a(fcVarM352a);
    }

    public static synchronized void a(int i, int i2, String str, int i3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i4 = (i << 24) | i2;
        if (a.f4723a.containsKey(Integer.valueOf(i4))) {
            fc fcVarM352a = gy.m350a().m352a();
            fcVarM352a.a(i2);
            fcVarM352a.b((int) (jCurrentTimeMillis - a.f4723a.get(Integer.valueOf(i4)).longValue()));
            fcVarM352a.b(str);
            if (i3 > -1) {
                fcVarM352a.c(i3);
            }
            gy.m350a().a(fcVarM352a);
            a.f4723a.remove(Integer.valueOf(i2));
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("stats key not found");
        }
    }

    public static void a(XMPushService xMPushService, com.xiaomi.push.service.al.b bVar) {
        new gt(xMPushService, bVar).a();
    }

    public static void a(String str, int i, Exception exc) {
        fc fcVarM352a = gy.m350a().m352a();
        if (i > 0) {
            fcVarM352a.a(fb.GSLB_REQUEST_SUCCESS.a());
            fcVarM352a.b(str);
            fcVarM352a.b(i);
            gy.m350a().a(fcVarM352a);
            return;
        }
        try {
            gw.a aVarA = gw.a(exc);
            fcVarM352a.a(aVarA.f4715a.a());
            fcVarM352a.c(aVarA.f457a);
            fcVarM352a.b(str);
            gy.m350a().a(fcVarM352a);
        } catch (NullPointerException unused) {
        }
    }

    public static void a(String str, Exception exc) {
        try {
            gw.a aVarB = gw.b(exc);
            fc fcVarM352a = gy.m350a().m352a();
            fcVarM352a.a(aVarB.f4715a.a());
            fcVarM352a.c(aVarB.f457a);
            fcVarM352a.b(str);
            gy.m350a().a(fcVarM352a);
        } catch (NullPointerException unused) {
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static byte[] m356a() {
        fd fdVarM353a = gy.m350a().m353a();
        if (fdVarM353a != null) {
            return iq.a(fdVarM353a);
        }
        return null;
    }

    public static void b() {
        a(0, f4722a, null, -1);
    }

    public static void b(String str, Exception exc) {
        try {
            gw.a aVarD = gw.d(exc);
            fc fcVarM352a = gy.m350a().m352a();
            fcVarM352a.a(aVarD.f4715a.a());
            fcVarM352a.c(aVarD.f457a);
            fcVarM352a.b(str);
            gy.m350a().a(fcVarM352a);
        } catch (NullPointerException unused) {
        }
    }
}
