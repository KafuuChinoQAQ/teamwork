package com.ximalaya.ting.android.framework.service;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.support.v4.app.w;
import android.support.v4.content.FileProvider;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.coloros.mcssdk.PushManager;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.c.e;
import com.ximalaya.ting.android.framework.c.g;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.loginservice.ILoginResultCode;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.xmutil.d;
import com.ximalaya.ting.android.xmutil.f;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class DownloadService extends Service {
    private NotificationManager Gs;
    private long bvA;
    private e bvB;
    private Binder bvs;
    private Handler mHandler;
    private static final String TAG = DownloadService.class.getCanonicalName();
    public static String bvu = "showInNotification";
    public static String bvv = "is_game_apk";
    public static String bvw = "AppAd";
    public static String DOWNLOAD_TYPE = "download_type";
    public static String bvx = "keepDownResultKey";
    public static String bvy = "openAppAction";
    private boolean bvq = true;
    private String bvr = com.ximalaya.ting.android.opensdk.a.b.cJA;
    private int bvt = 0;
    private List<a> bvz = new ArrayList();
    public Map<String, Integer> bvC = new HashMap();
    private Map<Long, Integer> bvD = new HashMap();
    private List<g> bvE = new CopyOnWriteArrayList();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.bvs;
    }

    public class Binder extends android.os.Binder {
        public Binder() {
        }

        public DownloadService Kr() {
            return DownloadService.this;
        }
    }

    private a k(Intent intent) {
        if (intent != null) {
            this.bvq = intent.getBooleanExtra(bvu, true);
            boolean booleanExtra = intent.getBooleanExtra(bvv, false);
            String stringExtra = intent.getStringExtra(bvx);
            if (intent.hasExtra(bvy)) {
                this.bvr = intent.getStringExtra(bvy);
            }
            if (intent.hasExtra(bvw)) {
                Advertis advertis = (Advertis) new Gson().fromJson(intent.getStringExtra(bvw), Advertis.class);
                a aVar = new a();
                aVar.bvI = stringExtra;
                aVar.id = System.currentTimeMillis();
                aVar.url = advertis.getLinkUrl();
                aVar.name = advertis.getName();
                aVar.isAutoNotifyInstall = advertis.getIsAutoNotifyInstall();
                aVar.bvM = booleanExtra;
                d.e(TAG, "isAutoNotifyInstall(appad):" + aVar.isAutoNotifyInstall);
                return aVar;
            }
            String stringExtra2 = intent.getStringExtra("game_id");
            String stringExtra3 = intent.getStringExtra("file_name");
            String stringExtra4 = intent.getStringExtra("download_url");
            String stringExtra5 = intent.getStringExtra("save_path");
            int intExtra = intent.getIntExtra(DOWNLOAD_TYPE, 0);
            boolean booleanExtra2 = intent.getBooleanExtra("isAutoNotifyInstall", false);
            d.e(TAG, "isAutoNotifyInstall:" + booleanExtra2);
            d.e(TAG, "mFileName:" + stringExtra3);
            d.e(TAG, "mDownloadUrl:" + stringExtra4);
            if (!TextUtils.isEmpty(stringExtra4)) {
                a aVar2 = new a();
                aVar2.gameId = stringExtra2;
                aVar2.id = System.currentTimeMillis();
                aVar2.url = stringExtra4;
                aVar2.name = stringExtra3;
                aVar2.path = stringExtra5;
                aVar2.bvt = intExtra;
                long j = m.fr(this).getLong(aVar2.url + "fileSize");
                long j2 = m.fr(this).getLong(aVar2.url);
                if (j > 0 && j2 > 0) {
                    aVar2.fileSize = j;
                    aVar2.bvJ = j2;
                    aVar2.bvN = (j2 * 100) / j;
                }
                aVar2.bvI = stringExtra;
                aVar2.isAutoNotifyInstall = booleanExtra2;
                aVar2.bvM = booleanExtra;
                return aVar2;
            }
        }
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent != null && intent.hasExtra("actionName")) {
            String stringExtra = intent.getStringExtra("actionName");
            String stringExtra2 = intent.getStringExtra("downloadUrl");
            d.d(TAG, "onStartCommand " + stringExtra);
            if ("pauseAction".equals(stringExtra)) {
                fs(stringExtra2);
            } else if ("cancleAction".equals(stringExtra)) {
                this.bvC.remove(stringExtra2);
                e eVar = this.bvB;
                if (eVar != null) {
                    eVar.eT(stringExtra2);
                }
                fr(stringExtra2);
            } else if ("resumeAction".equals(stringExtra)) {
                ft(stringExtra2);
            } else if ("goToGameDetailAction".equals(stringExtra)) {
                try {
                    Uri uri = Uri.parse("iting://open");
                    String stringExtra3 = intent.getStringExtra("game_id");
                    if (TextUtils.isEmpty(stringExtra3)) {
                        return super.onStartCommand(intent, i, i2);
                    }
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setData(uri);
                    intent2.putExtra("fra_className", DownloadService.class);
                    Bundle bundle = new Bundle();
                    bundle.putString("extra_url", "http://game.ximalaya.com/games-operation/v1/games/detail/id/" + stringExtra3);
                    intent2.putExtra("fra_bundle", bundle);
                    intent2.setFlags(276824064);
                    startActivity(intent2);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return super.onStartCommand(intent, i, i2);
        }
        a aVarK = k(intent);
        if (aVarK != null) {
            for (a aVar : this.bvz) {
                if (aVarK.equals(aVar)) {
                    if (aVar.status == 2) {
                        b bVar = new b(aVar);
                        aVar.aZD = 0;
                        bVar.start();
                    }
                    return super.onStartCommand(intent, i, i2);
                }
            }
            this.bvz.add(aVarK);
            b bVar2 = new b(aVarK);
            aVarK.aZD = 0;
            bVar2.start();
        }
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.Gs = (NotificationManager) getSystemService(PushManager.MESSAGE_TYPE_NOTI);
        this.mHandler = new c();
        this.bvs = new Binder();
    }

    private class b extends Thread {
        private a bvP;

        public b(a aVar) {
            this.bvP = aVar;
            DownloadService.this.c(aVar);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Message messageObtain;
            d.d("mydownload", "start" + this.bvP.name + "@" + this.bvP.aZD);
            Message message = null;
            try {
                try {
                    if (DownloadService.this.bvq && this.bvP.aZD <= 0 && DownloadService.this.bvq && this.bvP.aZD <= 0 && System.currentTimeMillis() - DownloadService.this.bvA > 3000) {
                        DownloadService downloadService = DownloadService.this;
                        StringBuilder sb = new StringBuilder();
                        sb.append("开始下载");
                        sb.append(TextUtils.isEmpty(this.bvP.name) ? "" : this.bvP.name);
                        downloadService.eQ(sb.toString());
                        DownloadService.this.bvA = System.currentTimeMillis();
                    }
                    if (!k.KA()) {
                        d.d("mydownload", this.bvP.aZD + ":finally" + ((Object) "null"));
                        if (this.bvP.status == 0) {
                            DownloadService.this.bvz.remove(this.bvP);
                            return;
                        }
                        return;
                    }
                    long jB = DownloadService.this.b(this.bvP);
                    if (jB == 2147483647L) {
                        messageObtain = Message.obtain();
                        if (this.bvP.status == 9) {
                            messageObtain.what = 10;
                        } else {
                            messageObtain.what = 7;
                            this.bvP.status = 8;
                        }
                        messageObtain.obj = this.bvP;
                    } else if (jB > 0) {
                        messageObtain = Message.obtain();
                        messageObtain.what = 3;
                        messageObtain.obj = this.bvP;
                        this.bvP.status = 0;
                        DownloadService.this.bvC.remove(this.bvP.url);
                        if (!TextUtils.isEmpty(this.bvP.bvI)) {
                            m.fr(DownloadService.this.getApplicationContext()).j(this.bvP.bvI, true);
                        }
                    } else {
                        this.bvP.status = 2;
                        messageObtain = Message.obtain();
                        messageObtain.what = DownloadService.this.a(this.bvP, 4);
                        messageObtain.obj = this.bvP;
                        d.d("mydownload", "downloadCoutn" + jB);
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.bvP.aZD);
                    sb2.append(":finally");
                    sb2.append(messageObtain == null ? "null" : Integer.valueOf(messageObtain.what));
                    d.d("mydownload", sb2.toString());
                    if (messageObtain != null && DownloadService.this.mHandler != null) {
                        if (messageObtain.what == 6) {
                            DownloadService.this.mHandler.sendMessageDelayed(messageObtain, this.bvP.aZD > 10 ? (int) Math.pow(2.0d, this.bvP.aZD - 10) : 3000);
                        } else if (DownloadService.this.bvq) {
                            DownloadService.this.mHandler.sendMessage(messageObtain);
                        }
                    }
                    if (this.bvP.status != 0) {
                        return;
                    }
                    DownloadService.this.bvz.remove(this.bvP);
                } catch (SocketTimeoutException e) {
                    d.logToSd("DownloadService : 4 " + e);
                    Message messageObtain2 = Message.obtain();
                    messageObtain2.what = DownloadService.this.a(this.bvP, 5);
                    messageObtain2.obj = this.bvP;
                    this.bvP.status = 2;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(this.bvP.aZD);
                    sb3.append(":finally");
                    sb3.append(messageObtain2 == null ? "null" : Integer.valueOf(messageObtain2.what));
                    d.d("mydownload", sb3.toString());
                    if (messageObtain2 != null && DownloadService.this.mHandler != null) {
                        if (messageObtain2.what == 6) {
                            DownloadService.this.mHandler.sendMessageDelayed(messageObtain2, this.bvP.aZD > 10 ? (int) Math.pow(2.0d, this.bvP.aZD - 10) : 3000);
                        } else if (DownloadService.this.bvq) {
                            DownloadService.this.mHandler.sendMessage(messageObtain2);
                        }
                    }
                    if (this.bvP.status != 0) {
                    }
                } catch (IOException e2) {
                    d.log("DownloadService : 5 " + e2);
                    Message messageObtain3 = Message.obtain();
                    messageObtain3.what = DownloadService.this.a(this.bvP, 4);
                    messageObtain3.obj = this.bvP;
                    this.bvP.status = 2;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(this.bvP.aZD);
                    sb4.append(":finally");
                    sb4.append(messageObtain3 == null ? "null" : Integer.valueOf(messageObtain3.what));
                    d.d("mydownload", sb4.toString());
                    if (messageObtain3 != null && DownloadService.this.mHandler != null) {
                        if (messageObtain3.what == 6) {
                            DownloadService.this.mHandler.sendMessageDelayed(messageObtain3, this.bvP.aZD > 10 ? (int) Math.pow(2.0d, this.bvP.aZD - 10) : 3000);
                        } else if (DownloadService.this.bvq) {
                            DownloadService.this.mHandler.sendMessage(messageObtain3);
                        }
                    }
                    if (this.bvP.status != 0) {
                    }
                }
            } catch (Throwable th) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(this.bvP.aZD);
                sb5.append(":finally");
                sb5.append(0 == 0 ? "null" : Integer.valueOf(message.what));
                d.d("mydownload", sb5.toString());
                if (0 != 0 && DownloadService.this.mHandler != null) {
                    if (message.what == 6) {
                        DownloadService.this.mHandler.sendMessageDelayed(null, this.bvP.aZD > 10 ? (int) Math.pow(2.0d, this.bvP.aZD - 10) : 3000);
                    } else if (DownloadService.this.bvq) {
                        DownloadService.this.mHandler.sendMessage(null);
                    }
                }
                if (this.bvP.status == 0) {
                    DownloadService.this.bvz.remove(this.bvP);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int a(a aVar, int i) {
        if (aVar.bvM && f.fO(getApplicationContext()) && aVar.aZD < 20) {
            return 6;
        }
        return i;
    }

    public void a(a aVar) {
        if (aVar.bvt == 0 && !TextUtils.isEmpty(aVar.gameId)) {
            Intent intent = new Intent(this, (Class<?>) DownloadService.class);
            intent.putExtra("actionName", "goToGameDetailAction");
            intent.putExtra("game_id", aVar.gameId);
            w.c cVarQ = com.ximalaya.ting.android.opensdk.player.b.c.a(this, com.ximalaya.ting.android.opensdk.player.b.a.eW(this)).k(System.currentTimeMillis()).e(aVar.name).b(100, (int) aVar.bvN, false).f("正在下载... ").g(com.ximalaya.ting.android.framework.g.b.h(aVar.bvO)).h(aVar.name + "正在下载中").a(PendingIntent.getService(this, aVar.url.hashCode() + "goToGameDetailAction".hashCode(), intent, 0)).bn(1).Q(false);
            Notification notificationBuild = cVarQ.build();
            aVar.bvK = notificationBuild;
            aVar.bvL = cVarQ;
            this.Gs.notify((int) aVar.id, notificationBuild);
            return;
        }
        w.c cVarQ2 = com.ximalaya.ting.android.opensdk.player.b.c.a(this, com.ximalaya.ting.android.opensdk.player.b.a.eW(this)).k(System.currentTimeMillis()).e(aVar.name).b(100, (int) aVar.bvN, false).f("正在下载... ").g(com.ximalaya.ting.android.framework.g.b.h(aVar.bvO)).h(aVar.name + "正在下载中").a((PendingIntent) null).bn(1).Q(false);
        Notification notificationBuild2 = cVarQ2.build();
        aVar.bvK = notificationBuild2;
        aVar.bvL = cVarQ2;
        this.Gs.notify((int) aVar.id, notificationBuild2);
    }

    public void a(e eVar) {
        this.bvB = eVar;
    }

    public Map<String, Integer> Kp() {
        return this.bvC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PendingIntent P(String str, String str2) {
        Intent intent = new Intent(this, (Class<?>) DownloadService.class);
        intent.putExtra("actionName", str);
        intent.putExtra("downloadUrl", str2);
        d.d(TAG, "createPauseOrCanclePendingIntent " + str);
        return PendingIntent.getService(this, str2.hashCode() + str.hashCode(), intent, 0);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x025e A[Catch: Exception -> 0x0253, all -> 0x0552, TRY_ENTER, TRY_LEAVE, TryCatch #20 {Exception -> 0x0253, blocks: (B:88:0x0229, B:90:0x022d, B:92:0x0233, B:94:0x0236, B:96:0x023a, B:98:0x0248, B:104:0x025e), top: B:299:0x0229 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02b8 A[Catch: all -> 0x034b, Exception -> 0x034e, TryCatch #29 {Exception -> 0x034e, all -> 0x034b, blocks: (B:115:0x02b2, B:117:0x02b8, B:120:0x02ce), top: B:319:0x02b2 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ea A[Catch: Exception -> 0x02e1, all -> 0x0519, TryCatch #12 {Exception -> 0x02e1, blocks: (B:124:0x02dc, B:129:0x02ea, B:133:0x02f8, B:135:0x0301, B:136:0x030e, B:138:0x0319), top: B:287:0x02dc }] */
    /* JADX WARN: Code duplicated, block: B:131:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:132:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:135:0x0301 A[Catch: Exception -> 0x02e1, all -> 0x0519, TryCatch #12 {Exception -> 0x02e1, blocks: (B:124:0x02dc, B:129:0x02ea, B:133:0x02f8, B:135:0x0301, B:136:0x030e, B:138:0x0319), top: B:287:0x02dc }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0319 A[Catch: Exception -> 0x02e1, all -> 0x0519, TRY_LEAVE, TryCatch #12 {Exception -> 0x02e1, blocks: (B:124:0x02dc, B:129:0x02ea, B:133:0x02f8, B:135:0x0301, B:136:0x030e, B:138:0x0319), top: B:287:0x02dc }] */
    /* JADX WARN: Code duplicated, block: B:152:0x0368 A[Catch: Exception -> 0x039a, all -> 0x0519, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x039a, blocks: (B:152:0x0368, B:165:0x03ab, B:168:0x03b5, B:170:0x03ec, B:172:0x03ef, B:174:0x03f3, B:176:0x0412, B:177:0x0417, B:178:0x041a), top: B:281:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0376 A[Catch: Exception -> 0x037d, TRY_LEAVE, TryCatch #24 {Exception -> 0x037d, blocks: (B:153:0x036e, B:155:0x0376), top: B:305:0x036e }] */
    /* JADX WARN: Code duplicated, block: B:162:0x03a3 A[Catch: Exception -> 0x04cb, all -> 0x0519, TRY_ENTER, TRY_LEAVE, TryCatch #16 {Exception -> 0x04cb, blocks: (B:150:0x0364, B:162:0x03a3, B:186:0x044b), top: B:293:0x0364 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03f3 A[Catch: Exception -> 0x039a, all -> 0x0519, TryCatch #6 {Exception -> 0x039a, blocks: (B:152:0x0368, B:165:0x03ab, B:168:0x03b5, B:170:0x03ec, B:172:0x03ef, B:174:0x03f3, B:176:0x0412, B:177:0x0417, B:178:0x041a), top: B:281:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0412 A[Catch: Exception -> 0x039a, all -> 0x0519, TryCatch #6 {Exception -> 0x039a, blocks: (B:152:0x0368, B:165:0x03ab, B:168:0x03b5, B:170:0x03ec, B:172:0x03ef, B:174:0x03f3, B:176:0x0412, B:177:0x0417, B:178:0x041a), top: B:281:0x0366 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0427 A[Catch: Exception -> 0x042e, TRY_LEAVE, TryCatch #0 {Exception -> 0x042e, blocks: (B:179:0x041f, B:181:0x0427), top: B:273:0x041f }] */
    /* JADX WARN: Code duplicated, block: B:191:0x04a7 A[Catch: Exception -> 0x04ac, TRY_LEAVE, TryCatch #1 {Exception -> 0x04ac, blocks: (B:189:0x049f, B:191:0x04a7), top: B:275:0x049f }] */
    /* JADX WARN: Code duplicated, block: B:206:0x04fb A[Catch: Exception -> 0x04ff, TRY_LEAVE, TryCatch #22 {Exception -> 0x04ff, blocks: (B:204:0x04f3, B:206:0x04fb), top: B:303:0x04f3 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x0589 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:253:0x058b A[Catch: Exception -> 0x0586, TryCatch #27 {Exception -> 0x0586, blocks: (B:249:0x0582, B:253:0x058b, B:255:0x0590), top: B:309:0x0582 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x0590 A[Catch: Exception -> 0x0586, TRY_LEAVE, TryCatch #27 {Exception -> 0x0586, blocks: (B:249:0x0582, B:253:0x058b, B:255:0x0590), top: B:309:0x0582 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x05ad A[Catch: Exception -> 0x05a8, TryCatch #8 {Exception -> 0x05a8, blocks: (B:262:0x05a4, B:266:0x05ad, B:268:0x05b2), top: B:283:0x05a4 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x05b2 A[Catch: Exception -> 0x05a8, TRY_LEAVE, TryCatch #8 {Exception -> 0x05a8, blocks: (B:262:0x05a4, B:266:0x05ad, B:268:0x05b2), top: B:283:0x05a4 }] */
    /* JADX WARN: Code duplicated, block: B:283:0x05a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x02aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0582 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x035c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:322:0x0348 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x02ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0417 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:? A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:174:0x03f3, please report this as an issue */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public long b(final a aVar) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Exception exc;
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2;
        RandomAccessFile randomAccessFile;
        StringBuilder sb;
        Exception exc2;
        RandomAccessFile randomAccessFile2;
        long jLongValue;
        File[] fileArrListFiles;
        File file;
        byte[] bArr;
        BufferedInputStream bufferedInputStream3;
        BufferedInputStream bufferedInputStream4;
        long j;
        long j2;
        long jCurrentTimeMillis;
        int i;
        Exception exc3;
        File[] fileArrListFiles2;
        int length;
        int i2;
        int i3;
        long j3;
        long j4;
        long j5;
        long j6 = aVar.bvJ;
        if (!aVar.isRunning) {
            fn(aVar.url);
            return 2147483647L;
        }
        aVar.status = 1;
        new Handler(getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.framework.service.DownloadService.1
            @Override // java.lang.Runnable
            public void run() {
                DownloadService.this.fo(aVar.url);
            }
        });
        long j7 = aVar.bvJ;
        long j8 = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(aVar.url).openConnection();
                try {
                    try {
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/38.0.2125.111 Safari/537.36");
                        httpURLConnection.setRequestProperty("Accept", "image/gif, image/jpeg, image/pjpeg, image/pjpeg, application/x-shockwave-flash, application/xaml+xml, application/vnd.ms-xpsdocument, application/x-ms-xbap, application/x-ms-application, application/vnd.ms-excel, application/vnd.ms-powerpoint, application/msword, */*");
                        httpURLConnection.setRequestProperty("Accept-Language", "zh-CN");
                        httpURLConnection.setRequestProperty("Charset", "UTF-8");
                        httpURLConnection.setInstanceFollowRedirects(true);
                        httpURLConnection.setConnectTimeout(ILoginResultCode.ACCOUNT_FROZE);
                        if (aVar.bvJ > 0) {
                            try {
                                if (aVar.bvJ <= 0 || aVar.bvJ >= aVar.fileSize) {
                                    aVar.bvJ = 0L;
                                } else {
                                    httpURLConnection.setRequestProperty("Range", String.format("bytes=%d-%d", Long.valueOf(j7), Long.valueOf(aVar.fileSize - 1)));
                                }
                            } catch (Exception e) {
                                e = e;
                                exc = e;
                            }
                        }
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode != 200 && responseCode != 206) {
                            if (301 == responseCode || 303 == responseCode || 302 == responseCode) {
                                throw new Exception("download url change!");
                            }
                            throw new Exception("network error!");
                        }
                        httpURLConnection.getHeaderField("Content-Disposition");
                        String headerField = httpURLConnection.getHeaderField("Content-length");
                        String headerField2 = httpURLConnection.getHeaderField("Content-Range");
                        if (!TextUtils.isEmpty(headerField2)) {
                            headerField = headerField2.substring(headerField2.lastIndexOf(47) + 1);
                        }
                        try {
                            jLongValue = Long.valueOf(headerField).longValue();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                            jLongValue = 0;
                        }
                        if (aVar.bvJ <= 0) {
                            aVar.fileSize = jLongValue;
                            m.fr(this).j(aVar.url + "fileSize", aVar.fileSize);
                        } else if (jLongValue != aVar.fileSize) {
                            throw new Exception("file size error!try!");
                        }
                        if (TextUtils.isEmpty(aVar.name)) {
                            String string = httpURLConnection.getURL().toString();
                            aVar.name = URLDecoder.decode(string.substring(string.lastIndexOf("/") + 1, string.length()), "utf-8");
                            aVar.name = aVar.name.substring(aVar.name.lastIndexOf("/") + 1, aVar.name.length());
                        }
                        if (TextUtils.isEmpty(aVar.path)) {
                            com.ximalaya.ting.android.routeservice.service.d.a aVar2 = (com.ximalaya.ting.android.routeservice.service.d.a) com.ximalaya.ting.android.routeservice.a.arl().x(com.ximalaya.ting.android.routeservice.service.d.a.class);
                            String absolutePath = (aVar2 == null || aVar2.JK() == null || aVar2.JK().size() <= 0) ? null : aVar2.JK().get(0);
                            if (TextUtils.isEmpty(absolutePath)) {
                                absolutePath = getExternalFilesDir("").getAbsolutePath();
                                if (TextUtils.isEmpty(absolutePath) || !"mounted".equals(Environment.getExternalStorageState())) {
                                    absolutePath = getFilesDir().getAbsolutePath();
                                }
                            }
                            aVar.path = absolutePath + "/files/update";
                            d.d(TAG, "保存的地址是   " + aVar.path);
                        }
                        File file2 = new File(aVar.path);
                        if (!file2.exists() && !file2.mkdirs()) {
                            if (httpURLConnection != null) {
                                try {
                                    httpURLConnection.disconnect();
                                } catch (Exception e3) {
                                    d.logToSd("DownloadService : 3 " + e3);
                                    e3.printStackTrace();
                                }
                            }
                            return 0L;
                        }
                        if (file2.isDirectory()) {
                            try {
                                if (!aVar.bvM && (fileArrListFiles = file2.listFiles()) != null && fileArrListFiles.length > 0) {
                                    int length2 = fileArrListFiles.length;
                                    for (int i4 = 0; i4 < length2; i4++) {
                                        if (aVar.name.equals(fileArrListFiles[i4].getName())) {
                                            fileArrListFiles[i4].delete();
                                        }
                                    }
                                }
                                try {
                                    if (this.bvq) {
                                        a(aVar);
                                    }
                                    file = new File(aVar.path, aVar.name + ".temp");
                                    bArr = new byte[com.coloros.mcssdk.mode.Message.MESSAGE_BASE];
                                    bufferedInputStream3 = new BufferedInputStream(httpURLConnection.getInputStream());
                                    try {
                                        randomAccessFile = new RandomAccessFile(file, "rw");
                                        try {
                                            randomAccessFile.seek(j7);
                                            bufferedInputStream4 = bufferedInputStream3;
                                            try {
                                                try {
                                                    this.bvC.put(aVar.url, Integer.valueOf((int) aVar.bvN));
                                                    j2 = j6;
                                                    jCurrentTimeMillis = 0;
                                                    i = 0;
                                                    while (true) {
                                                        try {
                                                            if (aVar.isRunning) {
                                                                file = file;
                                                                bufferedInputStream4 = bufferedInputStream4;
                                                                file2 = file2;
                                                                break;
                                                            }
                                                            try {
                                                                file = file;
                                                                bufferedInputStream4 = bufferedInputStream4;
                                                                file2 = file2;
                                                                try {
                                                                    i3 = bufferedInputStream4.read(bArr, 0, bArr.length);
                                                                    if (i3 > 0) {
                                                                        break;
                                                                    }
                                                                    randomAccessFile.write(bArr, 0, i3);
                                                                    bArr = bArr;
                                                                    j7 += (long) i3;
                                                                    aVar.bvJ = j7;
                                                                    if (this.bvq) {
                                                                        if (aVar.fileSize > 0) {
                                                                            randomAccessFile = randomAccessFile;
                                                                            try {
                                                                                try {
                                                                                    j3 = (100 * j7) / aVar.fileSize;
                                                                                } catch (Exception e4) {
                                                                                    e = e4;
                                                                                }
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                                th = th;
                                                                                bufferedInputStream2 = bufferedInputStream4;
                                                                                if (bufferedInputStream2 != null) {
                                                                                    try {
                                                                                        bufferedInputStream2.close();
                                                                                    } catch (Exception e5) {
                                                                                        d.logToSd("DownloadService : 3 " + e5);
                                                                                        e5.printStackTrace();
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                if (randomAccessFile != null) {
                                                                                    randomAccessFile.close();
                                                                                }
                                                                                if (httpURLConnection == null) {
                                                                                    throw th;
                                                                                }
                                                                                httpURLConnection.disconnect();
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            randomAccessFile = randomAccessFile;
                                                                            j3 = 0;
                                                                        }
                                                                        if (i != 0) {
                                                                            j4 = j7;
                                                                            if (j3 - ((long) 1) >= i) {
                                                                            }
                                                                            if (System.currentTimeMillis() - jCurrentTimeMillis > 1000) {
                                                                                aVar.bvO = ((j4 - j2) * 1000) / (System.currentTimeMillis() - jCurrentTimeMillis);
                                                                                b(aVar, i);
                                                                                m.fr(this).j(aVar.url, aVar.bvJ);
                                                                                jCurrentTimeMillis = System.currentTimeMillis();
                                                                                j2 = j4;
                                                                            }
                                                                            randomAccessFile = randomAccessFile;
                                                                            j7 = j4;
                                                                        } else {
                                                                            j4 = j7;
                                                                        }
                                                                        i++;
                                                                        j5 = i;
                                                                        if (j5 > aVar.bvN) {
                                                                            aVar.bvN = j5;
                                                                            this.bvC.put(aVar.url, Integer.valueOf(i));
                                                                        }
                                                                        if (System.currentTimeMillis() - jCurrentTimeMillis > 1000) {
                                                                            aVar.bvO = ((j4 - j2) * 1000) / (System.currentTimeMillis() - jCurrentTimeMillis);
                                                                            b(aVar, i);
                                                                            m.fr(this).j(aVar.url, aVar.bvJ);
                                                                            jCurrentTimeMillis = System.currentTimeMillis();
                                                                            j2 = j4;
                                                                        }
                                                                        randomAccessFile = randomAccessFile;
                                                                        j7 = j4;
                                                                    }
                                                                } catch (Exception e6) {
                                                                    e = e6;
                                                                    randomAccessFile = randomAccessFile;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    randomAccessFile = randomAccessFile;
                                                                    th = th;
                                                                    bufferedInputStream2 = bufferedInputStream4;
                                                                    if (bufferedInputStream2 != null) {
                                                                        bufferedInputStream2.close();
                                                                    }
                                                                    if (randomAccessFile != null) {
                                                                        randomAccessFile.close();
                                                                    }
                                                                    if (httpURLConnection == null) {
                                                                        throw th;
                                                                    }
                                                                    httpURLConnection.disconnect();
                                                                    throw th;
                                                                }
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                randomAccessFile = randomAccessFile;
                                                                bufferedInputStream4 = bufferedInputStream4;
                                                            }
                                                            exc3 = e;
                                                            j = 0;
                                                            try {
                                                                d.logToSd("DownloadService : 1 " + exc3);
                                                                this.bvC.remove(aVar.url);
                                                                try {
                                                                    bufferedInputStream4.close();
                                                                    randomAccessFile.close();
                                                                    if (httpURLConnection != null) {
                                                                        httpURLConnection.disconnect();
                                                                    }
                                                                } catch (Exception e8) {
                                                                    d.logToSd("DownloadService : 3 " + e8);
                                                                    e8.printStackTrace();
                                                                }
                                                                return -1L;
                                                            } catch (Exception e9) {
                                                                e = e9;
                                                                exc = e;
                                                                j8 = j;
                                                                bufferedInputStream = bufferedInputStream4;
                                                                randomAccessFile2 = randomAccessFile;
                                                                d.logToSd("DownloadService : 2 " + exc);
                                                                exc.printStackTrace();
                                                                if (bufferedInputStream != null) {
                                                                    try {
                                                                        bufferedInputStream.close();
                                                                        if (randomAccessFile2 != null) {
                                                                            randomAccessFile2.close();
                                                                        }
                                                                        if (httpURLConnection != null) {
                                                                            httpURLConnection.disconnect();
                                                                        }
                                                                    } catch (Exception e10) {
                                                                        exc2 = e10;
                                                                        sb = new StringBuilder();
                                                                        sb.append("DownloadService : 3 ");
                                                                        sb.append(exc2);
                                                                        d.logToSd(sb.toString());
                                                                        exc2.printStackTrace();
                                                                    }
                                                                } else {
                                                                    if (randomAccessFile2 != null) {
                                                                        randomAccessFile2.close();
                                                                    }
                                                                    if (httpURLConnection != null) {
                                                                        httpURLConnection.disconnect();
                                                                    }
                                                                }
                                                                return j8;
                                                            }
                                                        } catch (Exception e11) {
                                                            randomAccessFile = randomAccessFile;
                                                            bufferedInputStream4 = bufferedInputStream4;
                                                            j = 0;
                                                            exc3 = e11;
                                                        }
                                                    }
                                                    try {
                                                        try {
                                                            if (!aVar.isRunning) {
                                                                b(aVar, i);
                                                                aVar.status = 0;
                                                                try {
                                                                    bufferedInputStream4.close();
                                                                    randomAccessFile.close();
                                                                    if (httpURLConnection != null) {
                                                                        httpURLConnection.disconnect();
                                                                    }
                                                                    return 2147483647L;
                                                                } catch (Exception e12) {
                                                                    d.logToSd("DownloadService : 3 " + e12);
                                                                    e12.printStackTrace();
                                                                    return 2147483647L;
                                                                }
                                                            }
                                                            if (aVar.fileSize != aVar.bvJ && aVar.fileSize != 0) {
                                                                this.bvC.remove(aVar.url);
                                                                aVar.bvJ = 0L;
                                                                aVar.fileSize = 0L;
                                                                aVar.isRunning = false;
                                                                m.fr(this).jW(aVar.url);
                                                                m.fr(this).jW(aVar.url + "fileSize");
                                                                fileArrListFiles2 = file2.listFiles();
                                                                if (fileArrListFiles2 != null && fileArrListFiles2.length > 0) {
                                                                    length = fileArrListFiles2.length;
                                                                    for (i2 = 0; i2 < length; i2++) {
                                                                        if ((aVar.name + ".temp").equals(fileArrListFiles2[i2].getName())) {
                                                                            fileArrListFiles2[i2].delete();
                                                                        }
                                                                    }
                                                                }
                                                                ft(aVar.url);
                                                                try {
                                                                    bufferedInputStream4.close();
                                                                    randomAccessFile.close();
                                                                    if (httpURLConnection != null) {
                                                                        httpURLConnection.disconnect();
                                                                    }
                                                                    return 2147483647L;
                                                                } catch (Exception e13) {
                                                                    d.logToSd("DownloadService : 3 " + e13);
                                                                    e13.printStackTrace();
                                                                    return 2147483647L;
                                                                }
                                                            }
                                                            m.fr(this).jW(aVar.url);
                                                            m.fr(this).jW(aVar.url + "fileSize");
                                                            file.renameTo(new File(aVar.path, aVar.name + ".apk"));
                                                            j8 = aVar.bvJ;
                                                            try {
                                                                aVar.bvJ = 0L;
                                                                aVar.fileSize = 0L;
                                                                aVar.isRunning = false;
                                                                this.bvC.remove(aVar.url);
                                                                try {
                                                                    bufferedInputStream4.close();
                                                                    randomAccessFile.close();
                                                                    if (httpURLConnection != null) {
                                                                        httpURLConnection.disconnect();
                                                                    }
                                                                } catch (Exception e14) {
                                                                    exc2 = e14;
                                                                    sb = new StringBuilder();
                                                                    sb.append("DownloadService : 3 ");
                                                                    sb.append(exc2);
                                                                    d.logToSd(sb.toString());
                                                                    exc2.printStackTrace();
                                                                }
                                                            } catch (Exception e15) {
                                                                exc = e15;
                                                                bufferedInputStream = bufferedInputStream4;
                                                                randomAccessFile2 = randomAccessFile;
                                                                d.logToSd("DownloadService : 2 " + exc);
                                                                exc.printStackTrace();
                                                                if (bufferedInputStream != null) {
                                                                    bufferedInputStream.close();
                                                                    if (randomAccessFile2 != null) {
                                                                        randomAccessFile2.close();
                                                                    }
                                                                    if (httpURLConnection != null) {
                                                                        httpURLConnection.disconnect();
                                                                    }
                                                                } else {
                                                                    if (randomAccessFile2 != null) {
                                                                        randomAccessFile2.close();
                                                                    }
                                                                    if (httpURLConnection != null) {
                                                                        httpURLConnection.disconnect();
                                                                    }
                                                                }
                                                                return j8;
                                                            }
                                                        } catch (Exception e16) {
                                                            exc = e16;
                                                            bufferedInputStream = bufferedInputStream4;
                                                            randomAccessFile2 = randomAccessFile;
                                                            j8 = 0;
                                                            d.logToSd("DownloadService : 2 " + exc);
                                                            exc.printStackTrace();
                                                            if (bufferedInputStream != null) {
                                                                bufferedInputStream.close();
                                                                if (randomAccessFile2 != null) {
                                                                    randomAccessFile2.close();
                                                                }
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                            } else {
                                                                if (randomAccessFile2 != null) {
                                                                    randomAccessFile2.close();
                                                                }
                                                                if (httpURLConnection != null) {
                                                                    httpURLConnection.disconnect();
                                                                }
                                                            }
                                                            return j8;
                                                        }
                                                    } catch (Exception e17) {
                                                        e = e17;
                                                        j = 0;
                                                        exc = e;
                                                        j8 = j;
                                                    }
                                                } catch (Exception e18) {
                                                    e = e18;
                                                    randomAccessFile = randomAccessFile;
                                                    bufferedInputStream4 = bufferedInputStream4;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                randomAccessFile = randomAccessFile;
                                                bufferedInputStream4 = bufferedInputStream4;
                                            }
                                        } catch (Exception e19) {
                                            e = e19;
                                            bufferedInputStream4 = bufferedInputStream3;
                                            randomAccessFile = randomAccessFile;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            bufferedInputStream4 = bufferedInputStream3;
                                        }
                                        bufferedInputStream = bufferedInputStream4;
                                        randomAccessFile2 = randomAccessFile;
                                    } catch (Exception e20) {
                                        exc = e20;
                                        j8 = 0;
                                        bufferedInputStream = bufferedInputStream3;
                                        randomAccessFile2 = null;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        bufferedInputStream2 = bufferedInputStream3;
                                        randomAccessFile = null;
                                        if (bufferedInputStream2 != null) {
                                            bufferedInputStream2.close();
                                        }
                                        if (randomAccessFile != null) {
                                            randomAccessFile.close();
                                        }
                                        if (httpURLConnection == null) {
                                            throw th;
                                        }
                                        httpURLConnection.disconnect();
                                        throw th;
                                    }
                                } catch (Exception e21) {
                                    exc = e21;
                                    j8 = 0;
                                    bufferedInputStream = null;
                                }
                            } catch (Exception e22) {
                                exc = e22;
                                bufferedInputStream = null;
                                j8 = 0;
                            }
                            d.logToSd("DownloadService : 2 " + exc);
                            exc.printStackTrace();
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                                if (randomAccessFile2 != null) {
                                    randomAccessFile2.close();
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                            } else {
                                if (randomAccessFile2 != null) {
                                    randomAccessFile2.close();
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                            }
                        } else {
                            if (this.bvq) {
                                a(aVar);
                            }
                            file = new File(aVar.path, aVar.name + ".temp");
                            bArr = new byte[com.coloros.mcssdk.mode.Message.MESSAGE_BASE];
                            bufferedInputStream3 = new BufferedInputStream(httpURLConnection.getInputStream());
                            randomAccessFile = new RandomAccessFile(file, "rw");
                            randomAccessFile.seek(j7);
                            bufferedInputStream4 = bufferedInputStream3;
                            this.bvC.put(aVar.url, Integer.valueOf((int) aVar.bvN));
                            j2 = j6;
                            jCurrentTimeMillis = 0;
                            i = 0;
                            while (true) {
                                if (aVar.isRunning) {
                                    file = file;
                                    bufferedInputStream4 = bufferedInputStream4;
                                    file2 = file2;
                                    break;
                                }
                                file = file;
                                bufferedInputStream4 = bufferedInputStream4;
                                file2 = file2;
                                i3 = bufferedInputStream4.read(bArr, 0, bArr.length);
                                if (i3 > 0) {
                                    break;
                                    break;
                                }
                                randomAccessFile.write(bArr, 0, i3);
                                bArr = bArr;
                                j7 += (long) i3;
                                aVar.bvJ = j7;
                                if (this.bvq) {
                                    if (aVar.fileSize > 0) {
                                        randomAccessFile = randomAccessFile;
                                        j3 = (100 * j7) / aVar.fileSize;
                                    } else {
                                        randomAccessFile = randomAccessFile;
                                        j3 = 0;
                                    }
                                    if (i != 0) {
                                        j4 = j7;
                                        if (j3 - ((long) 1) >= i) {
                                        }
                                        if (System.currentTimeMillis() - jCurrentTimeMillis > 1000) {
                                            aVar.bvO = ((j4 - j2) * 1000) / (System.currentTimeMillis() - jCurrentTimeMillis);
                                            b(aVar, i);
                                            m.fr(this).j(aVar.url, aVar.bvJ);
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            j2 = j4;
                                        }
                                        randomAccessFile = randomAccessFile;
                                        j7 = j4;
                                    } else {
                                        j4 = j7;
                                    }
                                    i++;
                                    j5 = i;
                                    if (j5 > aVar.bvN) {
                                        aVar.bvN = j5;
                                        this.bvC.put(aVar.url, Integer.valueOf(i));
                                    }
                                    if (System.currentTimeMillis() - jCurrentTimeMillis > 1000) {
                                        aVar.bvO = ((j4 - j2) * 1000) / (System.currentTimeMillis() - jCurrentTimeMillis);
                                        b(aVar, i);
                                        m.fr(this).j(aVar.url, aVar.bvJ);
                                        jCurrentTimeMillis = System.currentTimeMillis();
                                        j2 = j4;
                                    }
                                    randomAccessFile = randomAccessFile;
                                    j7 = j4;
                                }
                                exc3 = e;
                                j = 0;
                                d.logToSd("DownloadService : 1 " + exc3);
                                this.bvC.remove(aVar.url);
                                bufferedInputStream4.close();
                                randomAccessFile.close();
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                return -1L;
                            }
                            if (!aVar.isRunning) {
                                b(aVar, i);
                                aVar.status = 0;
                                bufferedInputStream4.close();
                                randomAccessFile.close();
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                return 2147483647L;
                            }
                            if (aVar.fileSize != aVar.bvJ) {
                                this.bvC.remove(aVar.url);
                                aVar.bvJ = 0L;
                                aVar.fileSize = 0L;
                                aVar.isRunning = false;
                                m.fr(this).jW(aVar.url);
                                m.fr(this).jW(aVar.url + "fileSize");
                                fileArrListFiles2 = file2.listFiles();
                                if (fileArrListFiles2 != null) {
                                    length = fileArrListFiles2.length;
                                    while (i2 < length) {
                                        if ((aVar.name + ".temp").equals(fileArrListFiles2[i2].getName())) {
                                            fileArrListFiles2[i2].delete();
                                        }
                                    }
                                }
                                ft(aVar.url);
                                bufferedInputStream4.close();
                                randomAccessFile.close();
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                return 2147483647L;
                            }
                            m.fr(this).jW(aVar.url);
                            m.fr(this).jW(aVar.url + "fileSize");
                            file.renameTo(new File(aVar.path, aVar.name + ".apk"));
                            j8 = aVar.bvJ;
                            aVar.bvJ = 0L;
                            aVar.fileSize = 0L;
                            aVar.isRunning = false;
                            this.bvC.remove(aVar.url);
                            bufferedInputStream4.close();
                            randomAccessFile.close();
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            bufferedInputStream = bufferedInputStream4;
                            randomAccessFile2 = randomAccessFile;
                            d.logToSd("DownloadService : 2 " + exc);
                            exc.printStackTrace();
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                                if (randomAccessFile2 != null) {
                                    randomAccessFile2.close();
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                            } else {
                                if (randomAccessFile2 != null) {
                                    randomAccessFile2.close();
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                            }
                        }
                        return j8;
                    } catch (Exception e23) {
                        e = e23;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    bufferedInputStream2 = null;
                    randomAccessFile = null;
                    if (bufferedInputStream2 != null) {
                        bufferedInputStream2.close();
                    }
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    if (httpURLConnection == null) {
                        throw th;
                    }
                    httpURLConnection.disconnect();
                    throw th;
                }
                exc = e;
                bufferedInputStream = null;
            } catch (Exception e24) {
                exc = e24;
                bufferedInputStream = null;
                httpURLConnection = null;
            } catch (Throwable th8) {
                th = th8;
                httpURLConnection = null;
            }
            d.logToSd("DownloadService : 2 " + exc);
            exc.printStackTrace();
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            } else {
                if (randomAccessFile2 != null) {
                    randomAccessFile2.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            }
            return j8;
        } catch (Throwable th9) {
            th = th9;
            randomAccessFile = randomAccessFile2;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                bufferedInputStream2.close();
            }
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            if (httpURLConnection == null) {
                throw th;
            }
            httpURLConnection.disconnect();
            throw th;
        }
        randomAccessFile2 = null;
    }

    private void b(a aVar, int i) {
        Integer num;
        if (aVar == null) {
            return;
        }
        if (this.bvD == null) {
            this.bvD = new HashMap();
        }
        if (i == -1 && (num = this.bvD.get(Long.valueOf(aVar.id))) != null) {
            i = num.intValue();
        }
        if (i == -1) {
            i = 0;
        }
        this.bvD.put(Long.valueOf(aVar.id), Integer.valueOf(i));
        if (aVar.bvK == null) {
            return;
        }
        aVar.bvL.b(100, (int) aVar.bvN, aVar.fileSize == 0);
        if (aVar.isRunning) {
            aVar.bvL.f("正在下载... ").g(com.ximalaya.ting.android.framework.g.b.h(aVar.bvO));
        } else {
            aVar.bvL.f("下载暂停中").g("");
        }
        this.Gs.notify((int) aVar.id, aVar.bvL.build());
    }

    @SuppressLint({"HandlerLeak"})
    private class c extends Handler {
        private c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Uri uriFromFile;
            a aVar = (a) message.obj;
            if (aVar == null) {
                return;
            }
            String str = TextUtils.isEmpty(aVar.name) ? aVar.url : aVar.name;
            Notification notificationA = null;
            int i = message.what;
            if (i == 10) {
                DownloadService.this.fp(aVar.url);
            } else {
                switch (i) {
                    case 3:
                        File file = new File(aVar.Ks() + ".apk");
                        String upperCase = file.getName().toUpperCase();
                        if (TextUtils.isEmpty(upperCase) || !upperCase.endsWith(".APK")) {
                            return;
                        }
                        try {
                            if (Build.VERSION.SDK_INT >= 24) {
                                uriFromFile = FileProvider.getUriForFile(DownloadService.this, "com.ximalaya.ting.android.fileprovider", file);
                            } else {
                                uriFromFile = Uri.fromFile(file);
                            }
                            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uriFromFile.toString()));
                            Intent intent = new Intent("android.intent.action.VIEW");
                            intent.addFlags(268435456);
                            if (!TextUtils.isEmpty(mimeTypeFromExtension)) {
                                if (Build.VERSION.SDK_INT >= 24) {
                                    intent.setFlags(1);
                                }
                                intent.setDataAndType(uriFromFile, mimeTypeFromExtension);
                                if (aVar.isAutoNotifyInstall) {
                                    Intent intent2 = new Intent("android.intent.action.VIEW");
                                    if (Build.VERSION.SDK_INT >= 24) {
                                        intent2.setFlags(1);
                                    }
                                    intent2.setDataAndType(uriFromFile, mimeTypeFromExtension);
                                    intent2.addFlags(268435456);
                                    if (intent2.resolveActivity(DownloadService.this.getPackageManager()) != null) {
                                        DownloadService.this.startActivity(intent2);
                                    }
                                }
                            }
                            PendingIntent activity = PendingIntent.getActivity(DownloadService.this, 0, intent, 0);
                            notificationA = DownloadService.this.a(aVar.name, "下载成功 ,点击打开", aVar.name + "下载完成", activity, false);
                            DownloadService.this.d(aVar);
                        } catch (Exception unused) {
                            d.d(DownloadService.TAG, "The selected file can't be shared: " + upperCase);
                        }
                        break;
                    case 4:
                        DownloadService.this.fq(aVar.url);
                        DownloadService downloadService = DownloadService.this;
                        notificationA = downloadService.a(str, "下载中断，点击继续", null, downloadService.P("resumeAction", aVar.url), false);
                        break;
                    case 5:
                        DownloadService.this.fq(aVar.url);
                        DownloadService downloadService2 = DownloadService.this;
                        notificationA = downloadService2.a(str, "下载中断，点击继续", null, downloadService2.P("resumeAction", aVar.url), false);
                        break;
                    case 6:
                        DownloadService.this.fq(aVar.url);
                        if (aVar.status == 2) {
                            aVar.aZD++;
                            DownloadService.this.new b(aVar).start();
                        }
                        break;
                    case 7:
                        DownloadService.this.fn(aVar.url);
                        break;
                }
            }
            if (notificationA == null) {
                return;
            }
            DownloadService.this.av(aVar.id);
            DownloadService.this.Gs.notify((int) aVar.id, notificationA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Notification a(String str, String str2, String str3, PendingIntent pendingIntent, boolean z) {
        return com.ximalaya.ting.android.opensdk.player.b.c.a(this, com.ximalaya.ting.android.opensdk.player.b.a.eW(this)).e(str).f(str2).a(pendingIntent).h(str3).k(System.currentTimeMillis()).Q(z).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eQ(final String str) {
        this.mHandler.post(new Runnable() { // from class: com.ximalaya.ting.android.framework.service.DownloadService.2
            @Override // java.lang.Runnable
            public void run() {
                com.ximalaya.ting.android.framework.g.a.c.a(DownloadService.this.getApplicationContext(), str, 1).show();
            }
        });
    }

    public class a {
        public String bvI;
        public long bvJ;
        public transient Notification bvK;
        public transient w.c bvL;
        public boolean bvM;
        public long fileSize;
        public String gameId;
        public long id;
        public boolean isAutoNotifyInstall;
        public String name;
        public String path;
        public String url;
        public int status = 3;
        public int aZD = 0;
        public long bvN = 0;
        public double bvO = 0.0d;
        public volatile boolean isRunning = true;
        public int bvt = 0;

        public a() {
        }

        public String Ks() {
            return this.path + File.separator + this.name;
        }

        public int hashCode() {
            String str = this.url;
            return 31 + (str == null ? 0 : str.hashCode());
        }

        public boolean equals(Object obj) {
            String str;
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            String str2 = this.url;
            if (str2 == null || (str = aVar.url) == null) {
                return false;
            }
            return str2.equals(str);
        }
    }

    public void a(g gVar) {
        if (this.bvE.contains(gVar)) {
            return;
        }
        this.bvE.add(gVar);
    }

    public void b(g gVar) {
        List<g> list = this.bvE;
        if (list != null) {
            list.remove(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fn(String str) {
        Iterator<g> it = this.bvE.iterator();
        while (it.hasNext()) {
            it.next().eU(str);
        }
        d.d(TAG, "handlePause   " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fo(String str) {
        Iterator<g> it = this.bvE.iterator();
        while (it.hasNext()) {
            it.next().eV(str);
        }
        d.d(TAG, "handleStart   " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fp(String str) {
        Iterator<g> it = this.bvE.iterator();
        while (it.hasNext()) {
            it.next().eW(str);
        }
        d.d(TAG, "handleRemove   " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fq(String str) {
        Iterator<g> it = this.bvE.iterator();
        while (it.hasNext()) {
            it.next().eX(str);
        }
        d.d(TAG, "handleError   " + str);
    }

    private void Q(String str, String str2) {
        Iterator<g> it = this.bvE.iterator();
        while (it.hasNext()) {
            it.next().N(str, str2);
        }
        d.d(TAG, "handleDownloadOK   " + str + "    " + str2);
    }

    public void fr(String str) {
        a aVarFv = fv(str);
        if (aVarFv != null) {
            aVarFv.status = 9;
            aVarFv.isRunning = false;
            this.bvz.remove(aVarFv);
            fw(str);
            k.fB(aVarFv.Ks());
            fp(str);
            av(aVarFv.id);
        }
    }

    public void fs(String str) {
        this.bvC.remove(str);
        a aVarFv = fv(str);
        if (aVarFv != null) {
            aVarFv.isRunning = false;
            aVarFv.status = 8;
            b(aVarFv, -1);
        }
    }

    public void ft(String str) {
        a aVarFv = fv(str);
        if (aVarFv == null) {
            return;
        }
        this.bvC.put(str, Integer.valueOf((int) aVarFv.bvN));
        if (aVarFv != null) {
            aVarFv.isRunning = true;
            if (aVarFv.status != 1) {
                aVarFv.status = 1;
                b bVar = new b(aVarFv);
                aVarFv.aZD = 0;
                aVarFv.isRunning = true;
                bVar.start();
            }
            b(aVarFv, -1);
        }
    }

    public int fu(String str) {
        a aVarFv = fv(str);
        if (aVarFv != null) {
            return aVarFv.status;
        }
        return 3;
    }

    public a fv(String str) {
        if (this.bvz == null || TextUtils.isEmpty(str)) {
            return null;
        }
        for (int i = 0; i < this.bvz.size(); i++) {
            if (str.equals(this.bvz.get(i).url)) {
                return this.bvz.get(i);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av(long j) {
        ((NotificationManager) getSystemService(PushManager.MESSAGE_TYPE_NOTI)).cancel((int) j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c(a aVar) {
        if (aVar != null) {
            if (!TextUtils.isEmpty(aVar.url)) {
                final m mVarFr = m.fr(this);
                String string = mVarFr.getString("download_task_his");
                List arrayList = null;
                if (!TextUtils.isEmpty(string)) {
                    arrayList = (List) new Gson().fromJson(string, new com.google.gson.c.a<List<a>>() { // from class: com.ximalaya.ting.android.framework.service.DownloadService.3
                    }.getType());
                    if (arrayList != null && !arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            if (aVar.url.equals(((a) it.next()).url)) {
                                return;
                            }
                        }
                    } else {
                        arrayList = new ArrayList();
                    }
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(aVar);
                try {
                    new com.ximalaya.ting.android.opensdk.util.a().a(arrayList, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.framework.service.DownloadService.4
                        @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                        public void j(Exception exc) {
                        }

                        @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                        /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
                        public void bg(String str) {
                            mVarFr.av("download_task_his", str);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void fw(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final m mVarFr = m.fr(this);
        String string = mVarFr.getString("download_task_his");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        List<a> list = (List) new Gson().fromJson(string, new com.google.gson.c.a<List<a>>() { // from class: com.ximalaya.ting.android.framework.service.DownloadService.5
        }.getType());
        if (list == null || list.isEmpty()) {
            return;
        }
        for (a aVar : list) {
            if (str.equals(aVar.url)) {
                list.remove(aVar);
                new com.ximalaya.ting.android.opensdk.util.a().a(list, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.framework.service.DownloadService.6
                    @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                    public void j(Exception exc) {
                    }

                    @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
                    /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
                    public void bg(String str2) {
                        mVarFr.av("download_task_his", str2);
                    }
                });
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(a aVar) {
        if (aVar == null) {
            return;
        }
        fw(aVar.url);
        final m mVarFr = m.fr(this);
        String string = mVarFr.getString("downloaded_already");
        Map map = null;
        if (!TextUtils.isEmpty(string)) {
            map = (Map) new Gson().fromJson(string, new com.google.gson.c.a<Map<String, String>>() { // from class: com.ximalaya.ting.android.framework.service.DownloadService.7
            }.getType());
        }
        if (map == null) {
            map = new HashMap();
        }
        map.put(aVar.url, aVar.Ks() + ".apk");
        new com.ximalaya.ting.android.opensdk.util.a().a(map, new com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a<String>() { // from class: com.ximalaya.ting.android.framework.service.DownloadService.8
            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            public void j(Exception exc) {
            }

            @Override // com.ximalaya.ting.android.opensdk.util.a.InterfaceC0281a
            /* JADX INFO: renamed from: fm, reason: merged with bridge method [inline-methods] */
            public void bg(String str) {
                mVarFr.av("downloaded_already", str);
            }
        });
        Q(aVar.url, aVar.Ks());
    }
}
