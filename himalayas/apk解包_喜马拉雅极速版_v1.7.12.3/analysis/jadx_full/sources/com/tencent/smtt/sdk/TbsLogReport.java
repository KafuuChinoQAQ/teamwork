package com.tencent.smtt.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.tencent.bugly.Bugly;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.TbsLog;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class TbsLogReport {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static TbsLogReport f3632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f3633b;
    private Context c;
    private boolean d = false;

    public enum EventType {
        TYPE_DOWNLOAD(0),
        TYPE_INSTALL(1),
        TYPE_LOAD(2),
        TYPE_DOWNLOAD_DECOUPLE(3),
        TYPE_INSTALL_DECOUPLE(4),
        TYPE_COOKIE_DB_SWITCH(5),
        TYPE_SDK_REPORT_INFO(6);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3635a;

        EventType(int i) {
            this.f3635a = i;
        }
    }

    public static class TbsLogInfo implements Cloneable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f3636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3637b;
        private String c;
        private String d;
        private int e;
        private int f;
        private int g;
        private int h;
        private String i;
        private int j;
        private int k;
        private long l;
        private long m;
        private int n;
        private String o;
        private String p;
        private long q;

        private TbsLogInfo() {
            resetArgs();
        }

        /* synthetic */ TbsLogInfo(ba baVar) {
            this();
        }

        protected Object clone() {
            try {
                return super.clone();
            } catch (CloneNotSupportedException unused) {
                return this;
            }
        }

        public int getDownFinalFlag() {
            return this.k;
        }

        public void resetArgs() {
            this.f3637b = 0L;
            this.c = null;
            this.d = null;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 2;
            this.i = "unknown";
            this.j = 0;
            this.k = 2;
            this.l = 0L;
            this.m = 0L;
            this.n = 1;
            this.f3636a = 0;
            this.o = null;
            this.p = null;
            this.q = 0L;
        }

        public void setApn(String str) {
            this.i = str;
        }

        public void setCheckErrorDetail(String str) {
            setErrorCode(108);
            this.o = str;
        }

        public void setDownConsumeTime(long j) {
            this.m += j;
        }

        public void setDownFinalFlag(int i) {
            this.k = i;
        }

        public void setDownloadCancel(int i) {
            this.g = i;
        }

        public void setDownloadSize(long j) {
            this.q += j;
        }

        public void setDownloadUrl(String str) {
            if (this.c != null) {
                str = this.c + ";" + str;
            }
            this.c = str;
        }

        public void setErrorCode(int i) {
            if (i != 100 && i != 110 && i != 120 && i != 111 && i < 400) {
                TbsLog.i(TbsDownloader.LOGTAG, "error occured, errorCode:" + i, true);
            }
            if (i == 111) {
                TbsLog.i(TbsDownloader.LOGTAG, "you are not in wifi, downloading stoped", true);
            }
            this.f3636a = i;
        }

        public void setEventTime(long j) {
            this.f3637b = j;
        }

        public void setFailDetail(String str) {
            if (str == null) {
                return;
            }
            if (str.length() > 1024) {
                str = str.substring(0, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            }
            this.p = str;
        }

        public void setFailDetail(Throwable th) {
            if (th == null) {
                this.p = "";
                return;
            }
            String stackTraceString = Log.getStackTraceString(th);
            if (stackTraceString.length() > 1024) {
                stackTraceString = stackTraceString.substring(0, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            }
            this.p = stackTraceString;
        }

        public void setHttpCode(int i) {
            this.e = i;
        }

        public void setNetworkChange(int i) {
            this.n = i;
        }

        public void setNetworkType(int i) {
            this.j = i;
        }

        public void setPatchUpdateFlag(int i) {
            this.f = i;
        }

        public void setPkgSize(long j) {
            this.l = j;
        }

        public void setResolveIp(String str) {
            this.d = str;
        }

        public void setUnpkgFlag(int i) {
            this.h = i;
        }
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3639b;

        public a(String str, String str2) {
            this.f3638a = str;
            this.f3639b = str2;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x003e -> B:29:0x0041). Please report as a decompilation issue!!! */
        private static void a(File file) throws Throwable {
            RandomAccessFile randomAccessFile;
            RandomAccessFile randomAccessFile2 = null;
            RandomAccessFile randomAccessFile3 = null;
            randomAccessFile2 = null;
            try {
                try {
                    try {
                        randomAccessFile = new RandomAccessFile(file, "rw");
                        try {
                            int i = Integer.parseInt("00001000", 2);
                            randomAccessFile.seek(7L);
                            int i2 = randomAccessFile.read();
                            if ((i2 & i) > 0) {
                                randomAccessFile.seek(7L);
                                randomAccessFile.write((((i ^ (-1)) & 255) & i2) == true ? 1 : 0);
                            }
                            randomAccessFile.close();
                            randomAccessFile2 = i2;
                        } catch (Exception e) {
                            e = e;
                            randomAccessFile3 = randomAccessFile;
                            e.printStackTrace();
                            randomAccessFile2 = randomAccessFile3;
                            if (randomAccessFile3 != null) {
                                randomAccessFile3.close();
                                randomAccessFile2 = randomAccessFile3;
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (randomAccessFile != null) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        randomAccessFile = randomAccessFile2;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            } catch (IOException e4) {
                e4.printStackTrace();
                randomAccessFile2 = randomAccessFile2;
            }
        }

        /* JADX WARN: Code duplicated, block: B:101:0x006f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:123:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public void a() throws Throwable {
            ZipOutputStream zipOutputStream;
            FileOutputStream fileOutputStream;
            ZipOutputStream zipOutputStream2;
            Exception e;
            FileInputStream fileInputStream;
            BufferedInputStream bufferedInputStream;
            BufferedInputStream bufferedInputStream2;
            Exception e2;
            try {
                try {
                    try {
                        fileOutputStream = new FileOutputStream(this.f3639b);
                        try {
                            zipOutputStream2 = new ZipOutputStream(new BufferedOutputStream(fileOutputStream));
                            try {
                                try {
                                    byte[] bArr = new byte[2048];
                                    String str = this.f3638a;
                                    try {
                                        try {
                                            fileInputStream = new FileInputStream(str);
                                            try {
                                                bufferedInputStream2 = new BufferedInputStream(fileInputStream, 2048);
                                                try {
                                                    zipOutputStream2.putNextEntry(new ZipEntry(str.substring(str.lastIndexOf("/") + 1)));
                                                    while (true) {
                                                        int i = bufferedInputStream2.read(bArr, 0, 2048);
                                                        if (i == -1) {
                                                            break;
                                                        } else {
                                                            zipOutputStream2.write(bArr, 0, i);
                                                        }
                                                    }
                                                    zipOutputStream2.flush();
                                                    zipOutputStream2.closeEntry();
                                                    try {
                                                        bufferedInputStream2.close();
                                                    } catch (IOException e3) {
                                                        e3.printStackTrace();
                                                    }
                                                    try {
                                                        fileInputStream.close();
                                                    } catch (IOException e4) {
                                                        e = e4;
                                                        e.printStackTrace();
                                                    }
                                                } catch (Exception e5) {
                                                    e2 = e5;
                                                    e2.printStackTrace();
                                                    if (bufferedInputStream2 != null) {
                                                        try {
                                                            bufferedInputStream2.close();
                                                        } catch (IOException e6) {
                                                            e6.printStackTrace();
                                                        }
                                                    }
                                                    if (fileInputStream != null) {
                                                        try {
                                                            fileInputStream.close();
                                                        } catch (IOException e7) {
                                                            e = e7;
                                                            e.printStackTrace();
                                                        }
                                                    }
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                bufferedInputStream2 = null;
                                                e2 = e;
                                                e2.printStackTrace();
                                                if (bufferedInputStream2 != null) {
                                                    bufferedInputStream2.close();
                                                }
                                                if (fileInputStream != null) {
                                                    fileInputStream.close();
                                                }
                                                a(new File(this.f3639b));
                                                zipOutputStream2.close();
                                                fileOutputStream.close();
                                            } catch (Throwable th) {
                                                th = th;
                                                bufferedInputStream = null;
                                                th = th;
                                                if (bufferedInputStream != null) {
                                                    try {
                                                        bufferedInputStream.close();
                                                    } catch (IOException e9) {
                                                        e9.printStackTrace();
                                                    }
                                                }
                                                if (fileInputStream == null) {
                                                    throw th;
                                                }
                                                try {
                                                    fileInputStream.close();
                                                    throw th;
                                                } catch (IOException e10) {
                                                    e10.printStackTrace();
                                                    throw th;
                                                }
                                            }
                                        } catch (Exception e11) {
                                            e = e11;
                                            fileInputStream = null;
                                            bufferedInputStream2 = null;
                                        } catch (Throwable th2) {
                                            th = th2;
                                            fileInputStream = null;
                                            bufferedInputStream = null;
                                        }
                                        zipOutputStream2.close();
                                    } catch (IOException e12) {
                                        e12.printStackTrace();
                                    }
                                    a(new File(this.f3639b));
                                    fileOutputStream.close();
                                } catch (Exception e13) {
                                    e = e13;
                                    e.printStackTrace();
                                    if (zipOutputStream2 != null) {
                                        try {
                                            zipOutputStream2.close();
                                        } catch (IOException e14) {
                                            e14.printStackTrace();
                                        }
                                    }
                                    if (fileOutputStream == null) {
                                    } else {
                                        fileOutputStream.close();
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Exception e15) {
                            zipOutputStream2 = null;
                            e = e15;
                        } catch (Throwable th4) {
                            zipOutputStream = null;
                            th = th4;
                            if (zipOutputStream != null) {
                                try {
                                    zipOutputStream.close();
                                } catch (IOException e16) {
                                    e16.printStackTrace();
                                }
                            }
                            if (fileOutputStream == null) {
                                throw th;
                            }
                            try {
                                fileOutputStream.close();
                                throw th;
                            } catch (IOException e17) {
                                e17.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (IOException e18) {
                        e18.printStackTrace();
                    }
                } catch (Exception e19) {
                    zipOutputStream2 = null;
                    e = e19;
                    fileOutputStream = null;
                } catch (Throwable th5) {
                    zipOutputStream = null;
                    th = th5;
                    fileOutputStream = null;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    private TbsLogReport(Context context) {
        this.f3633b = null;
        this.c = context.getApplicationContext();
        HandlerThread handlerThread = new HandlerThread("TbsLogReportThread");
        handlerThread.start();
        this.f3633b = new ba(this, handlerThread.getLooper());
    }

    private String a(int i) {
        return i + "|";
    }

    private String a(long j) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j));
        } catch (Exception unused) {
            return null;
        }
    }

    private String a(String str) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("|");
        return sb.toString();
    }

    private JSONArray a() {
        String string = d().getString("tbs_download_upload", null);
        if (string == null) {
            return new JSONArray();
        }
        try {
            JSONArray jSONArray = new JSONArray(string);
            if (jSONArray.length() > 5) {
                JSONArray jSONArray2 = new JSONArray();
                int length = jSONArray.length() - 1;
                if (length > jSONArray.length() - 5) {
                    jSONArray2.put(jSONArray.get(length));
                    return jSONArray2;
                }
            }
            return jSONArray;
        } catch (Exception unused) {
            return new JSONArray();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, TbsLogInfo tbsLogInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append(a(i));
        sb.append(a(com.tencent.smtt.utils.b.c(this.c)));
        sb.append(a(com.tencent.smtt.utils.s.a(this.c)));
        sb.append(a(aq.a().i(this.c)));
        String str = Build.MODEL;
        try {
            str = new String(str.getBytes("UTF-8"), "ISO8859-1");
        } catch (Exception unused) {
        }
        sb.append(a(str));
        String packageName = this.c.getPackageName();
        sb.append(a(packageName));
        sb.append("com.tencent.mm".equals(packageName) ? a(com.tencent.smtt.utils.b.a(this.c, TbsDownloader.TBS_METADATA)) : a(com.tencent.smtt.utils.b.b(this.c)));
        sb.append(a(a(tbsLogInfo.f3637b)));
        sb.append(a(tbsLogInfo.c));
        sb.append(a(tbsLogInfo.d));
        sb.append(a(tbsLogInfo.e));
        sb.append(a(tbsLogInfo.f));
        sb.append(a(tbsLogInfo.g));
        sb.append(a(tbsLogInfo.h));
        sb.append(a(tbsLogInfo.i));
        sb.append(a(tbsLogInfo.j));
        sb.append(a(tbsLogInfo.k));
        sb.append(b(tbsLogInfo.q));
        sb.append(b(tbsLogInfo.l));
        sb.append(b(tbsLogInfo.m));
        sb.append(a(tbsLogInfo.n));
        sb.append(a(tbsLogInfo.f3636a));
        sb.append(a(tbsLogInfo.o));
        sb.append(a(tbsLogInfo.p));
        sb.append(a(TbsDownloadConfig.getInstance(this.c).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0)));
        sb.append(a(com.tencent.smtt.utils.b.f(this.c)));
        sb.append(a("4.3.0.1072_43646"));
        sb.append(false);
        SharedPreferences sharedPreferencesD = d();
        JSONArray jSONArrayA = a();
        JSONArray jSONArray = new JSONArray();
        if (jSONArray.length() >= 5) {
            for (int i2 = 4; i2 >= 1; i2--) {
                try {
                    jSONArray.put(jSONArrayA.get(jSONArray.length() - i2));
                } catch (Exception unused2) {
                    TbsLog.e("upload", "JSONArray transform error!");
                }
            }
            jSONArrayA = jSONArray;
        }
        jSONArrayA.put(sb.toString());
        SharedPreferences.Editor editorEdit = sharedPreferencesD.edit();
        editorEdit.putString("tbs_download_upload", jSONArrayA.toString());
        editorEdit.commit();
        if (this.d || i != EventType.TYPE_LOAD.f3635a) {
            b();
        }
    }

    private void a(int i, TbsLogInfo tbsLogInfo, EventType eventType) {
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        QbSdk.m.onInstallFinish(i);
        eventReport(eventType, tbsLogInfo);
    }

    private String b(long j) {
        return j + "|";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        String str;
        String str2;
        if (QbSdk.n != null && QbSdk.n.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) && QbSdk.n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals(Bugly.SDK_IS_DEV)) {
            str = "upload";
            str2 = "[TbsLogReport.sendLogReportRequest] -- SET_SENDREQUEST_AND_UPLOAD is false";
        } else {
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportDownloadStat]");
            JSONArray jSONArrayA = a();
            if (jSONArrayA != null && jSONArrayA.length() != 0) {
                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportDownloadStat] jsonArray:" + jSONArrayA);
                try {
                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloadStat.reportDownloadStat] response:" + com.tencent.smtt.utils.n.a(com.tencent.smtt.utils.v.a(this.c).c(), jSONArrayA.toString().getBytes("utf-8"), new bc(this), true) + " testcase: -1");
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
            str = TbsDownloader.LOGTAG;
            str2 = "[TbsApkDownloadStat.reportDownloadStat] no data";
        }
        TbsLog.i(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        SharedPreferences.Editor editorEdit = d().edit();
        editorEdit.remove("tbs_download_upload");
        editorEdit.commit();
    }

    private SharedPreferences d() {
        return this.c.getSharedPreferences("tbs_download_stat", 4);
    }

    public static TbsLogReport getInstance(Context context) {
        if (f3632a == null) {
            synchronized (TbsLogReport.class) {
                if (f3632a == null) {
                    f3632a = new TbsLogReport(context);
                }
            }
        }
        return f3632a;
    }

    public void clear() {
        try {
            SharedPreferences.Editor editorEdit = d().edit();
            editorEdit.clear();
            editorEdit.commit();
        } catch (Exception unused) {
        }
    }

    public void dailyReport() {
        this.f3633b.sendEmptyMessage(601);
    }

    public void eventReport(EventType eventType, TbsLogInfo tbsLogInfo) {
        try {
            TbsLogInfo tbsLogInfo2 = (TbsLogInfo) tbsLogInfo.clone();
            Message messageObtainMessage = this.f3633b.obtainMessage();
            messageObtainMessage.what = 600;
            messageObtainMessage.arg1 = eventType.f3635a;
            messageObtainMessage.obj = tbsLogInfo2;
            this.f3633b.sendMessage(messageObtainMessage);
        } catch (Throwable th) {
            TbsLog.w("upload", "[TbsLogReport.eventReport] error, message=" + th.getMessage());
        }
    }

    public boolean getShouldUploadEventReport() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0155 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0124 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void reportTbsLog() throws Throwable {
        String tbsLogFilePath;
        File file;
        ?? r8;
        FileInputStream fileInputStream;
        ?? byteArrayOutputStream;
        if (QbSdk.n != null && QbSdk.n.containsKey(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD) && QbSdk.n.get(QbSdk.KEY_SET_SENDREQUEST_AND_UPLOAD).equals(Bugly.SDK_IS_DEV)) {
            TbsLog.i("upload", "[TbsLogReport.reportTbsLog] -- SET_SENDREQUEST_AND_UPLOAD is false");
            return;
        }
        if (Apn.getApnType(this.c) == 3 && (tbsLogFilePath = TbsLog.getTbsLogFilePath()) != null) {
            String strB = com.tencent.smtt.utils.o.a().b();
            String strC = com.tencent.smtt.utils.b.c(this.c);
            String strF = com.tencent.smtt.utils.b.f(this.c);
            byte[] bytes = strC.getBytes();
            byte[] bytes2 = strF.getBytes();
            try {
                bytes = com.tencent.smtt.utils.o.a().a(bytes);
                bytes2 = com.tencent.smtt.utils.o.a().a(bytes2);
            } catch (Exception unused) {
            }
            String str = com.tencent.smtt.utils.v.a(this.c).e() + com.tencent.smtt.utils.o.b(bytes) + "&aid=" + com.tencent.smtt.utils.o.b(bytes2);
            HashMap map = new HashMap();
            map.put("Content-Type", "application/octet-stream");
            map.put("Charset", "UTF-8");
            map.put("QUA2", com.tencent.smtt.utils.s.a(this.c));
            FileInputStream fileInputStream2 = null;
            bArrA = null;
            byte[] bArrA = null;
            fileInputStream2 = null;
            try {
                new File(com.tencent.smtt.utils.k.f3866a);
                new a(tbsLogFilePath, com.tencent.smtt.utils.k.f3866a + "/tbslog_temp.zip").a();
                file = new File(com.tencent.smtt.utils.k.f3866a, "tbslog_temp.zip");
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[8192];
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        while (true) {
                            try {
                                try {
                                    int i = fileInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i);
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    e.printStackTrace();
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    if (byteArrayOutputStream != 0) {
                                        try {
                                            byteArrayOutputStream.close();
                                        } catch (Exception unused3) {
                                        }
                                    }
                                    if (file != null) {
                                    }
                                    com.tencent.smtt.utils.n.a(str + "&ek=" + strB, map, bArrA, new bb(this), false);
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream2 = fileInputStream;
                                r8 = byteArrayOutputStream;
                                if (fileInputStream2 != null) {
                                    try {
                                        fileInputStream2.close();
                                    } catch (Exception unused4) {
                                    }
                                }
                                if (r8 != 0) {
                                    try {
                                        r8.close();
                                    } catch (Exception unused5) {
                                    }
                                }
                                if (file == null) {
                                    throw th;
                                }
                                file.delete();
                                throw th;
                            }
                        }
                        byteArrayOutputStream.flush();
                        bArrA = com.tencent.smtt.utils.o.a().a(byteArrayOutputStream.toByteArray());
                        try {
                            fileInputStream.close();
                        } catch (Exception unused6) {
                        }
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused7) {
                        }
                    } catch (Exception e2) {
                        e = e2;
                        byteArrayOutputStream = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayOutputStream = 0;
                        fileInputStream2 = fileInputStream;
                        r8 = byteArrayOutputStream;
                        if (fileInputStream2 != null) {
                            fileInputStream2.close();
                        }
                        if (r8 != 0) {
                            r8.close();
                        }
                        if (file == null) {
                            throw th;
                        }
                        file.delete();
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileInputStream = null;
                    byteArrayOutputStream = fileInputStream;
                    e.printStackTrace();
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (byteArrayOutputStream != 0) {
                        byteArrayOutputStream.close();
                    }
                    if (file != null) {
                        file.delete();
                    }
                    com.tencent.smtt.utils.n.a(str + "&ek=" + strB, map, bArrA, new bb(this), false);
                } catch (Throwable th3) {
                    th = th3;
                    r8 = 0;
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                    }
                    if (r8 != 0) {
                        r8.close();
                    }
                    if (file == null) {
                        throw th;
                    }
                    file.delete();
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                file = null;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                file = null;
                r8 = 0;
            }
            file.delete();
            com.tencent.smtt.utils.n.a(str + "&ek=" + strB, map, bArrA, new bb(this), false);
        }
    }

    public void setInstallErrorCode(int i, String str) {
        setInstallErrorCode(i, str, EventType.TYPE_INSTALL);
    }

    public void setInstallErrorCode(int i, String str, EventType eventType) {
        if (i != 200 && i != 220 && i != 221) {
            TbsLog.i(TbsDownloader.LOGTAG, "error occured in installation, errorCode:" + i, true);
        }
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(str);
        a(i, tbsLogInfo, eventType);
    }

    public void setInstallErrorCode(int i, Throwable th) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setFailDetail(th);
        a(i, tbsLogInfo, EventType.TYPE_INSTALL);
    }

    public void setLoadErrorCode(int i, String str) {
        TbsLogInfo tbsLogInfo = tbsLogInfo();
        tbsLogInfo.setErrorCode(i);
        tbsLogInfo.setEventTime(System.currentTimeMillis());
        tbsLogInfo.setFailDetail(str);
        eventReport(EventType.TYPE_LOAD, tbsLogInfo);
    }

    public void setLoadErrorCode(int i, Throwable th) {
        String str = "NULL";
        if (th != null) {
            String strSubstring = "msg: " + th.getMessage() + "; err: " + th + "; cause: " + Log.getStackTraceString(th.getCause());
            if (strSubstring.length() > 1024) {
                strSubstring = strSubstring.substring(0, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            }
            str = strSubstring;
        }
        setLoadErrorCode(i, str);
    }

    public void setShouldUploadEventReport(boolean z) {
        this.d = z;
    }

    public TbsLogInfo tbsLogInfo() {
        return new TbsLogInfo(null);
    }
}
