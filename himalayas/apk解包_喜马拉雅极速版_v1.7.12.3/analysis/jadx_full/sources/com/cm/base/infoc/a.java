package com.cm.base.infoc;

import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.cm.base.infoc.base.c;
import com.cm.base.infoc.base.e;
import com.cm.base.infoc.c.b;
import com.cm.base.infoc.e.h;
import com.cm.base.infoc.e.l;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f2495a = "sdk_onResume";
    private static b aKt = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f2496b = "sdk_onPause";
    private static String c = null;
    private static String d = "3.0.1_s";
    private static int e = 7;
    private static int f = 30;
    private static boolean i;
    private static com.cm.base.infoc.c.a aKs = com.cm.base.infoc.c.a.All;
    private static boolean j = true;

    public static String a() {
        return d;
    }

    public static void a(boolean z) {
        h.f2525a = z;
    }

    public static void a(Application application, String str, ContentValues contentValues, int i2, b bVar) {
        if (bVar == null) {
            j = false;
        } else {
            aKt = bVar;
        }
        com.cm.base.infoc.base.b bVarWZ = com.cm.base.infoc.base.b.wZ();
        bVarWZ.c = str;
        bVarWZ.aKK = contentValues;
        bVarWZ.f2503b = i2;
        bVarWZ.f2502a = true;
        c cVarXa = c.xa();
        cVarXa.f2504a = application.getBaseContext();
        l.a(application.getBaseContext());
        if (cVarXa.f2504a != null && cVarXa.d == null && cVarXa.f2505b) {
            cVarXa.d = new Handler(cVarXa.f2504a.getMainLooper());
            try {
                h.a("initAutoPoster");
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                cVarXa.f2504a.registerReceiver(cVarXa.aKS, intentFilter);
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.LOCALE_CHANGED");
                cVarXa.f2504a.registerReceiver(cVarXa.aKS, intentFilter2);
                IntentFilter intentFilter3 = new IntentFilter();
                intentFilter3.addAction("com.cm.base.infoc.kinfoc.ActivityTimer");
                cVarXa.f2504a.registerReceiver(cVarXa.aKS, intentFilter3);
                Intent intent = new Intent();
                intent.setAction("com.cm.base.infoc.kinfoc.ActivityTimer");
                PendingIntent broadcast = PendingIntent.getBroadcast(cVarXa.f2504a, 0, intent, 0);
                AlarmManager alarmManager = (AlarmManager) cVarXa.f2504a.getSystemService("alarm");
                if (alarmManager != null) {
                    alarmManager.setRepeating(1, 12000 + System.currentTimeMillis(), 3600000L, broadcast);
                }
                cVarXa.b();
            } catch (Exception e2) {
                h.a(e2);
            }
        }
        application.registerActivityLifecycleCallbacks(new e());
    }

    public static void a(String str, ContentValues contentValues, boolean z) {
        c cVarXa = c.xa();
        if (cVarXa.aKQ == com.cm.base.infoc.c.c.CLOSED) {
            h.a("上报被关闭");
            return;
        }
        h.a("上报数据：tableName:".concat(String.valueOf(str)));
        com.cm.base.infoc.c.e eVar = new com.cm.base.infoc.c.e();
        if (z) {
            eVar.f2513a = 4;
        } else {
            eVar.f2513a = 1;
        }
        eVar.aLj = contentValues;
        eVar.c = str;
        cVarXa.a(eVar);
    }

    @Deprecated
    public static void c(String str, String str2, boolean z) {
        a(str, com.cm.base.infoc.e.c.bf(str2), z);
    }

    public static String b() {
        return c;
    }

    public static void a(String str) {
        c = str;
    }

    public static com.cm.base.infoc.c.a wS() {
        return aKs;
    }

    public static int d() {
        return e;
    }

    public static int e() {
        return f;
    }

    public static com.cm.base.infoc.c.c wT() {
        return c.xa().aKQ;
    }

    public static b wU() {
        return aKt;
    }

    public static boolean h() {
        return j;
    }

    public static boolean i() {
        return i;
    }

    public static void a(InputStream inputStream) {
        c.xa().aKR = inputStream;
    }
}
