package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f3507a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SimpleDateFormat f3508b = null;
    private static int c = 5120;
    private static StringBuilder d = null;
    private static StringBuilder e = null;
    private static boolean f = false;
    private static a g = null;
    private static String h = null;
    private static String i = null;
    private static Context j = null;
    private static String k = null;
    private static boolean l = false;
    private static boolean m = false;
    private static int n;
    private static final Object o = new Object();

    static /* synthetic */ boolean b(boolean z) {
        f = false;
        return false;
    }

    static {
        try {
            f3508b = new SimpleDateFormat("MM-dd HH:mm:ss");
        } catch (Throwable unused) {
        }
    }

    private static boolean b(String str, String str2, String str3) {
        try {
            com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
            if (aVarB == null || aVarB.D == null) {
                return false;
            }
            return aVarB.D.appendLogToNative(str, str2, str3);
        } catch (Throwable th) {
            if (x.a(th)) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private static String f() {
        try {
            com.tencent.bugly.crashreport.common.info.a aVarB = com.tencent.bugly.crashreport.common.info.a.b();
            if (aVarB == null || aVarB.D == null) {
                return null;
            }
            return aVarB.D.getLogFromNative();
        } catch (Throwable th) {
            if (x.a(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public static synchronized void a(Context context) {
        if (l || context == null || !f3507a) {
            return;
        }
        try {
            e = new StringBuilder(0);
            d = new StringBuilder(0);
            j = context;
            com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context);
            h = aVarA.d;
            aVarA.getClass();
            i = "";
            k = j.getFilesDir().getPath() + "/buglylog_" + h + "_" + i + ".txt";
            n = Process.myPid();
        } catch (Throwable unused) {
        }
        l = true;
    }

    public static void a(int i2) {
        synchronized (o) {
            c = i2;
            if (i2 < 0) {
                c = 0;
            } else if (i2 > 10240) {
                c = 10240;
            }
        }
    }

    public static void a(boolean z) {
        x.a("[LogUtil] Whether can record user log into native: " + z, new Object[0]);
        m = z;
    }

    public static void a(String str, String str2, Throwable th) {
        if (th == null) {
            return;
        }
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        a(str, str2, message + '\n' + z.b(th));
    }

    public static synchronized void a(String str, String str2, String str3) {
        if (l && f3507a) {
            if (m && b(str, str2, str3)) {
                return;
            }
            long jMyTid = Process.myTid();
            d.setLength(0);
            if (str3.length() > 30720) {
                str3 = str3.substring(str3.length() - 30720, str3.length() - 1);
            }
            Date date = new Date();
            String string = f3508b != null ? f3508b.format(date) : date.toString();
            StringBuilder sb = d;
            sb.append(string);
            sb.append(" ");
            sb.append(n);
            sb.append(" ");
            sb.append(jMyTid);
            sb.append(" ");
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            sb.append(": ");
            sb.append(str3);
            sb.append("\u0001\r\n");
            String string2 = d.toString();
            synchronized (o) {
                e.append(string2);
                if (e.length() <= c) {
                    return;
                }
                if (f) {
                    return;
                }
                f = true;
                w.a().a(new Runnable() { // from class: com.tencent.bugly.proguard.y.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        synchronized (y.o) {
                            try {
                                if (y.g == null) {
                                    a unused = y.g = new a(y.k);
                                } else if (y.g.f3510b == null || y.g.f3510b.length() + ((long) y.e.length()) > y.g.e) {
                                    y.g.a();
                                }
                                if (y.g.a(y.e.toString())) {
                                    y.e.setLength(0);
                                    y.b(false);
                                }
                            } catch (Throwable unused2) {
                            }
                        }
                    }
                });
            }
        }
    }

    public static byte[] a() {
        if (!f3507a) {
            return null;
        }
        if (m) {
            x.a("[LogUtil] Get user log from native.", new Object[0]);
            String strF = f();
            if (strF != null) {
                x.a("[LogUtil] Got user log from native: %d bytes", Integer.valueOf(strF.length()));
                return z.a((File) null, strF, "BuglyNativeLog.txt");
            }
        }
        StringBuilder sb = new StringBuilder();
        synchronized (o) {
            if (g != null && g.f3509a && g.f3510b != null && g.f3510b.length() > 0) {
                sb.append(z.a(g.f3510b, 30720, true));
            }
            if (e != null && e.length() > 0) {
                sb.append(e.toString());
            }
        }
        return z.a((File) null, sb.toString(), "BuglyLog.txt");
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f3509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f3510b;
        private String c;
        private long d;
        private long e = 30720;

        public a(String str) {
            if (str == null || str.equals("")) {
                return;
            }
            this.c = str;
            this.f3509a = a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a() {
            try {
                this.f3510b = new File(this.c);
                if (this.f3510b.exists() && !this.f3510b.delete()) {
                    this.f3509a = false;
                    return false;
                }
                if (this.f3510b.createNewFile()) {
                    return true;
                }
                this.f3509a = false;
                return false;
            } catch (Throwable th) {
                x.a(th);
                this.f3509a = false;
                return false;
            }
        }

        public final boolean a(String str) throws Throwable {
            FileOutputStream fileOutputStream;
            if (!this.f3509a) {
                return false;
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(this.f3510b, true);
                    try {
                        byte[] bytes = str.getBytes("UTF-8");
                        fileOutputStream.write(bytes);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        this.d += (long) bytes.length;
                        this.f3509a = true;
                        try {
                            fileOutputStream.close();
                        } catch (IOException unused) {
                        }
                        return true;
                    } catch (Throwable th) {
                        th = th;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }
}
