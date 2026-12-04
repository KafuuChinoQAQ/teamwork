package cn.com.chinatelecom.account.api.b;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f999a = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1000b = null;
    private static long c = 0;
    private static long d = 1800000;

    public static synchronized String a() {
        if (System.currentTimeMillis() >= c || !cn.com.chinatelecom.account.api.c.d.a(f1000b)) {
            return null;
        }
        return f1000b;
    }

    public static void a(final Context context) {
        if (b(context) && f1000b == null) {
            g.a(new Runnable() { // from class: cn.com.chinatelecom.account.api.b.b.1
                @Override // java.lang.Runnable
                public void run() {
                    cn.com.chinatelecom.account.api.c.e eVarA;
                    String str;
                    try {
                        String strA = cn.com.chinatelecom.account.api.c.d.a();
                        cn.com.chinatelecom.account.api.c.f.a(strA).a(cn.com.chinatelecom.account.api.c.d.a(context)).c("dns").b(cn.com.chinatelecom.account.api.c.g.f(context));
                        String strA2 = cn.com.chinatelecom.account.api.c.g.a();
                        String strB = b.b(strA2, strA, 0);
                        if (TextUtils.isEmpty(strB)) {
                            strB = b.b(strA2, strA, 1);
                        }
                        synchronized (b.class) {
                            if (TextUtils.isEmpty(strB)) {
                                eVarA = cn.com.chinatelecom.account.api.c.f.a(strA).a(80011);
                                str = "前置域名解析失败";
                            } else {
                                String unused = b.f1000b = strB;
                                long unused2 = b.c = System.currentTimeMillis() + b.d;
                                eVarA = cn.com.chinatelecom.account.api.c.f.a(strA).a(0);
                                str = "success";
                            }
                            eVarA.e(str);
                        }
                        cn.com.chinatelecom.account.api.c.f.b(strA);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(String str, String str2, int i) {
        StringBuilder sb;
        String str3;
        try {
            cn.com.chinatelecom.account.api.c.f.a(str2).b(i);
            return InetAddress.getByName(str).getHostAddress();
        } catch (Exception e) {
            if (i == 0) {
                sb = new StringBuilder();
                str3 = "first exception: ";
            } else {
                sb = new StringBuilder();
                str3 = "retry exception: ";
            }
            sb.append(str3);
            sb.append(e.getMessage());
            cn.com.chinatelecom.account.api.c.f.a(str2).g(sb.toString());
            return null;
        }
    }

    public static boolean b(Context context) {
        try {
            return context.getPackageName().equals(c(context));
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    private static String c(Context context) {
        String str = "";
        int iMyPid = Process.myPid();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == iMyPid) {
                str = runningAppProcessInfo.processName;
            }
        }
        return str;
    }
}
