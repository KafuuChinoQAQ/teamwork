package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.InitConfig;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTAdManagerFactory;
import com.bytedance.sdk.openadsdk.TTCustomController;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.af;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.sdk.mobile.manager.login.cucc.ConstantCucc;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f1764a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile TTCustomController f1765b;
    private static AtomicBoolean c = new AtomicBoolean(false);

    public static void a(Context context) {
        if (c.get()) {
            return;
        }
        synchronized (TTAdManagerFactory.class) {
            if (!c.get()) {
                c(context);
                c.set(true);
            }
        }
    }

    private static void c(final Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d("InitHelper", "init start: " + f1764a);
        n.a(context.getApplicationContext());
        if (com.bytedance.sdk.openadsdk.core.i.j.a()) {
            com.bytedance.sdk.openadsdk.multipro.d.a(context);
            if (f1764a) {
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.k.1
                    @Override // java.lang.Runnable
                    public void run() {
                        k.d(context);
                    }
                });
            } else {
                d(context);
            }
            Log.d("InitHelper", "init over: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    private static void a() {
        Context contextA;
        if (n.h().c() && (contextA = n.a()) != null) {
            try {
                com.bytedance.sdk.a.a.a(new com.bytedance.sdk.openadsdk.g.d(contextA));
                com.bytedance.sdk.a.a.a(true);
                com.bytedance.sdk.a.a.a(contextA, (Application) contextA, com.bytedance.sdk.openadsdk.multipro.b.b());
            } catch (Exception unused) {
            }
        }
    }

    private static void b() {
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        try {
            Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(String.class).setAccessible(true);
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mHiddenApiWarningShown");
            declaredField.setAccessible(true);
            declaredField.setBoolean(objInvoke, true);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        e(context);
        b();
        g(context);
        af.a();
        n.h().a();
        ai.a(context);
        f(context);
        n.c().a();
        n.e().a();
        n.d().a();
        n.j().a();
        String strA = i.a(context);
        if (!TextUtils.isEmpty(strA)) {
            n.g().a(strA);
        }
        r.b(strA);
        com.bytedance.sdk.openadsdk.downloadnew.a.d.a(context);
        c();
        com.bytedance.sdk.openadsdk.core.widget.webview.a.a.a();
        com.bytedance.sdk.openadsdk.core.h.a.a().b();
        a();
        Log.d("InitHelper", "do async task: " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    private static void e(Context context) {
        InitConfig initConfig = new InitConfig(String.valueOf(164362), "unionser_slardar_applog");
        if (f1765b != null) {
            initConfig.setImeiEnable(f1765b.isCanUsePhoneState());
            if (!f1765b.isCanUsePhoneState()) {
                initConfig.setAppImei(f1765b.getDevImei());
            }
            initConfig.setMacEnable(f1765b.isCanUseWifiState());
        }
        initConfig.setUriConfig(0);
        AppLog.setEnableLog(com.bytedance.sdk.openadsdk.utils.t.c());
        AppLog.init(context, initConfig);
        com.bytedance.sdk.openadsdk.utils.x.a(context);
    }

    private static void c() {
        com.bytedance.sdk.openadsdk.core.i.b.a().b();
    }

    private static void f(Context context) {
        d.a(context).a("uuid", UUID.randomUUID().toString());
    }

    private static void g(final Context context) {
        com.bytedance.tea.crash.g.a(context.getApplicationContext(), new com.bytedance.tea.crash.d() { // from class: com.bytedance.sdk.openadsdk.core.k.2
            @Override // com.bytedance.tea.crash.d
            public Map<String, Integer> e() {
                return null;
            }

            @Override // com.bytedance.tea.crash.d
            public List<String> f() {
                return null;
            }

            @Override // com.bytedance.tea.crash.d
            public Map<String, Object> a() {
                HashMap map = new HashMap();
                String strA = i.a(context);
                if (!TextUtils.isEmpty(strA)) {
                    map.put("device_id", strA);
                }
                map.put("ac", com.bytedance.sdk.openadsdk.utils.w.f(context));
                map.put("aid", 164362);
                map.put(ConstantCucc.APP_NAME, "unionser_slardar_applog");
                String strF = ah.f();
                if (!TextUtils.isEmpty(strF)) {
                    map.put("app_version", strF);
                }
                String strE = ah.e();
                if (!TextUtils.isEmpty(strE)) {
                    map.put("version_code", strE);
                    map.put("update_version_code", strE);
                }
                map.put("version_name", "2.8.0.2");
                map.put("device_platform", "android");
                map.put(com.umeng.commonsdk.proguard.e.w, "Android");
                map.put(com.umeng.commonsdk.proguard.e.af, Build.MODEL);
                map.put("device_mode", Build.MODEL);
                map.put("rom", ac.a());
                map.put("cpu_abi", Build.CPU_ABI);
                map.put(com.umeng.commonsdk.proguard.e.E, Build.BRAND);
                map.put(com.umeng.commonsdk.proguard.e.M, Locale.getDefault().getLanguage());
                map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
                try {
                    String strSubstring = Build.VERSION.RELEASE;
                    if (strSubstring != null && strSubstring.length() > 10) {
                        strSubstring = strSubstring.substring(0, 10);
                    }
                    map.put(com.umeng.commonsdk.proguard.e.x, strSubstring);
                } catch (Exception unused) {
                }
                map.put("openudid", i.c(context));
                map.put("dpi", String.valueOf(ai.f(context)));
                map.put(com.umeng.commonsdk.proguard.e.y, ai.c(context) + "*" + ai.d(context));
                return map;
            }

            @Override // com.bytedance.tea.crash.d
            public String b() {
                return i.a(context);
            }

            @Override // com.bytedance.tea.crash.d
            public String c() {
                return AppLog.getUserUniqueID();
            }

            @Override // com.bytedance.tea.crash.d
            public String d() {
                return AppLog.getSsid();
            }

            @Override // com.bytedance.tea.crash.d
            public Map<String, Object> g() {
                HashMap map = new HashMap();
                String strD = h.b().d();
                if (TextUtils.isEmpty(strD)) {
                    strD = String.valueOf(164362);
                }
                map.put("host_appid", strD);
                map.put("sdk_version", "2.8.0.2");
                return map;
            }
        }, true, false);
        com.bytedance.tea.crash.g.a(new com.bytedance.tea.crash.f() { // from class: com.bytedance.sdk.openadsdk.core.k.3
            @Override // com.bytedance.tea.crash.f
            public boolean a(Throwable th, Thread thread) {
                try {
                    StringWriter stringWriter = new StringWriter();
                    th.printStackTrace(new PrintWriter(stringWriter));
                    String string = stringWriter.toString();
                    return string != null && string.contains(AdSlot.class.getPackage().getName());
                } catch (Throwable unused) {
                    return false;
                }
            }
        });
    }
}
