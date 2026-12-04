package com.ximalaya.ting.android.host.service;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.app.w;
import android.text.TextUtils;
import com.coloros.mcssdk.PushManager;
import com.ximalaya.ting.android.framework.g.b;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.hybrid.b.e;
import com.ximalaya.ting.android.host.manager.j.j;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import com.ximalaya.ting.android.opensdk.player.b.c;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmutil.d;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.ref.SoftReference;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadXmlyFullService extends Service {
    public static final String TAG = DownloadXmlyFullService.class.getCanonicalName();
    public static String clb = "key_is_need_check_apk";
    private static String clf = "";
    private NotificationManager Gs;
    public w.c bvL;
    private int clc;
    private String cld;
    private String cle;
    private Intent clg;
    private PendingIntent clh;
    private int cli = 0;
    private boolean clj = true;
    private String clk = "下载";
    private String cll = "正在下载... ";
    private String clm = "正在下载喜马拉雅完整版... ";
    private String mDownloadUrl;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null) {
            this.cle = intent.getStringExtra("apk_name");
            this.mDownloadUrl = intent.getStringExtra("download_url");
            this.clc = intent.getIntExtra("kye_apk_size", 0);
            this.cld = intent.getStringExtra("key_apk_md5");
            this.clj = intent.getBooleanExtra(clb, true);
            this.Gs = (NotificationManager) getSystemService(PushManager.MESSAGE_TYPE_NOTI);
            YX();
        }
        return super.onStartCommand(intent, i, i2);
    }

    private void YW() {
        this.clg = new Intent(this, (Class<?>) MainActivity.class);
        this.clg.addFlags(536870912);
        this.clh = PendingIntent.getActivity(this, 0, this.clg, 0);
        this.bvL = c.a(this, com.ximalaya.ting.android.opensdk.player.b.a.eW(this)).k(System.currentTimeMillis()).e(this.clk).b(100, 0, false).f(this.cll).g(b.h(0.0d)).h(this.clm).a(this.clh).bn(1).Q(false);
        this.Gs.notify(this.cli, this.bvL.build());
    }

    private void YX() {
        final a aVar = new a(this);
        final Message message = new Message();
        new Thread(new Runnable() { // from class: com.ximalaya.ting.android.host.service.DownloadXmlyFullService.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (Environment.getExternalStorageState().equals("mounted")) {
                        String unused = DownloadXmlyFullService.clf = Environment.getExternalStorageDirectory() + "/ting/update";
                    }
                    long jAw = DownloadXmlyFullService.this.aw(DownloadXmlyFullService.this.mDownloadUrl, DownloadXmlyFullService.clf);
                    if (jAw <= 0 || jAw >= 2147483647L) {
                        return;
                    }
                    message.what = 3;
                    aVar.sendMessage(message);
                } catch (Exception e) {
                    e.printStackTrace();
                    d.e(DownloadXmlyFullService.TAG, "下载失败==" + e.toString());
                    Message message2 = message;
                    message2.what = 4;
                    aVar.sendMessage(message2);
                }
            }
        }, "check-downloadSize").start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:143:0x045a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x045c A[Catch: Exception -> 0x0457, all -> 0x0469, TryCatch #3 {Exception -> 0x0457, blocks: (B:140:0x0453, B:144:0x045c, B:146:0x0461), top: B:155:0x0453, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0461 A[Catch: Exception -> 0x0457, all -> 0x0469, TRY_LEAVE, TryCatch #3 {Exception -> 0x0457, blocks: (B:140:0x0453, B:144:0x045c, B:146:0x0461), top: B:155:0x0453, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0453 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:? A[Catch: all -> 0x0469, SYNTHETIC, TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0007, B:59:0x01bf, B:63:0x01c5, B:140:0x0453, B:144:0x045c, B:146:0x0461, B:149:0x0468, B:148:0x0465, B:99:0x037b, B:101:0x0383, B:105:0x0389), top: B:157:0x0007, inners: #3, #10, #12 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized long aw(String str, String str2) throws Exception {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Exception exc;
        RandomAccessFile randomAccessFile;
        BufferedInputStream bufferedInputStream;
        if (TextUtils.isEmpty(str2)) {
            return 0L;
        }
        try {
            String strJw = jw(str);
            d.d(TAG, "下载地址===" + strJw);
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(strJw).openConnection();
            try {
                httpURLConnection2.setRequestMethod("GET");
                httpURLConnection2.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/38.0.2125.111 Safari/537.36");
                httpURLConnection2.setRequestProperty("Accept", "image/gif, image/jpeg, image/pjpeg, image/pjpeg, application/x-shockwave-flash, application/xaml+xml, application/vnd.ms-xpsdocument, application/x-ms-xbap, application/x-ms-application, application/vnd.ms-excel, application/vnd.ms-powerpoint, application/msword, */*");
                httpURLConnection2.setRequestProperty("Accept-Language", "zh-CN");
                httpURLConnection2.setRequestProperty("Charset", "UTF-8");
                httpURLConnection2.setInstanceFollowRedirects(true);
                httpURLConnection2.setConnectTimeout(ILoginResultCode.ACCOUNT_FROZE);
                long j = m.fr(this).getLong(str + "fileSize");
                long j2 = m.fr(this).getLong(str + "startPosition");
                long jFC = k.fC(str2 + "/" + this.cle + ".temp");
                int i = 0;
                if (j2 <= 0 || j2 >= j || j2 > jFC) {
                    j = 0;
                    j2 = 0;
                } else {
                    try {
                        httpURLConnection2.setRequestProperty("Range", String.format("bytes=%d-%d", Long.valueOf(j2), Long.valueOf(j - 1)));
                    } catch (Exception e) {
                        exc = e;
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = httpURLConnection2;
                        randomAccessFile = null;
                        bufferedInputStream = null;
                        if (bufferedInputStream != null) {
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                                throw th;
                            }
                            throw th;
                        }
                        try {
                            bufferedInputStream.close();
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                                throw th;
                            }
                            throw th;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            throw th;
                        }
                        throw th;
                    }
                }
                int responseCode = httpURLConnection2.getResponseCode();
                if (responseCode != 200 && responseCode != 206) {
                    if (301 == responseCode || 303 == responseCode || 302 == responseCode) {
                        throw new Exception("download url change!");
                    }
                    throw new Exception("network error!");
                }
                String headerField = httpURLConnection2.getHeaderField("Content-length");
                String headerField2 = httpURLConnection2.getHeaderField("Content-Range");
                if (!TextUtils.isEmpty(headerField2)) {
                    headerField = headerField2.substring(headerField2.lastIndexOf(47) + 1);
                }
                long j3 = Long.parseLong(headerField);
                if (j2 <= 0) {
                    m.fr(this).j(str + "fileSize", j3);
                } else {
                    if (j != j3) {
                        m.fr(this).jW(str + "startPosition");
                        m.fr(this).jW(str + "fileSize");
                        k.fB(str2 + "/" + this.cle + ".temp");
                        throw new Exception("file size error!");
                    }
                    j3 = j;
                }
                File file = new File(str2);
                if (!file.exists() && !file.mkdirs()) {
                    if (httpURLConnection2 != null) {
                        try {
                            httpURLConnection2.disconnect();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                    return 0L;
                }
                YW();
                File file2 = new File(str2, this.cle + ".temp");
                byte[] bArr = new byte[com.coloros.mcssdk.mode.Message.MESSAGE_BASE];
                bufferedInputStream = new BufferedInputStream(httpURLConnection2.getInputStream());
                try {
                    randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        randomAccessFile.seek(j2);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j4 = 0;
                        while (true) {
                            int i2 = bufferedInputStream.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            randomAccessFile.write(bArr, i, i2);
                            bArr = bArr;
                            long j5 = ((long) i2) + j2;
                            if (System.currentTimeMillis() - jCurrentTimeMillis > 1000) {
                                File file3 = file2;
                                int i3 = (int) ((100 * j5) / (j3 - ((long) 1)));
                                if (i3 == 0) {
                                    i3 = 1;
                                }
                                double d = j5 - j4;
                                Double.isNaN(d);
                                double d2 = d * 1000.0d;
                                httpURLConnection = httpURLConnection2;
                                double dCurrentTimeMillis = System.currentTimeMillis() - jCurrentTimeMillis;
                                Double.isNaN(dCurrentTimeMillis);
                                double d3 = d2 / dCurrentTimeMillis;
                                try {
                                    try {
                                        m.fr(this).j(str + "startPosition", j5);
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                        i = 0;
                                        this.bvL.b(100, i3, false);
                                        this.bvL.f("正在下载... ").g(b.h(d3));
                                        this.Gs.notify(this.cli, this.bvL.build());
                                        j.VG().ks(j.cbG);
                                        httpURLConnection2 = httpURLConnection;
                                        j2 = j5;
                                        j4 = j2;
                                        file2 = file3;
                                    } catch (Exception e4) {
                                        e = e4;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    th = th;
                                    if (bufferedInputStream != null) {
                                        if (randomAccessFile != null) {
                                            randomAccessFile.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                            throw th;
                                        }
                                        throw th;
                                    }
                                    bufferedInputStream.close();
                                    if (randomAccessFile != null) {
                                        randomAccessFile.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                        throw th;
                                    }
                                    throw th;
                                    throw th;
                                }
                            } else {
                                j2 = j5;
                            }
                            exc = e;
                            d.d(TAG, exc.getMessage());
                            exc.printStackTrace();
                            throw new Exception(exc.getMessage());
                        }
                        File file4 = file2;
                        HttpURLConnection httpURLConnection3 = httpURLConnection2;
                        if (j2 > 0 && (j2 == this.clc || !this.clj)) {
                            m.fr(this).jW(str + "startPosition");
                            m.fr(this).jW(str + "fileSize");
                            String strD = e.D(file4);
                            if ((TextUtils.isEmpty(strD) || !strD.equals(this.cld)) && this.clj) {
                                k.A(file4);
                                throw new Exception("download wrong file!");
                            }
                            k.fB(str2 + "/" + this.cle + ".apk");
                            if (!file4.renameTo(new File(str2, this.cle + ".apk"))) {
                                k.fB(str2 + "/" + this.cle + ".apk");
                                if (!file4.renameTo(new File(str2, this.cle + ".apk"))) {
                                    m.fr(this).jW(str + "startPosition");
                                    m.fr(this).jW(str + "fileSize");
                                    k.A(file4);
                                    throw new Exception("rename file error!");
                                }
                            }
                            try {
                                bufferedInputStream.close();
                                randomAccessFile.close();
                                if (httpURLConnection3 != null) {
                                    httpURLConnection3.disconnect();
                                }
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                            return j3;
                        }
                        m.fr(this).jW(str + "startPosition");
                        m.fr(this).jW(str + "fileSize");
                        k.A(file4);
                        throw new Exception("file size error!");
                    } catch (Exception e6) {
                        e = e6;
                    } catch (Throwable th4) {
                        th = th4;
                        httpURLConnection = httpURLConnection2;
                    }
                } catch (Exception e7) {
                    exc = e7;
                } catch (Throwable th5) {
                    httpURLConnection = httpURLConnection2;
                    th = th5;
                    randomAccessFile = null;
                }
                throw th;
            } catch (Exception e8) {
                exc = e8;
            } catch (Throwable th6) {
                httpURLConnection = httpURLConnection2;
                th = th6;
            }
        } catch (Exception e9) {
            exc = e9;
        } catch (Throwable th7) {
            th = th7;
            httpURLConnection = null;
        }
        d.d(TAG, exc.getMessage());
        exc.printStackTrace();
        throw new Exception(exc.getMessage());
    }

    static class a extends Handler {
        private SoftReference<DownloadXmlyFullService> cke;

        a(DownloadXmlyFullService downloadXmlyFullService) {
            this.cke = new SoftReference<>(downloadXmlyFullService);
        }

        private void stopSelf() {
            DownloadXmlyFullService downloadXmlyFullService;
            d.d(DownloadXmlyFullService.TAG, "下载版下载服务--stopSelf");
            SoftReference<DownloadXmlyFullService> softReference = this.cke;
            if (softReference == null || (downloadXmlyFullService = softReference.get()) == null) {
                return;
            }
            try {
                downloadXmlyFullService.stopSelf();
            } catch (Exception unused) {
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            DownloadXmlyFullService downloadXmlyFullService;
            SoftReference<DownloadXmlyFullService> softReference = this.cke;
            if (softReference == null || (downloadXmlyFullService = softReference.get()) == null) {
                return;
            }
            switch (message.what) {
                case 3:
                    try {
                        File file = new File(DownloadXmlyFullService.clf + "/" + downloadXmlyFullService.cle + ".apk");
                        Intent intent = new Intent("android.intent.action.VIEW");
                        com.ximalaya.ting.android.framework.g.j.a(downloadXmlyFullService, intent, "application/vnd.android.package-archive", file, true);
                        downloadXmlyFullService.clh = PendingIntent.getActivity(downloadXmlyFullService, 0, intent, 0);
                        downloadXmlyFullService.Gs.notify(downloadXmlyFullService.cli, c.a(downloadXmlyFullService, com.ximalaya.ting.android.opensdk.player.b.a.eW(downloadXmlyFullService)).e(downloadXmlyFullService.cle).f("下载成功，点击安装").a(downloadXmlyFullService.clh).build());
                        if (Build.VERSION.SDK_INT >= 24) {
                            intent.addFlags(1);
                        }
                        l.j(downloadXmlyFullService.getBaseContext(), intent);
                        j.VG().ks(j.cbE);
                        stopSelf();
                    } catch (Exception unused) {
                        d.d(DownloadXmlyFullService.TAG, "The selected file can't be shared: " + downloadXmlyFullService.cle);
                        j.VG().ks(j.cbF);
                        stopSelf();
                        return;
                    }
                    break;
                case 4:
                    downloadXmlyFullService.Gs.notify(downloadXmlyFullService.cli, c.a(downloadXmlyFullService, com.ximalaya.ting.android.opensdk.player.b.a.eW(downloadXmlyFullService)).e(downloadXmlyFullService.cle).f("下载失败").a(downloadXmlyFullService.clh).build());
                    j.VG().ks(j.cbF);
                    stopSelf();
                    break;
                default:
                    j.VG().ks(j.cbD);
                    downloadXmlyFullService.stopService(downloadXmlyFullService.clg);
                    break;
            }
        }
    }

    private String jw(String str) throws Throwable {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL(str).openConnection();
                try {
                    if (httpURLConnection2.getResponseCode() == 302) {
                        String headerField = httpURLConnection2.getHeaderField("Location");
                        if (!TextUtils.isEmpty(headerField)) {
                            if (httpURLConnection2 != null) {
                                try {
                                    httpURLConnection2.disconnect();
                                } catch (Exception unused) {
                                }
                            }
                            return headerField;
                        }
                    }
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                } catch (Exception unused2) {
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return str;
                } catch (Throwable th) {
                    th = th;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.disconnect();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused4) {
            }
        } catch (Exception unused5) {
        } catch (Throwable th2) {
            th = th2;
        }
        return str;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
    }

    public static String jx(String str) {
        return clf + "/" + str + ".apk";
    }
}
