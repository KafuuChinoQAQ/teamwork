package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public abstract class TbsBaseConfig {
    public static final String TAG = "TbsBaseConfig";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map<String, String> f3616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f3617b;

    private static File a(Context context, String str) {
        aq.a();
        File fileS = aq.s(context);
        if (fileS == null) {
            return null;
        }
        File file = new File(fileS, str);
        if (file.exists()) {
            return file;
        }
        try {
            file.createNewFile();
            return file;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void clear() {
        this.f3616a.clear();
        commit();
    }

    public synchronized void commit() {
        writeTbsDownloadInfo();
    }

    public abstract String getConfigFileName();

    public void init(Context context) {
        this.f3616a = new HashMap();
        this.f3617b = context.getApplicationContext();
        if (this.f3617b == null) {
            this.f3617b = context;
        }
        refreshSyncMap(context);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x006b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void refreshSyncMap(Context context) {
        BufferedInputStream bufferedInputStream;
        Throwable th;
        Throwable th2;
        try {
            File fileA = a(this.f3617b, getConfigFileName());
            if (fileA == null) {
                return;
            }
            this.f3616a.clear();
            bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA));
            try {
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    for (String str : properties.stringPropertyNames()) {
                        this.f3616a.put(str, properties.getProperty(str));
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    }
                }
                return;
            } catch (Throwable th4) {
                th2 = th4;
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (Throwable th5) {
            bufferedInputStream = null;
            th = th5;
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[Catch: all -> 0x00e1, SYNTHETIC, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:16:0x008d, B:20:0x0095, B:23:0x009a, B:19:0x0092, B:54:0x00ce, B:59:0x00d8, B:63:0x00e0, B:62:0x00dd, B:57:0x00d3, B:40:0x00b7, B:45:0x00c1, B:43:0x00bc), top: B:68:0x0001, inners: #5, #7, #8, #9 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void writeTbsDownloadInfo() {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        TbsLog.i(TAG, "writeTbsDownloadInfo #1");
        BufferedInputStream bufferedInputStream2 = null;
        bufferedOutputStream = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            File fileA = a(this.f3617b, getConfigFileName());
            if (fileA == null) {
                return;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                properties.clear();
                for (String str : this.f3616a.keySet()) {
                    String str2 = this.f3616a.get(str);
                    properties.setProperty(str, "" + ((Object) str2));
                    TbsLog.i(TAG, "writeTbsDownloadInfo key is " + str + " value is " + ((Object) str2));
                }
                this.f3616a.clear();
                BufferedOutputStream bufferedOutputStream3 = new BufferedOutputStream(new FileOutputStream(fileA));
                try {
                    properties.store(bufferedOutputStream3, (String) null);
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    try {
                        bufferedOutputStream3.close();
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedOutputStream2 = bufferedOutputStream3;
                    if (bufferedInputStream == null) {
                        if (bufferedOutputStream2 != null) {
                            throw th;
                        }
                        bufferedOutputStream2.close();
                        throw th;
                    }
                    bufferedInputStream.close();
                    if (bufferedOutputStream2 != null) {
                        throw th;
                    }
                    bufferedOutputStream2.close();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = null;
            }
            return;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
        }
        if (bufferedInputStream == null) {
            if (bufferedOutputStream2 != null) {
                throw th;
            }
            bufferedOutputStream2.close();
            throw th;
        }
        bufferedInputStream.close();
        if (bufferedOutputStream2 != null) {
            throw th;
        }
        bufferedOutputStream2.close();
        throw th;
        throw th;
    }
}
