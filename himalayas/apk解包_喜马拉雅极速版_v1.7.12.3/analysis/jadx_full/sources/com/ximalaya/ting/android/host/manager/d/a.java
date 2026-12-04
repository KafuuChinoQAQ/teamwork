package com.ximalaya.ting.android.host.manager.d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.bugly.crashreport.CrashReport;
import com.umeng.commonsdk.UMConfigure;
import com.ximalaya.ting.android.configurecenter.base.IConfigureCenter;
import com.ximalaya.ting.android.downloadservice.base.BaseDownloadTask;
import com.ximalaya.ting.android.downloadservice.base.IDownloadService;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.framework.g.u;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.c.aa;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.b.d;
import com.ximalaya.ting.android.host.util.p;
import com.ximalaya.ting.android.hybridview.t;
import com.ximalaya.ting.android.loginservice.LoginService;
import com.ximalaya.ting.android.loginservice.base.IRequestData;
import com.ximalaya.ting.android.loginservice.base.LoginException;
import com.ximalaya.ting.android.opensdk.httputil.h;
import com.ximalaya.ting.android.opensdk.httputil.i;
import com.ximalaya.ting.android.opensdk.httputil.l;
import com.ximalaya.ting.android.opensdk.util.j;
import com.ximalaya.ting.android.opensdk.util.m;
import com.ximalaya.ting.android.player.MediadataCrytoUtil;
import com.ximalaya.ting.android.xmpointtrace.XMPointTraceApi;
import com.ximalaya.ting.android.xmtrace.f;
import com.ximalaya.ting.android.xmtrace.g;
import com.ximalaya.ting.android.xmutil.BaseDeviceUtil;
import com.ximalaya.ting.httpclient.e;
import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static boolean isRequesting = false;
    private MainApplication bZc;
    private boolean bZd = false;

    public a(MainApplication mainApplication) {
        this.bZc = mainApplication;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ximalaya.ting.android.host.manager.d.a$1] */
    @SuppressLint({"StaticFieldLeak"})
    private void TN() {
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.host.manager.d.a.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                BaseDeviceUtil.getChannelInApk(a.this.bZc.realApplication);
                if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(a.this.bZc.realApplication)) {
                    com.ximalaya.ting.android.framework.c.c.Jp();
                    com.ximalaya.ting.android.opensdk.httputil.b.akQ();
                    CommonRequestM.getInstanse();
                }
                u.b(a.this.bZc.realApplication, new Object[]{com.ximalaya.ting.android.framework.b.a.brL, "22a001357629de32518a24508149689f", true});
                try {
                    com.ximalaya.ting.android.host.util.u.ed(a.this.bZc.realApplication);
                    return null;
                } catch (Exception e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }.execute(new Void[0]);
    }

    public void onCreate() {
        if (this.bZc.quickStart()) {
            return;
        }
        com.sina.util.dnscache.net.c.aXm = CommonRequestM.getInstanse();
        com.sina.util.dnscache.a.sContext = this.bZc.realApplication;
        EncryptUtil.bH(this.bZc.realApplication);
        d.init();
        TT();
        System.out.println("ApplicationManager.onCreate");
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.bZc.realApplication)) {
            com.ximalaya.ting.httpclient.d.atu().a(new e.a(this.bZc.realApplication).b(com.ximalaya.ting.android.opensdk.httputil.b.akQ().LF()).atw());
        }
        TN();
        if (com.ximalaya.ting.android.host.e.c.dU(this.bZc.realApplication)) {
            TR();
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = ApplicationManager onCreate44");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void TO() {
        long j;
        String str = this.bZc.realApplication.getFilesDir() + File.separator + "pushpro_last_collect_time";
        String strFE = k.fE(str);
        boolean z = false;
        if (TextUtils.isEmpty(strFE)) {
            j = 0;
            z = true;
        } else {
            try {
                j = Long.parseLong(strFE);
            } catch (Exception e) {
                e.printStackTrace();
                j = 0;
            }
        }
        boolean z2 = j != 0 ? z : true;
        if (System.currentTimeMillis() - j > 259200000) {
            CommonRequestM.collectInfoCDN(this.bZc.realApplication, str, z2);
        }
    }

    public void TP() {
        com.ximalaya.ting.android.host.manager.request.b.XW().dL(this.bZc.realApplication);
        com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(new h());
        com.ximalaya.ting.android.opensdk.httputil.b.akQ().b(new com.ximalaya.ting.android.opensdk.httputil.d(this.bZc.realApplication));
        com.ximalaya.ting.android.opensdk.httputil.b.akQ().b(new l());
        com.ximalaya.ting.android.opensdk.httputil.b.akQ().a(new com.ximalaya.ting.android.opensdk.httputil.k());
        com.ximalaya.ting.android.xmutil.d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = doInitApp finish55");
        TQ();
        com.ximalaya.ting.android.opensdk.httputil.b.init(this.bZc.realApplication.getApplicationContext());
        com.ximalaya.ting.android.xmutil.d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = doInitApp finish66");
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().clear();
        com.ximalaya.ting.android.host.xdcs.a.a.getInstance().setXmTid(Math.abs(new Random().nextLong()) + "");
        com.ximalaya.ting.android.xmutil.d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = doInitApp finish661");
        CommonRequestM.getInstanse().init(this.bZc.realApplication);
        com.ximalaya.ting.android.xmutil.d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = doInitApp finish77");
        com.ximalaya.ting.android.opensdk.player.a.eS(this.bZc.realApplication).init(false);
        com.ximalaya.ting.android.xmutil.d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = doInitApp finish88");
        if (!com.ximalaya.ting.android.host.util.a.l.cs(this.bZc.realApplication)) {
            IDownloadService downloadService = p.getDownloadService();
            downloadService.initData();
            List<BaseDownloadTask> unfinishedTasks = downloadService.getUnfinishedTasks();
            if (unfinishedTasks != null && unfinishedTasks.size() > 0) {
                for (int i = 0; i < unfinishedTasks.size(); i++) {
                    if (unfinishedTasks.get(i).getTrack() != null && unfinishedTasks.get(i).getTrack().isAutoPaused()) {
                        downloadService.resumeAllTask(true);
                        break;
                    }
                }
            }
        }
        com.ximalaya.ting.android.xmutil.d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = doInitApp finish99");
        com.ximalaya.ting.android.configurecenter.d.Hu().registerConfigFetchCallback(new IConfigureCenter.ConfigFetchCallback() { // from class: com.ximalaya.ting.android.host.manager.d.a.3
            @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
            public void onUpdateSuccess() {
                JSONArray jSONArrayOptJSONArray;
                boolean bool = com.ximalaya.ting.android.configurecenter.d.Hu().getBool("ad", "enableAdMd5", false);
                JSONObject json = com.ximalaya.ting.android.configurecenter.d.Hu().getJson("ad", "closedPositionNames");
                if (json != null && (jSONArrayOptJSONArray = json.optJSONArray("names")) != null) {
                    HashSet hashSet = new HashSet();
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        hashSet.add(jSONArrayOptJSONArray.optString(i2));
                    }
                    com.ximalaya.ting.android.host.manager.c.a.bXh = hashSet;
                } else {
                    com.ximalaya.ting.android.host.manager.c.a.bXh.clear();
                }
                if (com.ximalaya.ting.android.opensdk.a.b.isDebug) {
                    bool = m.fr(a.this.bZc.realApplication).getBoolean("check_ad_content", true) && bool;
                }
                com.ximalaya.ting.android.host.manager.c.a.bXg = bool;
                com.ximalaya.ting.android.opensdk.player.a.eS(a.this.bZc.realApplication).eZ(bool);
                if (!com.ximalaya.ting.android.configurecenter.d.Hu().getBool("toc", "sound-balance", true)) {
                    com.ximalaya.ting.android.opensdk.player.a.eS(a.this.bZc.realApplication).fc(false);
                    m.fr(a.this.bZc.realApplication).j("play_volumn_balance", false);
                } else {
                    com.ximalaya.ting.android.opensdk.player.a.eS(a.this.bZc.realApplication).fc(m.fr(a.this.bZc.realApplication).getBoolean("play_volumn_balance", false));
                }
            }

            @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
            public void onRequestError() {
                com.ximalaya.ting.android.host.manager.c.a.bXg = false;
                com.ximalaya.ting.android.host.manager.c.a.bXh.clear();
                com.ximalaya.ting.android.opensdk.player.a.eS(a.this.bZc.realApplication).eZ(false);
                com.ximalaya.ting.android.opensdk.player.a.eS(a.this.bZc.realApplication).fb(false);
            }
        });
        c.TX().dm(this.bZc.realApplication);
        t.ajh().a(this.bZc.realApplication, com.ximalaya.ting.android.host.hybrid.providerSdk.d.class, new com.ximalaya.ting.android.host.hybrid.providerSdk.a());
        t.ajh().a(new com.ximalaya.ting.android.host.hybrid.providerSdk.e());
        com.ximalaya.ting.android.hybridview.u.setDebug(com.ximalaya.ting.android.opensdk.a.b.isDebug);
        com.ximalaya.ting.android.xmutil.d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = doInitApp finish");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.ximalaya.ting.android.host.manager.d.a$4] */
    @SuppressLint({"StaticFieldLeak"})
    public void TQ() {
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.host.manager.d.a.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                if (a.this.bZc.realApplication == null) {
                    return null;
                }
                com.ximalaya.ting.android.host.manager.ab.a.dQ(a.this.bZc.realApplication);
                m mVarFr = m.fr(a.this.bZc.realApplication);
                if (mVarFr != null) {
                    mVarFr.j("isOnForPlan", false);
                    mVarFr.m("delay_minutes_index", -1);
                    mVarFr.j("plan_play_stop_time", 0L);
                }
                return null;
            }
        }.execute(new Void[0]);
    }

    public void exitApp() {
        com.ximalaya.ting.android.opensdk.player.a.release();
        Intent intent = new Intent("com.ximalaya.ting.android.ACTION_CLOSE_MAIN");
        intent.putExtra("extre_is_real_close_app", true);
        this.bZc.realApplication.sendBroadcast(intent);
        com.ximalaya.ting.android.host.manager.i.a.dE(this.bZc.realApplication.getApplicationContext());
        com.ximalaya.ting.android.host.manager.i.a.dB(this.bZc.realApplication).release();
        p.getDownloadService().destroy();
        com.ximalaya.ting.android.host.util.c.c.cpr = false;
        com.ximalaya.ting.android.framework.c.h.release();
        com.ximalaya.ting.android.host.manager.k.a.release();
        com.ximalaya.ting.android.host.service.a.Zc();
        com.ximalaya.ting.android.opensdk.httputil.b.release();
        MediadataCrytoUtil.release();
        c.TX().ds(this.bZc.realApplication);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.ximalaya.ting.android.host.manager.d.a$5] */
    @SuppressLint({"StaticFieldLeak"})
    public void TR() throws Throwable {
        if (this.bZd) {
            return;
        }
        this.bZd = true;
        com.ximalaya.ting.android.xmutil.d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = ApplicationManager initStatistics11");
        new j<Void, Void, Void>() { // from class: com.ximalaya.ting.android.host.manager.d.a.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Void doInBackground(Void... voidArr) {
                com.ximalaya.ting.android.d.a.sync();
                System.currentTimeMillis();
                CrashReport.UserStrategy userStrategy = new CrashReport.UserStrategy(a.this.bZc.realApplication);
                if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(a.this.bZc.realApplication)) {
                    a.this.e(com.ximalaya.ting.android.host.manager.f.a.caF);
                    String channelInApk = com.ximalaya.ting.android.host.util.a.c.getChannelInApk(a.this.bZc.realApplication);
                    String strAC = com.ximalaya.ting.android.host.util.a.l.aC(a.this.bZc.realApplication, "UMENG_APPKEY");
                    if (!TextUtils.isEmpty(strAC) && !TextUtils.isEmpty(channelInApk)) {
                        UMConfigure.init(a.this.bZc.realApplication, strAC, channelInApk, 1, null);
                    }
                    userStrategy.setUploadProcess(true);
                    userStrategy.setEnableUserInfo(false);
                    a.this.kl(0);
                    a.dl(a.this.bZc.realApplication);
                    a.this.TO();
                    a.this.TS();
                    com.ximalaya.ting.android.host.manager.login.d.XA().dJ(a.this.bZc.realApplication);
                } else {
                    userStrategy.setUploadProcess(false);
                    userStrategy.setEnableUserInfo(false);
                }
                if (com.ximalaya.ting.android.opensdk.util.c.fk(a.this.bZc.realApplication) || com.ximalaya.ting.android.opensdk.util.c.isMainProcess(a.this.bZc.realApplication)) {
                    com.ximalaya.ting.android.host.manager.ad.c.init(a.this.bZc.realApplication);
                    g.asD().a(a.this.bZc.realApplication, new f.b(a.this.bZc.realApplication, new com.ximalaya.ting.android.host.manager.ae.a(a.this.bZc.realApplication)).mJ(com.ximalaya.ting.android.host.util.a.c.getDeviceToken(a.this.bZc.realApplication)).mK("9999").fG(com.ximalaya.ting.android.opensdk.a.b.isDebug).br(com.ximalaya.ting.android.host.manager.a.c.getUid()).mL(com.ximalaya.ting.android.host.util.a.c.getChannelInApk(a.this.bZc.realApplication)).ni(0).nh(2).asC());
                    XMPointTraceApi.getInstance(a.this.bZc.realApplication);
                    g.asD().fJ(com.ximalaya.ting.android.opensdk.a.b.isDebug);
                    if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(a.this.bZc.realApplication)) {
                        new g.j().nl(8893).mO("navAppOnCreate").ath();
                        new g.j().nl(6032).mO("openApp").bj("hasMainApp", com.ximalaya.ting.android.host.util.a.h.ar(a.this.bZc.realApplication, "com.ximalaya.ting.android") + "").ath();
                    }
                }
                userStrategy.setCrashHandleCallback((CrashReport.CrashHandleCallback) new b());
                CrashReport.initCrashReport(a.this.bZc.realApplication, "4bcf4b3b7d", com.ximalaya.ting.android.opensdk.a.b.isDebug, userStrategy);
                com.ximalaya.ting.android.framework.a.Iq().init(a.this.bZc.realApplication);
                try {
                    if (!com.ximalaya.ting.android.host.manager.a.c.SI()) {
                        com.ximalaya.ting.android.xmutil.d.i(TAG, "CrashReport.getUserId() not login");
                        CrashReport.setUserId(com.ximalaya.ting.android.host.util.a.c.getDeviceToken(MainApplication.getMyApplicationContext()));
                    } else {
                        com.ximalaya.ting.android.xmutil.d.i(TAG, "CrashReport.getUserId(): " + CrashReport.getUserId());
                    }
                } catch (Throwable unused) {
                }
                return null;
            }
        }.execute(new Void[0]);
        if (com.ximalaya.ting.android.opensdk.util.c.fk(this.bZc.realApplication)) {
            com.ximalaya.ting.android.host.manager.request.b.XW().dL(this.bZc.realApplication);
            com.ximalaya.ting.android.opensdk.httputil.d dVar = new com.ximalaya.ting.android.opensdk.httputil.d(this.bZc.realApplication);
            dVar.a(new i());
            com.ximalaya.ting.android.opensdk.httputil.b.akQ().b(dVar);
        }
        com.ximalaya.ting.android.host.manager.c.p.Tc().init(this.bZc.realApplication);
        com.ximalaya.ting.android.host.util.k.log("application create  7");
        com.ximalaya.ting.android.host.manager.o.a.e(this.bZc.realApplication);
        com.ximalaya.ting.android.host.c.a.QR().register();
        com.ximalaya.ting.android.host.c.h.QZ().register();
        this.bZc.addActivityLifecycleCallbacks(com.ximalaya.ting.android.host.c.f.QW());
        this.bZc.addAppStatusListener(com.ximalaya.ting.android.host.c.g.QY());
        com.ximalaya.ting.android.xmutil.d.logToSd("MainApplication_app_start_time = " + (System.currentTimeMillis() - MainApplication.sApplication_start_time) + " , type = ApplicationManager initStatistics44");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void TS() {
        com.ximalaya.ting.android.patch.j.apL().a(this.bZc.realApplication, new com.ximalaya.ting.android.patch.b() { // from class: com.ximalaya.ting.android.host.manager.d.a.6
            @Override // com.ximalaya.ting.android.patch.b
            public Map<String, String> TU() {
                HashMap map = new HashMap();
                try {
                    map.put("Cookie", CommonRequestM.getInstanse().getCommonCookie(-1));
                    map.put("Cookie2", "$version=1");
                    map.put("Accept", "*/*");
                    map.put("user-agent", CommonRequestM.getInstanse().getUserAgent());
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return map;
            }

            @Override // com.ximalaya.ting.android.patch.b
            public Map<String, String> TV() {
                return CommonRequestM.getInstanse().getCommonCookieMap(new HashMap());
            }

            @Override // com.ximalaya.ting.android.patch.b
            public String getAppVersion() {
                return u.cA(a.this.bZc.realApplication);
            }
        }, new com.ximalaya.ting.android.patch.h() { // from class: com.ximalaya.ting.android.host.manager.d.a.7
            @Override // com.ximalaya.ting.android.patch.h
            public HttpURLConnection a(String str, String str2, final com.ximalaya.ting.android.patch.h.a aVar) {
                com.ximalaya.ting.android.routeservice.service.b.a aVarAkW = com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.akW();
                try {
                    return com.ximalaya.ting.android.opensdk.httputil.util.freeflow.a.a(aVarAkW != null ? aVarAkW.WF() : null, str, str2, new com.ximalaya.ting.android.routeservice.service.b.a.b() { // from class: com.ximalaya.ting.android.host.manager.d.a.7.1
                        @Override // com.ximalaya.ting.android.routeservice.service.b.a.b
                        public void e(HttpURLConnection httpURLConnection) {
                            com.ximalaya.ting.android.patch.h.a aVar2 = aVar;
                            if (aVar2 != null) {
                                aVar2.g(httpURLConnection);
                            }
                        }
                    });
                } catch (IOException e) {
                    e.printStackTrace();
                    return null;
                }
            }
        }, com.ximalaya.ting.android.host.util.b.c.environmentId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void kl(final int i) {
        aa.bYd = System.currentTimeMillis();
        String uMIDString = UMConfigure.getUMIDString(this.bZc.realApplication);
        if (!TextUtils.isEmpty(uMIDString)) {
            CommonRequestM.activatePhoneV1(this.bZc.realApplication, uMIDString);
        } else if (i < 10) {
            com.ximalaya.ting.android.host.manager.p.a.e(new Runnable() { // from class: com.ximalaya.ting.android.host.manager.d.a.8
                @Override // java.lang.Runnable
                public void run() {
                    a.this.kl(i + 1);
                }
            }, 500L);
        }
    }

    public static void dl(Context context) {
        if (m.fr(MainApplication.getMyApplicationContext()).getBoolean("key_first_open_time_send_success", false) || isRequesting || TextUtils.isEmpty(com.ximalaya.ting.android.host.util.a.c.ei(context))) {
            return;
        }
        HashMap map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put("time", jCurrentTimeMillis + "");
        Date date = new Date(jCurrentTimeMillis);
        m.fr(MainApplication.getMyApplicationContext()).j("key_first_open_time", jCurrentTimeMillis);
        map.put("date", new SimpleDateFormat("yyyyMMdd").format(date));
        isRequesting = true;
        CommonRequestM.saveAppOpenTime(map, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.manager.d.a.9
            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
                boolean unused = a.isRequesting = false;
                m.fr(MainApplication.getMyApplicationContext()).j("key_first_open_time_send_success", true);
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                boolean unused = a.isRequesting = false;
                if (i == 1) {
                    m.fr(MainApplication.getMyApplicationContext()).j("key_first_open_time_send_success", true);
                } else {
                    m.fr(MainApplication.getMyApplicationContext()).j("key_first_open_time_send_success", false);
                }
            }
        });
    }

    private void TT() {
        com.ximalaya.ting.android.routeservice.a.arl().init(this.bZc.realApplication);
        if (com.ximalaya.ting.android.opensdk.util.c.fk(this.bZc.realApplication)) {
            com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.c.a.class, com.ximalaya.ting.android.host.manager.q.a.class);
        } else {
            com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.c.a.class, com.ximalaya.ting.android.host.manager.q.b.class);
        }
        com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.a.class, com.ximalaya.ting.android.host.manager.g.a.class);
        com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.host.manager.share.j.class, com.ximalaya.ting.android.host.manager.share.j.class);
        com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.f.b.class, com.ximalaya.ting.android.host.manager.request.d.class);
        com.ximalaya.ting.android.routeservice.a.arl().a(IDownloadService.class, com.ximalaya.ting.android.host.manager.j.h.class);
        com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.a.a.class, com.ximalaya.ting.android.host.manager.j.i.class);
        com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.b.a.class, com.ximalaya.ting.android.host.manager.n.e.class);
        LoginService.getInstance().init(this.bZc.realApplication, new IRequestData() { // from class: com.ximalaya.ting.android.host.manager.d.a.10
            @Override // com.ximalaya.ting.android.loginservice.base.IRequestData
            public String get(String str, Map<String, String> map) throws LoginException {
                try {
                    return CommonRequestM.baseGetSyncThrowXmErr(com.ximalaya.ting.android.host.manager.login.c.ia(str), map);
                } catch (com.ximalaya.ting.android.opensdk.httputil.m e) {
                    throw new LoginException(e.getErrorCode(), e.getErrorMessage());
                }
            }

            @Override // com.ximalaya.ting.android.loginservice.base.IRequestData
            public String postByJson(String str, Map<String, String> map) throws LoginException {
                try {
                    return CommonRequestM.basePostRequestParamsToJsonSync(com.ximalaya.ting.android.host.manager.login.c.ia(str), map);
                } catch (com.ximalaya.ting.android.opensdk.httputil.m e) {
                    throw new LoginException(e.getErrorCode(), e.getErrorMessage());
                }
            }

            @Override // com.ximalaya.ting.android.loginservice.base.IRequestData
            public Context getContext() {
                return a.this.bZc.realApplication;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(String[] strArr) {
        com.ximalaya.ting.android.configurecenter.d.Hu().init(this.bZc.realApplication, new com.ximalaya.ting.android.host.manager.f.b(this.bZc.realApplication));
        try {
            com.ximalaya.ting.android.configurecenter.d.Hu().registerConfigFetchCallback(new IConfigureCenter.ConfigFetchCallback() { // from class: com.ximalaya.ting.android.host.manager.d.a.2
                @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
                public void onRequestError() {
                }

                @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
                public void onUpdateSuccess() {
                    com.ximalaya.ting.android.opensdk.util.k.fr(a.this.bZc.realApplication).m("request_loading_half_ad_gap", com.ximalaya.ting.android.configurecenter.d.Hu().getInt("ximalaya_lite", "splashHalfAdGap", 0));
                    com.ximalaya.ting.android.opensdk.util.k.fr(a.this.bZc.realApplication).apw();
                }
            });
            com.ximalaya.ting.android.configurecenter.d.Hu().update(this.bZc.realApplication, strArr);
        } catch (com.ximalaya.ting.android.configurecenter.a.c e) {
            e.printStackTrace();
        }
    }
}
