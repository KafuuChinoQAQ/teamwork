package com.tencent.bugly;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.bugly.proguard.n;
import com.tencent.bugly.proguard.o;
import com.tencent.bugly.proguard.p;
import com.tencent.bugly.proguard.u;
import com.tencent.bugly.proguard.x;
import com.tencent.bugly.proguard.y;
import com.tencent.bugly.proguard.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f3371a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static List<a> f3372b = new ArrayList();
    public static boolean c;
    private static p d;
    private static boolean e;

    private static boolean a(com.tencent.bugly.crashreport.common.info.a aVar) {
        List<String> list = aVar.o;
        aVar.getClass();
        return list != null && list.contains("bugly");
    }

    public static synchronized void a(Context context) {
        a(context, null);
    }

    public static synchronized void a(Context context, BuglyStrategy buglyStrategy) {
        if (e) {
            x.d("[init] initial Multi-times, ignore this.", new Object[0]);
            return;
        }
        if (context == null) {
            Log.w(x.f3505a, "[init] context of init() is null, check it.");
            return;
        }
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context);
        if (a(aVarA)) {
            f3371a = false;
            return;
        }
        String strF = aVarA.f();
        if (strF == null) {
            Log.e(x.f3505a, "[init] meta data of BUGLY_APPID in AndroidManifest.xml should be set.");
        } else {
            a(context, strF, aVarA.u, buglyStrategy);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void a(Context context, String str, boolean z, BuglyStrategy buglyStrategy) {
        byte[] bArr;
        try {
            if (e) {
                x.d("[init] initial Multi-times, ignore this.", new Object[0]);
                return;
            }
            if (context == null) {
                Log.w(x.f3505a, "[init] context is null, check it.");
                return;
            }
            if (str == null) {
                Log.e(x.f3505a, "init arg 'crashReportAppID' should not be null!");
                return;
            }
            e = true;
            if (z) {
                c = true;
                x.f3506b = true;
                x.d("Bugly debug模式开启，请在发布时把isDebug关闭。 -- Running in debug model for 'isDebug' is enabled. Please disable it when you release.", new Object[0]);
                x.e("--------------------------------------------------------------------------------------------", new Object[0]);
                x.d("Bugly debug模式将有以下行为特性 -- The following list shows the behaviour of debug model: ", new Object[0]);
                x.d("[1] 输出详细的Bugly SDK的Log -- More detailed log of Bugly SDK will be output to logcat;", new Object[0]);
                x.d("[2] 每一条Crash都会被立即上报 -- Every crash caught by Bugly will be uploaded immediately.", new Object[0]);
                x.d("[3] 自定义日志将会在Logcat中输出 -- Custom log will be output to logcat.", new Object[0]);
                x.e("--------------------------------------------------------------------------------------------", new Object[0]);
                x.b("[init] Open debug mode of Bugly.", new Object[0]);
            }
            x.a("[init] Bugly version: v%s", "2.8.6");
            x.a(" crash report start initializing...", new Object[0]);
            x.b("[init] Bugly start initializing...", new Object[0]);
            x.a("[init] Bugly complete version: v%s", "2.8.6");
            Context contextA = z.a(context);
            com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(contextA);
            aVarA.t();
            y.a(contextA);
            d = p.a(contextA, f3372b);
            u.a(contextA);
            com.tencent.bugly.crashreport.common.strategy.a aVarA2 = com.tencent.bugly.crashreport.common.strategy.a.a(contextA, f3372b);
            n nVarA = n.a(contextA);
            if (a(aVarA)) {
                f3371a = false;
                return;
            }
            aVarA.a(str);
            x.a("[param] Set APP ID:%s", str);
            if (buglyStrategy != null) {
                String appVersion = buglyStrategy.getAppVersion();
                if (!TextUtils.isEmpty(appVersion)) {
                    if (appVersion.length() > 100) {
                        String strSubstring = appVersion.substring(0, 100);
                        x.d("appVersion %s length is over limit %d substring to %s", appVersion, 100, strSubstring);
                        appVersion = strSubstring;
                    }
                    aVarA.j = appVersion;
                    x.a("[param] Set App version: %s", buglyStrategy.getAppVersion());
                }
                try {
                    if (buglyStrategy.isReplaceOldChannel()) {
                        String appChannel = buglyStrategy.getAppChannel();
                        if (!TextUtils.isEmpty(appChannel)) {
                            if (appChannel.length() > 100) {
                                String strSubstring2 = appChannel.substring(0, 100);
                                x.d("appChannel %s length is over limit %d substring to %s", appChannel, 100, strSubstring2);
                                appChannel = strSubstring2;
                            }
                            d.a(556, "app_channel", appChannel.getBytes(), (o) null, false);
                            aVarA.l = appChannel;
                        }
                    } else {
                        Map<String, byte[]> mapA = d.a(556, (o) null, true);
                        if (mapA != null && (bArr = mapA.get("app_channel")) != null) {
                            aVarA.l = new String(bArr);
                        }
                    }
                    x.a("[param] Set App channel: %s", aVarA.l);
                } catch (Exception e2) {
                    if (c) {
                        e2.printStackTrace();
                    }
                }
                String appPackageName = buglyStrategy.getAppPackageName();
                if (!TextUtils.isEmpty(appPackageName)) {
                    if (appPackageName.length() > 100) {
                        String strSubstring3 = appPackageName.substring(0, 100);
                        x.d("appPackageName %s length is over limit %d substring to %s", appPackageName, 100, strSubstring3);
                        appPackageName = strSubstring3;
                    }
                    aVarA.c = appPackageName;
                    x.a("[param] Set App package: %s", buglyStrategy.getAppPackageName());
                }
                String deviceID = buglyStrategy.getDeviceID();
                if (deviceID != null) {
                    if (deviceID.length() > 100) {
                        String strSubstring4 = deviceID.substring(0, 100);
                        x.d("deviceId %s length is over limit %d substring to %s", deviceID, 100, strSubstring4);
                        deviceID = strSubstring4;
                    }
                    aVarA.c(deviceID);
                    x.a("[param] Set device ID: %s", deviceID);
                }
                aVarA.e = buglyStrategy.isUploadProcess();
                y.f3507a = buglyStrategy.isBuglyLogUpload();
            }
            com.tencent.bugly.crashreport.biz.b.a(contextA, buglyStrategy);
            for (int i = 0; i < f3372b.size(); i++) {
                try {
                    if (nVarA.a(f3372b.get(i).id)) {
                        f3372b.get(i).init(contextA, z, buglyStrategy);
                    }
                } catch (Throwable th) {
                    if (!x.a(th)) {
                        th.printStackTrace();
                    }
                }
            }
            aVarA2.a(buglyStrategy != null ? buglyStrategy.getAppReportDelay() : 0L);
            x.b("[init] Bugly initialization finished.", new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void a(a aVar) {
        if (!f3372b.contains(aVar)) {
            f3372b.add(aVar);
        }
    }
}
