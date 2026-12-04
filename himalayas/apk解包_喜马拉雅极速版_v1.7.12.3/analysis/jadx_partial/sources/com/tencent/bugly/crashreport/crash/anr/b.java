package com.tencent.bugly.crashreport.crash.anr;

import android.app.ActivityManager;
import android.content.Context;
import android.os.FileObserver;
import android.os.Process;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.c;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.x;
import com.tencent.bugly.proguard.y;
import com.tencent.bugly.proguard.z;
import com.vivo.push.util.VivoPushException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private final Context c;
    private final com.tencent.bugly.crashreport.common.info.a d;
    private final w e;
    private final com.tencent.bugly.crashreport.common.strategy.a f;
    private final String g;
    private final com.tencent.bugly.crashreport.crash.b h;
    private FileObserver i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicInteger f3411a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f3412b = -1;
    private boolean j = true;

    public b(Context context, com.tencent.bugly.crashreport.common.strategy.a aVar, com.tencent.bugly.crashreport.common.info.a aVar2, w wVar, com.tencent.bugly.crashreport.crash.b bVar) {
        this.c = z.a(context);
        this.g = context.getDir("bugly", 0).getAbsolutePath();
        this.d = aVar2;
        this.e = wVar;
        this.f = aVar;
        this.h = bVar;
    }

    private CrashDetailBean a(a aVar) {
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        try {
            crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.k();
            crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.i();
            crashDetailBean.E = com.tencent.bugly.crashreport.common.info.b.m();
            crashDetailBean.F = this.d.p();
            crashDetailBean.G = this.d.o();
            crashDetailBean.H = this.d.q();
            crashDetailBean.w = z.a(this.c, c.e, (String) null);
            crashDetailBean.f3402b = 3;
            crashDetailBean.e = this.d.h();
            crashDetailBean.f = this.d.j;
            crashDetailBean.g = this.d.w();
            crashDetailBean.m = this.d.g();
            crashDetailBean.n = "ANR_EXCEPTION";
            crashDetailBean.o = aVar.f;
            crashDetailBean.q = aVar.g;
            crashDetailBean.O = new HashMap();
            crashDetailBean.O.put("BUGLY_CR_01", aVar.e);
            int iIndexOf = crashDetailBean.q != null ? crashDetailBean.q.indexOf("\n") : -1;
            crashDetailBean.p = iIndexOf > 0 ? crashDetailBean.q.substring(0, iIndexOf) : "GET_FAIL";
            crashDetailBean.r = aVar.c;
            if (crashDetailBean.q != null) {
                crashDetailBean.u = z.b(crashDetailBean.q.getBytes());
            }
            crashDetailBean.z = aVar.f3410b;
            crashDetailBean.A = aVar.f3409a;
            crashDetailBean.B = "main(1)";
            crashDetailBean.I = this.d.y();
            crashDetailBean.h = this.d.v();
            crashDetailBean.i = this.d.J();
            crashDetailBean.v = aVar.d;
            crashDetailBean.L = this.d.n;
            crashDetailBean.M = this.d.f3391a;
            crashDetailBean.N = this.d.a();
            crashDetailBean.P = this.d.H();
            crashDetailBean.Q = this.d.I();
            crashDetailBean.R = this.d.B();
            crashDetailBean.S = this.d.G();
            this.h.c(crashDetailBean);
            crashDetailBean.y = y.a();
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
        }
        return crashDetailBean;
    }

    private static boolean a(String str, String str2, String str3) throws Throwable {
        BufferedWriter bufferedWriter;
        TraceFileHelper.a targetDumpInfo = TraceFileHelper.readTargetDumpInfo(str3, str, true);
        if (targetDumpInfo == null || targetDumpInfo.d == null || targetDumpInfo.d.size() <= 0) {
            x.e("not found trace dump for %s", str3);
            return false;
        }
        File file = new File(str2);
        try {
            if (!file.exists()) {
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                file.createNewFile();
            }
            if (!file.exists() || !file.canWrite()) {
                x.e("backup file create fail %s", str2);
                return false;
            }
            BufferedWriter bufferedWriter2 = null;
            try {
                try {
                    bufferedWriter = new BufferedWriter(new FileWriter(file, false));
                    try {
                        String[] strArr = targetDumpInfo.d.get("main");
                        if (strArr != null && strArr.length >= 3) {
                            String str4 = strArr[0];
                            String str5 = strArr[1];
                            bufferedWriter.write("\"main\" tid=" + strArr[2] + " :\n" + str4 + "\n" + str5 + "\n\n");
                            bufferedWriter.flush();
                        }
                        for (Map.Entry<String, String[]> entry : targetDumpInfo.d.entrySet()) {
                            if (!entry.getKey().equals("main") && entry.getValue() != null && entry.getValue().length >= 3) {
                                String str6 = entry.getValue()[0];
                                String str7 = entry.getValue()[1];
                                bufferedWriter.write("\"" + entry.getKey() + "\" tid=" + entry.getValue()[2] + " :\n" + str6 + "\n" + str7 + "\n\n");
                                bufferedWriter.flush();
                            }
                        }
                        try {
                            bufferedWriter.close();
                        } catch (IOException e) {
                            if (!x.a(e)) {
                                e.printStackTrace();
                            }
                        }
                        return true;
                    } catch (IOException e2) {
                        e = e2;
                        bufferedWriter2 = bufferedWriter;
                        if (!x.a(e)) {
                            e.printStackTrace();
                        }
                        x.e("dump trace fail %s", e.getClass().getName() + Constants.COLON_SEPARATOR + e.getMessage());
                        if (bufferedWriter2 != null) {
                            try {
                                bufferedWriter2.close();
                            } catch (IOException e3) {
                                if (!x.a(e3)) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e4) {
                                if (!x.a(e4)) {
                                    e4.printStackTrace();
                                }
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedWriter = bufferedWriter2;
            }
        } catch (Exception e6) {
            if (!x.a(e6)) {
                e6.printStackTrace();
            }
            x.e("backup file create error! %s  %s", e6.getClass().getName() + Constants.COLON_SEPARATOR + e6.getMessage(), str2);
            return false;
        }
    }

    public final boolean a() {
        return this.f3411a.get() != 0;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x00c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0237 A[LOOP:0: B:29:0x008a->B:82:0x0237, LOOP_END] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(String str) {
        int i;
        ActivityManager.ProcessErrorStateInfo next;
        synchronized (this) {
            if (this.f3411a.get() != 0) {
                x.c("trace started return ", new Object[0]);
                return;
            }
            this.f3411a.set(1);
            try {
                try {
                    x.c("read trace first dump for create time!", new Object[0]);
                    TraceFileHelper.a firstDumpInfo = TraceFileHelper.readFirstDumpInfo(str, false);
                    long jCurrentTimeMillis = firstDumpInfo != null ? firstDumpInfo.c : -1L;
                    if (jCurrentTimeMillis == -1) {
                        x.d("trace dump fail could not get time!", new Object[0]);
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    if (Math.abs(jCurrentTimeMillis - this.f3412b) < 10000) {
                        x.d("should not process ANR too Fre in %d", Integer.valueOf(VivoPushException.REASON_CODE_ACCESS));
                    } else {
                        this.f3412b = jCurrentTimeMillis;
                        this.f3411a.set(1);
                        try {
                            Map<String, String> mapA = z.a(c.f, false);
                            if (mapA == null || mapA.size() <= 0) {
                                x.d("can't get all thread skip this anr", new Object[0]);
                            } else {
                                Context context = this.c;
                                x.c("to find!", new Object[0]);
                                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                                int i2 = 0;
                                loop0: while (true) {
                                    x.c("waiting!", new Object[0]);
                                    List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
                                    if (processesInErrorState != null) {
                                        Iterator<ActivityManager.ProcessErrorStateInfo> it = processesInErrorState.iterator();
                                        while (it.hasNext()) {
                                            next = it.next();
                                            if (next.condition == 2) {
                                                x.c("found!", new Object[0]);
                                                break loop0;
                                            }
                                        }
                                        z.b(500L);
                                        i = i2 + 1;
                                        if (i2 >= 20) {
                                            x.c("end!", new Object[0]);
                                            next = null;
                                            break;
                                        }
                                        i2 = i;
                                    } else {
                                        z.b(500L);
                                        i = i2 + 1;
                                        if (i2 >= 20) {
                                            x.c("end!", new Object[0]);
                                            next = null;
                                            break;
                                        }
                                        i2 = i;
                                    }
                                }
                                if (next == null) {
                                    x.c("proc state is unvisiable!", new Object[0]);
                                } else if (next.pid != Process.myPid()) {
                                    x.c("not mind proc!", next.processName);
                                } else {
                                    x.a("found visiable anr , start to process!", new Object[0]);
                                    File file = new File(this.c.getFilesDir(), "bugly/bugly_trace_" + jCurrentTimeMillis + ".txt");
                                    a aVar = new a();
                                    aVar.c = jCurrentTimeMillis;
                                    aVar.d = file.getAbsolutePath();
                                    aVar.f3409a = next.processName;
                                    aVar.f = next.shortMsg;
                                    aVar.e = next.longMsg;
                                    aVar.f3410b = mapA;
                                    if (mapA != null) {
                                        for (String str2 : mapA.keySet()) {
                                            if (str2.startsWith("main(")) {
                                                aVar.g = mapA.get(str2);
                                            }
                                        }
                                    }
                                    Object[] objArr = new Object[6];
                                    objArr[0] = Long.valueOf(aVar.c);
                                    objArr[1] = aVar.d;
                                    objArr[2] = aVar.f3409a;
                                    objArr[3] = aVar.f;
                                    objArr[4] = aVar.e;
                                    objArr[5] = Integer.valueOf(aVar.f3410b == null ? 0 : aVar.f3410b.size());
                                    x.c("anr tm:%d\ntr:%s\nproc:%s\nsMsg:%s\n lMsg:%s\n threads:%d", objArr);
                                    if (!this.f.b()) {
                                        x.e("crash report sync remote fail, will not upload to Bugly , print local for helpful!", new Object[0]);
                                        com.tencent.bugly.crashreport.crash.b.a("ANR", z.a(), aVar.f3409a, "main", aVar.e, null);
                                    } else if (this.f.c().j) {
                                        x.a("found visiable anr , start to upload!", new Object[0]);
                                        CrashDetailBean crashDetailBeanA = a(aVar);
                                        if (crashDetailBeanA == null) {
                                            x.e("pack anr fail!", new Object[0]);
                                        } else {
                                            c.a().a(crashDetailBeanA);
                                            if (crashDetailBeanA.f3401a >= 0) {
                                                x.a("backup anr record success!", new Object[0]);
                                            } else {
                                                x.d("backup anr record fail!", new Object[0]);
                                            }
                                            if (str != null && new File(str).exists()) {
                                                this.f3411a.set(3);
                                                if (a(str, aVar.d, aVar.f3409a)) {
                                                    x.a("backup trace success", new Object[0]);
                                                }
                                            }
                                            com.tencent.bugly.crashreport.crash.b.a("ANR", z.a(), aVar.f3409a, "main", aVar.e, crashDetailBeanA);
                                            if (!this.h.a(crashDetailBeanA)) {
                                                this.h.a(crashDetailBeanA, 3000L, true);
                                            }
                                            this.h.b(crashDetailBeanA);
                                        }
                                    } else {
                                        x.d("ANR Report is closed!", new Object[0]);
                                    }
                                    this.f3411a.set(0);
                                    return;
                                }
                            }
                        } catch (Throwable th) {
                            x.a(th);
                            x.e("get all thread stack fail!", new Object[0]);
                        }
                    }
                    this.f3411a.set(0);
                } catch (Throwable th2) {
                    this.f3411a.set(0);
                    throw th2;
                }
            } catch (Throwable th3) {
                if (!x.a(th3)) {
                    th3.printStackTrace();
                }
                x.e("handle anr error %s", th3.getClass().toString());
            }
        }
    }

    private synchronized void c() {
        if (e()) {
            x.d("start when started!", new Object[0]);
            return;
        }
        this.i = new FileObserver("/data/anr/", 8) { // from class: com.tencent.bugly.crashreport.crash.anr.b.1
            @Override // android.os.FileObserver
            public final void onEvent(int i, String str) {
                if (str == null) {
                    return;
                }
                String str2 = "/data/anr/" + str;
                if (!str2.contains("trace")) {
                    x.d("not anr file %s", str2);
                } else {
                    b.this.a(str2);
                }
            }
        };
        try {
            this.i.startWatching();
            x.a("start anr monitor!", new Object[0]);
            this.e.a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.anr.b.2
                @Override // java.lang.Runnable
                public final void run() {
                    b.this.b();
                }
            });
        } catch (Throwable th) {
            this.i = null;
            x.d("start anr monitor failed!", new Object[0]);
            if (x.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private synchronized void d() {
        if (!e()) {
            x.d("close when closed!", new Object[0]);
            return;
        }
        try {
            this.i.stopWatching();
            this.i = null;
            x.d("close anr monitor!", new Object[0]);
        } catch (Throwable th) {
            x.d("stop anr monitor failed!", new Object[0]);
            if (x.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized boolean e() {
        return this.i != null;
    }

    private synchronized void b(boolean z) {
        try {
            if (z) {
                c();
            } else {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized boolean f() {
        return this.j;
    }

    private synchronized void c(boolean z) {
        if (this.j != z) {
            x.a("user change anr %b", Boolean.valueOf(z));
            this.j = z;
        }
    }

    public final void a(boolean z) {
        c(z);
        boolean zF = f();
        com.tencent.bugly.crashreport.common.strategy.a aVarA = com.tencent.bugly.crashreport.common.strategy.a.a();
        if (aVarA != null) {
            zF = zF && aVarA.c().g;
        }
        if (zF != e()) {
            x.a("anr changed to %b", Boolean.valueOf(zF));
            b(zF);
        }
    }

    protected final void b() {
        long jB = z.b() - c.g;
        File file = new File(this.g);
        if (file.exists() && file.isDirectory()) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    int i = 0;
                    for (File file2 : fileArrListFiles) {
                        String name = file2.getName();
                        if (name.startsWith("bugly_trace_")) {
                            try {
                                int iIndexOf = name.indexOf(".txt");
                                if (iIndexOf <= 0 || Long.parseLong(name.substring(12, iIndexOf)) < jB) {
                                    if (file2.delete()) {
                                        i++;
                                    }
                                }
                            } catch (Throwable unused) {
                                x.c("Trace file that has invalid format: " + name, new Object[0]);
                            }
                        }
                    }
                    x.c("Number of overdue trace files that has deleted: " + i, new Object[0]);
                }
            } catch (Throwable th) {
                x.a(th);
            }
        }
    }

    public final synchronized void a(StrategyBean strategyBean) {
        if (strategyBean == null) {
            return;
        }
        if (strategyBean.j != e()) {
            x.d("server anr changed to %b", Boolean.valueOf(strategyBean.j));
        }
        boolean z = strategyBean.j && f();
        if (z != e()) {
            x.a("anr changed to %b", Boolean.valueOf(z));
            b(z);
        }
    }
}
