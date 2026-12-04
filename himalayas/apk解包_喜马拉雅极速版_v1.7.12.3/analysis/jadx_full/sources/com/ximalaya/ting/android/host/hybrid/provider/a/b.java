package com.ximalaya.ting.android.host.hybrid.provider.a;

import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    protected JSONObject c(LoginInfoModelNew loginInfoModelNew) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!com.ximalaya.ting.android.host.manager.a.c.SI() || loginInfoModelNew == null) {
                jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.IS_LOGIN, Boolean.FALSE);
            } else {
                jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.IS_LOGIN, Boolean.TRUE);
                jSONObject.put(Oauth2AccessToken.KEY_UID, loginInfoModelNew.getUid());
                jSONObject.put("imgUrl", loginInfoModelNew.getMobileSmallLogo());
                jSONObject.put("token", loginInfoModelNew.getToken());
                jSONObject.put("nickName", loginInfoModelNew.getNickname());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
