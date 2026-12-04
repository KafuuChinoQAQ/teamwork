package com.ximalaya.ting.android.host.manager.f;

import android.content.Context;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.configurecenter.base.ICreateSignature;
import com.ximalaya.ting.android.encryptservice.DeviceTokenUtil;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.b.c;
import com.ximalaya.ting.android.opensdk.util.m;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b implements ICreateSignature {
    private Context context;

    public b(Context context) {
        this.context = context;
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.ICreateSignature
    public String createSignature(Map<String, String> map) {
        return EncryptUtil.bH(this.context).g(this.context, map);
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.ICreateSignature
    public Map<String, String> getRequestHeader() {
        HashMap map = new HashMap();
        try {
            map.put("Cookie", CommonRequestM.getInstanse().getCommonCookie(4));
            map.put("Accept", "*/*");
            map.put("user-agent", CommonRequestM.getInstanse().getUserAgent());
            if (c.environmentId == 4) {
                String string = m.fr(this.context).getString("setting_isolation_for_test");
                if (!TextUtils.isEmpty(string)) {
                    map.put("isolation", string);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.ICreateSignature
    public Map<String, String> getCommonSignatureElement() {
        HashMap map = new HashMap();
        map.put("device", "android");
        if (com.ximalaya.ting.android.host.manager.a.c.SI()) {
            map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
            if (com.ximalaya.ting.android.host.manager.a.c.SH().SL() != null) {
                map.put("token", com.ximalaya.ting.android.host.manager.a.c.SH().SL().getToken());
            }
        }
        try {
            map.put(com.ximalaya.ting.android.hybridview.e.a.cHK, CommonRequestM.getInstanse().getVersionName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            map.put("channel", CommonRequestM.getInstanse().getUmengChannel());
        } catch (com.ximalaya.ting.android.opensdk.httputil.m e2) {
            e2.printStackTrace();
        }
        Context context = this.context;
        if (context == null) {
            return map;
        }
        map.put("deviceId", DeviceTokenUtil.getDeviceToken(context));
        map.put("impl", this.context.getPackageName());
        return map;
    }

    @Override // com.ximalaya.ting.android.configurecenter.base.ICreateSignature
    public Map<String, String> getRequestParams() {
        HashMap map = new HashMap();
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIc, "9999");
        return map;
    }
}
