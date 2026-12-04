package com.tencent.smtt.sdk;

import android.content.Context;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
class am {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static am f3717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f3718b;

    private am() {
    }

    static am a(Context context) {
        if (f3717a == null) {
            synchronized (am.class) {
                if (f3717a == null) {
                    f3717a = new am();
                }
            }
        }
        f3718b = context.getApplicationContext();
        return f3717a;
    }

    private Properties e() throws Throwable {
        Properties properties;
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                File fileA = a();
                properties = new Properties();
                if (fileA != null) {
                    try {
                        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(fileA));
                        try {
                            properties.load(bufferedInputStream2);
                            bufferedInputStream = bufferedInputStream2;
                        } catch (Exception e) {
                            e = e;
                            bufferedInputStream = bufferedInputStream2;
                            e.printStackTrace();
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            return properties;
                        } catch (Throwable th) {
                            th = th;
                            bufferedInputStream = bufferedInputStream2;
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                    }
                }
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
                return properties;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e6) {
            e = e6;
            properties = null;
        }
    }

    File a() {
        aq.a();
        File file = new File(aq.s(f3718b), "tbscoreinstall.txt");
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        return file;
    }

    void a(int i) {
        a("dexopt_retry_num", i);
    }

    void a(int i, int i2) {
        a("copy_core_ver", i);
        a("copy_status", i2);
    }

    void a(String str) {
        a("install_apk_path", str);
    }

    void a(String str, int i) {
        a(str, String.valueOf(i));
    }

    void a(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    Properties propertiesE = e();
                    if (propertiesE != null) {
                        propertiesE.setProperty(str, str2);
                        File fileA = a();
                        if (fileA != null) {
                            fileOutputStream = new FileOutputStream(fileA);
                            try {
                                propertiesE.store(fileOutputStream, "update " + str + " and status!");
                                fileOutputStream2 = fileOutputStream;
                            } catch (Exception e) {
                                e = e;
                                fileOutputStream2 = fileOutputStream;
                                e.printStackTrace();
                                if (fileOutputStream2 == null) {
                                    return;
                                } else {
                                    fileOutputStream2.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                if (fileOutputStream != null) {
                                    try {
                                        fileOutputStream.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                throw th;
                            }
                        }
                    }
                    if (fileOutputStream2 != null) {
                        fileOutputStream2.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    int b() {
        return c("install_core_ver");
    }

    int b(String str) throws Throwable {
        Properties propertiesE = e();
        if (propertiesE == null || propertiesE.getProperty(str) == null) {
            return -1;
        }
        return Integer.parseInt(propertiesE.getProperty(str));
    }

    void b(int i) {
        a("unzip_retry_num", i);
    }

    void b(int i, int i2) {
        a("install_core_ver", i);
        a("install_status", i2);
    }

    int c() {
        return b("install_status");
    }

    int c(String str) throws Throwable {
        Properties propertiesE = e();
        if (propertiesE == null || propertiesE.getProperty(str) == null) {
            return 0;
        }
        return Integer.parseInt(propertiesE.getProperty(str));
    }

    void c(int i) {
        a("incrupdate_status", i);
    }

    int d() {
        return b("incrupdate_status");
    }

    String d(String str) throws Throwable {
        Properties propertiesE = e();
        if (propertiesE == null || propertiesE.getProperty(str) == null) {
            return null;
        }
        return propertiesE.getProperty(str);
    }

    void d(int i) {
        a("unlzma_status", i);
    }
}
