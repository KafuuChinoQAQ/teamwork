package com.ximalaya.ting.android.host.manager.ad;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.xmlogmanager.uploadlog.Global;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.ximalaya.ting.android.xmlogmanager.uploadlog.b {
    private static String appPackage;
    private static String carrierOperator;
    private static String channel;
    private static C0226a ckq;
    private static String deviceId;
    private static String imei;
    private static String macAddress;
    private static String sessionId = System.currentTimeMillis() + "";
    private static String version;

    public static synchronized C0226a YH() {
        if (ckq == null) {
            ckq = new C0226a();
        }
        return ckq;
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.manager.ad.a$a, reason: collision with other inner class name */
    public static class C0226a extends Global {
        private int ckr;
        private long totalMem;

        public void aP(long j) {
            this.totalMem = j;
        }

        public void kK(int i) {
            this.ckr = i;
        }

        @Override // com.ximalaya.ting.android.xmlogmanager.uploadlog.Global
        public String createJsonStr() {
            try {
                return new Gson().toJson(this);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    @Override // com.ximalaya.ting.android.xmlogmanager.uploadlog.b
    public Global YI() throws Exception {
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (TextUtils.isEmpty(macAddress)) {
            macAddress = com.ximalaya.ting.android.host.util.a.c.getLocalMacAddress(myApplicationContext);
        }
        if (TextUtils.isEmpty(imei)) {
            imei = com.ximalaya.ting.android.host.util.a.c.getIMEI(myApplicationContext);
        }
        carrierOperator = com.ximalaya.ting.android.host.util.a.c.eo(myApplicationContext);
        if (TextUtils.isEmpty(appPackage)) {
            appPackage = com.ximalaya.ting.android.host.util.a.c.getPackageName(myApplicationContext);
        }
        if (TextUtils.isEmpty(channel)) {
            channel = com.ximalaya.ting.android.host.util.a.c.getChannelInApk(myApplicationContext);
        }
        if (version == null) {
            version = com.ximalaya.ting.android.host.util.a.c.ej(myApplicationContext);
        }
        if (deviceId == null) {
            deviceId = com.ximalaya.ting.android.host.util.a.c.getDeviceToken(myApplicationContext);
        }
        long uid = com.ximalaya.ting.android.host.manager.a.c.getUid();
        String strEp = com.ximalaya.ting.android.host.util.a.c.ep(myApplicationContext);
        C0226a c0226aYH = YH();
        c0226aYH.setAppPackage(appPackage);
        c0226aYH.setCarrierOperator(carrierOperator);
        c0226aYH.setChannel(channel);
        c0226aYH.setDeviceId(deviceId);
        c0226aYH.setImei(imei);
        c0226aYH.setLatitude("");
        c0226aYH.setLongitude("");
        c0226aYH.setMacAddress(macAddress);
        c0226aYH.setNetworkMode(strEp);
        c0226aYH.setUid(uid + "");
        c0226aYH.setVersion(version);
        c0226aYH.setSessionId(sessionId);
        c0226aYH.setAppId(1);
        c0226aYH.setSendTime(System.currentTimeMillis());
        c0226aYH.aP(b.dR(myApplicationContext));
        c0226aYH.kK(b.YJ());
        return c0226aYH;
    }

    @Override // com.ximalaya.ting.android.xmlogmanager.uploadlog.b
    public x LF() {
        return com.ximalaya.ting.android.opensdk.httputil.b.akQ().LF();
    }
}
