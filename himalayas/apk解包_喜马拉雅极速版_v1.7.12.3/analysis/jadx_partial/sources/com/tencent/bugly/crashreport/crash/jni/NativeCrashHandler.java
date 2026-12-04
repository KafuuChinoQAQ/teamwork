package com.tencent.bugly.crashreport.crash.jni;

import android.annotation.SuppressLint;
import android.content.Context;
import com.handmark.pulltorefresh.library.BuildConfig;
import com.tencent.bugly.Bugly;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.c;
import com.tencent.bugly.proguard.w;
import com.tencent.bugly.proguard.x;
import com.tencent.bugly.proguard.y;
import com.tencent.bugly.proguard.z;
import com.tencent.smtt.utils.TbsLog;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class NativeCrashHandler implements com.tencent.bugly.crashreport.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static NativeCrashHandler f3434a = null;
    private static boolean l = false;
    private static boolean m = false;
    private static boolean o = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f3435b;
    private final com.tencent.bugly.crashreport.common.info.a c;
    private final w d;
    private NativeExceptionHandler e;
    private String f;
    private final boolean g;
    private boolean h = false;
    private boolean i = false;
    private boolean j = false;
    private boolean k = false;
    private com.tencent.bugly.crashreport.crash.b n;

    protected native boolean appendNativeLog(String str, String str2, String str3);

    protected native boolean appendWholeNativeLog(String str);

    protected native String getNativeKeyValueList();

    protected native String getNativeLog();

    protected native boolean putNativeKeyValue(String str, String str2);

    protected native String regist(String str, boolean z, int i);

    protected native String removeNativeKeyValue(String str);

    protected native void setNativeInfo(int i, String str);

    protected native void testCrash();

    protected native String unregist();

    static /* synthetic */ boolean a(NativeCrashHandler nativeCrashHandler, int i, String str) {
        return nativeCrashHandler.a(TbsLog.TBSLOG_CODE_SDK_INIT, str);
    }

    @SuppressLint({"SdCardPath"})
    private NativeCrashHandler(Context context, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.crash.b bVar, w wVar, boolean z, String str) {
        this.f3435b = z.a(context);
        try {
            if (z.a(str)) {
                str = context.getDir("bugly", 0).getAbsolutePath();
            }
        } catch (Throwable unused) {
            str = "/data/data/" + com.tencent.bugly.crashreport.common.info.a.a(context).c + "/app_bugly";
        }
        this.n = bVar;
        this.f = str;
        this.c = aVar;
        this.d = wVar;
        this.g = z;
        this.e = new a(context, aVar, bVar, com.tencent.bugly.crashreport.common.strategy.a.a());
    }

    public static synchronized NativeCrashHandler getInstance(Context context, com.tencent.bugly.crashreport.common.info.a aVar, com.tencent.bugly.crashreport.crash.b bVar, com.tencent.bugly.crashreport.common.strategy.a aVar2, w wVar, boolean z, String str) {
        if (f3434a == null) {
            f3434a = new NativeCrashHandler(context, aVar, bVar, wVar, z, str);
        }
        return f3434a;
    }

    public static synchronized NativeCrashHandler getInstance() {
        return f3434a;
    }

    public synchronized String getDumpFilePath() {
        return this.f;
    }

    public synchronized void setDumpFilePath(String str) {
        this.f = str;
    }

    public static void setShouldHandleInJava(boolean z) {
        o = z;
        NativeCrashHandler nativeCrashHandler = f3434a;
        if (nativeCrashHandler != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(z);
            nativeCrashHandler.a(TbsLog.TBSLOG_CODE_SDK_INIT, sb.toString());
        }
    }

    public static boolean isShouldHandleInJava() {
        return o;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x007f A[Catch: Throwable -> 0x008d, all -> 0x019f, TryCatch #0 {Throwable -> 0x008d, blocks: (B:21:0x0075, B:23:0x007f, B:24:0x0081, B:26:0x008b), top: B:67:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x008b A[Catch: Throwable -> 0x008d, all -> 0x019f, TRY_LEAVE, TryCatch #0 {Throwable -> 0x008d, blocks: (B:21:0x0075, B:23:0x007f, B:24:0x0081, B:26:0x008b), top: B:67:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0091 A[Catch: Throwable -> 0x00c0, all -> 0x019f, TryCatch #1 {Throwable -> 0x00c0, blocks: (B:11:0x0015, B:13:0x001d, B:15:0x004f, B:16:0x005c, B:27:0x008d, B:29:0x0091, B:31:0x00a0, B:33:0x00a4, B:35:0x00b3, B:34:0x00ac, B:30:0x0099, B:17:0x0061, B:19:0x0067), top: B:69:0x0015, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[Catch: Throwable -> 0x00c0, all -> 0x019f, TryCatch #1 {Throwable -> 0x00c0, blocks: (B:11:0x0015, B:13:0x001d, B:15:0x004f, B:16:0x005c, B:27:0x008d, B:29:0x0091, B:31:0x00a0, B:33:0x00a4, B:35:0x00b3, B:34:0x00ac, B:30:0x0099, B:17:0x0061, B:19:0x0067), top: B:69:0x0015, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a4 A[Catch: Throwable -> 0x00c0, all -> 0x019f, TryCatch #1 {Throwable -> 0x00c0, blocks: (B:11:0x0015, B:13:0x001d, B:15:0x004f, B:16:0x005c, B:27:0x008d, B:29:0x0091, B:31:0x00a0, B:33:0x00a4, B:35:0x00b3, B:34:0x00ac, B:30:0x0099, B:17:0x0061, B:19:0x0067), top: B:69:0x0015, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac A[Catch: Throwable -> 0x00c0, all -> 0x019f, TryCatch #1 {Throwable -> 0x00c0, blocks: (B:11:0x0015, B:13:0x001d, B:15:0x004f, B:16:0x005c, B:27:0x008d, B:29:0x0091, B:31:0x00a0, B:33:0x00a4, B:35:0x00b3, B:34:0x00ac, B:30:0x0099, B:17:0x0061, B:19:0x0067), top: B:69:0x0015, outer: #3 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private synchronized void a(boolean z) {
        StringBuilder sb;
        if (this.j) {
            x.d("[Native] Native crash report has already registered.", new Object[0]);
            return;
        }
        if (this.i) {
            try {
                String strRegist = regist(this.f, z, 1);
                if (strRegist != null) {
                    x.a("[Native] Native Crash Report enable.", new Object[0]);
                    x.c("[Native] Check extra jni for Bugly NDK v%s", strRegist);
                    String strReplace = BuildConfig.VERSION_NAME.replace(".", "");
                    String strReplace2 = "2.3.0".replace(".", "");
                    String strReplace3 = strRegist.replace(".", "");
                    try {
                        if (strReplace3.length() != 2) {
                            if (strReplace3.length() == 1) {
                                sb = new StringBuilder();
                                sb.append(strReplace3);
                                sb.append("00");
                            }
                            if (Integer.parseInt(strReplace3) >= Integer.parseInt(strReplace)) {
                                l = true;
                            }
                            if (Integer.parseInt(strReplace3) >= Integer.parseInt(strReplace2)) {
                                m = true;
                            }
                            if (m) {
                                x.a("[Native] Info setting jni can be accessed.", new Object[0]);
                            } else {
                                x.d("[Native] Info setting jni can not be accessed.", new Object[0]);
                            }
                            if (l) {
                                x.a("[Native] Extra jni can be accessed.", new Object[0]);
                            } else {
                                x.d("[Native] Extra jni can not be accessed.", new Object[0]);
                            }
                            this.c.n = strRegist;
                            y.a(l);
                            this.j = true;
                            return;
                        }
                        sb = new StringBuilder();
                        sb.append(strReplace3);
                        sb.append(com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                        if (Integer.parseInt(strReplace3) >= Integer.parseInt(strReplace)) {
                            l = true;
                        }
                        if (Integer.parseInt(strReplace3) >= Integer.parseInt(strReplace2)) {
                            m = true;
                        }
                    } catch (Throwable unused) {
                    }
                    strReplace3 = sb.toString();
                    if (m) {
                        x.a("[Native] Info setting jni can be accessed.", new Object[0]);
                    } else {
                        x.d("[Native] Info setting jni can not be accessed.", new Object[0]);
                    }
                    if (l) {
                        x.a("[Native] Extra jni can be accessed.", new Object[0]);
                    } else {
                        x.d("[Native] Extra jni can not be accessed.", new Object[0]);
                    }
                    this.c.n = strRegist;
                    y.a(l);
                    this.j = true;
                    return;
                }
            } catch (Throwable unused2) {
                x.c("[Native] Failed to load Bugly SO file.", new Object[0]);
            }
        } else if (this.h) {
            try {
                Class[] clsArr = {String.class, String.class, Integer.TYPE, Integer.TYPE};
                Object[] objArr = new Object[4];
                objArr[0] = this.f;
                objArr[1] = com.tencent.bugly.crashreport.common.info.b.a(this.f3435b, false);
                objArr[2] = Integer.valueOf(z ? 1 : 5);
                objArr[3] = 1;
                String str = (String) z.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "registNativeExceptionHandler2", null, clsArr, objArr);
                if (str == null) {
                    Class[] clsArr2 = {String.class, String.class, Integer.TYPE};
                    com.tencent.bugly.crashreport.common.info.a.b();
                    str = (String) z.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "registNativeExceptionHandler", null, clsArr2, new Object[]{this.f, com.tencent.bugly.crashreport.common.info.b.a(this.f3435b, false), Integer.valueOf(com.tencent.bugly.crashreport.common.info.a.K())});
                }
                if (str != null) {
                    this.j = true;
                    com.tencent.bugly.crashreport.common.info.a.b().n = str;
                    Boolean bool = (Boolean) z.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "checkExtraJni", null, new Class[]{String.class}, new Object[]{str});
                    if (bool != null) {
                        boolean zBooleanValue = bool.booleanValue();
                        l = zBooleanValue;
                        y.a(zBooleanValue);
                    }
                    z.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", null, new Class[]{Boolean.TYPE}, new Object[]{true});
                    z.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "setLogMode", null, new Class[]{Integer.TYPE}, new Object[]{Integer.valueOf(z ? 1 : 5)});
                    return;
                }
            } catch (Throwable unused3) {
            }
        }
        this.i = false;
        this.h = false;
    }

    public synchronized void startNativeMonitor() {
        if (!this.i && !this.h) {
            String str = "Bugly";
            boolean z = !z.a(this.c.m);
            String str2 = this.c.m;
            if (z) {
                str = str2;
            } else {
                this.c.getClass();
            }
            this.i = a(str, z);
            if (this.i || this.h) {
                a(this.g);
                if (l) {
                    setNativeAppVersion(this.c.j);
                    setNativeAppChannel(this.c.l);
                    setNativeAppPackage(this.c.c);
                    setNativeUserId(this.c.g());
                    setNativeIsAppForeground(this.c.a());
                    setNativeLaunchTime(this.c.f3391a);
                }
                return;
            }
            return;
        }
        a(this.g);
    }

    public void checkUploadRecordCrash() {
        this.d.a(new Runnable() { // from class: com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler.1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (z.a(NativeCrashHandler.this.f3435b, "native_record_lock", 10000L)) {
                    if (!NativeCrashHandler.o) {
                        NativeCrashHandler.a(NativeCrashHandler.this, TbsLog.TBSLOG_CODE_SDK_INIT, Bugly.SDK_IS_DEV);
                    }
                    CrashDetailBean crashDetailBeanA = b.a(NativeCrashHandler.this.f3435b, NativeCrashHandler.this.f, NativeCrashHandler.this.e);
                    if (crashDetailBeanA != null) {
                        x.a("[Native] Get crash from native record.", new Object[0]);
                        if (!NativeCrashHandler.this.n.a(crashDetailBeanA)) {
                            NativeCrashHandler.this.n.a(crashDetailBeanA, 3000L, false);
                        }
                        b.a(false, NativeCrashHandler.this.f);
                    }
                    NativeCrashHandler.this.a();
                    z.b(NativeCrashHandler.this.f3435b, "native_record_lock");
                    return;
                }
                x.a("[Native] Failed to lock file for handling native crash record.", new Object[0]);
            }
        });
    }

    private static boolean a(String str, boolean z) {
        boolean z2;
        try {
            x.a("[Native] Trying to load so: %s", str);
            if (z) {
                System.load(str);
            } else {
                System.loadLibrary(str);
            }
            try {
                x.a("[Native] Successfully loaded SO: %s", str);
                return true;
            } catch (Throwable th) {
                th = th;
                z2 = true;
                x.d(th.getMessage(), new Object[0]);
                x.d("[Native] Failed to load so: %s", str);
                return z2;
            }
        } catch (Throwable th2) {
            th = th2;
            z2 = false;
        }
    }

    private synchronized void c() {
        if (!this.j) {
            x.d("[Native] Native crash report has already unregistered.", new Object[0]);
            return;
        }
        try {
            if (unregist() != null) {
                x.a("[Native] Successfully closed native crash report.", new Object[0]);
                this.j = false;
                return;
            }
            try {
                z.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "enableHandler", null, new Class[]{Boolean.TYPE}, new Object[]{false});
                this.j = false;
                x.a("[Native] Successfully closed native crash report.", new Object[0]);
                return;
            } catch (Throwable unused) {
                x.c("[Native] Failed to close native crash report.", new Object[0]);
                this.i = false;
                this.h = false;
                return;
            }
        } catch (Throwable unused2) {
            x.c("[Native] Failed to close native crash report.", new Object[0]);
        }
        throw th;
    }

    public void testNativeCrash() {
        if (!this.i) {
            x.d("[Native] Bugly SO file has not been load.", new Object[0]);
        } else {
            testCrash();
        }
    }

    public void testNativeCrash(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        sb.append(z);
        a(16, sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z2);
        a(17, sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(z3);
        a(18, sb3.toString());
        testNativeCrash();
    }

    public NativeExceptionHandler getNativeExceptionHandler() {
        return this.e;
    }

    protected final void a() {
        long jB = z.b() - c.g;
        long jB2 = z.b() + 86400000;
        File file = new File(this.f);
        if (file.exists() && file.isDirectory()) {
            try {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                    int i = 0;
                    int i2 = 0;
                    for (File file2 : fileArrListFiles) {
                        long jLastModified = file2.lastModified();
                        if (jLastModified < jB || jLastModified >= jB2) {
                            x.a("[Native] Delete record file: %s", file2.getAbsolutePath());
                            i++;
                            if (file2.delete()) {
                                i2++;
                            }
                        }
                    }
                    x.c("[Native] Number of record files overdue: %d, has deleted: %d", Integer.valueOf(i), Integer.valueOf(i2));
                }
            } catch (Throwable th) {
                x.a(th);
            }
        }
    }

    public void removeEmptyNativeRecordFiles() {
        b.c(this.f);
    }

    private synchronized void b(boolean z) {
        try {
            if (z) {
                startNativeMonitor();
            } else {
                c();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean isUserOpened() {
        return this.k;
    }

    private synchronized void c(boolean z) {
        if (this.k != z) {
            x.a("user change native %b", Boolean.valueOf(z));
            this.k = z;
        }
    }

    public synchronized void setUserOpened(boolean z) {
        c(z);
        boolean zIsUserOpened = isUserOpened();
        com.tencent.bugly.crashreport.common.strategy.a aVarA = com.tencent.bugly.crashreport.common.strategy.a.a();
        if (aVarA != null) {
            zIsUserOpened = zIsUserOpened && aVarA.c().g;
        }
        if (zIsUserOpened != this.j) {
            x.a("native changed to %b", Boolean.valueOf(zIsUserOpened));
            b(zIsUserOpened);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x0031 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x000b, B:8:0x001a, B:10:0x0026, B:14:0x002d, B:16:0x0031), top: B:22:0x0005 }] */
    public synchronized void onStrategyChanged(StrategyBean strategyBean) {
        boolean z;
        if (strategyBean != null) {
            if (strategyBean.g != this.j) {
                x.d("server native changed to %b", Boolean.valueOf(strategyBean.g));
            }
            if (com.tencent.bugly.crashreport.common.strategy.a.a().c().g || !this.k) {
                z = false;
            } else {
                z = true;
            }
            if (z != this.j) {
                x.a("native changed to %b", Boolean.valueOf(z));
                b(z);
            }
        } else {
            if (com.tencent.bugly.crashreport.common.strategy.a.a().c().g) {
                z = false;
            } else {
                z = false;
            }
            if (z != this.j) {
                x.a("native changed to %b", Boolean.valueOf(z));
                b(z);
            }
        }
        throw th;
    }

    @Override // com.tencent.bugly.crashreport.a
    public boolean appendLogToNative(String str, String str2, String str3) {
        if ((!this.h && !this.i) || !l || str == null || str2 == null || str3 == null) {
            return false;
        }
        try {
            if (this.i) {
                return appendNativeLog(str, str2, str3);
            }
            Boolean bool = (Boolean) z.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "appendNativeLog", null, new Class[]{String.class, String.class, String.class}, new Object[]{str, str2, str3});
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (UnsatisfiedLinkError unused) {
            l = false;
            return false;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    @Override // com.tencent.bugly.crashreport.a
    public String getLogFromNative() {
        if ((!this.h && !this.i) || !l) {
            return null;
        }
        try {
            if (this.i) {
                return getNativeLog();
            }
            return (String) z.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "getNativeLog", null, null, null);
        } catch (UnsatisfiedLinkError unused) {
            l = false;
            return null;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public boolean putKeyValueToNative(String str, String str2) {
        if ((!this.h && !this.i) || !l || str == null || str2 == null) {
            return false;
        }
        try {
            if (this.i) {
                return putNativeKeyValue(str, str2);
            }
            Boolean bool = (Boolean) z.a("com.tencent.feedback.eup.jni.NativeExceptionUpload", "putNativeKeyValue", null, new Class[]{String.class, String.class}, new Object[]{str, str2});
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (UnsatisfiedLinkError unused) {
            l = false;
            return false;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    private boolean a(int i, String str) {
        if (!this.i || !m) {
            return false;
        }
        try {
            setNativeInfo(i, str);
            return true;
        } catch (UnsatisfiedLinkError unused) {
            m = false;
            return false;
        } catch (Throwable th) {
            if (!x.a(th)) {
                th.printStackTrace();
            }
            return false;
        }
    }

    public boolean filterSigabrtSysLog() {
        return a(TbsLog.TBSLOG_CODE_SDK_LOAD_ERROR, "true");
    }

    public boolean setNativeAppVersion(String str) {
        return a(10, str);
    }

    public boolean setNativeAppChannel(String str) {
        return a(12, str);
    }

    public boolean setNativeAppPackage(String str) {
        return a(13, str);
    }

    public boolean setNativeUserId(String str) {
        return a(11, str);
    }

    @Override // com.tencent.bugly.crashreport.a
    public boolean setNativeIsAppForeground(boolean z) {
        return a(14, z ? "true" : Bugly.SDK_IS_DEV);
    }

    public boolean setNativeLaunchTime(long j) {
        try {
            return a(15, String.valueOf(j));
        } catch (NumberFormatException e) {
            if (x.a(e)) {
                return false;
            }
            e.printStackTrace();
            return false;
        }
    }
}
