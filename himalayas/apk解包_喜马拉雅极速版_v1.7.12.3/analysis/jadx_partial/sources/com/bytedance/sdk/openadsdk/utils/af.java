package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class af implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f2296a = Thread.getDefaultUncaughtExceptionHandler();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2297b;

    public static af a() {
        return new af();
    }

    private af() {
        Thread.setDefaultUncaughtExceptionHandler(this);
        b();
    }

    private void b() {
        File externalFilesDir;
        Context contextA = com.bytedance.sdk.openadsdk.core.n.a();
        if (contextA == null) {
            return;
        }
        try {
            if ("mounted".equals(Environment.getExternalStorageState()) && (externalFilesDir = contextA.getExternalFilesDir("TTCache")) != null) {
                externalFilesDir.mkdirs();
                this.f2297b = externalFilesDir.getPath();
            }
            if (TextUtils.isEmpty(this.f2297b)) {
                File file = new File(contextA.getFilesDir(), "TTCache");
                file.mkdirs();
                this.f2297b = file.getPath();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) throws Throwable {
        boolean zContains = false;
        try {
            StringWriter stringWriter = new StringWriter();
            th.printStackTrace(new PrintWriter(stringWriter));
            String string = stringWriter.toString();
            if (string != null) {
                zContains = string.contains(AdSlot.class.getPackage().getName());
            }
        } catch (Throwable unused) {
        }
        if (zContains) {
            a(thread, th);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f2296a;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x012e A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0126 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0131: MOVE (r11 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:71:0x0130 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void a(Thread thread, Throwable th) throws Throwable {
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        int i;
        boolean z;
        FileOutputStream fileOutputStream3 = null;
        fileOutputStream3 = null;
        fileOutputStream3 = null;
        fileOutputStream3 = null;
        fileOutputStream3 = null;
        FileInputStream fileInputStream2 = null;
        fileInputStream = null;
        FileInputStream fileInputStream3 = null;
        try {
            try {
                if (TextUtils.isEmpty(this.f2297b)) {
                    b();
                }
                if (TextUtils.isEmpty(this.f2297b)) {
                    return;
                }
                File file = new File(this.f2297b, "tt_crash_count.properties");
                boolean z2 = true;
                if (file.exists() && file.isFile() && file.canRead()) {
                    Properties properties = new Properties();
                    fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            properties.load(fileInputStream);
                            String property = properties.getProperty("crash_count", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                            String property2 = properties.getProperty("crash_last_time", com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT);
                            int iIntValue = Integer.valueOf(property).intValue();
                            if (System.currentTimeMillis() - Long.valueOf(property2).longValue() < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                                i = iIntValue + 1;
                                z = false;
                            } else {
                                i = 1;
                                z = true;
                            }
                            if (i < 3) {
                                z2 = false;
                            }
                            if (z2) {
                                i = 0;
                            }
                            t.e("TTCrashHandler", "==" + i + ", " + z2 + ", " + z);
                            if (z2) {
                                try {
                                    file.delete();
                                } catch (Throwable unused) {
                                }
                            } else {
                                properties.setProperty("crash_count", String.valueOf(i));
                                if (z) {
                                    properties.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                                }
                                FileOutputStream fileOutputStream4 = new FileOutputStream(file);
                                try {
                                    properties.store(fileOutputStream4, "tt_crash_info");
                                    fileOutputStream3 = fileOutputStream4;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileInputStream3 = fileInputStream;
                                    fileOutputStream = fileOutputStream4;
                                    t.c("TTCrashHandler", "crash count error", th);
                                    if (fileInputStream3 != null) {
                                        fileInputStream3.close();
                                    }
                                    if (fileOutputStream == null) {
                                        return;
                                    }
                                }
                            }
                            if (z2) {
                                c();
                            }
                            fileOutputStream = fileOutputStream3;
                            fileInputStream2 = fileInputStream;
                            if (fileInputStream2 != null) {
                                fileInputStream2.close();
                            }
                            if (fileOutputStream == null) {
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = fileOutputStream3;
                        fileInputStream3 = fileInputStream;
                    }
                } else {
                    Properties properties2 = new Properties();
                    properties2.setProperty("crash_count", String.valueOf(1));
                    properties2.setProperty("crash_last_time", String.valueOf(System.currentTimeMillis()));
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        properties2.store(fileOutputStream, "tt_crash_info");
                        t.e("TTCrashHandler", "==first");
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        if (fileOutputStream == null) {
                            return;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        t.c("TTCrashHandler", "crash count error", th);
                        if (fileInputStream3 != null) {
                            try {
                                fileInputStream3.close();
                            } catch (Throwable unused3) {
                            }
                        }
                        if (fileOutputStream == null) {
                            return;
                        }
                    }
                }
                try {
                    fileOutputStream.close();
                } catch (Throwable unused4) {
                }
            } catch (Throwable th6) {
                th = th6;
                fileInputStream = null;
                fileOutputStream3 = fileOutputStream2;
            }
        } catch (Throwable th7) {
            th = th7;
            fileInputStream = null;
        }
    }

    private void c() {
        try {
            Method methodA = ag.a("com.bytedance.sdk.openadsdk.TTC2Proxy", com.umeng.commonsdk.proguard.e.al, Context.class);
            if (methodA != null) {
                methodA.invoke(null, com.bytedance.sdk.openadsdk.core.n.a());
            }
        } catch (Throwable unused) {
        }
        try {
            Method methodA2 = ag.a("com.bytedance.sdk.openadsdk.TTC3Proxy", com.umeng.commonsdk.proguard.e.al, Context.class);
            if (methodA2 != null) {
                methodA2.invoke(null, com.bytedance.sdk.openadsdk.core.n.a());
            }
        } catch (Throwable unused2) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.i.i.a();
        } catch (Throwable unused3) {
        }
        try {
            com.bytedance.sdk.openadsdk.core.widget.webview.a.a.b();
        } catch (Throwable unused4) {
        }
        try {
            String strB = com.bytedance.sdk.a.a.b(com.bytedance.sdk.openadsdk.core.n.a());
            if (!TextUtils.isEmpty(strB)) {
                File file = new File(strB);
                if (file.exists()) {
                    k.c(file);
                }
            }
        } catch (Throwable unused5) {
        }
        try {
            com.bytedance.sdk.openadsdk.downloadnew.a.d.e();
        } catch (Throwable unused6) {
        }
    }
}
