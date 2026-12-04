package com.tencent.smtt.utils;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public class w {
    private static w e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3880b;
    private File c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3879a = false;
    private boolean d = false;
    private File f = null;

    private w(Context context) {
        this.f3880b = null;
        this.f3880b = context.getApplicationContext();
        b();
    }

    public static synchronized w a() {
        return e;
    }

    public static synchronized w a(Context context) {
        if (e == null) {
            e = new w(context);
        }
        return e;
    }

    private File d() {
        try {
            if (this.c == null) {
                this.c = new File(this.f3880b.getDir("tbs", 0), "core_private");
                if (this.c == null || !this.c.isDirectory()) {
                    return null;
                }
            }
            File file = new File(this.c, "debug.conf");
            if (!file.exists()) {
                file.createNewFile();
            }
            return file;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void a(boolean z) throws Throwable {
        this.d = z;
        c();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void b() {
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                if (this.f == null) {
                    this.f = d();
                }
                if (this.f == null) {
                    return;
                }
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(this.f));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream2);
                    String property = properties.getProperty("setting_forceUseSystemWebview", "");
                    if (!"".equals(property)) {
                        this.f3879a = Boolean.parseBoolean(property);
                    }
                    try {
                        bufferedInputStream2.close();
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream = bufferedInputStream2;
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e3) {
                            e = e3;
                            e.printStackTrace();
                        }
                    }
                }
                return;
            } catch (Throwable th2) {
                th = th2;
            }
            return;
        } catch (Throwable th3) {
            th = th3;
        }
        th.printStackTrace();
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.BufferedInputStream, java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r0v8 */
    public void c() throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = 0;
        bufferedOutputStream = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            try {
                File fileD = d();
                if (fileD == null) {
                    try {
                        bufferedInputStream2.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    try {
                        bufferedInputStream2.close();
                        return;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(fileD));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    properties.setProperty("setting_forceUseSystemWebview", Boolean.toString(this.f3879a));
                    properties.setProperty("result_systemWebviewForceUsed", Boolean.toString(this.d));
                    BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(fileD));
                    try {
                        properties.store(bufferedOutputStream3, (String) null);
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        bufferedOutputStream3.close();
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream2 = bufferedOutputStream3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream = null;
                }
                return;
            } catch (Exception e5) {
                e5.printStackTrace();
                return;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
        try {
            bufferedInputStream.close();
        } catch (Exception e6) {
            e6.printStackTrace();
        }
        try {
            bufferedOutputStream2.close();
            throw th;
        } catch (Exception e7) {
            e7.printStackTrace();
            throw th;
        }
    }
}
