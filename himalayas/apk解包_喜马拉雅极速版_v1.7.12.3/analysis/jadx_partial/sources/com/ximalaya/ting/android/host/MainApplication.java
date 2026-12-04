package com.ximalaya.ting.android.host;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.b.a.a.g;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.activity.multidex.LoadResActivity;
import com.ximalaya.ting.android.host.c.q;
import com.ximalaya.ting.android.host.c.s;
import com.ximalaya.ting.android.host.manager.bundleframework.HostApplication;
import com.ximalaya.ting.android.host.manager.c.o;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.push.XiaoMiPushReceiver;
import com.ximalaya.ting.android.host.receiver.NotificationEventReceiver;
import com.ximalaya.ting.android.host.util.a.h;
import com.ximalaya.ting.android.host.util.a.j;
import com.ximalaya.ting.android.host.util.a.l;
import com.ximalaya.ting.android.host.util.b.e;
import com.ximalaya.ting.android.host.util.k;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.host.util.t;
import com.ximalaya.ting.android.opensdk.player.e.i;
import com.ximalaya.ting.android.opensdk.util.c;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.player.v;
import com.ximalaya.ting.android.xmpushservice.f;
import com.ximalaya.ting.android.xmutil.BaseDeviceUtil;
import com.ximalaya.ting.android.xmutil.d;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.jar.JarFile;
import okhttp3.aa;
import okhttp3.x;

/* JADX INFO: loaded from: classes.dex */
public class MainApplication extends BaseApplication {
    private static final String KEY_DEX2_SHA1 = "dex2-SHA1-Digest";
    private static final String TAG = "MainApplication";
    public static long sApplication_start_time;
    private static volatile MainApplication singleton;
    public com.ximalaya.ting.android.host.manager.d.a applicationManager;
    private HostApplication hostApplication;
    private boolean isMainProcess;

    public MainApplication(Application application, long j, Intent intent) {
        super(application, j, intent);
        this.isMainProcess = false;
        this.hostApplication = new HostApplication();
        singleton = this;
        sInstance = this;
    }

    public static MainApplication getInstance() {
        return singleton;
    }

    @Override // com.ximalaya.ting.android.framework.BaseApplication, com.ximalaya.ting.android.patch.c.a
    public void attachBaseContext(Context context) throws Throwable {
        super.attachBaseContext(context);
        m mVarFr = m.fr(this.realApplication);
        d.isDebug = com.ximalaya.ting.android.opensdk.a.b.isDebug || mVarFr.getBoolean("key_open_logger", false);
        d.isLogToFile = com.ximalaya.ting.android.opensdk.a.b.isLogToFile;
        d.init(this.realApplication);
        boolean z = mVarFr.getBoolean("key_open_player_logger", false);
        v.isDebug = z;
        v.cVt = z;
        sApplication_start_time = System.currentTimeMillis();
        this.isMainProcess = c.isMainProcess(this.realApplication);
        if (Build.VERSION.SDK_INT < 21) {
            if (quickStart()) {
                return;
            }
            if (needWait(this.realApplication)) {
                waitForDexOpt();
            }
            android.support.multidex.a.F(this.realApplication);
            com.ximalaya.ting.android.framework.b.Ir().init(this.realApplication);
            this.applicationManager = new com.ximalaya.ting.android.host.manager.d.a(this);
            this.hostApplication.attachBaseContext(this.realApplication);
            t.init();
            return;
        }
        d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - sApplication_start_time) + " , type = MainApplication attachBaseContext1");
        com.ximalaya.ting.android.framework.b.Ir().init(this.realApplication);
        this.applicationManager = new com.ximalaya.ting.android.host.manager.d.a(this);
        this.hostApplication.attachBaseContext(this.realApplication);
        t.init();
    }

    private boolean needWait(Context context) throws Throwable {
        String str = get2thDexSHA1(context);
        PackageInfo packageInfoK = h.K(context, 0);
        if (packageInfoK == null || TextUtils.isEmpty(packageInfoK.versionName)) {
            return true;
        }
        return !j.equals(str, context.getSharedPreferences(packageInfoK.versionName, 4).getString(KEY_DEX2_SHA1, ""));
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private String get2thDexSHA1(Context context) throws Throwable {
        JarFile jarFile;
        JarFile jarFile2 = null;
        try {
            try {
                jarFile = new JarFile(context.getApplicationInfo().sourceDir);
                try {
                    String value = jarFile.getManifest().getEntries().get("classes2.dex").getValue("SHA1-Digest");
                    try {
                        jarFile.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return value;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    if (jarFile != null) {
                        try {
                            jarFile.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        jarFile2.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            jarFile = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                jarFile2.close();
            }
            throw th;
        }
    }

    public void installFinish(Context context) {
        PackageInfo packageInfoK = h.K(context, 0);
        if (packageInfoK == null || TextUtils.isEmpty(packageInfoK.versionName)) {
            return;
        }
        context.getSharedPreferences(packageInfoK.versionName, 4).edit().putString(KEY_DEX2_SHA1, get2thDexSHA1(context)).apply();
    }

    private void waitForDexOpt() {
        Intent intent = new Intent(this.realApplication, (Class<?>) LoadResActivity.class);
        intent.addFlags(268435456);
        this.realApplication.startActivity(intent);
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (needWait(this.realApplication)) {
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                d.d("loadDex", "wait ms :" + jCurrentTimeMillis2);
                if (jCurrentTimeMillis2 >= 10000) {
                    return;
                } else {
                    Thread.sleep(200L);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ximalaya.ting.android.framework.BaseApplication, com.ximalaya.ting.android.patch.c.a
    public void onCreate() throws Throwable {
        com.ximalaya.ting.android.routeservice.service.b.a aVarAkW;
        int i;
        super.onCreate();
        if (quickStart()) {
            return;
        }
        k.log("application create");
        BaseDeviceUtil.setChannelProvider(new com.ximalaya.ting.android.xmutil.c() { // from class: com.ximalaya.ting.android.host.MainApplication.1
            @Override // com.ximalaya.ting.android.xmutil.c
            public String LD() {
                try {
                    String channel = g.getChannel(MainApplication.this.realApplication);
                    return channel != null ? URLEncoder.encode(channel, "UTF-8") : channel;
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                    return null;
                }
            }
        });
        k.log("application create 1");
        EncryptUtil.bH(this.realApplication).a(this.realApplication, new com.ximalaya.ting.android.encryptservice.a() { // from class: com.ximalaya.ting.android.host.MainApplication.2
            @Override // com.ximalaya.ting.android.encryptservice.a
            public void ab(Context context, String str) {
                System.loadLibrary(str);
            }
        });
        k.log("application create 2");
        if (com.ximalaya.ting.android.opensdk.a.b.isDebug && !l.cs(this.realApplication)) {
            e.aad().kX(m.fr(this.realApplication).getInt("key_request_environment", (com.ximalaya.ting.android.opensdk.a.b.isDebug || !com.ximalaya.ting.android.host.util.b.c.cnx) ? 1 : 4));
        }
        boolean zSv = com.ximalaya.ting.android.host.manager.h.Su().Sv();
        k.log("application create 3");
        if (this.isMainProcess || c.fk(this.realApplication)) {
            com.sina.util.dnscache.net.c.aXm = CommonRequestM.getInstanse();
            if (zSv) {
                com.sina.util.dnscache.a.d(this.realApplication, "lite", "9999", "general");
            }
        }
        k.log("application create 4");
        if (this.isMainProcess) {
            Context applicationContext = this.realApplication.getApplicationContext();
            f fVar = new f();
            fVar.cZj = com.ximalaya.ting.android.host.util.b.b.ev(applicationContext);
            fVar.cZk = com.ximalaya.ting.android.host.util.b.b.ew(applicationContext);
            fVar.packageName = this.realApplication.getPackageName();
            fVar.version = com.ximalaya.ting.android.host.util.a.c.getVersion(applicationContext);
            fVar.manufacturer = com.ximalaya.ting.android.host.util.a.c.getManufacturer();
            fVar.deviceToken = com.ximalaya.ting.android.host.util.a.c.getDeviceToken(applicationContext);
            fVar.channel = com.ximalaya.ting.android.host.util.a.c.getChannelInApk(applicationContext);
            if (Build.VERSION.SDK_INT >= 19) {
                fVar.cZi = com.ximalaya.ting.android.host.util.m.cF(applicationContext);
            }
            if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                fVar.uid = com.ximalaya.ting.android.host.manager.a.c.getUid();
            }
            if (com.ximalaya.ting.android.opensdk.a.a.environmentId == 1) {
                i = 1;
            } else {
                i = com.ximalaya.ting.android.opensdk.a.a.environmentId == 6 ? 3 : 2;
            }
            fVar.cZn = i;
            com.ximalaya.ting.android.xmpushservice.g.asf().a(fVar, new com.ximalaya.ting.android.host.push.a(applicationContext));
            com.ximalaya.ting.android.xmpushservice.g.asf().a(new com.ximalaya.ting.android.xmpushservice.c() { // from class: com.ximalaya.ting.android.host.MainApplication.3
                @Override // com.ximalaya.ting.android.xmpushservice.c
                public com.ximalaya.ting.android.xmpushservice.e LE() {
                    return new XiaoMiPushReceiver();
                }
            });
            com.ximalaya.ting.android.xmpushservice.g.asf().dX(this.realApplication);
            k.log("application create 5");
            com.ximalaya.ting.android.opensdk.player.a.eS(this.realApplication).eS(true);
            com.ximalaya.ting.android.host.util.b.c.environmentId = m.fr(this.realApplication).getInt("key_request_environment", (com.ximalaya.ting.android.opensdk.a.b.isDebug && com.ximalaya.ting.android.host.util.b.c.cnx) ? 4 : 1);
            p.getDownloadService().activeTrackQualitySetting();
            p.getDownloadService().setTrackQualityLevel(100);
            k.log("application create 6");
            com.ximalaya.ting.android.host.c.j.Re().cQ(applicationContext);
            k.log("application create 8");
            CommonRequestM.getInstanse().init(this.realApplication);
            initRiskVerifyConfig(this.realApplication);
        }
        if (c.fk(this.realApplication)) {
            b.LG();
            d.i(TAG, "player process onCreate invoked");
            com.ximalaya.ting.android.opensdk.player.a.d.eU(this.realApplication).a(o.Tb());
            com.ximalaya.ting.android.opensdk.player.e.f.apk().init(this.realApplication);
            com.ximalaya.ting.android.opensdk.player.e.f.apk().a(new com.ximalaya.ting.android.host.manager.statistic.e());
            com.ximalaya.ting.android.opensdk.player.e.f.apk().apm();
            com.ximalaya.ting.android.host.manager.statistic.j jVarYp = com.ximalaya.ting.android.host.manager.statistic.j.Yp();
            jVarYp.init(this.realApplication);
            i.apu().a(jVarYp);
            com.ximalaya.ting.android.opensdk.player.b.c.cMP = com.ximalaya.ting.android.host.util.a.c.getChannelInApk(this.realApplication);
            q.RH().RI();
            NotificationEventReceiver.dX(this.realApplication);
        }
        if (this.isMainProcess && !l.cs(this.realApplication)) {
            com.ximalaya.ting.android.host.manager.c.c.init(this.realApplication);
        }
        k.log("application create 9");
        if (this.isMainProcess) {
            d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - sApplication_start_time) + " , type = MainApplication onCreate start44");
        }
        this.applicationManager.onCreate();
        k.log("application create 10");
        if (this.isMainProcess && (aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW()) != null) {
            aVarAkW.c(true, 0);
        }
        if (this.isMainProcess) {
            d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - sApplication_start_time) + " , type = ApplicationManager onCreate finish");
        }
        this.hostApplication.onCreate();
        k.log("application create 11");
        if (this.isMainProcess) {
            d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - sApplication_start_time) + " , type = MainApplication onCreate finish");
        }
    }

    @Override // com.ximalaya.ting.android.patch.c.a
    public void onTerminate() {
        super.onTerminate();
    }

    @Override // com.ximalaya.ting.android.patch.c.a
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.ximalaya.ting.android.framework.BaseApplication
    public void initApp() {
        this.applicationManager.TP();
        this.hostApplication.initApp();
    }

    @Override // com.ximalaya.ting.android.framework.BaseApplication, com.ximalaya.ting.android.patch.c.a
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
    }

    @Override // com.ximalaya.ting.android.framework.BaseApplication, com.ximalaya.ting.android.patch.c.a
    public void onLowMemory() {
        super.onLowMemory();
    }

    @Override // com.ximalaya.ting.android.framework.BaseApplication
    protected void exitApp() {
        this.applicationManager.exitApp();
        this.hostApplication.exitApp();
        com.ximalaya.ting.android.host.c.h.QZ().unRegister();
        com.ximalaya.ting.android.host.c.a.QR().unRegister();
        removeActivityLifecycleCallbacks(com.ximalaya.ting.android.host.c.f.QW());
        s.RO().release();
    }

    public static void initRiskVerifyConfig(final Context context) {
        com.ximalaya.ting.android.tool.risk.g.arO().a(context, new com.ximalaya.ting.android.tool.risk.d.a().fE(com.ximalaya.ting.android.opensdk.a.b.isDebug).fD(com.ximalaya.ting.android.host.util.b.c.environmentId == 1).a(new com.ximalaya.ting.android.tool.risk.d.c() { // from class: com.ximalaya.ting.android.host.MainApplication.5
            @Override // com.ximalaya.ting.android.tool.risk.d.c
            public x LF() {
                return com.ximalaya.ting.android.opensdk.httputil.b.akQ().LF();
            }

            @Override // com.ximalaya.ting.android.tool.risk.d.c
            public void a(aa.a aVar) {
                try {
                    CommonRequestM.getInstanse().addHeader(aVar);
                } catch (com.ximalaya.ting.android.opensdk.httputil.m e) {
                    e.printStackTrace();
                }
            }
        }).a(new com.ximalaya.ting.android.tool.risk.d.b() { // from class: com.ximalaya.ting.android.host.MainApplication.4
            @Override // com.ximalaya.ting.android.tool.risk.d.b
            public String getDeviceId() {
                return com.ximalaya.ting.android.host.util.a.c.getDeviceToken(context);
            }

            @Override // com.ximalaya.ting.android.tool.risk.d.b
            public long Ik() {
                if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
                    return com.ximalaya.ting.android.host.manager.a.c.getUid();
                }
                return -1L;
            }

            @Override // com.ximalaya.ting.android.tool.risk.d.b
            public String getCookie(String str) {
                try {
                    return CommonRequestM.getInstanse().getCookieForH5(Uri.parse(str));
                } catch (com.ximalaya.ting.android.opensdk.httputil.m e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }).arM());
    }
}
