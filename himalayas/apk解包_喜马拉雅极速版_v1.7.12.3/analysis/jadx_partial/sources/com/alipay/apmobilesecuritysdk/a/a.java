package com.alipay.apmobilesecuritysdk.a;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Environment;
import com.alipay.apmobilesecuritysdk.d.e;
import com.alipay.apmobilesecuritysdk.e.b;
import com.alipay.apmobilesecuritysdk.e.g;
import com.alipay.apmobilesecuritysdk.e.h;
import com.alipay.apmobilesecuritysdk.e.i;
import com.alipay.apmobilesecuritysdk.otherid.UmidSdkWrapper;
import com.alipay.b.a.a.e.a.c;
import com.alipay.b.a.a.e.a.d;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f1084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.alipay.apmobilesecuritysdk.b.a f1085b = com.alipay.apmobilesecuritysdk.b.a.a();
    private int c = 4;

    public a(Context context) {
        this.f1084a = context;
    }

    public static String a(Context context) {
        String strB = b(context);
        return com.alipay.b.a.a.a.a.a(strB) ? h.f(context) : strB;
    }

    public static String a(Context context, String str) {
        try {
            b();
            String strA = i.a(str);
            if (!com.alipay.b.a.a.a.a.a(strA)) {
                return strA;
            }
            String strA2 = g.a(context, str);
            i.a(str, strA2);
            return !com.alipay.b.a.a.a.a.a(strA2) ? strA2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String[] strArr = {"2017-01-27 2017-01-28", "2017-11-10 2017-11-11", "2017-12-11 2017-12-12"};
        int iRandom = ((int) (Math.random() * 24.0d * 60.0d * 60.0d)) * 1;
        for (int i = 0; i < 3; i++) {
            try {
                String[] strArrSplit = strArr[i].split(" ");
                if (strArrSplit != null && strArrSplit.length == 2) {
                    Date date = new Date();
                    Date date2 = simpleDateFormat.parse(strArrSplit[0] + " 00:00:00");
                    Date date3 = simpleDateFormat.parse(strArrSplit[1] + " 23:59:59");
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date3);
                    calendar.add(13, iRandom);
                    Date time = calendar.getTime();
                    if (date.after(date2) && date.before(time)) {
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private c b(Map<String, String> map) {
        b bVarB;
        b bVarC;
        try {
            Context context = this.f1084a;
            d dVar = new d();
            String strB = com.alipay.b.a.a.a.a.b(map, "appName", "");
            String strB2 = com.alipay.b.a.a.a.a.b(map, "sessionId", "");
            String strB3 = com.alipay.b.a.a.a.a.b(map, "rpcVersion", "");
            String strA = a(context, strB);
            String securityToken = UmidSdkWrapper.getSecurityToken(context);
            String strD = h.d(context);
            if (com.alipay.b.a.a.a.a.b(strB2)) {
                dVar.c = strB2;
            } else {
                dVar.c = strA;
            }
            dVar.d = securityToken;
            dVar.e = strD;
            dVar.f1121a = "android";
            String str = "";
            String str2 = "";
            String str3 = "";
            String str4 = "";
            com.alipay.apmobilesecuritysdk.e.c cVarC = com.alipay.apmobilesecuritysdk.e.d.c(context);
            if (cVarC != null) {
                str2 = cVarC.f1092a;
                str3 = cVarC.c;
            }
            if (com.alipay.b.a.a.a.a.a(str2) && (bVarC = com.alipay.apmobilesecuritysdk.e.a.c(context)) != null) {
                str2 = bVarC.f1090a;
                str3 = bVarC.c;
            }
            com.alipay.apmobilesecuritysdk.e.c cVarB = com.alipay.apmobilesecuritysdk.e.d.b();
            if (cVarB != null) {
                str = cVarB.f1092a;
                str4 = cVarB.c;
            }
            if (com.alipay.b.a.a.a.a.a(str) && (bVarB = com.alipay.apmobilesecuritysdk.e.a.b()) != null) {
                str = bVarB.f1090a;
                str4 = bVarB.c;
            }
            dVar.h = str2;
            dVar.g = str;
            dVar.j = strB3;
            if (com.alipay.b.a.a.a.a.a(str2)) {
                dVar.f1122b = str;
                dVar.i = str4;
            } else {
                dVar.f1122b = str2;
                dVar.i = str3;
            }
            dVar.f = e.a(context, map);
            return com.alipay.b.a.a.e.d.A(this.f1084a, this.f1085b.c()).b(dVar);
        } catch (Throwable th) {
            th.printStackTrace();
            com.alipay.apmobilesecuritysdk.c.a.a(th);
            return null;
        }
    }

    private static String b(Context context) {
        try {
            String strB = i.b();
            if (!com.alipay.b.a.a.a.a.a(strB)) {
                return strB;
            }
            com.alipay.apmobilesecuritysdk.e.c cVarB = com.alipay.apmobilesecuritysdk.e.d.b(context);
            if (cVarB != null) {
                i.a(cVarB);
                String str = cVarB.f1092a;
                if (com.alipay.b.a.a.a.a.b(str)) {
                    return str;
                }
            }
            b bVarB = com.alipay.apmobilesecuritysdk.e.a.b(context);
            if (bVarB == null) {
                return "";
            }
            i.a(bVarB);
            String str2 = bVarB.f1090a;
            return com.alipay.b.a.a.a.a.b(str2) ? str2 : "";
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void b() {
        try {
            String[] strArr = {"device_feature_file_name", "wallet_times", "wxcasxx_v3", "wxcasxx_v4", "wxxzyy_v1"};
            for (int i = 0; i < 5; i++) {
                String str = strArr[i];
                File file = new File(Environment.getExternalStorageDirectory(), ".SystemConfig/" + str);
                if (file.exists() && file.canWrite()) {
                    file.delete();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    public final int a(Map<String, String> map) {
        boolean z;
        int i;
        String str;
        try {
            com.alipay.apmobilesecuritysdk.c.a.a(this.f1084a, com.alipay.b.a.a.a.a.b(map, "tid", ""), com.alipay.b.a.a.a.a.b(map, "utdid", ""), a(this.f1084a));
            String strB = com.alipay.b.a.a.a.a.b(map, "appName", "");
            b();
            b(this.f1084a);
            a(this.f1084a, strB);
            i.a();
            boolean z2 = false;
            if (!a() && !com.alipay.apmobilesecuritysdk.common.a.a(this.f1084a)) {
                e.a();
                if (!(!com.alipay.b.a.a.a.a.a(e.b(this.f1084a, map), i.c()))) {
                    String strB2 = com.alipay.b.a.a.a.a.b(map, "tid", "");
                    String strB3 = com.alipay.b.a.a.a.a.b(map, "utdid", "");
                    if ((!com.alipay.b.a.a.a.a.b(strB2) || com.alipay.b.a.a.a.a.a(strB2, i.d())) && ((!com.alipay.b.a.a.a.a.b(strB3) || com.alipay.b.a.a.a.a.a(strB3, i.e())) && i.a(this.f1084a, strB) && !com.alipay.b.a.a.a.a.a(a(this.f1084a, strB)) && !com.alipay.b.a.a.a.a.a(b(this.f1084a)))) {
                        z = false;
                    }
                }
                z = true;
            } else if (com.alipay.b.a.a.a.a.a(a(this.f1084a, strB)) || com.alipay.b.a.a.a.a.a(b(this.f1084a))) {
                z = true;
            } else {
                z = false;
            }
            h.b(this.f1084a, String.valueOf(com.alipay.b.a.a.d.b.un().u()));
            if (z) {
                new com.alipay.apmobilesecuritysdk.c.b();
                UmidSdkWrapper.startUmidTaskSync(this.f1084a, com.alipay.apmobilesecuritysdk.b.a.a().b());
                c cVarB = b(map);
                int iA = cVarB != null ? cVarB.a() : 2;
                if (iA == 1) {
                    h.a(this.f1084a, cVarB.b());
                    h.d(this.f1084a, cVarB.c());
                    h.e(this.f1084a, cVarB.l);
                    h.a(this.f1084a, cVarB.m);
                    h.f(this.f1084a, cVarB.n);
                    h.g(this.f1084a, cVarB.p);
                    i.c(e.b(this.f1084a, map));
                    i.a(strB, cVarB.i);
                    i.b(cVarB.h);
                    i.d(cVarB.o);
                    String strB4 = com.alipay.b.a.a.a.a.b(map, "tid", "");
                    if (!com.alipay.b.a.a.a.a.b(strB4) || com.alipay.b.a.a.a.a.a(strB4, i.d())) {
                        strB4 = i.d();
                    } else {
                        i.e(strB4);
                    }
                    i.e(strB4);
                    String strB5 = com.alipay.b.a.a.a.a.b(map, "utdid", "");
                    if (!com.alipay.b.a.a.a.a.b(strB5) || com.alipay.b.a.a.a.a.a(strB5, i.e())) {
                        strB5 = i.e();
                    } else {
                        i.f(strB5);
                    }
                    i.f(strB5);
                    i.a();
                    com.alipay.apmobilesecuritysdk.e.d.a(this.f1084a, i.g());
                    com.alipay.apmobilesecuritysdk.e.d.a();
                    com.alipay.apmobilesecuritysdk.e.a.a(this.f1084a, new b(i.b(), i.c(), i.f()));
                    com.alipay.apmobilesecuritysdk.e.a.a();
                    g.a(this.f1084a, strB, i.a(strB));
                    g.a();
                    h.a(this.f1084a, strB, System.currentTimeMillis());
                } else if (iA != 3) {
                    if (cVarB != null) {
                        str = "Server error, result:" + cVarB.f1120b;
                    } else {
                        str = "Server error, returned null";
                    }
                    com.alipay.apmobilesecuritysdk.c.a.a(str);
                    if (com.alipay.b.a.a.a.a.a(a(this.f1084a, strB))) {
                        i = 4;
                    }
                } else {
                    i = 1;
                }
                i = 0;
            } else {
                i = 0;
            }
            this.c = i;
            com.alipay.b.a.a.e.b.a aVarA = com.alipay.b.a.a.e.d.A(this.f1084a, this.f1085b.c());
            Context context = this.f1084a;
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected() && activeNetworkInfo.getType() == 1) {
                z2 = true;
            }
            if (z2 && h.c(context)) {
                new com.alipay.b.a.a.c.b(context.getFilesDir().getAbsolutePath() + "/log/ap", aVarA).a();
            }
        } catch (Exception e) {
            com.alipay.apmobilesecuritysdk.c.a.a(e);
        }
        return this.c;
    }
}
