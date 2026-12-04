package com.xiaomi.push;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import com.xiaomi.push.service.XMJobService;

/* JADX INFO: loaded from: classes.dex */
public final class ew {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f347a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String f348a = XMJobService.class.getCanonicalName();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f4642a = 0;

    interface a {
        /* JADX INFO: renamed from: a */
        void mo287a();

        void a(boolean z);

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        boolean mo286a();
    }

    public static synchronized void a() {
        if (f347a == null) {
            return;
        }
        f347a.mo287a();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065 A[Catch: Exception -> 0x007e, PHI: r4
      0x0065: PHI (r4v6 boolean) = (r4v5 boolean), (r4v8 boolean) binds: [B:13:0x003c, B:21:0x0062] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {Exception -> 0x007e, blocks: (B:12:0x0032, B:14:0x003e, B:23:0x0065, B:25:0x006f), top: B:43:0x0032 }] */
    public static void a(Context context) {
        boolean z;
        ex exVar;
        Context applicationContext = context.getApplicationContext();
        if ("com.xiaomi.xmsf".equals(applicationContext.getPackageName())) {
            exVar = new ex(applicationContext);
        } else {
            try {
                PackageInfo packageInfo = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 4);
                if (packageInfo.services != null) {
                    z = false;
                    for (ServiceInfo serviceInfo : packageInfo.services) {
                        try {
                            if (!"android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                                if (!f348a.equals(serviceInfo.name) && "android.permission.BIND_JOB_SERVICE".equals(serviceInfo.permission)) {
                                    z = true;
                                    break;
                                }
                            } else {
                                if (f348a.equals(serviceInfo.name)) {
                                    z = true;
                                } else {
                                    try {
                                        if (f348a.equals(Class.forName(serviceInfo.name).getSuperclass().getCanonicalName())) {
                                            z = true;
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                                if (z) {
                                    break;
                                }
                                if (!f348a.equals(serviceInfo.name)) {
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            com.xiaomi.channel.commonutils.logger.b.m17a("check service err : " + e.getMessage());
                        }
                    }
                } else {
                    z = false;
                }
            } catch (Exception e2) {
                e = e2;
                z = false;
            }
            if (!z && t.m592a(applicationContext)) {
                throw new RuntimeException("Should export service: " + f348a + " with permission android.permission.BIND_JOB_SERVICE in AndroidManifest.xml file");
            }
            int i = Build.VERSION.SDK_INT;
            exVar = new ex(applicationContext);
        }
        f347a = exVar;
    }

    public static synchronized void a(Context context, int i) {
        int i2 = f4642a;
        if (!"com.xiaomi.xmsf".equals(context.getPackageName())) {
            if (i == 2) {
                f4642a = 2;
            } else {
                f4642a = 0;
            }
        }
        if (i2 != f4642a && f4642a == 2) {
            a();
            f347a = new ez(context);
        }
    }

    public static synchronized void a(boolean z) {
        if (f347a == null) {
            com.xiaomi.channel.commonutils.logger.b.m17a("timer is not initialized");
        } else {
            f347a.a(z);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized boolean m285a() {
        if (f347a == null) {
            return false;
        }
        return f347a.mo286a();
    }
}
