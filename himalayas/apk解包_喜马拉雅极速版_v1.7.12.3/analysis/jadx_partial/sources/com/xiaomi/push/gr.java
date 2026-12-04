package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class gr {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static al f443a = new al(true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f4708a = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static long f442a = System.currentTimeMillis();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Object f445a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static List<a> f447a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f446a = "";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static com.xiaomi.push.providers.a f444a = null;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4709a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public long f448a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4710b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public long f450b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public String f451b;

        public a(String str, long j, int i, int i2, String str2, long j2) {
            this.f449a = "";
            this.f448a = 0L;
            this.f4709a = -1;
            this.f4710b = -1;
            this.f451b = "";
            this.f450b = 0L;
            this.f449a = str;
            this.f448a = j;
            this.f4709a = i;
            this.f4710b = i2;
            this.f451b = str2;
            this.f450b = j2;
        }

        public boolean a(a aVar) {
            return TextUtils.equals(aVar.f449a, this.f449a) && TextUtils.equals(aVar.f451b, this.f451b) && aVar.f4709a == this.f4709a && aVar.f4710b == this.f4710b && Math.abs(aVar.f448a - this.f448a) <= 5000;
        }
    }

    public static int a(Context context) {
        if (f4708a == -1) {
            f4708a = b(context);
        }
        return f4708a;
    }

    public static int a(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    private static long a(int i, long j, boolean z, long j2, boolean z2) {
        if (z && z2) {
            long j3 = f442a;
            f442a = j2;
            if (j2 - j3 > com.umeng.commonsdk.proguard.c.d && j > ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) {
                return j * 2;
            }
        }
        return (j * ((long) (i == 0 ? 13 : 11))) / 10;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static com.xiaomi.push.providers.a m343a(Context context) {
        com.xiaomi.push.providers.a aVar = f444a;
        if (aVar != null) {
            return aVar;
        }
        f444a = new com.xiaomi.push.providers.a(context);
        return f444a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static synchronized String m344a(Context context) {
        if (TextUtils.isEmpty(f446a)) {
            return "";
        }
        return f446a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m346a(Context context) {
        f4708a = b(context);
    }

    private static void a(Context context, String str, long j, boolean z, long j2) {
        int iA;
        boolean zIsEmpty;
        if (context == null || TextUtils.isEmpty(str) || !"com.xiaomi.xmsf".equals(context.getPackageName()) || "com.xiaomi.xmsf".equals(str) || -1 == (iA = a(context))) {
            return;
        }
        synchronized (f445a) {
            zIsEmpty = f447a.isEmpty();
            a(new a(str, j2, iA, z ? 1 : 0, iA == 0 ? m344a(context) : "", j));
        }
        if (zIsEmpty) {
            f443a.a(new gs(context), 5000L);
        }
    }

    public static void a(Context context, String str, long j, boolean z, boolean z2, long j2) {
        a(context, str, a(a(context), j, z, j2, z2), z, j2);
    }

    private static void a(a aVar) {
        for (a aVar2 : f447a) {
            if (aVar2.a(aVar)) {
                aVar2.f450b += aVar.f450b;
                return;
            }
        }
        f447a.add(aVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized void m347a(String str) {
        if (!l.d() && !TextUtils.isEmpty(str)) {
            f446a = str;
        }
    }

    private static int b(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return -1;
            }
            return activeNetworkInfo.getType();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, List<a> list) {
        try {
            synchronized (com.xiaomi.push.providers.a.f826a) {
                SQLiteDatabase writableDatabase = m343a(context).getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    for (a aVar : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("package_name", aVar.f449a);
                        contentValues.put("message_ts", Long.valueOf(aVar.f448a));
                        contentValues.put("network_type", Integer.valueOf(aVar.f4709a));
                        contentValues.put("bytes", Long.valueOf(aVar.f450b));
                        contentValues.put("rcv", Integer.valueOf(aVar.f4710b));
                        contentValues.put("imsi", aVar.f451b);
                        writableDatabase.insert(com.umeng.analytics.pro.b.E, null, contentValues);
                    }
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
        } catch (SQLiteException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }
}
