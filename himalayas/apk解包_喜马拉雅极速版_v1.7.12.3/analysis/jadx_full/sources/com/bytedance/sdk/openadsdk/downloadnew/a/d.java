package com.bytedance.sdk.openadsdk.downloadnew.a;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.downloadnew.a.a.e;
import com.bytedance.sdk.openadsdk.downloadnew.a.a.f;
import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.l;
import com.bytedance.sdk.openadsdk.utils.t;
import com.ss.android.downloadlib.g;
import java.io.File;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f2043a;
    private static Context c;
    private static Map<Integer, com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a> d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicBoolean f2044b = new AtomicBoolean(false);
    private static boolean e = true;

    static {
        try {
            f2043a = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
        } catch (Throwable unused) {
        }
    }

    private static Context f() {
        Context context = c;
        return context == null ? n.a() : context;
    }

    public static void a(Context context) {
        if (context == null) {
            context = n.a();
        }
        if (context == null) {
            return;
        }
        c = context.getApplicationContext();
        a();
        if (f2044b.get()) {
            return;
        }
        synchronized (d.class) {
            if (!f2044b.get()) {
                f2044b.set(b(c));
            }
        }
    }

    public static void a() {
        File externalFilesDir;
        String path = null;
        try {
            if (e && !b()) {
                File file = new File(f().getCacheDir(), Environment.DIRECTORY_DOWNLOADS);
                file.mkdirs();
                path = file.getPath();
                if (!TextUtils.isEmpty(path)) {
                    try {
                        Runtime.getRuntime().exec("chmod 777 " + path);
                    } catch (Throwable th) {
                        t.b("LibHolder", "download dir error: ", th);
                    }
                }
            }
            if (TextUtils.isEmpty(path)) {
                if ("mounted".equals(Environment.getExternalStorageState()) && (externalFilesDir = f().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS)) != null) {
                    path = externalFilesDir.getPath();
                }
                if (TextUtils.isEmpty(path)) {
                    File file2 = new File(f().getFilesDir(), Environment.DIRECTORY_DOWNLOADS);
                    file2.mkdirs();
                    path = file2.getPath();
                }
            }
            if (!TextUtils.isEmpty(path)) {
                f2043a = path;
                l.a();
            }
            t.b("LibHolder", "path: " + String.valueOf(f2043a));
        } catch (Throwable unused) {
        }
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT >= 23) {
            return com.bytedance.sdk.openadsdk.core.g.d.a().a(f(), "android.permission.WRITE_EXTERNAL_STORAGE");
        }
        return true;
    }

    public static void c() {
        boolean zD;
        com.bytedance.sdk.openadsdk.core.i.l lVarH = n.h();
        if (lVarH != null && e != (zD = lVarH.D())) {
            e = zD;
            a();
        }
        try {
            com.ss.android.a.a.a aVarCU = d().CU();
            if (aVarCU == null) {
                return;
            }
            aVarCU.a(new e(n.a()));
        } catch (Throwable th) {
            t.c("LibHolder", "sync config error: ", th);
        }
    }

    public static g d() {
        if (!f2044b.get()) {
            b(n.a());
        }
        return g.bp(f());
    }

    public static void e() {
        d().f();
        if (TextUtils.isEmpty(f2043a)) {
            return;
        }
        k.c(new File(f2043a));
    }

    public static void a(int i) {
        Map<Integer, com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a> map = d;
        if (map != null) {
            map.remove(Integer.valueOf(i));
        }
    }

    public static void a(int i, com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a interfaceC0068a) {
        if (interfaceC0068a != null) {
            if (d == null) {
                d = Collections.synchronizedMap(new WeakHashMap());
            }
            d.put(Integer.valueOf(i), interfaceC0068a);
        }
    }

    private static Map<Integer, com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a> g() {
        return d;
    }

    public static boolean a(String str, String str2, com.bytedance.sdk.openadsdk.core.e.k kVar, Object obj) {
        boolean z = false;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || kVar == null) {
            return false;
        }
        Map<Integer, com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a> mapG = g();
        if (mapG != null) {
            for (Map.Entry<Integer, com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a> entry : mapG.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                com.bytedance.sdk.openadsdk.downloadnew.core.a.InterfaceC0068a value = entry.getValue();
                if (value != null) {
                    boolean zA = value.a(iIntValue, kVar, str, str2, obj);
                    if (!z && !zA) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public static boolean a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        List<com.ss.android.socialbase.downloader.f.c> listB = com.ss.android.socialbase.appdownloader.c.Da().b(context);
        if (!listB.isEmpty()) {
            for (com.ss.android.socialbase.downloader.f.c cVar : listB) {
                if (cVar != null && str.equals(cVar.j())) {
                    return true;
                }
            }
        }
        return false;
    }

    private d() {
    }

    private static boolean b(Context context) {
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            packageName = "";
        }
        h();
        com.ss.android.a.a.a aVarCU = g.bp(applicationContext).CU();
        if (aVarCU == null) {
            return false;
        }
        aVarCU.a(new com.bytedance.sdk.openadsdk.downloadnew.a.a.d(applicationContext)).a(new com.bytedance.sdk.openadsdk.downloadnew.a.a.b(applicationContext)).a(new f(applicationContext)).a(new com.bytedance.sdk.openadsdk.downloadnew.a.a.c(applicationContext)).a(new e(applicationContext)).a(new com.bytedance.sdk.openadsdk.downloadnew.a.a.a(applicationContext)).a(new com.ss.android.a.a.c.a.C0123a().dc("143").db("open_news").dd("2.8.0.2").de(String.valueOf(2802)).Cl()).cY(packageName + ".TTFileProvider");
        com.ss.android.socialbase.appdownloader.c.Da().a(true);
        c(applicationContext);
        g.bp(applicationContext).CV().a(1);
        return true;
    }

    private static void h() {
        boolean zE;
        int iF = 5;
        int iG = 2;
        try {
            com.bytedance.sdk.openadsdk.core.i.l lVarH = n.h();
            if (lVarH != null) {
                zE = lVarH.E();
                try {
                    iF = lVarH.F();
                    iG = lVarH.G();
                } catch (Throwable unused) {
                }
            } else {
                zE = false;
            }
        } catch (Throwable unused2) {
            zE = false;
        }
        int i = zE ? iG : 0;
        int i2 = iF * 60000;
        com.ss.android.socialbase.appdownloader.c.Da().b(i);
        com.ss.android.socialbase.appdownloader.c.Da().a(i);
        long j = i2;
        com.ss.android.socialbase.appdownloader.c.Da().a(j);
        com.ss.android.socialbase.appdownloader.c.Da().b(j);
        t.b("LibHolder", "count=" + i + ", time=" + i2);
    }

    private static void c(Context context) {
        com.ss.android.socialbase.downloader.downloader.g gVar = new com.ss.android.socialbase.downloader.downloader.g(context);
        gVar.b(new com.bytedance.sdk.openadsdk.downloadnew.a.a.g(context));
        com.ss.android.socialbase.downloader.downloader.f.a(gVar);
    }
}
