package com.tencent.smtt.sdk;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.smtt.utils.Apn;
import com.tencent.smtt.utils.TbsLog;
import com.vivo.push.util.VivoPushException;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: loaded from: classes.dex */
class ak {
    private static int d = 5;
    private static int e = 1;
    private static final String[] f = {"tbs_downloading_com.tencent.mtt", "tbs_downloading_com.tencent.mm", "tbs_downloading_com.tencent.mobileqq", "tbs_downloading_com.tencent.tbs", "tbs_downloading_com.qzone"};
    private boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f3714a;
    private Context g;
    private String h;
    private String i;
    private String j;
    private File k;
    private long l;
    private boolean o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;
    private HttpURLConnection t;
    private String u;
    private TbsLogReport.TbsLogInfo v;
    private String w;
    private int x;
    private boolean y;
    private Handler z;
    private int m = 30000;
    private int n = ILoginResultCode.ACCOUNT_FROZE;
    private int B = d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String[] f3715b = null;
    int c = 0;
    private Set<String> A = new HashSet();

    public ak(Context context) {
        this.g = context.getApplicationContext();
        this.v = TbsLogReport.getInstance(this.g).tbsLogInfo();
        this.u = "tbs_downloading_" + this.g.getPackageName();
        aq.a();
        this.k = aq.s(this.g);
        if (this.k == null) {
            throw new NullPointerException("TbsCorePrivateDir is null!");
        }
        e();
        this.w = null;
        this.x = -1;
    }

    private long a(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.v.setDownConsumeTime(jCurrentTimeMillis - j);
        this.v.setDownloadSize(j2);
        return jCurrentTimeMillis;
    }

    @TargetApi(8)
    static File a(Context context) {
        try {
            File file = Build.VERSION.SDK_INT >= 8 ? new File(com.tencent.smtt.utils.k.a(context, 4)) : null;
            if (file != null && !file.exists() && !file.isDirectory()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e2) {
            e2.printStackTrace();
            TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e2.getMessage());
            return null;
        }
    }

    private static File a(Context context, int i) {
        File file = new File(com.tencent.smtt.utils.k.a(context, i));
        if (file.exists() && file.isDirectory()) {
            if (new File(file, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : "x5.tbs.org").exists()) {
                return file;
            }
        }
        return null;
    }

    private String a(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        return stackTraceString.length() > 1024 ? stackTraceString.substring(0, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) : stackTraceString;
    }

    private String a(URL url) {
        try {
            return InetAddress.getByName(url.getHost()).getHostAddress();
        } catch (Error e2) {
            e2.printStackTrace();
            return "";
        } catch (Exception e3) {
            e3.printStackTrace();
            return "";
        }
    }

    private void a(int i, String str, boolean z) {
        if (z || this.p > this.B) {
            this.v.setErrorCode(i);
            this.v.setFailDetail(str);
        }
    }

    private void a(long j) {
        this.p++;
        if (j <= 0) {
            try {
                j = l();
            } catch (Exception unused) {
                return;
            }
        }
        Thread.sleep(j);
    }

    private void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(File file, Context context) {
        synchronized (com.tencent.smtt.utils.a.class) {
            if (file != null) {
                if (file.exists()) {
                    try {
                        File fileA = a(context);
                        if (fileA != null) {
                            File file2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) == 1 ? new File(fileA, "x5.tbs.decouple") : new File(fileA, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : "x5.tbs.org");
                            file2.delete();
                            com.tencent.smtt.utils.k.b(file, file2);
                            if (file2.getName().contains("tbs.org")) {
                                File[] fileArrListFiles = fileA.listFiles();
                                Pattern patternCompile = Pattern.compile("x5.backup(.*)");
                                for (File file3 : fileArrListFiles) {
                                    if (patternCompile.matcher(file3.getName()).find() && file3.isFile() && file3.exists()) {
                                        file3.delete();
                                    }
                                }
                                File file4 = new File(fileA, "x5.backup." + TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
                                if (file4.exists()) {
                                    TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupTbsApk]delete bacup config file error ");
                                    return;
                                }
                                file4.createNewFile();
                            }
                            if (TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1 && TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0) == com.tencent.smtt.utils.a.a(context, file)) {
                                File file5 = new File(fileA, "x5.tbs.decouple");
                                if (com.tencent.smtt.utils.a.a(context, file) != com.tencent.smtt.utils.a.a(context, file5)) {
                                    file5.delete();
                                    com.tencent.smtt.utils.k.b(file, file5);
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    private void a(String str) throws ProtocolException {
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = this.t;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable th) {
                TbsLog.e(TbsDownloader.LOGTAG, "[initHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
        }
        this.t = (HttpURLConnection) url.openConnection();
        this.t.setRequestProperty("User-Agent", TbsDownloader.a(this.g));
        this.t.setRequestProperty("Accept-Encoding", "identity");
        this.t.setRequestMethod("GET");
        this.t.setInstanceFollowRedirects(false);
        this.t.setConnectTimeout(this.n);
        this.t.setReadTimeout(this.m);
    }

    @TargetApi(8)
    static File b(Context context) {
        try {
            if (Build.VERSION.SDK_INT < 8) {
                return null;
            }
            File fileA = a(context, 4);
            if (fileA == null) {
                fileA = a(context, 3);
            }
            if (fileA == null) {
                fileA = a(context, 2);
            }
            return fileA == null ? a(context, 1) : fileA;
        } catch (Exception e2) {
            e2.printStackTrace();
            TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.backupApkPath] Exception is " + e2.getMessage());
            return null;
        }
    }

    private boolean b(int i) {
        try {
            File file = new File(this.k, "x5.tbs");
            File fileA = a(this.g);
            if (fileA == null) {
                return false;
            }
            File file2 = new File(fileA, TbsDownloader.getOverSea(this.g) ? "x5.oversea.tbs.org" : "x5.tbs.org");
            file.delete();
            com.tencent.smtt.utils.k.b(file2, file);
            if (com.tencent.smtt.utils.a.a(this.g, file, 0L, i)) {
                return true;
            }
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] verifyTbsApk error!!");
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader.copyTbsApkFromBackupToInstall] Exception is " + e2.getMessage());
            return false;
        }
    }

    public static void c(Context context) {
        try {
            aq.a();
            File fileS = aq.s(context);
            new File(fileS, "x5.tbs").delete();
            new File(fileS, "x5.tbs.temp").delete();
            File fileA = a(context);
            if (fileA != null) {
                new File(fileA, "x5.tbs.org").delete();
                new File(fileA, "x5.oversea.tbs.org").delete();
                File[] fileArrListFiles = fileA.listFiles();
                Pattern patternCompile = Pattern.compile("x5.backup(.*)");
                for (File file : fileArrListFiles) {
                    if (patternCompile.matcher(file.getName()).find() && file.isFile() && file.exists()) {
                        file.delete();
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private void c(boolean z) throws Throwable {
        com.tencent.smtt.utils.y.a(this.g);
        TbsDownloadConfig tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_FULL_PACKAGE, false);
        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, false);
        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -123);
        tbsDownloadConfig.commit();
        QbSdk.m.onDownloadFinish(z ? 100 : TbsListener.ErrorCode.DOWNLOAD_HAS_LOCAL_TBS_ERROR);
        int i = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean z2 = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1;
        if (i != 3 && i <= 10000) {
            aq.a().a(this.g, new File(this.k, "x5.tbs").getAbsolutePath(), tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0));
            a(new File(this.k, "x5.tbs"), this.g);
            return;
        }
        File fileA = a(this.g);
        if (fileA != null) {
            aq.a().b(this.g, a(i, fileA, z2));
            return;
        }
        c();
        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_NEEDDOWNLOAD, true);
        tbsDownloadConfig.commit();
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0086, code lost:
    
        if (r7 != r5) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean c(boolean r10, boolean r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.ak.c(boolean, boolean):boolean");
    }

    private boolean d(boolean z) {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.deleteFile] isApk=" + z);
        File file = z ? new File(this.k, "x5.tbs") : new File(this.k, "x5.tbs.temp");
        if (file.exists()) {
            return file.delete();
        }
        return true;
    }

    private void e() {
        this.p = 0;
        this.q = 0;
        this.l = -1L;
        this.j = null;
        this.o = false;
        this.r = false;
        this.s = false;
        this.y = false;
    }

    private void f() {
        TbsLogReport tbsLogReport;
        TbsLogReport.EventType eventType;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.closeHttpRequest]");
        HttpURLConnection httpURLConnection = this.t;
        if (httpURLConnection != null) {
            if (!this.r) {
                this.v.setResolveIp(a(httpURLConnection.getURL()));
            }
            try {
                this.t.disconnect();
            } catch (Throwable th) {
                TbsLog.e(TbsDownloader.LOGTAG, "[closeHttpRequest] mHttpRequest.disconnect() Throwable:" + th.toString());
            }
            this.t = null;
        }
        int i = this.v.f3636a;
        if (this.r || !this.y) {
            TbsDownloader.f3626a = false;
            return;
        }
        this.v.setEventTime(System.currentTimeMillis());
        String apnInfo = Apn.getApnInfo(this.g);
        if (apnInfo == null) {
            apnInfo = "";
        }
        int apnType = Apn.getApnType(this.g);
        this.v.setApn(apnInfo);
        this.v.setNetworkType(apnType);
        if (apnType != this.x || !apnInfo.equals(this.w)) {
            this.v.setNetworkChange(0);
        }
        if ((this.v.f3636a == 0 || this.v.f3636a == 107) && this.v.getDownFinalFlag() == 0 && (!Apn.isNetworkAvailable(this.g) || !k())) {
            a(101, (String) null, true);
        }
        if (TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
            tbsLogReport = TbsLogReport.getInstance(this.g);
            eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
        } else {
            tbsLogReport = TbsLogReport.getInstance(this.g);
            eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
        }
        tbsLogReport.eventReport(eventType, this.v);
        this.v.resetArgs();
        if (i != 100) {
            QbSdk.m.onDownloadFinish(i);
        }
    }

    private boolean g() {
        File file = new File(com.tencent.smtt.utils.k.a(this.g, 4), TbsDownloader.getOverSea(this.g) ? "x5.oversea.tbs.org" : "x5.tbs.org");
        int i = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        }
        return com.tencent.smtt.utils.a.a(this.g, file, 0L, i);
    }

    private void h() {
        try {
            if (TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                return;
            }
            File file = new File(com.tencent.smtt.utils.k.a(this.g, 4), TbsDownloader.getOverSea(this.g) ? "x5.oversea.tbs.org" : "x5.tbs.org");
            if (file.exists()) {
                file.delete();
                File[] fileArrListFiles = file.getParentFile().listFiles();
                Pattern patternCompile = Pattern.compile("x5.backup(.*)");
                for (File file2 : fileArrListFiles) {
                    if (patternCompile.matcher(file2.getName()).find() && file2.isFile() && file2.exists()) {
                        file2.delete();
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private boolean i() {
        return new File(this.k, "x5.tbs.temp").exists();
    }

    private long j() {
        File file = new File(this.k, "x5.tbs.temp");
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private boolean k() throws Throwable {
        InputStream inputStream;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        boolean z = false;
        Closeable closeable = null;
        closeable = null;
        InputStream inputStream2 = null;
        try {
            inputStream = Runtime.getRuntime().exec("ping www.qq.com").getInputStream();
            try {
                inputStreamReader = new InputStreamReader(inputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    int i = 0;
                    do {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            if (line.contains("TTL") || line.contains("ttl")) {
                                z = true;
                                break;
                            }
                            i++;
                        } catch (Throwable th) {
                            th = th;
                            closeable = inputStreamReader;
                            a(inputStream);
                            a(closeable);
                            a(bufferedReader);
                            throw th;
                        }
                    } while (i < 5);
                    a(inputStream);
                } catch (Throwable th2) {
                    inputStream2 = inputStream;
                    th = th2;
                    bufferedReader = null;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                a(inputStream);
                a(closeable);
                a(bufferedReader);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            bufferedReader = null;
        }
        a(inputStreamReader);
        a(bufferedReader);
        return z;
    }

    private long l() {
        int i = this.p;
        switch (i) {
            case 1:
            case 2:
                return ((long) i) * 20000;
            case 3:
            case 4:
                return 100000L;
            default:
                return 200000L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean m() throws Throwable {
        String wifiSSID;
        HttpURLConnection httpURLConnection;
        boolean z = false;
        boolean z2 = Apn.getApnType(this.g) == 3;
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] isWifi=" + z2);
        HttpURLConnection httpURLConnection2 = null;
        if (z2) {
            wifiSSID = Apn.getWifiSSID(this.g);
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] localBSSID=" + wifiSSID);
            try {
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) new URL("http://pms.mb.qq.com/rsp204").openConnection();
                        try {
                            httpURLConnection.setInstanceFollowRedirects(false);
                            httpURLConnection.setConnectTimeout(VivoPushException.REASON_CODE_ACCESS);
                            httpURLConnection.setReadTimeout(VivoPushException.REASON_CODE_ACCESS);
                            httpURLConnection.setUseCaches(false);
                            httpURLConnection.getInputStream();
                            int responseCode = httpURLConnection.getResponseCode();
                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDwonloader.detectWifiNetworkAvailable] responseCode=" + responseCode);
                            z = responseCode == 204;
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                }
            } catch (Exception unused2) {
            }
        } else {
            wifiSSID = null;
        }
        if (!z && !TextUtils.isEmpty(wifiSSID) && !this.A.contains(wifiSSID)) {
            this.A.add(wifiSSID);
            n();
            this.z.sendMessageDelayed(this.z.obtainMessage(150, wifiSSID), 120000L);
        }
        if (z && this.A.contains(wifiSSID)) {
            this.A.remove(wifiSSID);
        }
        return z;
    }

    private void n() {
        if (this.z == null) {
            this.z = new al(this, ap.a().getLooper());
        }
    }

    public Bundle a(int i, File file, boolean z) {
        File file2;
        if (z) {
            file2 = new File(file, "x5.tbs.decouple");
        } else {
            file2 = new File(file, TbsDownloader.getOverSea(this.g) ? "x5.oversea.tbs.org" : "x5.tbs.org");
        }
        int iA = com.tencent.smtt.utils.a.a(this.g, file2);
        File file3 = new File(this.k, "x5.tbs");
        String absolutePath = file3.exists() ? file3.getAbsolutePath() : null;
        int i2 = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
        Bundle bundle = new Bundle();
        bundle.putInt("operation", i);
        bundle.putInt("old_core_ver", iA);
        bundle.putInt("new_core_ver", i2);
        bundle.putString("old_apk_location", file2.getAbsolutePath());
        bundle.putString("new_apk_location", absolutePath);
        bundle.putString("diff_file_location", absolutePath);
        return bundle;
    }

    public void a(int i) {
        try {
            File file = new File(this.k, "x5.tbs");
            int iA = com.tencent.smtt.utils.a.a(this.g, file);
            if (-1 == iA || (i > 0 && i == iA)) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public boolean a() {
        TbsLog.i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #1");
        try {
            File file = new File(com.tencent.smtt.utils.k.a(this.g, 4), "x5.tbs.decouple");
            if (file.exists()) {
                TbsLog.i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #2");
            } else {
                File fileB = TbsDownloader.b(TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1));
                if (fileB != null && fileB.exists()) {
                    com.tencent.smtt.utils.k.b(fileB, file);
                }
            }
            if (!com.tencent.smtt.utils.a.a(this.g, file, 0L, TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, -1))) {
                return false;
            }
            TbsLog.i("TbsApkDownloader", "verifyAndInstallDecoupleCoreFromBackup #3");
            return aq.a().e(this.g);
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean a(boolean z) {
        String[] strArr;
        int i;
        if ((z && !m() && (!QbSdk.getDownloadWithoutWifi() || !Apn.isNetworkAvailable(this.g))) || (strArr = this.f3715b) == null || (i = this.c) < 0 || i >= strArr.length) {
            return false;
        }
        this.c = i + 1;
        this.j = strArr[i];
        this.p = 0;
        this.q = 0;
        this.l = -1L;
        this.o = false;
        this.r = false;
        this.s = false;
        this.y = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0079  */
    public boolean a(boolean z, boolean z2) throws Throwable {
        String str;
        boolean z3;
        TbsLogReport tbsLogReport;
        TbsLogReport.EventType eventType;
        int i = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_USE_BACKUP_VERSION, 0);
        int i2 = aq.a().i(this.g);
        if (i == 0) {
            i = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V, 0);
            str = "by default key";
        } else {
            str = "by new key";
        }
        this.f3714a = str;
        if (i != 0 && i != i2) {
            if (z2) {
                File fileA = TbsDownloader.a(i);
                if (fileA == null || !fileA.exists()) {
                    z3 = false;
                } else {
                    File file = new File(com.tencent.smtt.utils.k.a(this.g, 4), TbsDownloader.getOverSea(this.g) ? "x5.oversea.tbs.org" : "x5.tbs.org");
                    try {
                        if (TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_TBS_DOWNLOAD_V_TYPE, 0) != 1) {
                            com.tencent.smtt.utils.k.b(fileA, file);
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                if (!g()) {
                    h();
                    if (!com.tencent.smtt.utils.a.a(this.g, fileA, 0L, i)) {
                        com.tencent.smtt.utils.k.b(fileA);
                    }
                } else if (b(i)) {
                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-214);
                    c(false);
                    if (z3) {
                        a(100, "use local backup apk in startDownload" + this.f3714a, true);
                        if (TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                            tbsLogReport = TbsLogReport.getInstance(this.g);
                            eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
                        } else {
                            tbsLogReport = TbsLogReport.getInstance(this.g);
                            eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
                        }
                        tbsLogReport.eventReport(eventType, this.v);
                        this.v.resetArgs();
                    }
                    return true;
                }
            }
            if (c(false, z2)) {
                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_INTERRUPT_CODE_REASON, -214);
                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-214);
                c(false);
                return true;
            }
            if (!d(true) && !d(true)) {
                TbsLog.e(TbsDownloader.LOGTAG, "[TbsApkDownloader] delete file failed!");
                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-301);
            }
        }
        return false;
    }

    public int b(boolean z) {
        File fileA = a(this.g);
        if (z) {
            if (fileA == null) {
                return 0;
            }
            return com.tencent.smtt.utils.a.a(this.g, new File(fileA, "x5.tbs.decouple"));
        }
        if (fileA == null) {
            return 0;
        }
        Context context = this.g;
        return com.tencent.smtt.utils.a.a(context, new File(fileA, TbsDownloader.getOverSea(context) ? "x5.oversea.tbs.org" : "x5.tbs.org"));
    }

    public void b() {
        TbsLogReport tbsLogReport;
        TbsLogReport.EventType eventType;
        this.r = true;
        if (TbsShareManager.isThirdPartyApp(this.g)) {
            TbsLogReport.TbsLogInfo tbsLogInfo = TbsLogReport.getInstance(this.g).tbsLogInfo();
            tbsLogInfo.setErrorCode(-309);
            tbsLogInfo.setFailDetail(new Exception());
            if (TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADDECOUPLECORE, 0) == 1) {
                tbsLogReport = TbsLogReport.getInstance(this.g);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD_DECOUPLE;
            } else {
                tbsLogReport = TbsLogReport.getInstance(this.g);
                eventType = TbsLogReport.EventType.TYPE_DOWNLOAD;
            }
            tbsLogReport.eventReport(eventType, tbsLogInfo);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x035d A[Catch: Throwable -> 0x0a71, all -> 0x0a77, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x0a77, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:73:0x0252, B:75:0x0258, B:78:0x025d, B:80:0x0285, B:81:0x028a, B:83:0x0293, B:85:0x02af, B:87:0x02b5, B:88:0x02e6, B:94:0x0335, B:98:0x0340, B:100:0x0353, B:102:0x0358, B:109:0x0373, B:112:0x0378, B:113:0x0381, B:116:0x03a7, B:118:0x03af, B:120:0x03b7, B:122:0x03bf, B:124:0x03c5, B:126:0x03cc, B:127:0x03d1, B:128:0x03d9, B:130:0x03dd, B:142:0x03fe, B:144:0x040c, B:147:0x0418, B:150:0x042e, B:152:0x043c, B:154:0x0443, B:161:0x0478, B:438:0x0a82, B:441:0x0a88, B:443:0x0a8c, B:445:0x0a93, B:490:0x0b93, B:446:0x0ac4, B:448:0x0adb, B:177:0x04cb, B:181:0x04d5, B:183:0x04e8, B:188:0x04fa, B:197:0x050e, B:199:0x0517, B:204:0x0529, B:206:0x0533, B:210:0x053b, B:213:0x0542, B:168:0x0492, B:170:0x049a, B:216:0x0551, B:219:0x058e, B:221:0x0594, B:223:0x05b7, B:225:0x05bd, B:227:0x05c3, B:229:0x05cb, B:231:0x05cf, B:237:0x05e4, B:238:0x0611, B:242:0x062c, B:352:0x088b, B:388:0x094e, B:390:0x095b, B:427:0x0a62, B:428:0x0a6b, B:406:0x09eb, B:416:0x0a16, B:421:0x0a36, B:104:0x035d, B:106:0x0361, B:108:0x0369, B:89:0x02ea, B:77:0x025b), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0361 A[Catch: Throwable -> 0x032b, all -> 0x0a77, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x0a77, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:73:0x0252, B:75:0x0258, B:78:0x025d, B:80:0x0285, B:81:0x028a, B:83:0x0293, B:85:0x02af, B:87:0x02b5, B:88:0x02e6, B:94:0x0335, B:98:0x0340, B:100:0x0353, B:102:0x0358, B:109:0x0373, B:112:0x0378, B:113:0x0381, B:116:0x03a7, B:118:0x03af, B:120:0x03b7, B:122:0x03bf, B:124:0x03c5, B:126:0x03cc, B:127:0x03d1, B:128:0x03d9, B:130:0x03dd, B:142:0x03fe, B:144:0x040c, B:147:0x0418, B:150:0x042e, B:152:0x043c, B:154:0x0443, B:161:0x0478, B:438:0x0a82, B:441:0x0a88, B:443:0x0a8c, B:445:0x0a93, B:490:0x0b93, B:446:0x0ac4, B:448:0x0adb, B:177:0x04cb, B:181:0x04d5, B:183:0x04e8, B:188:0x04fa, B:197:0x050e, B:199:0x0517, B:204:0x0529, B:206:0x0533, B:210:0x053b, B:213:0x0542, B:168:0x0492, B:170:0x049a, B:216:0x0551, B:219:0x058e, B:221:0x0594, B:223:0x05b7, B:225:0x05bd, B:227:0x05c3, B:229:0x05cb, B:231:0x05cf, B:237:0x05e4, B:238:0x0611, B:242:0x062c, B:352:0x088b, B:388:0x094e, B:390:0x095b, B:427:0x0a62, B:428:0x0a6b, B:406:0x09eb, B:416:0x0a16, B:421:0x0a36, B:104:0x035d, B:106:0x0361, B:108:0x0369, B:89:0x02ea, B:77:0x025b), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0369 A[Catch: Throwable -> 0x0a71, all -> 0x0a77, TRY_ENTER, TryCatch #11 {all -> 0x0a77, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:73:0x0252, B:75:0x0258, B:78:0x025d, B:80:0x0285, B:81:0x028a, B:83:0x0293, B:85:0x02af, B:87:0x02b5, B:88:0x02e6, B:94:0x0335, B:98:0x0340, B:100:0x0353, B:102:0x0358, B:109:0x0373, B:112:0x0378, B:113:0x0381, B:116:0x03a7, B:118:0x03af, B:120:0x03b7, B:122:0x03bf, B:124:0x03c5, B:126:0x03cc, B:127:0x03d1, B:128:0x03d9, B:130:0x03dd, B:142:0x03fe, B:144:0x040c, B:147:0x0418, B:150:0x042e, B:152:0x043c, B:154:0x0443, B:161:0x0478, B:438:0x0a82, B:441:0x0a88, B:443:0x0a8c, B:445:0x0a93, B:490:0x0b93, B:446:0x0ac4, B:448:0x0adb, B:177:0x04cb, B:181:0x04d5, B:183:0x04e8, B:188:0x04fa, B:197:0x050e, B:199:0x0517, B:204:0x0529, B:206:0x0533, B:210:0x053b, B:213:0x0542, B:168:0x0492, B:170:0x049a, B:216:0x0551, B:219:0x058e, B:221:0x0594, B:223:0x05b7, B:225:0x05bd, B:227:0x05c3, B:229:0x05cb, B:231:0x05cf, B:237:0x05e4, B:238:0x0611, B:242:0x062c, B:352:0x088b, B:388:0x094e, B:390:0x095b, B:427:0x0a62, B:428:0x0a6b, B:406:0x09eb, B:416:0x0a16, B:421:0x0a36, B:104:0x035d, B:106:0x0361, B:108:0x0369, B:89:0x02ea, B:77:0x025b), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0378 A[Catch: Throwable -> 0x032b, all -> 0x0a77, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x0a77, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:73:0x0252, B:75:0x0258, B:78:0x025d, B:80:0x0285, B:81:0x028a, B:83:0x0293, B:85:0x02af, B:87:0x02b5, B:88:0x02e6, B:94:0x0335, B:98:0x0340, B:100:0x0353, B:102:0x0358, B:109:0x0373, B:112:0x0378, B:113:0x0381, B:116:0x03a7, B:118:0x03af, B:120:0x03b7, B:122:0x03bf, B:124:0x03c5, B:126:0x03cc, B:127:0x03d1, B:128:0x03d9, B:130:0x03dd, B:142:0x03fe, B:144:0x040c, B:147:0x0418, B:150:0x042e, B:152:0x043c, B:154:0x0443, B:161:0x0478, B:438:0x0a82, B:441:0x0a88, B:443:0x0a8c, B:445:0x0a93, B:490:0x0b93, B:446:0x0ac4, B:448:0x0adb, B:177:0x04cb, B:181:0x04d5, B:183:0x04e8, B:188:0x04fa, B:197:0x050e, B:199:0x0517, B:204:0x0529, B:206:0x0533, B:210:0x053b, B:213:0x0542, B:168:0x0492, B:170:0x049a, B:216:0x0551, B:219:0x058e, B:221:0x0594, B:223:0x05b7, B:225:0x05bd, B:227:0x05c3, B:229:0x05cb, B:231:0x05cf, B:237:0x05e4, B:238:0x0611, B:242:0x062c, B:352:0x088b, B:388:0x094e, B:390:0x095b, B:427:0x0a62, B:428:0x0a6b, B:406:0x09eb, B:416:0x0a16, B:421:0x0a36, B:104:0x035d, B:106:0x0361, B:108:0x0369, B:89:0x02ea, B:77:0x025b), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:126:0x03cc A[Catch: Throwable -> 0x032b, all -> 0x0a77, TryCatch #11 {all -> 0x0a77, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:73:0x0252, B:75:0x0258, B:78:0x025d, B:80:0x0285, B:81:0x028a, B:83:0x0293, B:85:0x02af, B:87:0x02b5, B:88:0x02e6, B:94:0x0335, B:98:0x0340, B:100:0x0353, B:102:0x0358, B:109:0x0373, B:112:0x0378, B:113:0x0381, B:116:0x03a7, B:118:0x03af, B:120:0x03b7, B:122:0x03bf, B:124:0x03c5, B:126:0x03cc, B:127:0x03d1, B:128:0x03d9, B:130:0x03dd, B:142:0x03fe, B:144:0x040c, B:147:0x0418, B:150:0x042e, B:152:0x043c, B:154:0x0443, B:161:0x0478, B:438:0x0a82, B:441:0x0a88, B:443:0x0a8c, B:445:0x0a93, B:490:0x0b93, B:446:0x0ac4, B:448:0x0adb, B:177:0x04cb, B:181:0x04d5, B:183:0x04e8, B:188:0x04fa, B:197:0x050e, B:199:0x0517, B:204:0x0529, B:206:0x0533, B:210:0x053b, B:213:0x0542, B:168:0x0492, B:170:0x049a, B:216:0x0551, B:219:0x058e, B:221:0x0594, B:223:0x05b7, B:225:0x05bd, B:227:0x05c3, B:229:0x05cb, B:231:0x05cf, B:237:0x05e4, B:238:0x0611, B:242:0x062c, B:352:0x088b, B:388:0x094e, B:390:0x095b, B:427:0x0a62, B:428:0x0a6b, B:406:0x09eb, B:416:0x0a16, B:421:0x0a36, B:104:0x035d, B:106:0x0361, B:108:0x0369, B:89:0x02ea, B:77:0x025b), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:132:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:133:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:156:0x0450  */
    /* JADX WARN: Code duplicated, block: B:163:0x0488  */
    /* JADX WARN: Code duplicated, block: B:249:0x064b A[Catch: all -> 0x0651, IOException -> 0x065e, TryCatch #25 {IOException -> 0x065e, all -> 0x0651, blocks: (B:247:0x0643, B:249:0x064b, B:257:0x066d, B:259:0x0675), top: B:527:0x0643 }] */
    /* JADX WARN: Code duplicated, block: B:256:0x066b  */
    /* JADX WARN: Code duplicated, block: B:257:0x066d A[Catch: all -> 0x0651, IOException -> 0x065e, TryCatch #25 {IOException -> 0x065e, all -> 0x0651, blocks: (B:247:0x0643, B:249:0x064b, B:257:0x066d, B:259:0x0675), top: B:527:0x0643 }] */
    /* JADX WARN: Code duplicated, block: B:261:0x0681  */
    /* JADX WARN: Code duplicated, block: B:273:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:288:0x0708  */
    /* JADX WARN: Code duplicated, block: B:289:0x070a  */
    /* JADX WARN: Code duplicated, block: B:298:0x072a A[Catch: all -> 0x08f4, IOException -> 0x08fc, TRY_ENTER, TRY_LEAVE, TryCatch #29 {IOException -> 0x08fc, all -> 0x08f4, blocks: (B:274:0x06d3, B:298:0x072a), top: B:519:0x06d3 }] */
    /* JADX WARN: Code duplicated, block: B:300:0x0732  */
    /* JADX WARN: Code duplicated, block: B:316:0x0780  */
    /* JADX WARN: Code duplicated, block: B:325:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:330:0x07ff A[Catch: all -> 0x07d5, IOException -> 0x07db, TRY_ENTER, TryCatch #24 {IOException -> 0x07db, all -> 0x07d5, blocks: (B:317:0x0788, B:319:0x0790, B:330:0x07ff, B:332:0x0826, B:334:0x0836, B:336:0x083d, B:338:0x0846, B:340:0x084e, B:342:0x0857, B:344:0x085f, B:346:0x0865, B:348:0x086c, B:349:0x0873), top: B:529:0x0788 }] */
    /* JADX WARN: Code duplicated, block: B:332:0x0826 A[Catch: all -> 0x07d5, IOException -> 0x07db, TRY_LEAVE, TryCatch #24 {IOException -> 0x07db, all -> 0x07d5, blocks: (B:317:0x0788, B:319:0x0790, B:330:0x07ff, B:332:0x0826, B:334:0x0836, B:336:0x083d, B:338:0x0846, B:340:0x084e, B:342:0x0857, B:344:0x085f, B:346:0x0865, B:348:0x086c, B:349:0x0873), top: B:529:0x0788 }] */
    /* JADX WARN: Code duplicated, block: B:354:0x0896  */
    /* JADX WARN: Code duplicated, block: B:360:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:362:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:390:0x095b A[Catch: Throwable -> 0x0a6c, all -> 0x0a77, TRY_LEAVE, TryCatch #11 {all -> 0x0a77, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:73:0x0252, B:75:0x0258, B:78:0x025d, B:80:0x0285, B:81:0x028a, B:83:0x0293, B:85:0x02af, B:87:0x02b5, B:88:0x02e6, B:94:0x0335, B:98:0x0340, B:100:0x0353, B:102:0x0358, B:109:0x0373, B:112:0x0378, B:113:0x0381, B:116:0x03a7, B:118:0x03af, B:120:0x03b7, B:122:0x03bf, B:124:0x03c5, B:126:0x03cc, B:127:0x03d1, B:128:0x03d9, B:130:0x03dd, B:142:0x03fe, B:144:0x040c, B:147:0x0418, B:150:0x042e, B:152:0x043c, B:154:0x0443, B:161:0x0478, B:438:0x0a82, B:441:0x0a88, B:443:0x0a8c, B:445:0x0a93, B:490:0x0b93, B:446:0x0ac4, B:448:0x0adb, B:177:0x04cb, B:181:0x04d5, B:183:0x04e8, B:188:0x04fa, B:197:0x050e, B:199:0x0517, B:204:0x0529, B:206:0x0533, B:210:0x053b, B:213:0x0542, B:168:0x0492, B:170:0x049a, B:216:0x0551, B:219:0x058e, B:221:0x0594, B:223:0x05b7, B:225:0x05bd, B:227:0x05c3, B:229:0x05cb, B:231:0x05cf, B:237:0x05e4, B:238:0x0611, B:242:0x062c, B:352:0x088b, B:388:0x094e, B:390:0x095b, B:427:0x0a62, B:428:0x0a6b, B:406:0x09eb, B:416:0x0a16, B:421:0x0a36, B:104:0x035d, B:106:0x0361, B:108:0x0369, B:89:0x02ea, B:77:0x025b), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:392:0x0968 A[PHI: r7 r27
      0x0968: PHI (r7v23 long) = (r7v22 long), (r7v25 long) binds: [B:407:0x09f4, B:391:0x0966] A[DONT_GENERATE, DONT_INLINE]
      0x0968: PHI (r27v11 boolean) = (r27v10 boolean), (r27v14 boolean) binds: [B:407:0x09f4, B:391:0x0966] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:399:0x09a3 A[Catch: all -> 0x0a60, TryCatch #0 {all -> 0x0a60, blocks: (B:397:0x099c, B:399:0x09a3, B:403:0x09ab, B:405:0x09b3, B:410:0x09fa, B:412:0x0a03, B:413:0x0a0a, B:414:0x0a0e, B:420:0x0a25), top: B:498:0x099c }] */
    /* JADX WARN: Code duplicated, block: B:423:0x0a41  */
    /* JADX WARN: Code duplicated, block: B:440:0x0a86 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:446:0x0ac4 A[Catch: all -> 0x0a77, TryCatch #11 {all -> 0x0a77, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:73:0x0252, B:75:0x0258, B:78:0x025d, B:80:0x0285, B:81:0x028a, B:83:0x0293, B:85:0x02af, B:87:0x02b5, B:88:0x02e6, B:94:0x0335, B:98:0x0340, B:100:0x0353, B:102:0x0358, B:109:0x0373, B:112:0x0378, B:113:0x0381, B:116:0x03a7, B:118:0x03af, B:120:0x03b7, B:122:0x03bf, B:124:0x03c5, B:126:0x03cc, B:127:0x03d1, B:128:0x03d9, B:130:0x03dd, B:142:0x03fe, B:144:0x040c, B:147:0x0418, B:150:0x042e, B:152:0x043c, B:154:0x0443, B:161:0x0478, B:438:0x0a82, B:441:0x0a88, B:443:0x0a8c, B:445:0x0a93, B:490:0x0b93, B:446:0x0ac4, B:448:0x0adb, B:177:0x04cb, B:181:0x04d5, B:183:0x04e8, B:188:0x04fa, B:197:0x050e, B:199:0x0517, B:204:0x0529, B:206:0x0533, B:210:0x053b, B:213:0x0542, B:168:0x0492, B:170:0x049a, B:216:0x0551, B:219:0x058e, B:221:0x0594, B:223:0x05b7, B:225:0x05bd, B:227:0x05c3, B:229:0x05cb, B:231:0x05cf, B:237:0x05e4, B:238:0x0611, B:242:0x062c, B:352:0x088b, B:388:0x094e, B:390:0x095b, B:427:0x0a62, B:428:0x0a6b, B:406:0x09eb, B:416:0x0a16, B:421:0x0a36, B:104:0x035d, B:106:0x0361, B:108:0x0369, B:89:0x02ea, B:77:0x025b), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:453:0x0aee  */
    /* JADX WARN: Code duplicated, block: B:455:0x0af2  */
    /* JADX WARN: Code duplicated, block: B:457:0x0af6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:461:0x0b01  */
    /* JADX WARN: Code duplicated, block: B:462:0x0b03  */
    /* JADX WARN: Code duplicated, block: B:465:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:467:0x0b0d  */
    /* JADX WARN: Code duplicated, block: B:468:0x0b0f  */
    /* JADX WARN: Code duplicated, block: B:469:0x0b11  */
    /* JADX WARN: Code duplicated, block: B:472:0x0b19  */
    /* JADX WARN: Code duplicated, block: B:473:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:474:0x0b40 A[PHI: r27
      0x0b40: PHI (r27v1 boolean) = (r27v0 boolean), (r27v3 boolean) binds: [B:454:0x0af0, B:472:0x0b19] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:477:0x0b49  */
    /* JADX WARN: Code duplicated, block: B:478:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:480:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:484:0x0b88  */
    /* JADX WARN: Code duplicated, block: B:488:0x0b90  */
    /* JADX WARN: Code duplicated, block: B:492:0x0ba0  */
    /* JADX WARN: Code duplicated, block: B:501:0x0252 A[EXC_TOP_SPLITTER, PHI: r7
      0x0252: PHI (r7v21 long) = (r7v19 long), (r7v55 long) binds: [B:56:0x018d, B:66:0x022e] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:505:0x0443 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:509:0x088b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:511:0x063b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:517:0x06a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:521:0x073b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:527:0x0643 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:531:0x06d9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:539:0x03dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:541:0x048a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x0477 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:545:0x0945 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:546:0x08b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:548:0x0a22 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:551:0x0adb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:553:0x043c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:569:0x0790 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x020c A[PHI: r7 r12
      0x020c: PHI (r7v54 long) = 
      (r7v21 long)
      (r7v21 long)
      (r7v21 long)
      (r7v21 long)
      (r7v21 long)
      (r7v21 long)
      (r7v21 long)
      (r7v21 long)
      (r7v52 long)
      (r7v19 long)
      (r7v55 long)
     binds: [B:132:0x03ea, B:239:0x0624, B:163:0x0488, B:171:0x04a5, B:214:0x054d, B:201:0x0524, B:185:0x04f5, B:149:0x042c, B:449:0x0ae6, B:63:0x020a, B:68:0x0248] A[DONT_GENERATE, DONT_INLINE]
      0x020c: PHI (r12v53 boolean) = 
      (r12v2 boolean)
      (r12v2 boolean)
      (r12v2 boolean)
      (r12v2 boolean)
      (r12v2 boolean)
      (r12v2 boolean)
      (r12v2 boolean)
      (r12v2 boolean)
      (r12v51 boolean)
      (r12v2 boolean)
      (r12v2 boolean)
     binds: [B:132:0x03ea, B:239:0x0624, B:163:0x0488, B:171:0x04a5, B:214:0x054d, B:201:0x0524, B:185:0x04f5, B:149:0x042c, B:449:0x0ae6, B:63:0x020a, B:68:0x0248] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x0258 A[Catch: Throwable -> 0x024b, all -> 0x0a77, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Throwable -> 0x024b, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:75:0x0258, B:80:0x0285, B:83:0x0293), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:77:0x025b A[Catch: all -> 0x0a77, Throwable -> 0x0a7b, TRY_ENTER, TryCatch #11 {all -> 0x0a77, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:73:0x0252, B:75:0x0258, B:78:0x025d, B:80:0x0285, B:81:0x028a, B:83:0x0293, B:85:0x02af, B:87:0x02b5, B:88:0x02e6, B:94:0x0335, B:98:0x0340, B:100:0x0353, B:102:0x0358, B:109:0x0373, B:112:0x0378, B:113:0x0381, B:116:0x03a7, B:118:0x03af, B:120:0x03b7, B:122:0x03bf, B:124:0x03c5, B:126:0x03cc, B:127:0x03d1, B:128:0x03d9, B:130:0x03dd, B:142:0x03fe, B:144:0x040c, B:147:0x0418, B:150:0x042e, B:152:0x043c, B:154:0x0443, B:161:0x0478, B:438:0x0a82, B:441:0x0a88, B:443:0x0a8c, B:445:0x0a93, B:490:0x0b93, B:446:0x0ac4, B:448:0x0adb, B:177:0x04cb, B:181:0x04d5, B:183:0x04e8, B:188:0x04fa, B:197:0x050e, B:199:0x0517, B:204:0x0529, B:206:0x0533, B:210:0x053b, B:213:0x0542, B:168:0x0492, B:170:0x049a, B:216:0x0551, B:219:0x058e, B:221:0x0594, B:223:0x05b7, B:225:0x05bd, B:227:0x05c3, B:229:0x05cb, B:231:0x05cf, B:237:0x05e4, B:238:0x0611, B:242:0x062c, B:352:0x088b, B:388:0x094e, B:390:0x095b, B:427:0x0a62, B:428:0x0a6b, B:406:0x09eb, B:416:0x0a16, B:421:0x0a36, B:104:0x035d, B:106:0x0361, B:108:0x0369, B:89:0x02ea, B:77:0x025b), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0285 A[Catch: Throwable -> 0x024b, all -> 0x0a77, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Throwable -> 0x024b, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:75:0x0258, B:80:0x0285, B:83:0x0293), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0293 A[Catch: Throwable -> 0x024b, all -> 0x0a77, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Throwable -> 0x024b, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:75:0x0258, B:80:0x0285, B:83:0x0293), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:87:0x02b5 A[Catch: Throwable -> 0x032b, all -> 0x0a77, TryCatch #11 {all -> 0x0a77, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:73:0x0252, B:75:0x0258, B:78:0x025d, B:80:0x0285, B:81:0x028a, B:83:0x0293, B:85:0x02af, B:87:0x02b5, B:88:0x02e6, B:94:0x0335, B:98:0x0340, B:100:0x0353, B:102:0x0358, B:109:0x0373, B:112:0x0378, B:113:0x0381, B:116:0x03a7, B:118:0x03af, B:120:0x03b7, B:122:0x03bf, B:124:0x03c5, B:126:0x03cc, B:127:0x03d1, B:128:0x03d9, B:130:0x03dd, B:142:0x03fe, B:144:0x040c, B:147:0x0418, B:150:0x042e, B:152:0x043c, B:154:0x0443, B:161:0x0478, B:438:0x0a82, B:441:0x0a88, B:443:0x0a8c, B:445:0x0a93, B:490:0x0b93, B:446:0x0ac4, B:448:0x0adb, B:177:0x04cb, B:181:0x04d5, B:183:0x04e8, B:188:0x04fa, B:197:0x050e, B:199:0x0517, B:204:0x0529, B:206:0x0533, B:210:0x053b, B:213:0x0542, B:168:0x0492, B:170:0x049a, B:216:0x0551, B:219:0x058e, B:221:0x0594, B:223:0x05b7, B:225:0x05bd, B:227:0x05c3, B:229:0x05cb, B:231:0x05cf, B:237:0x05e4, B:238:0x0611, B:242:0x062c, B:352:0x088b, B:388:0x094e, B:390:0x095b, B:427:0x0a62, B:428:0x0a6b, B:406:0x09eb, B:416:0x0a16, B:421:0x0a36, B:104:0x035d, B:106:0x0361, B:108:0x0369, B:89:0x02ea, B:77:0x025b), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:89:0x02ea A[Catch: Throwable -> 0x032b, all -> 0x0a77, TRY_LEAVE, TryCatch #11 {all -> 0x0a77, blocks: (B:57:0x018f, B:59:0x01a6, B:65:0x0228, B:67:0x0230, B:60:0x01da, B:62:0x01f4, B:73:0x0252, B:75:0x0258, B:78:0x025d, B:80:0x0285, B:81:0x028a, B:83:0x0293, B:85:0x02af, B:87:0x02b5, B:88:0x02e6, B:94:0x0335, B:98:0x0340, B:100:0x0353, B:102:0x0358, B:109:0x0373, B:112:0x0378, B:113:0x0381, B:116:0x03a7, B:118:0x03af, B:120:0x03b7, B:122:0x03bf, B:124:0x03c5, B:126:0x03cc, B:127:0x03d1, B:128:0x03d9, B:130:0x03dd, B:142:0x03fe, B:144:0x040c, B:147:0x0418, B:150:0x042e, B:152:0x043c, B:154:0x0443, B:161:0x0478, B:438:0x0a82, B:441:0x0a88, B:443:0x0a8c, B:445:0x0a93, B:490:0x0b93, B:446:0x0ac4, B:448:0x0adb, B:177:0x04cb, B:181:0x04d5, B:183:0x04e8, B:188:0x04fa, B:197:0x050e, B:199:0x0517, B:204:0x0529, B:206:0x0533, B:210:0x053b, B:213:0x0542, B:168:0x0492, B:170:0x049a, B:216:0x0551, B:219:0x058e, B:221:0x0594, B:223:0x05b7, B:225:0x05bd, B:227:0x05c3, B:229:0x05cb, B:231:0x05cf, B:237:0x05e4, B:238:0x0611, B:242:0x062c, B:352:0x088b, B:388:0x094e, B:390:0x095b, B:427:0x0a62, B:428:0x0a6b, B:406:0x09eb, B:416:0x0a16, B:421:0x0a36, B:104:0x035d, B:106:0x0361, B:108:0x0369, B:89:0x02ea, B:77:0x025b), top: B:500:0x018f }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0331  */
    /* JADX WARN: Code duplicated, block: B:96:0x033d  */
    /* JADX WARN: Code duplicated, block: B:97:0x033f  */
    /* JADX WARN: Instruction removed from duplicated block: B:330:0x07ff, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:83:0x0293, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x02b5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:89:0x02ea, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(boolean z, boolean z2) throws Throwable {
        int i;
        TbsDownloadConfig tbsDownloadConfig;
        int i2;
        int i3;
        int i4;
        TbsLogReport.TbsLogInfo tbsLogInfo;
        int i5;
        long j;
        Throwable th;
        String str;
        long j2;
        int i6;
        int apnType;
        String apnInfo;
        int responseCode;
        long j3;
        Throwable th2;
        InputStream gZIPInputStream;
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        IOException iOException;
        Throwable th3;
        boolean z3;
        int i7;
        String strA;
        String contentEncoding;
        byte[] bArr;
        long jCurrentTimeMillis;
        long j4;
        long j5;
        boolean z4;
        int i8;
        long j6;
        long jCurrentTimeMillis2;
        long j7;
        HttpURLConnection httpURLConnection;
        String str2;
        String str3;
        String str4;
        if (aq.a().c(this.g) && !z) {
            TbsDownloader.f3626a = false;
            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-322);
            return;
        }
        int i9 = TbsDownloadConfig.getInstance(this.g).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_RESPONSECODE, 0);
        boolean z5 = true;
        boolean z6 = i9 == 1 || i9 == 2 || i9 == 4;
        if (!z2 && a(z, z6)) {
            TbsDownloader.f3626a = false;
            return;
        }
        this.C = z;
        String str5 = null;
        this.h = TbsDownloadConfig.getInstance(this.g).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOADURL, null);
        String string = TbsDownloadConfig.getInstance(this.g).mPreferences.getString(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOADURL_LIST, null);
        TbsLog.i(TbsDownloader.LOGTAG, "backupUrlStrings:" + string, true);
        this.f3715b = null;
        this.c = 0;
        if (!z && string != null && !"".equals(string.trim())) {
            this.f3715b = string.trim().split(";");
        }
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mDownloadUrl=" + this.h + " backupUrlStrings=" + string + " mLocation=" + this.j + " mCanceled=" + this.r + " mHttpRequest=" + this.t);
        if (this.h == null && this.j == null) {
            QbSdk.m.onDownloadFinish(110);
            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-302);
            return;
        }
        if (this.t != null && !this.r) {
            QbSdk.m.onDownloadFinish(110);
            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-303);
            return;
        }
        if (!z && this.A.contains(Apn.getWifiSSID(this.g))) {
            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] WIFI Unavailable");
            QbSdk.m.onDownloadFinish(110);
            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-304);
            return;
        }
        e();
        TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...", true);
        long downloadMaxflow = TbsDownloadConfig.getInstance(this.g).getDownloadMaxflow();
        long j8 = 0;
        long j9 = TbsDownloadConfig.getInstance(this.g).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, 0L);
        this.B = z ? e : d;
        long j10 = j9;
        boolean zC = false;
        while (true) {
            if (this.p <= this.B) {
                if (this.q <= 8) {
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    if (z) {
                        this.y = z5;
                        if (this.j != null) {
                            str = this.j;
                        } else {
                            str = this.h;
                        }
                        TbsLog.i(TbsDownloader.LOGTAG, "try url:" + str + ",mRetryTimes:" + this.p, z5);
                        if (!str.equals(this.i)) {
                            this.v.setDownloadUrl(str);
                        }
                        this.i = str;
                        a(str);
                        if (this.o) {
                            j = downloadMaxflow;
                            j2 = 0;
                        } else {
                            j2 = j();
                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] range=" + j2);
                            j = downloadMaxflow;
                            if (this.l <= j8) {
                                TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...current" + j2, true);
                                httpURLConnection = this.t;
                                str2 = "Range";
                                str3 = "bytes=" + j2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                            } else {
                                TbsLog.i(TbsDownloader.LOGTAG, "#1 STEP 1/2 begin downloading...current/total=" + j2 + "/" + this.l, true);
                                httpURLConnection = this.t;
                                str2 = "Range";
                                str3 = "bytes=" + j2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.l;
                            }
                            httpURLConnection.setRequestProperty(str2, str3);
                        }
                        TbsLogReport.TbsLogInfo tbsLogInfo2 = this.v;
                        if (j2 == 0) {
                            i6 = 0;
                        } else {
                            i6 = 1;
                        }
                        tbsLogInfo2.setDownloadCancel(i6);
                        apnType = Apn.getApnType(this.g);
                        apnInfo = Apn.getApnInfo(this.g);
                        if (this.w != null) {
                            if (apnType == this.x) {
                                this.v.setNetworkChange(0);
                                this.w = apnInfo;
                                this.x = apnType;
                            } else {
                                this.v.setNetworkChange(0);
                                this.w = apnInfo;
                                this.x = apnType;
                            }
                        } else if (apnType == this.x) {
                            this.v.setNetworkChange(0);
                            this.w = apnInfo;
                            this.x = apnType;
                        } else {
                            this.v.setNetworkChange(0);
                            this.w = apnInfo;
                            this.x = apnType;
                        }
                        if (this.p >= 1) {
                            this.t.addRequestProperty("Referer", this.h);
                        }
                        responseCode = this.t.getResponseCode();
                        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] responseCode=" + responseCode);
                        this.v.setHttpCode(responseCode);
                        if (!z) {
                            b();
                            if (QbSdk.m != null) {
                                QbSdk.m.onDownloadFinish(111);
                            }
                            TbsLog.i(TbsDownloader.LOGTAG, "Download is canceled due to NOT_WIFI error!", false);
                        }
                        if (this.r) {
                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                            if (!z) {
                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                TbsDownloadConfig.getInstance(this.g).commit();
                            }
                        } else if (responseCode == 200) {
                            this.l = ((long) this.t.getContentLength()) + j2;
                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mContentLength=" + this.l);
                            this.v.setPkgSize(this.l);
                            j3 = TbsDownloadConfig.getInstance(this.g).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
                            if (j3 != 0) {
                            }
                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] begin readResponse");
                            inputStream = this.t.getInputStream();
                            if (inputStream != null) {
                                contentEncoding = this.t.getContentEncoding();
                                if (contentEncoding != null) {
                                    if (contentEncoding.contains("gzip")) {
                                        gZIPInputStream = new GZIPInputStream(inputStream);
                                    } else if (contentEncoding == null) {
                                        gZIPInputStream = inputStream;
                                    } else {
                                        gZIPInputStream = inputStream;
                                    }
                                } else if (contentEncoding == null) {
                                    gZIPInputStream = inputStream;
                                } else {
                                    gZIPInputStream = inputStream;
                                }
                                bArr = new byte[8192];
                                fileOutputStream = new FileOutputStream(new File(this.k, "x5.tbs.temp"), true);
                                jCurrentTimeMillis = System.currentTimeMillis();
                                long j11 = j2;
                                j4 = jCurrentTimeMillis3;
                                j5 = j11;
                                while (true) {
                                    if (this.r) {
                                        TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...Canceled!", true);
                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                    } else {
                                        zC = zC;
                                        i8 = gZIPInputStream.read(bArr, 0, 8192);
                                        if (i8 <= 0) {
                                            if (this.f3715b != null) {
                                            }
                                            this.s = true;
                                            if (this.f3715b != null) {
                                                zC = true;
                                            } else {
                                                zC = zC;
                                            }
                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-311);
                                        } else {
                                            fileOutputStream.write(bArr, 0, i8);
                                            fileOutputStream.flush();
                                            if (z) {
                                                inputStream = inputStream;
                                                j = j;
                                                j6 = j10;
                                            } else {
                                                inputStream = inputStream;
                                                j10 += (long) i8;
                                                if (j10 >= j) {
                                                    TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append("downloadFlow=");
                                                    sb.append(j10);
                                                    sb.append(" downloadMaxflow=");
                                                    j = j;
                                                    sb.append(j);
                                                    a(112, sb.toString(), true);
                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-307);
                                                    j6 = j10;
                                                } else {
                                                    j = j;
                                                    j6 = j10;
                                                    if (!com.tencent.smtt.utils.k.b(this.g)) {
                                                        TbsLog.i(TbsDownloader.LOGTAG, "DownloadEnd FreeSpace too small ", true);
                                                        a(105, "freespace=" + com.tencent.smtt.utils.y.a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.g).getDownloadMinFreeSpace(), true);
                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-308);
                                                    }
                                                }
                                                j10 = j6;
                                                z4 = false;
                                            }
                                            long j12 = i8;
                                            long jA = a(j4, j12);
                                            jCurrentTimeMillis2 = System.currentTimeMillis();
                                            j7 = j5 + j12;
                                            if (jCurrentTimeMillis2 - jCurrentTimeMillis > 1000) {
                                                TbsLog.i(TbsDownloader.LOGTAG, "#2 STEP 1/2 begin downloading...current/total=" + j7 + "/" + this.l, true);
                                                if (QbSdk.m != null) {
                                                    double d2 = j7;
                                                    double d3 = this.l;
                                                    Double.isNaN(d2);
                                                    Double.isNaN(d3);
                                                    QbSdk.m.onDownloadProgress((int) ((d2 / d3) * 100.0d));
                                                }
                                                if (z) {
                                                }
                                                jCurrentTimeMillis = jCurrentTimeMillis2;
                                            }
                                            j4 = jA;
                                            j5 = j7;
                                            j10 = j6;
                                            j = j;
                                            inputStream = inputStream;
                                            zC = zC;
                                            bArr = bArr;
                                        }
                                        if (z4) {
                                            a(fileOutputStream);
                                            a(gZIPInputStream);
                                            a(inputStream);
                                            if (!z) {
                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                TbsDownloadConfig.getInstance(this.g).commit();
                                            }
                                            downloadMaxflow = j;
                                            zC = zC;
                                            z5 = true;
                                            str5 = null;
                                            j8 = 0;
                                        }
                                    }
                                    zC = zC;
                                    z4 = false;
                                    inputStream = inputStream;
                                    j = j;
                                    if (z4) {
                                        a(fileOutputStream);
                                        a(gZIPInputStream);
                                        a(inputStream);
                                        if (!z) {
                                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                            TbsDownloadConfig.getInstance(this.g).commit();
                                        }
                                        downloadMaxflow = j;
                                        zC = zC;
                                        z5 = true;
                                        str5 = null;
                                        j8 = 0;
                                    }
                                }
                            } else {
                                zC = zC;
                                inputStream = inputStream;
                                gZIPInputStream = null;
                                fileOutputStream = null;
                            }
                            a(fileOutputStream);
                            a(gZIPInputStream);
                            a(inputStream);
                            if (!this.s) {
                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-319);
                            }
                            if (!z) {
                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                TbsDownloadConfig.getInstance(this.g).commit();
                            }
                        } else {
                            if (responseCode >= 300) {
                            }
                            a(102, String.valueOf(responseCode), false);
                            if (responseCode == 416) {
                                if (c(true, z6)) {
                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-214);
                                    if (!z) {
                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                        TbsDownloadConfig.getInstance(this.g).commit();
                                    }
                                    zC = true;
                                } else {
                                    d(false);
                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-313);
                                    if (!z) {
                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                        TbsDownloadConfig.getInstance(this.g).commit();
                                    }
                                }
                            } else if (responseCode != 403) {
                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-314);
                                if (!z) {
                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                    TbsDownloadConfig.getInstance(this.g).commit();
                                }
                            } else {
                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-314);
                                if (!z) {
                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                    TbsDownloadConfig.getInstance(this.g).commit();
                                }
                            }
                        }
                    } else {
                        try {
                            try {
                                if (jCurrentTimeMillis3 - TbsDownloadConfig.getInstance(this.g).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, j8) > 86400000) {
                                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] OVER DOWNLOAD_PERIOD");
                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_STARTTIME, Long.valueOf(jCurrentTimeMillis3));
                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j8));
                                    TbsDownloadConfig.getInstance(this.g).commit();
                                    j10 = j8;
                                } else {
                                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] downloadFlow=" + j10);
                                    if (j10 >= downloadMaxflow) {
                                        TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", z5);
                                        a(112, (String) null, z5);
                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-307);
                                        if (!z) {
                                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                            TbsDownloadConfig.getInstance(this.g).commit();
                                        }
                                    }
                                }
                                if (com.tencent.smtt.utils.k.b(this.g)) {
                                    try {
                                        this.y = z5;
                                        if (this.j != null) {
                                            str = this.j;
                                        } else {
                                            str = this.h;
                                        }
                                        TbsLog.i(TbsDownloader.LOGTAG, "try url:" + str + ",mRetryTimes:" + this.p, z5);
                                        if (!str.equals(this.i)) {
                                            this.v.setDownloadUrl(str);
                                        }
                                        this.i = str;
                                        a(str);
                                        if (this.o) {
                                            j2 = j();
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] range=" + j2);
                                            j = downloadMaxflow;
                                            try {
                                                if (this.l <= j8) {
                                                    TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...current" + j2, true);
                                                    httpURLConnection = this.t;
                                                    str2 = "Range";
                                                    str3 = "bytes=" + j2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                                                } else {
                                                    TbsLog.i(TbsDownloader.LOGTAG, "#1 STEP 1/2 begin downloading...current/total=" + j2 + "/" + this.l, true);
                                                    httpURLConnection = this.t;
                                                    str2 = "Range";
                                                    str3 = "bytes=" + j2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.l;
                                                }
                                                httpURLConnection.setRequestProperty(str2, str3);
                                            } catch (Throwable th4) {
                                                th = th4;
                                                j = j;
                                                if (th instanceof SSLHandshakeException) {
                                                    str4 = null;
                                                    th.printStackTrace();
                                                    j8 = 0;
                                                    a(0L);
                                                    a(107, a(th), false);
                                                    if (this.r) {
                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                            TbsDownloadConfig.getInstance(this.g).commit();
                                                        }
                                                        zC = zC;
                                                    } else {
                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                            TbsDownloadConfig.getInstance(this.g).commit();
                                                        }
                                                        z5 = true;
                                                        long j13 = j;
                                                        str5 = str4;
                                                        downloadMaxflow = j13;
                                                    }
                                                } else {
                                                    str4 = null;
                                                    th.printStackTrace();
                                                    j8 = 0;
                                                    a(0L);
                                                    a(107, a(th), false);
                                                    if (this.r) {
                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                            TbsDownloadConfig.getInstance(this.g).commit();
                                                        }
                                                        zC = zC;
                                                    } else {
                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                            TbsDownloadConfig.getInstance(this.g).commit();
                                                        }
                                                        z5 = true;
                                                        long j14 = j;
                                                        str5 = str4;
                                                        downloadMaxflow = j14;
                                                    }
                                                }
                                                if (!this.r) {
                                                    if (this.s) {
                                                        if (this.f3715b == null) {
                                                            zC = c(true, z6);
                                                        }
                                                        TbsLogReport.TbsLogInfo tbsLogInfo3 = this.v;
                                                        if (zC) {
                                                            i4 = 1;
                                                        } else {
                                                            i4 = 0;
                                                        }
                                                        tbsLogInfo3.setUnpkgFlag(i4);
                                                        if (z6) {
                                                            tbsLogInfo = this.v;
                                                            i5 = 0;
                                                        } else {
                                                            tbsLogInfo = this.v;
                                                            if (zC) {
                                                                i5 = 1;
                                                            } else {
                                                                i5 = 2;
                                                            }
                                                        }
                                                        tbsLogInfo.setPatchUpdateFlag(i5);
                                                        if (zC) {
                                                            c(true);
                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-317);
                                                            a(100, "success", true);
                                                            i = 0;
                                                        } else {
                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-318);
                                                            i = 0;
                                                            d(false);
                                                        }
                                                    } else {
                                                        i = 0;
                                                    }
                                                    tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
                                                    if (zC) {
                                                        i2 = 1;
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i) + 1));
                                                    } else {
                                                        i2 = 1;
                                                        i3 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i) + 1;
                                                        tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i3));
                                                        if (i3 == tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
                                                            this.v.setDownloadCancel(2);
                                                        }
                                                    }
                                                    tbsDownloadConfig.commit();
                                                    TbsLogReport.TbsLogInfo tbsLogInfo4 = this.v;
                                                    if (!zC) {
                                                        i2 = 0;
                                                    }
                                                    tbsLogInfo4.setDownFinalFlag(i2);
                                                }
                                                f();
                                                return;
                                            }
                                        } else {
                                            j = downloadMaxflow;
                                            j2 = 0;
                                        }
                                        try {
                                            TbsLogReport.TbsLogInfo tbsLogInfo5 = this.v;
                                            if (j2 == 0) {
                                                i6 = 0;
                                            } else {
                                                i6 = 1;
                                            }
                                            tbsLogInfo5.setDownloadCancel(i6);
                                            apnType = Apn.getApnType(this.g);
                                            apnInfo = Apn.getApnInfo(this.g);
                                            if (this.w != null && this.x == -1) {
                                                this.w = apnInfo;
                                                this.x = apnType;
                                            } else if (apnType == this.x || !apnInfo.equals(this.w)) {
                                                this.v.setNetworkChange(0);
                                                this.w = apnInfo;
                                                this.x = apnType;
                                            }
                                            if (this.p >= 1) {
                                                this.t.addRequestProperty("Referer", this.h);
                                            }
                                            responseCode = this.t.getResponseCode();
                                            TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] responseCode=" + responseCode);
                                            this.v.setHttpCode(responseCode);
                                            if (!z && !TbsDownloader.getOverSea(this.g) && ((Apn.getApnType(this.g) != 3 || Apn.getApnType(this.g) == 0) && !QbSdk.getDownloadWithoutWifi())) {
                                                b();
                                                if (QbSdk.m != null) {
                                                    QbSdk.m.onDownloadFinish(111);
                                                }
                                                TbsLog.i(TbsDownloader.LOGTAG, "Download is canceled due to NOT_WIFI error!", false);
                                            }
                                            if (this.r) {
                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                if (!z) {
                                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                }
                                            } else {
                                                if (responseCode == 200 && responseCode != 206) {
                                                    if (responseCode >= 300 || responseCode > 307) {
                                                        a(102, String.valueOf(responseCode), false);
                                                        if (responseCode == 416) {
                                                            if (c(true, z6)) {
                                                                try {
                                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-214);
                                                                    if (!z) {
                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                    }
                                                                    zC = true;
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    j = j;
                                                                    zC = true;
                                                                    if (th instanceof SSLHandshakeException) {
                                                                        str4 = null;
                                                                        th.printStackTrace();
                                                                        j8 = 0;
                                                                        a(0L);
                                                                        a(107, a(th), false);
                                                                        if (this.r) {
                                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                                            if (!z) {
                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                            }
                                                                            zC = zC;
                                                                        } else {
                                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                                                            if (!z) {
                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                            }
                                                                            z5 = true;
                                                                            long j15 = j;
                                                                            str5 = str4;
                                                                            downloadMaxflow = j15;
                                                                        }
                                                                    } else {
                                                                        str4 = null;
                                                                        th.printStackTrace();
                                                                        j8 = 0;
                                                                        a(0L);
                                                                        a(107, a(th), false);
                                                                        if (this.r) {
                                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                                            if (!z) {
                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                            }
                                                                            zC = zC;
                                                                        } else {
                                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                                                            if (!z) {
                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                            }
                                                                            z5 = true;
                                                                            long j16 = j;
                                                                            str5 = str4;
                                                                            downloadMaxflow = j16;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                d(false);
                                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-313);
                                                                if (!z) {
                                                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                                }
                                                            }
                                                        } else if ((responseCode != 403 || responseCode == 406) && this.l == -1) {
                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-314);
                                                            if (!z) {
                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                            }
                                                        } else {
                                                            if (responseCode == 202) {
                                                                if (!z) {
                                                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                                }
                                                            } else if (this.p < this.B && responseCode == 503) {
                                                                a(Long.parseLong(this.t.getHeaderField("Retry-After")));
                                                                if (this.r) {
                                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                                    if (!z) {
                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                    }
                                                                } else if (!z) {
                                                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                                }
                                                            } else if (this.p < this.B && (responseCode == 408 || responseCode == 504 || responseCode == 502 || responseCode == 408)) {
                                                                a(0L);
                                                                if (this.r) {
                                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                                    if (!z) {
                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                    }
                                                                } else if (!z) {
                                                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                                }
                                                            } else if (j() > 0 || this.o || responseCode == 410) {
                                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-315);
                                                                if (!z) {
                                                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                                }
                                                            } else {
                                                                this.o = true;
                                                                if (!z) {
                                                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                                }
                                                            }
                                                            downloadMaxflow = j;
                                                            z5 = true;
                                                            str5 = null;
                                                            j8 = 0;
                                                        }
                                                    } else {
                                                        String headerField = this.t.getHeaderField("Location");
                                                        if (TextUtils.isEmpty(headerField)) {
                                                            a(TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY, (String) null, true);
                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-312);
                                                            if (!z) {
                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                            }
                                                        } else {
                                                            this.j = headerField;
                                                            this.q++;
                                                            if (!z) {
                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                            }
                                                            downloadMaxflow = j;
                                                            z5 = true;
                                                            str5 = null;
                                                            j8 = 0;
                                                        }
                                                    }
                                                }
                                                this.l = ((long) this.t.getContentLength()) + j2;
                                                TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] mContentLength=" + this.l);
                                                this.v.setPkgSize(this.l);
                                                j3 = TbsDownloadConfig.getInstance(this.g).mPreferences.getLong(TbsDownloadConfig.TbsConfigKey.KEY_TBSAPKFILESIZE, 0L);
                                                if (j3 != 0 || this.l == j3) {
                                                    TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.startDownload] begin readResponse");
                                                    try {
                                                        inputStream = this.t.getInputStream();
                                                        if (inputStream != null) {
                                                            try {
                                                                contentEncoding = this.t.getContentEncoding();
                                                                if (contentEncoding != null) {
                                                                    try {
                                                                        if (contentEncoding.contains("gzip")) {
                                                                            gZIPInputStream = new GZIPInputStream(inputStream);
                                                                        } else if (contentEncoding == null && contentEncoding.contains("deflate")) {
                                                                            gZIPInputStream = new InflaterInputStream(inputStream, new Inflater(true));
                                                                        } else {
                                                                            gZIPInputStream = inputStream;
                                                                        }
                                                                    } catch (IOException e2) {
                                                                        iOException = e2;
                                                                        zC = zC;
                                                                        gZIPInputStream = null;
                                                                        fileOutputStream = null;
                                                                        inputStream = inputStream;
                                                                        j = j;
                                                                        try {
                                                                            iOException.printStackTrace();
                                                                            if (iOException instanceof SocketTimeoutException) {
                                                                            }
                                                                            this.m = 100000;
                                                                            a(0L);
                                                                            a(103, a(iOException), false);
                                                                            a(fileOutputStream);
                                                                            a(gZIPInputStream);
                                                                            a(inputStream);
                                                                            if (!z) {
                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                            }
                                                                            downloadMaxflow = j;
                                                                            zC = zC;
                                                                            z5 = true;
                                                                            str5 = null;
                                                                            j8 = 0;
                                                                        } catch (Throwable th6) {
                                                                            th3 = th6;
                                                                            th2 = th3;
                                                                            a(fileOutputStream);
                                                                            a(gZIPInputStream);
                                                                            a(inputStream);
                                                                            throw th2;
                                                                        }
                                                                    } catch (Throwable th7) {
                                                                        th2 = th7;
                                                                        gZIPInputStream = null;
                                                                        fileOutputStream = null;
                                                                        inputStream = inputStream;
                                                                        a(fileOutputStream);
                                                                        a(gZIPInputStream);
                                                                        a(inputStream);
                                                                        throw th2;
                                                                    }
                                                                } else if (contentEncoding == null) {
                                                                    gZIPInputStream = inputStream;
                                                                } else {
                                                                    gZIPInputStream = inputStream;
                                                                }
                                                                try {
                                                                    bArr = new byte[8192];
                                                                    fileOutputStream = new FileOutputStream(new File(this.k, "x5.tbs.temp"), true);
                                                                    try {
                                                                        jCurrentTimeMillis = System.currentTimeMillis();
                                                                        long j17 = j2;
                                                                        j4 = jCurrentTimeMillis3;
                                                                        j5 = j17;
                                                                        while (true) {
                                                                            if (this.r) {
                                                                                try {
                                                                                    TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...Canceled!", true);
                                                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                                                } catch (IOException e3) {
                                                                                    iOException = e3;
                                                                                    zC = zC;
                                                                                    inputStream = inputStream;
                                                                                    j = j;
                                                                                    iOException.printStackTrace();
                                                                                    if (iOException instanceof SocketTimeoutException) {
                                                                                    }
                                                                                    this.m = 100000;
                                                                                    a(0L);
                                                                                    a(103, a(iOException), false);
                                                                                    a(fileOutputStream);
                                                                                    a(gZIPInputStream);
                                                                                    a(inputStream);
                                                                                    if (!z) {
                                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                                    }
                                                                                    downloadMaxflow = j;
                                                                                    zC = zC;
                                                                                    z5 = true;
                                                                                    str5 = null;
                                                                                    j8 = 0;
                                                                                } catch (Throwable th8) {
                                                                                    th2 = th8;
                                                                                    inputStream = inputStream;
                                                                                    a(fileOutputStream);
                                                                                    a(gZIPInputStream);
                                                                                    a(inputStream);
                                                                                    throw th2;
                                                                                }
                                                                            } else {
                                                                                zC = zC;
                                                                                try {
                                                                                    i8 = gZIPInputStream.read(bArr, 0, 8192);
                                                                                    if (i8 <= 0) {
                                                                                        try {
                                                                                            if (this.f3715b != null || c(true, z6)) {
                                                                                                this.s = true;
                                                                                                if (this.f3715b != null) {
                                                                                                    zC = true;
                                                                                                } else {
                                                                                                    zC = zC;
                                                                                                }
                                                                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-311);
                                                                                            } else if (z || !a(false)) {
                                                                                                this.s = true;
                                                                                                inputStream = inputStream;
                                                                                                j = j;
                                                                                                z4 = false;
                                                                                                zC = false;
                                                                                            } else {
                                                                                                inputStream = inputStream;
                                                                                                j = j;
                                                                                                z4 = true;
                                                                                            }
                                                                                        } catch (IOException e4) {
                                                                                            iOException = e4;
                                                                                            inputStream = inputStream;
                                                                                            j = j;
                                                                                            iOException.printStackTrace();
                                                                                            if (iOException instanceof SocketTimeoutException) {
                                                                                            }
                                                                                            this.m = 100000;
                                                                                            a(0L);
                                                                                            a(103, a(iOException), false);
                                                                                            a(fileOutputStream);
                                                                                            a(gZIPInputStream);
                                                                                            a(inputStream);
                                                                                            if (!z) {
                                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                                            }
                                                                                            downloadMaxflow = j;
                                                                                            zC = zC;
                                                                                            z5 = true;
                                                                                            str5 = null;
                                                                                            j8 = 0;
                                                                                        } catch (Throwable th9) {
                                                                                            th2 = th9;
                                                                                            inputStream = inputStream;
                                                                                            a(fileOutputStream);
                                                                                            a(gZIPInputStream);
                                                                                            a(inputStream);
                                                                                            throw th2;
                                                                                        }
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr, 0, i8);
                                                                                        fileOutputStream.flush();
                                                                                        if (z) {
                                                                                            inputStream = inputStream;
                                                                                            j10 += (long) i8;
                                                                                            if (j10 >= j) {
                                                                                                try {
                                                                                                    TbsLog.i(TbsDownloader.LOGTAG, "STEP 1/2 begin downloading...failed because you exceeded max flow!", true);
                                                                                                    StringBuilder sb2 = new StringBuilder();
                                                                                                    sb2.append("downloadFlow=");
                                                                                                    sb2.append(j10);
                                                                                                    sb2.append(" downloadMaxflow=");
                                                                                                    j = j;
                                                                                                    try {
                                                                                                        sb2.append(j);
                                                                                                        a(112, sb2.toString(), true);
                                                                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-307);
                                                                                                        j6 = j10;
                                                                                                    } catch (IOException e5) {
                                                                                                        e = e5;
                                                                                                        iOException = e;
                                                                                                        iOException.printStackTrace();
                                                                                                        if (iOException instanceof SocketTimeoutException) {
                                                                                                        }
                                                                                                        this.m = 100000;
                                                                                                        a(0L);
                                                                                                        a(103, a(iOException), false);
                                                                                                        a(fileOutputStream);
                                                                                                        a(gZIPInputStream);
                                                                                                        a(inputStream);
                                                                                                        if (!z) {
                                                                                                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                            TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                        }
                                                                                                        downloadMaxflow = j;
                                                                                                        zC = zC;
                                                                                                        z5 = true;
                                                                                                        str5 = null;
                                                                                                        j8 = 0;
                                                                                                    } catch (Throwable th10) {
                                                                                                        th = th10;
                                                                                                        th2 = th;
                                                                                                        a(fileOutputStream);
                                                                                                        a(gZIPInputStream);
                                                                                                        a(inputStream);
                                                                                                        throw th2;
                                                                                                    }
                                                                                                } catch (IOException e6) {
                                                                                                    e = e6;
                                                                                                    j = j;
                                                                                                } catch (Throwable th11) {
                                                                                                    th = th11;
                                                                                                }
                                                                                            } else {
                                                                                                j = j;
                                                                                                j6 = j10;
                                                                                                try {
                                                                                                    if (!com.tencent.smtt.utils.k.b(this.g)) {
                                                                                                        TbsLog.i(TbsDownloader.LOGTAG, "DownloadEnd FreeSpace too small ", true);
                                                                                                        a(105, "freespace=" + com.tencent.smtt.utils.y.a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.g).getDownloadMinFreeSpace(), true);
                                                                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-308);
                                                                                                    }
                                                                                                } catch (IOException e7) {
                                                                                                    iOException = e7;
                                                                                                    j10 = j6;
                                                                                                    iOException.printStackTrace();
                                                                                                    if (iOException instanceof SocketTimeoutException) {
                                                                                                    }
                                                                                                    this.m = 100000;
                                                                                                    a(0L);
                                                                                                    a(103, a(iOException), false);
                                                                                                    a(fileOutputStream);
                                                                                                    a(gZIPInputStream);
                                                                                                    a(inputStream);
                                                                                                    if (!z) {
                                                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                    }
                                                                                                    downloadMaxflow = j;
                                                                                                    zC = zC;
                                                                                                    z5 = true;
                                                                                                    str5 = null;
                                                                                                    j8 = 0;
                                                                                                } catch (Throwable th12) {
                                                                                                    th2 = th12;
                                                                                                    a(fileOutputStream);
                                                                                                    a(gZIPInputStream);
                                                                                                    a(inputStream);
                                                                                                    throw th2;
                                                                                                }
                                                                                            }
                                                                                            j10 = j6;
                                                                                            z4 = false;
                                                                                        } else {
                                                                                            inputStream = inputStream;
                                                                                            j = j;
                                                                                            j6 = j10;
                                                                                        }
                                                                                        long j18 = i8;
                                                                                        try {
                                                                                            long jA2 = a(j4, j18);
                                                                                            jCurrentTimeMillis2 = System.currentTimeMillis();
                                                                                            j7 = j5 + j18;
                                                                                            if (jCurrentTimeMillis2 - jCurrentTimeMillis > 1000) {
                                                                                                TbsLog.i(TbsDownloader.LOGTAG, "#2 STEP 1/2 begin downloading...current/total=" + j7 + "/" + this.l, true);
                                                                                                if (QbSdk.m != null) {
                                                                                                    double d4 = j7;
                                                                                                    double d5 = this.l;
                                                                                                    Double.isNaN(d4);
                                                                                                    Double.isNaN(d5);
                                                                                                    QbSdk.m.onDownloadProgress((int) ((d4 / d5) * 100.0d));
                                                                                                }
                                                                                                if (z && j7 - j17 > Config.DEFAULT_MAX_FILE_LENGTH) {
                                                                                                    if (!TbsDownloader.getOverSea(this.g) && ((Apn.getApnType(this.g) != 3 || Apn.getApnType(this.g) == 0) && !QbSdk.getDownloadWithoutWifi())) {
                                                                                                        b();
                                                                                                        if (QbSdk.m != null) {
                                                                                                            QbSdk.m.onDownloadFinish(111);
                                                                                                        }
                                                                                                        TbsLog.i(TbsDownloader.LOGTAG, "Download is paused due to NOT_WIFI error!", false);
                                                                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-304);
                                                                                                        j10 = j6;
                                                                                                        z4 = false;
                                                                                                    }
                                                                                                    j17 = j7;
                                                                                                }
                                                                                                jCurrentTimeMillis = jCurrentTimeMillis2;
                                                                                            }
                                                                                            j4 = jA2;
                                                                                            j5 = j7;
                                                                                            j10 = j6;
                                                                                            j = j;
                                                                                            inputStream = inputStream;
                                                                                            zC = zC;
                                                                                            bArr = bArr;
                                                                                        } catch (IOException e8) {
                                                                                            iOException = e8;
                                                                                            j10 = j6;
                                                                                            iOException.printStackTrace();
                                                                                            if (!(iOException instanceof SocketTimeoutException) || (iOException instanceof SocketException)) {
                                                                                                this.m = 100000;
                                                                                                a(0L);
                                                                                                a(103, a(iOException), false);
                                                                                                a(fileOutputStream);
                                                                                                a(gZIPInputStream);
                                                                                                a(inputStream);
                                                                                                if (!z) {
                                                                                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                }
                                                                                            } else if (z || com.tencent.smtt.utils.k.b(this.g)) {
                                                                                                a(0L);
                                                                                                if (i()) {
                                                                                                    z3 = false;
                                                                                                    i7 = 104;
                                                                                                    strA = a(iOException);
                                                                                                } else {
                                                                                                    i7 = 106;
                                                                                                    strA = a(iOException);
                                                                                                    z3 = false;
                                                                                                }
                                                                                                a(i7, strA, z3);
                                                                                                try {
                                                                                                    a(fileOutputStream);
                                                                                                    a(gZIPInputStream);
                                                                                                    a(inputStream);
                                                                                                    if (!z) {
                                                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                    }
                                                                                                } catch (Throwable th13) {
                                                                                                    th = th13;
                                                                                                    zC = zC;
                                                                                                    if (th instanceof SSLHandshakeException) {
                                                                                                        str4 = null;
                                                                                                        th.printStackTrace();
                                                                                                        j8 = 0;
                                                                                                        a(0L);
                                                                                                        a(107, a(th), false);
                                                                                                        if (this.r) {
                                                                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                                                                            if (!z) {
                                                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                            }
                                                                                                            zC = zC;
                                                                                                        } else {
                                                                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                                                                                            if (!z) {
                                                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                            }
                                                                                                            z5 = true;
                                                                                                            long j19 = j;
                                                                                                            str5 = str4;
                                                                                                            downloadMaxflow = j19;
                                                                                                        }
                                                                                                    } else {
                                                                                                        str4 = null;
                                                                                                        th.printStackTrace();
                                                                                                        j8 = 0;
                                                                                                        a(0L);
                                                                                                        a(107, a(th), false);
                                                                                                        if (this.r) {
                                                                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                                                                            if (!z) {
                                                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                            }
                                                                                                            zC = zC;
                                                                                                        } else {
                                                                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                                                                                            if (!z) {
                                                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                            }
                                                                                                            z5 = true;
                                                                                                            long j110 = j;
                                                                                                            str5 = str4;
                                                                                                            downloadMaxflow = j110;
                                                                                                        }
                                                                                                    }
                                                                                                    if (!this.r) {
                                                                                                        if (this.s) {
                                                                                                            i = 0;
                                                                                                        } else {
                                                                                                            if (this.f3715b == null) {
                                                                                                                zC = c(true, z6);
                                                                                                            }
                                                                                                            TbsLogReport.TbsLogInfo tbsLogInfo6 = this.v;
                                                                                                            if (zC) {
                                                                                                                i4 = 1;
                                                                                                            } else {
                                                                                                                i4 = 0;
                                                                                                            }
                                                                                                            tbsLogInfo6.setUnpkgFlag(i4);
                                                                                                            if (z6) {
                                                                                                                tbsLogInfo = this.v;
                                                                                                                if (zC) {
                                                                                                                    i5 = 1;
                                                                                                                } else {
                                                                                                                    i5 = 2;
                                                                                                                }
                                                                                                            } else {
                                                                                                                tbsLogInfo = this.v;
                                                                                                                i5 = 0;
                                                                                                            }
                                                                                                            tbsLogInfo.setPatchUpdateFlag(i5);
                                                                                                            if (zC) {
                                                                                                                c(true);
                                                                                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-317);
                                                                                                                a(100, "success", true);
                                                                                                                i = 0;
                                                                                                            } else {
                                                                                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-318);
                                                                                                                i = 0;
                                                                                                                d(false);
                                                                                                            }
                                                                                                        }
                                                                                                        tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
                                                                                                        if (zC) {
                                                                                                            i2 = 1;
                                                                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i) + 1));
                                                                                                        } else {
                                                                                                            i2 = 1;
                                                                                                            i3 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i) + 1;
                                                                                                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i3));
                                                                                                            if (i3 == tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
                                                                                                                this.v.setDownloadCancel(2);
                                                                                                            }
                                                                                                        }
                                                                                                        tbsDownloadConfig.commit();
                                                                                                        TbsLogReport.TbsLogInfo tbsLogInfo7 = this.v;
                                                                                                        if (!zC) {
                                                                                                            i2 = 0;
                                                                                                        }
                                                                                                        tbsLogInfo7.setDownFinalFlag(i2);
                                                                                                    }
                                                                                                    f();
                                                                                                    return;
                                                                                                }
                                                                                            } else {
                                                                                                a(105, "freespace=" + com.tencent.smtt.utils.y.a() + ",and minFreeSpace=" + TbsDownloadConfig.getInstance(this.g).getDownloadMinFreeSpace(), true);
                                                                                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-308);
                                                                                                a(fileOutputStream);
                                                                                                a(gZIPInputStream);
                                                                                                a(inputStream);
                                                                                                if (!z) {
                                                                                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                }
                                                                                            }
                                                                                            downloadMaxflow = j;
                                                                                            zC = zC;
                                                                                            z5 = true;
                                                                                            str5 = null;
                                                                                            j8 = 0;
                                                                                        } catch (Throwable th14) {
                                                                                            th2 = th14;
                                                                                            a(fileOutputStream);
                                                                                            a(gZIPInputStream);
                                                                                            a(inputStream);
                                                                                            throw th2;
                                                                                        }
                                                                                    }
                                                                                    if (z4) {
                                                                                        try {
                                                                                            a(fileOutputStream);
                                                                                            a(gZIPInputStream);
                                                                                            a(inputStream);
                                                                                            if (!z) {
                                                                                                TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                TbsDownloadConfig.getInstance(this.g).commit();
                                                                                            }
                                                                                            downloadMaxflow = j;
                                                                                            zC = zC;
                                                                                            z5 = true;
                                                                                            str5 = null;
                                                                                            j8 = 0;
                                                                                        } catch (Throwable th15) {
                                                                                            th = th15;
                                                                                            zC = zC;
                                                                                            if (th instanceof SSLHandshakeException) {
                                                                                                str4 = null;
                                                                                                th.printStackTrace();
                                                                                                j8 = 0;
                                                                                                a(0L);
                                                                                                a(107, a(th), false);
                                                                                                if (this.r) {
                                                                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                                                                    if (!z) {
                                                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                    }
                                                                                                    zC = zC;
                                                                                                } else {
                                                                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                                                                                    if (!z) {
                                                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                    }
                                                                                                    z5 = true;
                                                                                                    long j111 = j;
                                                                                                    str5 = str4;
                                                                                                    downloadMaxflow = j111;
                                                                                                }
                                                                                            } else {
                                                                                                str4 = null;
                                                                                                th.printStackTrace();
                                                                                                j8 = 0;
                                                                                                a(0L);
                                                                                                a(107, a(th), false);
                                                                                                if (this.r) {
                                                                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                                                                    if (!z) {
                                                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                    }
                                                                                                    zC = zC;
                                                                                                } else {
                                                                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                                                                                    if (!z) {
                                                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                                                    }
                                                                                                    z5 = true;
                                                                                                    long j112 = j;
                                                                                                    str5 = str4;
                                                                                                    downloadMaxflow = j112;
                                                                                                }
                                                                                            }
                                                                                            if (!this.r) {
                                                                                                if (this.s) {
                                                                                                    i = 0;
                                                                                                } else {
                                                                                                    if (this.f3715b == null) {
                                                                                                        zC = c(true, z6);
                                                                                                    }
                                                                                                    TbsLogReport.TbsLogInfo tbsLogInfo8 = this.v;
                                                                                                    if (zC) {
                                                                                                        i4 = 1;
                                                                                                    } else {
                                                                                                        i4 = 0;
                                                                                                    }
                                                                                                    tbsLogInfo8.setUnpkgFlag(i4);
                                                                                                    if (z6) {
                                                                                                        tbsLogInfo = this.v;
                                                                                                        if (zC) {
                                                                                                            i5 = 1;
                                                                                                        } else {
                                                                                                            i5 = 2;
                                                                                                        }
                                                                                                    } else {
                                                                                                        tbsLogInfo = this.v;
                                                                                                        i5 = 0;
                                                                                                    }
                                                                                                    tbsLogInfo.setPatchUpdateFlag(i5);
                                                                                                    if (zC) {
                                                                                                        c(true);
                                                                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-317);
                                                                                                        a(100, "success", true);
                                                                                                        i = 0;
                                                                                                    } else {
                                                                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-318);
                                                                                                        i = 0;
                                                                                                        d(false);
                                                                                                    }
                                                                                                }
                                                                                                tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
                                                                                                if (zC) {
                                                                                                    i2 = 1;
                                                                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i) + 1));
                                                                                                } else {
                                                                                                    i2 = 1;
                                                                                                    i3 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i) + 1;
                                                                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i3));
                                                                                                    if (i3 == tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
                                                                                                        this.v.setDownloadCancel(2);
                                                                                                    }
                                                                                                }
                                                                                                tbsDownloadConfig.commit();
                                                                                                TbsLogReport.TbsLogInfo tbsLogInfo9 = this.v;
                                                                                                if (!zC) {
                                                                                                    i2 = 0;
                                                                                                }
                                                                                                tbsLogInfo9.setDownFinalFlag(i2);
                                                                                            }
                                                                                            f();
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                } catch (IOException e9) {
                                                                                    e = e9;
                                                                                    inputStream = inputStream;
                                                                                    j = j;
                                                                                    iOException = e;
                                                                                    iOException.printStackTrace();
                                                                                    if (iOException instanceof SocketTimeoutException) {
                                                                                    }
                                                                                    this.m = 100000;
                                                                                    a(0L);
                                                                                    a(103, a(iOException), false);
                                                                                    a(fileOutputStream);
                                                                                    a(gZIPInputStream);
                                                                                    a(inputStream);
                                                                                    if (!z) {
                                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                                    }
                                                                                    downloadMaxflow = j;
                                                                                    zC = zC;
                                                                                    z5 = true;
                                                                                    str5 = null;
                                                                                    j8 = 0;
                                                                                } catch (Throwable th16) {
                                                                                    th3 = th16;
                                                                                    inputStream = inputStream;
                                                                                    th2 = th3;
                                                                                    a(fileOutputStream);
                                                                                    a(gZIPInputStream);
                                                                                    a(inputStream);
                                                                                    throw th2;
                                                                                }
                                                                            }
                                                                            zC = zC;
                                                                            z4 = false;
                                                                            inputStream = inputStream;
                                                                            j = j;
                                                                            if (z4) {
                                                                                a(fileOutputStream);
                                                                                a(gZIPInputStream);
                                                                                a(inputStream);
                                                                                if (!z) {
                                                                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                                    TbsDownloadConfig.getInstance(this.g).commit();
                                                                                }
                                                                                downloadMaxflow = j;
                                                                                zC = zC;
                                                                                z5 = true;
                                                                                str5 = null;
                                                                                j8 = 0;
                                                                            }
                                                                        }
                                                                    } catch (IOException e10) {
                                                                        e = e10;
                                                                        zC = zC;
                                                                        inputStream = inputStream;
                                                                        j = j;
                                                                    } catch (Throwable th17) {
                                                                        th3 = th17;
                                                                        inputStream = inputStream;
                                                                    }
                                                                } catch (IOException e11) {
                                                                    iOException = e11;
                                                                    fileOutputStream = null;
                                                                    iOException.printStackTrace();
                                                                    if (iOException instanceof SocketTimeoutException) {
                                                                    }
                                                                    this.m = 100000;
                                                                    a(0L);
                                                                    a(103, a(iOException), false);
                                                                    a(fileOutputStream);
                                                                    a(gZIPInputStream);
                                                                    a(inputStream);
                                                                    if (!z) {
                                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                                    }
                                                                    downloadMaxflow = j;
                                                                    zC = zC;
                                                                    z5 = true;
                                                                    str5 = null;
                                                                    j8 = 0;
                                                                } catch (Throwable th18) {
                                                                    th2 = th18;
                                                                    fileOutputStream = null;
                                                                    a(fileOutputStream);
                                                                    a(gZIPInputStream);
                                                                    a(inputStream);
                                                                    throw th2;
                                                                }
                                                            } catch (IOException e12) {
                                                                iOException = e12;
                                                                gZIPInputStream = null;
                                                            } catch (Throwable th19) {
                                                                th2 = th19;
                                                                gZIPInputStream = null;
                                                            }
                                                        } else {
                                                            zC = zC;
                                                            inputStream = inputStream;
                                                            gZIPInputStream = null;
                                                            fileOutputStream = null;
                                                        }
                                                        a(fileOutputStream);
                                                        a(gZIPInputStream);
                                                        a(inputStream);
                                                        if (!this.s) {
                                                            TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-319);
                                                        }
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                            TbsDownloadConfig.getInstance(this.g).commit();
                                                        }
                                                    } catch (IOException e13) {
                                                        zC = zC;
                                                        j = j;
                                                        iOException = e13;
                                                        gZIPInputStream = null;
                                                        fileOutputStream = null;
                                                        inputStream = null;
                                                    } catch (Throwable th20) {
                                                        th2 = th20;
                                                        gZIPInputStream = null;
                                                        fileOutputStream = null;
                                                        inputStream = null;
                                                    }
                                                } else {
                                                    TbsLog.i(TbsDownloader.LOGTAG, "DownloadBegin tbsApkFileSize=" + j3 + "  but contentLength=" + this.l, true);
                                                    if (z || !(m() || (QbSdk.getDownloadWithoutWifi() && Apn.isNetworkAvailable(this.g)))) {
                                                        a(101, "WifiNetworkUnAvailable", true);
                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-304);
                                                    } else if (this.f3715b == null || !a(false)) {
                                                        a(113, "tbsApkFileSize=" + j3 + "  but contentLength=" + this.l, true);
                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-310);
                                                    } else {
                                                        if (!z) {
                                                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                            TbsDownloadConfig.getInstance(this.g).commit();
                                                        }
                                                        downloadMaxflow = j;
                                                        z5 = true;
                                                        str5 = null;
                                                        j8 = 0;
                                                    }
                                                    if (!z) {
                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                    }
                                                }
                                            }
                                        } catch (Throwable th21) {
                                            th = th21;
                                            j = j;
                                            th = th;
                                            if (th instanceof SSLHandshakeException) {
                                                str4 = null;
                                                th.printStackTrace();
                                                j8 = 0;
                                                a(0L);
                                                a(107, a(th), false);
                                                if (this.r) {
                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                    if (!z) {
                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                    }
                                                    zC = zC;
                                                } else {
                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                                    if (!z) {
                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                    }
                                                    z5 = true;
                                                    long j113 = j;
                                                    str5 = str4;
                                                    downloadMaxflow = j113;
                                                }
                                            } else {
                                                str4 = null;
                                                th.printStackTrace();
                                                j8 = 0;
                                                a(0L);
                                                a(107, a(th), false);
                                                if (this.r) {
                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                                    if (!z) {
                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                    }
                                                    zC = zC;
                                                } else {
                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                                    if (!z) {
                                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                                        TbsDownloadConfig.getInstance(this.g).commit();
                                                    }
                                                    z5 = true;
                                                    long j114 = j;
                                                    str5 = str4;
                                                    downloadMaxflow = j114;
                                                }
                                            }
                                            if (!this.r) {
                                                if (this.s) {
                                                    i = 0;
                                                } else {
                                                    if (this.f3715b == null) {
                                                        zC = c(true, z6);
                                                    }
                                                    TbsLogReport.TbsLogInfo tbsLogInfo10 = this.v;
                                                    if (zC) {
                                                        i4 = 1;
                                                    } else {
                                                        i4 = 0;
                                                    }
                                                    tbsLogInfo10.setUnpkgFlag(i4);
                                                    if (z6) {
                                                        tbsLogInfo = this.v;
                                                        if (zC) {
                                                            i5 = 1;
                                                        } else {
                                                            i5 = 2;
                                                        }
                                                    } else {
                                                        tbsLogInfo = this.v;
                                                        i5 = 0;
                                                    }
                                                    tbsLogInfo.setPatchUpdateFlag(i5);
                                                    if (zC) {
                                                        c(true);
                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-317);
                                                        a(100, "success", true);
                                                        i = 0;
                                                    } else {
                                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-318);
                                                        i = 0;
                                                        d(false);
                                                    }
                                                }
                                                tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
                                                if (zC) {
                                                    i2 = 1;
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i) + 1));
                                                } else {
                                                    i2 = 1;
                                                    i3 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i) + 1;
                                                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i3));
                                                    if (i3 == tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
                                                        this.v.setDownloadCancel(2);
                                                    }
                                                }
                                                tbsDownloadConfig.commit();
                                                TbsLogReport.TbsLogInfo tbsLogInfo11 = this.v;
                                                if (!zC) {
                                                    i2 = 0;
                                                }
                                                tbsLogInfo11.setDownFinalFlag(i2);
                                            }
                                            f();
                                            return;
                                        }
                                    } catch (Throwable th22) {
                                        th = th22;
                                        j = downloadMaxflow;
                                    }
                                } else {
                                    TbsLog.i(TbsDownloader.LOGTAG, "DownloadBegin FreeSpace too small", z5);
                                    a(105, (String) null, z5);
                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-308);
                                    if (!z) {
                                        TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                        TbsDownloadConfig.getInstance(this.g).commit();
                                    }
                                }
                            } catch (Throwable th23) {
                                th = th23;
                                j = downloadMaxflow;
                                if ((th instanceof SSLHandshakeException) || z || this.f3715b == null || !a(false)) {
                                    str4 = null;
                                    th.printStackTrace();
                                    j8 = 0;
                                    a(0L);
                                    a(107, a(th), false);
                                    if (this.r) {
                                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-309);
                                        if (!z) {
                                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                            TbsDownloadConfig.getInstance(this.g).commit();
                                        }
                                        zC = zC;
                                        if (!this.r) {
                                            if (this.s) {
                                                i = 0;
                                            } else {
                                                if (this.f3715b == null) {
                                                    zC = c(true, z6);
                                                }
                                                TbsLogReport.TbsLogInfo tbsLogInfo12 = this.v;
                                                if (zC) {
                                                    i4 = 1;
                                                } else {
                                                    i4 = 0;
                                                }
                                                tbsLogInfo12.setUnpkgFlag(i4);
                                                if (z6) {
                                                    tbsLogInfo = this.v;
                                                    if (zC) {
                                                        i5 = 1;
                                                    } else {
                                                        i5 = 2;
                                                    }
                                                } else {
                                                    tbsLogInfo = this.v;
                                                    i5 = 0;
                                                }
                                                tbsLogInfo.setPatchUpdateFlag(i5);
                                                if (zC) {
                                                    c(true);
                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-317);
                                                    a(100, "success", true);
                                                    i = 0;
                                                } else {
                                                    TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-318);
                                                    i = 0;
                                                    d(false);
                                                }
                                            }
                                            tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
                                            if (zC) {
                                                i2 = 1;
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i) + 1));
                                            } else {
                                                i2 = 1;
                                                i3 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i) + 1;
                                                tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i3));
                                                if (i3 == tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
                                                    this.v.setDownloadCancel(2);
                                                }
                                            }
                                            tbsDownloadConfig.commit();
                                            TbsLogReport.TbsLogInfo tbsLogInfo13 = this.v;
                                            if (!zC) {
                                                i2 = 0;
                                            }
                                            tbsLogInfo13.setDownFinalFlag(i2);
                                        }
                                        f();
                                        return;
                                    }
                                } else {
                                    TbsLog.e(TbsDownloader.LOGTAG, "[startdownload]url:" + this.j + " download exception：" + th.toString());
                                    str4 = null;
                                    a(TbsListener.ErrorCode.DOWNLOAD_THROWABLE, (String) null, true);
                                    j8 = 0;
                                }
                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-316);
                                if (!z) {
                                    TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                                    TbsDownloadConfig.getInstance(this.g).commit();
                                }
                                z5 = true;
                                long j115 = j;
                                str5 = str4;
                                downloadMaxflow = j115;
                            }
                        } catch (Throwable th24) {
                            if (z) {
                                throw th24;
                            }
                            TbsDownloadConfig.getInstance(this.g).f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_TBSDOWNLOAD_FLOW, Long.valueOf(j10));
                            TbsDownloadConfig.getInstance(this.g).commit();
                            throw th24;
                        }
                    }
                    if (!this.r) {
                        if (this.s) {
                            i = 0;
                        } else {
                            if (this.f3715b == null && !zC) {
                                zC = c(true, z6);
                            }
                            TbsLogReport.TbsLogInfo tbsLogInfo14 = this.v;
                            if (zC) {
                                i4 = 1;
                            } else {
                                i4 = 0;
                            }
                            tbsLogInfo14.setUnpkgFlag(i4);
                            if (z6) {
                                tbsLogInfo = this.v;
                                if (zC) {
                                    i5 = 1;
                                } else {
                                    i5 = 2;
                                }
                            } else {
                                tbsLogInfo = this.v;
                                i5 = 0;
                            }
                            tbsLogInfo.setPatchUpdateFlag(i5);
                            if (zC) {
                                c(true);
                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-317);
                                a(100, "success", true);
                                i = 0;
                            } else {
                                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-318);
                                i = 0;
                                d(false);
                            }
                        }
                        tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
                        if (zC) {
                            i2 = 1;
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i) + 1));
                        } else {
                            i2 = 1;
                            i3 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i) + 1;
                            tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i3));
                            if (i3 == tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
                                this.v.setDownloadCancel(2);
                            }
                        }
                        tbsDownloadConfig.commit();
                        TbsLogReport.TbsLogInfo tbsLogInfo15 = this.v;
                        if (!zC) {
                            i2 = 0;
                        }
                        tbsLogInfo15.setDownFinalFlag(i2);
                    }
                    f();
                    return;
                }
                a(TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED, str5, z5);
                TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-306);
            }
            zC = zC;
            if (!this.r) {
                if (this.s) {
                    i = 0;
                } else {
                    if (this.f3715b == null) {
                        zC = c(true, z6);
                    }
                    TbsLogReport.TbsLogInfo tbsLogInfo16 = this.v;
                    if (zC) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    tbsLogInfo16.setUnpkgFlag(i4);
                    if (z6) {
                        tbsLogInfo = this.v;
                        if (zC) {
                            i5 = 1;
                        } else {
                            i5 = 2;
                        }
                    } else {
                        tbsLogInfo = this.v;
                        i5 = 0;
                    }
                    tbsLogInfo.setPatchUpdateFlag(i5);
                    if (zC) {
                        c(true);
                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-317);
                        a(100, "success", true);
                        i = 0;
                    } else {
                        TbsDownloadConfig.getInstance(this.g).setDownloadInterruptCode(-318);
                        i = 0;
                        d(false);
                    }
                }
                tbsDownloadConfig = TbsDownloadConfig.getInstance(this.g);
                if (zC) {
                    i2 = 1;
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, Integer.valueOf(tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_SUCCESS_RETRYTIMES, i) + 1));
                } else {
                    i2 = 1;
                    i3 = tbsDownloadConfig.mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, i) + 1;
                    tbsDownloadConfig.f3623a.put(TbsDownloadConfig.TbsConfigKey.KEY_DOWNLOAD_FAILED_RETRYTIMES, Integer.valueOf(i3));
                    if (i3 == tbsDownloadConfig.getDownloadFailedMaxRetrytimes()) {
                        this.v.setDownloadCancel(2);
                    }
                }
                tbsDownloadConfig.commit();
                TbsLogReport.TbsLogInfo tbsLogInfo17 = this.v;
                if (!zC) {
                    i2 = 0;
                }
                tbsLogInfo17.setDownFinalFlag(i2);
            }
            f();
            return;
        }
    }

    public void c() {
        b();
        d(false);
        d(true);
    }

    public boolean d() {
        TbsLog.i(TbsDownloader.LOGTAG, "[TbsApkDownloader.isDownloadForeground] mIsDownloadForeground=" + this.C);
        return this.C;
    }
}
