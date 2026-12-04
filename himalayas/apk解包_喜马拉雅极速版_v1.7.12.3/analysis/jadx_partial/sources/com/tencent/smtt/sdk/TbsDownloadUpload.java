package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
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
public class TbsDownloadUpload {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static TbsDownloadUpload f3624b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Map<String, Object> f3625a = new HashMap();
    private Context c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    public SharedPreferences mPreferences;

    public interface TbsUploadKey {
        public static final String KEY_LOCAL_CORE_VERSION = "tbs_local_core_version";
        public static final String KEY_NEEDDOWNLOAD_CODE = "tbs_needdownload_code";
        public static final String KEY_NEEDDOWNLOAD_RETURN = "tbs_needdownload_return";
        public static final String KEY_NEEDDOWNLOAD_SENT = "tbs_needdownload_sent";
        public static final String KEY_STARTDOWNLOAD_CODE = "tbs_startdownload_code";
        public static final String KEY_STARTDOWNLOAD_SENT = "tbs_startdownload_sent";
    }

    public TbsDownloadUpload(Context context) {
        this.mPreferences = context.getSharedPreferences("tbs_download_upload", 4);
        this.c = context.getApplicationContext();
        if (this.c == null) {
            this.c = context;
        }
    }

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

    public static synchronized void clear() {
        f3624b = null;
    }

    public static synchronized TbsDownloadUpload getInstance() {
        return f3624b;
    }

    public static synchronized TbsDownloadUpload getInstance(Context context) {
        if (f3624b == null) {
            f3624b = new TbsDownloadUpload(context);
        }
        return f3624b;
    }

    public void clearUploadCode() {
        this.f3625a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, 0);
        this.f3625a.put(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, 0);
        this.f3625a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, 0);
        this.f3625a.put(TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, 0);
        this.f3625a.put(TbsUploadKey.KEY_STARTDOWNLOAD_SENT, 0);
        this.f3625a.put(TbsUploadKey.KEY_LOCAL_CORE_VERSION, 0);
        writeTbsDownloadInfo();
    }

    public synchronized void commit() {
        writeTbsDownloadInfo();
    }

    public synchronized int getLocalCoreVersion() {
        return this.i;
    }

    public synchronized int getNeedDownloadCode() {
        if (this.g == 1) {
            return TbsListener.ErrorCode.NEEDDOWNLOAD_9;
        }
        return this.d;
    }

    public synchronized int getNeedDownloadReturn() {
        return this.f;
    }

    public synchronized int getStartDownloadCode() {
        if (this.h == 1) {
            return TbsListener.ErrorCode.STARTDOWNLOAD_9;
        }
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00d6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void readTbsDownloadInfo(Context context) {
        Throwable th;
        BufferedInputStream bufferedInputStream;
        Throwable th2;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                File fileA = a(this.c, "download_upload");
                if (fileA == null) {
                    return;
                }
                bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    String property = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_CODE, "");
                    if (!"".equals(property)) {
                        this.d = Math.max(Integer.parseInt(property), 0);
                    }
                    String property2 = properties.getProperty(TbsUploadKey.KEY_STARTDOWNLOAD_CODE, "");
                    if (!"".equals(property2)) {
                        this.e = Math.max(Integer.parseInt(property2), 0);
                    }
                    String property3 = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_RETURN, "");
                    if (!"".equals(property3)) {
                        this.f = Math.max(Integer.parseInt(property3), 0);
                    }
                    String property4 = properties.getProperty(TbsUploadKey.KEY_NEEDDOWNLOAD_SENT, "");
                    if (!"".equals(property4)) {
                        this.g = Math.max(Integer.parseInt(property4), 0);
                    }
                    String property5 = properties.getProperty(TbsUploadKey.KEY_STARTDOWNLOAD_SENT, "");
                    if (!"".equals(property5)) {
                        this.h = Math.max(Integer.parseInt(property5), 0);
                    }
                    String property6 = properties.getProperty(TbsUploadKey.KEY_LOCAL_CORE_VERSION, "");
                    if (!"".equals(property6)) {
                        this.i = Math.max(Integer.parseInt(property6), 0);
                    }
                    try {
                        bufferedInputStream.close();
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    th2.printStackTrace();
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (Exception e2) {
                            e = e2;
                            e.printStackTrace();
                        }
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                if (0 != 0) {
                    try {
                        bufferedInputStream2.close();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            if (0 != 0) {
                bufferedInputStream2.close();
            }
            throw th;
        }
        th2.printStackTrace();
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00d3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:? A[Catch: all -> 0x00dc, SYNTHETIC, TRY_LEAVE, TryCatch #13 {, blocks: (B:3:0x0001, B:16:0x0088, B:20:0x0090, B:23:0x0095, B:19:0x008d, B:54:0x00c9, B:59:0x00d3, B:63:0x00db, B:62:0x00d8, B:57:0x00ce, B:40:0x00b2, B:45:0x00bc, B:43:0x00b7), top: B:82:0x0001, inners: #1, #3, #6, #7 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized void writeTbsDownloadInfo() {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        TbsLog.i("TbsDownloadUpload", "writeTbsDownloadInfo #1");
        BufferedInputStream bufferedInputStream2 = null;
        bufferedOutputStream = null;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            File fileA = a(this.c, "download_upload");
            if (fileA == null) {
                return;
            }
            bufferedInputStream = new BufferedInputStream(new FileInputStream(fileA));
            try {
                Properties properties = new Properties();
                properties.load(bufferedInputStream);
                for (String str : this.f3625a.keySet()) {
                    Object obj = this.f3625a.get(str);
                    properties.setProperty(str, "" + obj);
                    TbsLog.i("TbsDownloadUpload", "writeTbsDownloadInfo key is " + str + " value is " + obj);
                }
                this.f3625a.clear();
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
