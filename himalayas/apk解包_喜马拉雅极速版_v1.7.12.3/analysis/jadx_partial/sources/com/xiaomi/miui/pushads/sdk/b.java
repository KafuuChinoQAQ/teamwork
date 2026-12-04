package com.xiaomi.miui.pushads.sdk;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
class b {
    public static int a(Context context, File file, String str, h hVar) {
        int iA;
        String str2 = file.getAbsolutePath() + "/" + m84a(str);
        InputStream inputStreamA = null;
        try {
            if (new File(str2).exists()) {
                iA = 0;
            } else {
                d.a("从sever 下载文件 debug 模式");
                inputStreamA = a(str);
                iA = a(context, str2, inputStreamA);
            }
            if (inputStreamA != null) {
                try {
                    inputStreamA.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception unused) {
            if (inputStreamA != null) {
                try {
                    inputStreamA.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            iA = -1;
        } catch (Throwable th) {
            if (inputStreamA != null) {
                try {
                    inputStreamA.close();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
        }
        if (iA == 0) {
            hVar.a(str2);
        }
        return iA;
    }

    private static int a(Context context, String str, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        File file;
        int i;
        int i2 = -1;
        if (inputStream == null) {
            return -1;
        }
        try {
            try {
                file = new File(str + "_" + System.currentTimeMillis());
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        byte[] bArr = new byte[i.f4478a];
                        while (true) {
                            boolean zM86a = f.m86a(context);
                            i = inputStream.read(bArr);
                            if (i == -1 || !zM86a) {
                                break;
                            }
                            fileOutputStream.write(bArr, 0, i);
                        }
                        fileOutputStream.flush();
                        if (i == -1) {
                            file.renameTo(new File(str));
                            i2 = 0;
                        }
                        fileOutputStream.close();
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Exception unused) {
                        fileOutputStream.close();
                        if (file.exists()) {
                            file.delete();
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            fileOutputStream.close();
                            if (file.exists()) {
                                file.delete();
                            }
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (Exception unused3) {
            fileOutputStream = null;
            file = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
            file = null;
        }
        return i2;
    }

    private static InputStream a(String str) {
        try {
            return ((HttpURLConnection) new URL(str).openConnection()).getInputStream();
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m84a(String str) {
        int iLastIndexOf = str.lastIndexOf("/");
        return str.substring(iLastIndexOf < 0 ? 0 : iLastIndexOf + 1);
    }
}
