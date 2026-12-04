package com.vivo.push.util;

import android.content.Context;
import android.os.Environment;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
final class t implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4376a = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + ".vivo/pushsdk/config";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f4377b = f4376a + File.separator + "config.txt";
    private static String c = "SdcardCache";
    private File d;

    t() {
    }

    @Override // com.vivo.push.util.c
    public final boolean a(Context context) {
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return false;
        }
        File file = new File(f4376a);
        boolean zMkdirs = !file.exists() ? file.mkdirs() : true;
        if (!zMkdirs) {
            return zMkdirs;
        }
        this.d = new File(f4377b);
        if (this.d.exists()) {
            return zMkdirs;
        }
        try {
            this.d.createNewFile();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override // com.vivo.push.util.c
    public final String a(String str, String str2) {
        return a().getProperty(str, str2);
    }

    @Override // com.vivo.push.util.c
    public final void b(String str, String str2) throws Throwable {
        Properties propertiesA = a();
        String str3 = f4377b;
        FileOutputStream fileOutputStream = null;
        try {
            try {
                propertiesA.setProperty(str, str2);
                FileOutputStream fileOutputStream2 = new FileOutputStream(str3);
                try {
                    propertiesA.store(fileOutputStream2, (String) null);
                    fileOutputStream2.flush();
                    try {
                        fileOutputStream2.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private static Properties a() throws Throwable {
        Properties properties = new Properties();
        BufferedInputStream bufferedInputStream = null;
        try {
            try {
                try {
                    BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(f4377b));
                    try {
                        properties.load(bufferedInputStream2);
                        bufferedInputStream2.close();
                    } catch (Exception e) {
                        e = e;
                        bufferedInputStream = bufferedInputStream2;
                        e.printStackTrace();
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedInputStream = bufferedInputStream2;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (IOException unused2) {
        }
        return properties;
    }
}
