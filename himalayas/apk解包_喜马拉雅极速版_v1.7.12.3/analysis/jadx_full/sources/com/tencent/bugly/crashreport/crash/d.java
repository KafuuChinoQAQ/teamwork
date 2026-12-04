package com.tencent.bugly.crashreport.crash;

import android.content.Context;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.x;
import com.tencent.bugly.proguard.y;
import com.tencent.bugly.proguard.z;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static d f3421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.strategy.a f3422b;
    private com.tencent.bugly.crashreport.common.info.a c;
    private b d;
    private Context e;

    static /* synthetic */ void a(d dVar) {
        x.c("[ExtraCrashManager] Trying to notify Bugly agents.", new Object[0]);
        try {
            Class<?> cls = Class.forName("com.tencent.bugly.agent.GameAgent");
            String str = "com.tencent.bugly";
            dVar.c.getClass();
            if (!"".equals("")) {
                str = "com.tencent.bugly.";
            }
            z.a(cls, "sdkPackageName", str, (Object) null);
            x.c("[ExtraCrashManager] Bugly game agent has been notified.", new Object[0]);
        } catch (Throwable unused) {
            x.a("[ExtraCrashManager] no game agent", new Object[0]);
        }
    }

    static /* synthetic */ void a(d dVar, Thread thread, int i, String str, String str2, String str3, Map map) {
        String str4;
        String str5;
        if (thread == null) {
            thread = Thread.currentThread();
        }
        switch (i) {
            case 4:
                str4 = "Unity";
                break;
            case 5:
            case 6:
                str4 = "Cocos";
                break;
            case 7:
            default:
                x.d("[ExtraCrashManager] Unknown extra crash type: %d", Integer.valueOf(i));
                return;
            case 8:
                str4 = "H5";
                break;
        }
        String str6 = str4;
        x.e("[ExtraCrashManager] %s Crash Happen", str6);
        try {
            try {
                if (!dVar.f3422b.b()) {
                    x.d("[ExtraCrashManager] There is no remote strategy, but still store it.", new Object[0]);
                }
                StrategyBean strategyBeanC = dVar.f3422b.c();
                if (!strategyBeanC.g && dVar.f3422b.b()) {
                    x.e("[ExtraCrashManager] Crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                    b.a(str6, z.a(), dVar.c.d, thread.getName(), str + "\n" + str2 + "\n" + str3, null);
                    x.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                    return;
                }
                switch (i) {
                    case 5:
                    case 6:
                        if (!strategyBeanC.l) {
                            x.e("[ExtraCrashManager] %s report is disabled.", str6);
                            x.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                            return;
                        }
                        break;
                    case 8:
                        if (!strategyBeanC.m) {
                            x.e("[ExtraCrashManager] %s report is disabled.", str6);
                            x.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
                            return;
                        }
                        break;
                }
                if (i == 8) {
                    i = 5;
                }
                CrashDetailBean crashDetailBean = new CrashDetailBean();
                crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.k();
                crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.i();
                crashDetailBean.E = com.tencent.bugly.crashreport.common.info.b.m();
                crashDetailBean.F = dVar.c.p();
                crashDetailBean.G = dVar.c.o();
                crashDetailBean.H = dVar.c.q();
                crashDetailBean.w = z.a(dVar.e, c.e, (String) null);
                crashDetailBean.f3402b = i;
                crashDetailBean.e = dVar.c.h();
                crashDetailBean.f = dVar.c.j;
                crashDetailBean.g = dVar.c.w();
                crashDetailBean.m = dVar.c.g();
                crashDetailBean.n = str;
                crashDetailBean.o = str2;
                String str7 = "";
                if (str3 != null) {
                    String[] strArrSplit = str3.split("\n");
                    str7 = strArrSplit.length > 0 ? strArrSplit[0] : "";
                    str5 = str3;
                } else {
                    str5 = "";
                }
                crashDetailBean.p = str7;
                crashDetailBean.q = str5;
                crashDetailBean.r = System.currentTimeMillis();
                crashDetailBean.u = z.b(crashDetailBean.q.getBytes());
                crashDetailBean.z = z.a(c.f, false);
                crashDetailBean.A = dVar.c.d;
                crashDetailBean.B = thread.getName() + "(" + thread.getId() + ")";
                crashDetailBean.I = dVar.c.y();
                crashDetailBean.h = dVar.c.v();
                crashDetailBean.M = dVar.c.f3391a;
                crashDetailBean.N = dVar.c.a();
                crashDetailBean.P = dVar.c.H();
                crashDetailBean.Q = dVar.c.I();
                crashDetailBean.R = dVar.c.B();
                crashDetailBean.S = dVar.c.G();
                dVar.d.c(crashDetailBean);
                crashDetailBean.y = y.a();
                if (crashDetailBean.O == null) {
                    crashDetailBean.O = new LinkedHashMap();
                }
                if (map != null) {
                    crashDetailBean.O.putAll(map);
                }
                b.a(str6, z.a(), dVar.c.d, thread.getName(), str + "\n" + str2 + "\n" + str3, crashDetailBean);
                if (!dVar.d.a(crashDetailBean)) {
                    dVar.d.a(crashDetailBean, 3000L, false);
                }
                x.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
            } catch (Throwable th) {
                if (!x.a(th)) {
                    th.printStackTrace();
                }
                x.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
            }
        } catch (Throwable th2) {
            x.e("[ExtraCrashManager] Successfully handled.", new Object[0]);
            throw th2;
        }
    }

    private d(Context context) {
        c cVarA = c.a();
        if (cVarA == null) {
            return;
        }
        this.f3422b = com.tencent.bugly.crashreport.common.strategy.a.a();
        this.c = com.tencent.bugly.crashreport.common.info.a.a(context);
        this.d = cVarA.p;
        this.e = context;
        w.a().a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.d.1
            @Override // java.lang.Runnable
            public final void run() {
                d.a(d.this);
            }
        });
    }

    public static d a(Context context) {
        if (f3421a == null) {
            f3421a = new d(context);
        }
        return f3421a;
    }

    public static void a(final Thread thread, final int i, final String str, final String str2, final String str3, final Map<String, String> map) {
        w.a().a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.d.2
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (d.f3421a != null) {
                        d.a(d.f3421a, thread, i, str, str2, str3, map);
                    } else {
                        x.e("[ExtraCrashManager] Extra crash manager has not been initialized.", new Object[0]);
                    }
                } catch (Throwable th) {
                    if (!x.b(th)) {
                        th.printStackTrace();
                    }
                    x.e("[ExtraCrashManager] Crash error %s %s %s", str, str2, str3);
                }
            }
        });
    }
}
