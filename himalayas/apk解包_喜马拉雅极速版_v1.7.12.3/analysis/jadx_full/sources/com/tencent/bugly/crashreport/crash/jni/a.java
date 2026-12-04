package com.tencent.bugly.crashreport.crash.jni;

import android.content.Context;
import com.tencent.bugly.crashreport.common.info.AppInfo;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.c;
import com.tencent.bugly.proguard.x;
import com.tencent.bugly.proguard.y;
import com.tencent.bugly.proguard.z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a implements NativeExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.tencent.bugly.crashreport.crash.b f3438b;
    private final com.tencent.bugly.crashreport.common.info.a c;
    private final com.tencent.bugly.crashreport.common.strategy.a d;

    public a(Context context, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.crash.b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar2) {
        this.f3437a = context;
        this.f3438b = bVar;
        this.c = aVar;
        this.d = aVar2;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final CrashDetailBean packageCrashDatas(String str, String str2, long j, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, byte[] bArr, Map<String, String> map, boolean z, boolean z2) {
        int i;
        String str12;
        int iIndexOf;
        boolean zK = c.a().k();
        if (zK) {
            x.e("This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful!", new Object[0]);
        }
        CrashDetailBean crashDetailBean = new CrashDetailBean();
        crashDetailBean.f3402b = 1;
        crashDetailBean.e = this.c.h();
        crashDetailBean.f = this.c.j;
        crashDetailBean.g = this.c.w();
        crashDetailBean.m = this.c.g();
        crashDetailBean.n = str3;
        crashDetailBean.o = zK ? " This Crash Caused By ANR , PLS To Fix ANR , This Trace May Be Not Useful![Bugly]" : "";
        crashDetailBean.p = str4;
        crashDetailBean.q = str5 == null ? "" : str5;
        crashDetailBean.r = j;
        crashDetailBean.u = z.b(crashDetailBean.q.getBytes());
        crashDetailBean.A = str;
        crashDetailBean.B = str2;
        crashDetailBean.I = this.c.y();
        crashDetailBean.h = this.c.v();
        crashDetailBean.i = this.c.J();
        crashDetailBean.v = str8;
        NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
        String dumpFilePath = nativeCrashHandler != null ? nativeCrashHandler.getDumpFilePath() : null;
        String strA = b.a(dumpFilePath, str8);
        if (!z.a(strA)) {
            crashDetailBean.U = strA;
        }
        crashDetailBean.V = b.b(dumpFilePath);
        crashDetailBean.w = b.a(str9, c.e, null, false);
        crashDetailBean.x = b.a(str10, c.e, null, true);
        crashDetailBean.J = str7;
        crashDetailBean.K = str6;
        crashDetailBean.L = str11;
        crashDetailBean.F = this.c.p();
        crashDetailBean.G = this.c.o();
        crashDetailBean.H = this.c.q();
        if (z) {
            crashDetailBean.C = com.tencent.bugly.crashreport.common.info.b.k();
            crashDetailBean.D = com.tencent.bugly.crashreport.common.info.b.i();
            crashDetailBean.E = com.tencent.bugly.crashreport.common.info.b.m();
            if (crashDetailBean.w == null) {
                crashDetailBean.w = z.a(this.f3437a, c.e, (String) null);
            }
            crashDetailBean.y = y.a();
            crashDetailBean.M = this.c.f3391a;
            crashDetailBean.N = this.c.a();
            crashDetailBean.P = this.c.H();
            crashDetailBean.Q = this.c.I();
            crashDetailBean.R = this.c.B();
            crashDetailBean.S = this.c.G();
            crashDetailBean.z = z.a(c.f, false);
            int iIndexOf2 = crashDetailBean.q.indexOf("java:\n");
            if (iIndexOf2 > 0 && (i = iIndexOf2 + 6) < crashDetailBean.q.length()) {
                String strSubstring = crashDetailBean.q.substring(i, crashDetailBean.q.length() - 1);
                if (strSubstring.length() > 0 && crashDetailBean.z.containsKey(crashDetailBean.B) && (iIndexOf = (str12 = crashDetailBean.z.get(crashDetailBean.B)).indexOf(strSubstring)) > 0) {
                    String strSubstring2 = str12.substring(iIndexOf);
                    crashDetailBean.z.put(crashDetailBean.B, strSubstring2);
                    crashDetailBean.q = crashDetailBean.q.substring(0, i);
                    crashDetailBean.q += strSubstring2;
                }
            }
            if (str == null) {
                crashDetailBean.A = this.c.d;
            }
            this.f3438b.c(crashDetailBean);
        } else {
            crashDetailBean.C = -1L;
            crashDetailBean.D = -1L;
            crashDetailBean.E = -1L;
            if (crashDetailBean.w == null) {
                crashDetailBean.w = "this crash is occurred at last process! Log is miss, when get an terrible ABRT Native Exception etc.";
            }
            crashDetailBean.M = -1L;
            crashDetailBean.P = -1;
            crashDetailBean.Q = -1;
            crashDetailBean.R = map;
            crashDetailBean.S = this.c.G();
            crashDetailBean.z = null;
            if (str == null) {
                crashDetailBean.A = "unknown(record)";
            }
            if (bArr != null) {
                crashDetailBean.y = bArr;
            }
        }
        return crashDetailBean;
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final void handleNativeException(int i, int i2, long j, long j2, String str, String str2, String str3, String str4, int i3, String str5, int i4, int i5, int i6, String str6, String str7) {
        x.a("Native Crash Happen v1", new Object[0]);
        handleNativeException2(i, i2, j, j2, str, str2, str3, str4, i3, str5, i4, i5, i6, str6, str7, null);
    }

    @Override // com.tencent.bugly.crashreport.crash.jni.NativeExceptionHandler
    public final void handleNativeException2(int i, int i2, long j, long j2, String str, String str2, String str3, String str4, int i3, String str5, int i4, int i5, int i6, String str6, String str7, String[] strArr) {
        String str8;
        String str9;
        String str10;
        boolean z;
        String str11;
        String str12;
        boolean z2;
        String str13;
        boolean z3;
        x.a("Native Crash Happen v2", new Object[0]);
        try {
            String strA = b.a(str3);
            String strA2 = "UNKNOWN";
            if (i3 > 0) {
                str9 = str + "(" + str5 + ")";
                str8 = "UNKNOWN";
                str10 = "KERNEL";
            } else {
                if (i4 > 0) {
                    Context context = this.f3437a;
                    strA2 = AppInfo.a(i4);
                }
                if (strA2.equals(String.valueOf(i4))) {
                    str8 = strA2;
                    str9 = str;
                    str10 = str5;
                } else {
                    str8 = strA2 + "(" + i4 + ")";
                    str9 = str;
                    str10 = str5;
                }
            }
            HashMap map = new HashMap();
            if (strArr != null) {
                for (int i7 = 0; i7 < strArr.length; i7++) {
                    String str14 = strArr[i7];
                    if (str14 != null) {
                        x.a("Extra message[%d]: %s", Integer.valueOf(i7), str14);
                        String[] strArrSplit = str14.split("=");
                        if (strArrSplit.length == 2) {
                            map.put(strArrSplit[0], strArrSplit[1]);
                        } else {
                            x.d("bad extraMsg %s", str14);
                        }
                    }
                }
            } else {
                x.c("not found extraMsg", new Object[0]);
            }
            String str15 = (String) map.get("HasPendingException");
            if (str15 == null || !str15.equals("true")) {
                z = false;
            } else {
                x.a("Native crash happened with a Java pending exception.", new Object[0]);
                z = true;
            }
            String str16 = (String) map.get("ExceptionProcessName");
            if (str16 == null || str16.length() == 0) {
                str11 = this.c.d;
            } else {
                x.c("Name of crash process: %s", str16);
                str11 = str16;
            }
            String str17 = (String) map.get("ExceptionThreadName");
            if (str17 == null || str17.length() == 0) {
                Thread threadCurrentThread = Thread.currentThread();
                str12 = threadCurrentThread.getName() + "(" + threadCurrentThread.getId() + ")";
            } else {
                x.c("Name of crash thread: %s", str17);
                Iterator<Thread> it = Thread.getAllStackTraces().keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str13 = str17;
                        z3 = false;
                        break;
                    }
                    Thread next = it.next();
                    if (next.getName().equals(str17)) {
                        str13 = str17 + "(" + next.getId() + ")";
                        z3 = true;
                        break;
                    }
                }
                str12 = z3 ? str13 : str13 + "(" + i2 + ")";
            }
            long j3 = (j * 1000) + (j2 / 1000);
            String str18 = (String) map.get("SysLogPath");
            String str19 = (String) map.get("JniLogPath");
            if (!this.d.b()) {
                x.d("no remote but still store!", new Object[0]);
            }
            if (!this.d.c().g && this.d.b()) {
                x.e("crash report was closed by remote , will not upload to Bugly , print local for helpful!", new Object[0]);
                com.tencent.bugly.crashreport.crash.b.a("NATIVE_CRASH", z.a(), str11, str12, str9 + "\n" + str2 + "\n" + strA, null);
                z.b(str4);
                return;
            }
            String str20 = str9;
            try {
                CrashDetailBean crashDetailBeanPackageCrashDatas = packageCrashDatas(str11, str12, j3, str9, str2, strA, str10, str8, str4, str18, str19, str7, null, null, true, z);
                if (crashDetailBeanPackageCrashDatas == null) {
                    x.e("pkg crash datas fail!", new Object[0]);
                    return;
                }
                com.tencent.bugly.crashreport.crash.b.a("NATIVE_CRASH", z.a(), str11, str12, str20 + "\n" + str2 + "\n" + strA, crashDetailBeanPackageCrashDatas);
                try {
                    boolean z4 = this.f3438b.a(crashDetailBeanPackageCrashDatas, i3) ? false : true;
                    String dumpFilePath = null;
                    NativeCrashHandler nativeCrashHandler = NativeCrashHandler.getInstance();
                    if (nativeCrashHandler != null) {
                        dumpFilePath = nativeCrashHandler.getDumpFilePath();
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    b.a(z2, dumpFilePath);
                    if (z4) {
                        this.f3438b.a(crashDetailBeanPackageCrashDatas, 3000L, z2);
                    }
                    this.f3438b.b(crashDetailBeanPackageCrashDatas);
                    return;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (x.a(th)) {
            return;
        }
        th.printStackTrace();
    }
}
