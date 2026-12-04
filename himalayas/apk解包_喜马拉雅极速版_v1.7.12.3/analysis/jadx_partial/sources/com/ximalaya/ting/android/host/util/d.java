package com.ximalaya.ting.android.host.util;

import android.content.Context;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static a dY(Context context) {
        a aVar = new a();
        aVar.aVc = "android";
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            aVar.uid = com.ximalaya.ting.android.host.manager.a.c.getUid() + "";
            if (com.ximalaya.ting.android.host.manager.a.c.SH().SL() != null) {
                aVar.clZ = com.ximalaya.ting.android.host.manager.a.c.SH().SL().getToken();
            }
        }
        try {
            aVar.version = CommonRequestM.getInstanse().getVersionName();
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            aVar.channel = CommonRequestM.getInstanse().getUmengChannel();
        } catch (com.ximalaya.ting.android.opensdk.httputil.m e2) {
            e2.printStackTrace();
        }
        if (context == null) {
            return aVar;
        }
        aVar.deviceId = com.ximalaya.ting.android.host.util.a.c.getDeviceToken(context);
        aVar.cma = context.getPackageName();
        return aVar;
    }

    public static class a {
        public String aVc = "android";
        public String channel;
        public String clZ;
        public String cma;
        public String deviceId;
        public String uid;
        public String version;

        public Map<String, String> F(Map<String, String> map) {
            HashMap map2 = new HashMap(map);
            if (!TextUtils.isEmpty(this.uid)) {
                map2.put(Oauth2AccessToken.KEY_UID, this.uid);
                if (!TextUtils.isEmpty(this.clZ)) {
                    map2.put("token", this.clZ);
                }
            }
            map2.put("device", this.aVc);
            map2.put("deviceId", this.deviceId);
            map2.put(com.ximalaya.ting.android.hybridview.e.a.cHK, this.version);
            map2.put("channel", this.channel);
            map2.put("impl", this.cma);
            return map2;
        }
    }
}
