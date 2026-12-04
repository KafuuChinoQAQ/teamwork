package com.ximalaya.ting.android.host.hybrid.providerSdk.a;

import android.net.Uri;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.host.manager.login.model.LoginInfoModelNew;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    protected void a(p pVar, final com.ximalaya.ting.android.hybridview.e.d.a aVar, final boolean z) {
        try {
            String host = Uri.parse(pVar.getWebViewLastLoadUrl()).getHost();
            final LoginInfoModelNew loginInfoModelNewSL = com.ximalaya.ting.android.host.manager.a.c.SH().SL();
            if (com.ximalaya.ting.android.host.manager.a.c.SI() && loginInfoModelNewSL != null) {
                if (host != null && (host.contains("ximalaya.com") || "component.xm".equals(host))) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(Oauth2AccessToken.KEY_UID, loginInfoModelNewSL.getUid());
                        jSONObject.put("imgUrl", loginInfoModelNewSL.getMobileSmallLogo());
                        jSONObject.put("token", loginInfoModelNewSL.getToken());
                        jSONObject.put("nickName", loginInfoModelNewSL.getNickname());
                        if (z) {
                            jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.IS_LOGIN, Boolean.TRUE);
                            jSONObject.put("isNew", loginInfoModelNewSL.isFirst());
                        }
                        aVar.b(z.bp(jSONObject));
                        return;
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                com.ximalaya.ting.android.host.manager.login.c.a(com.ximalaya.ting.android.host.manager.a.c.SH().SL(), com.ximalaya.ting.android.host.manager.a.c.getUid(), new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.a.a.1
                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onSuccess(String str) {
                        try {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(Oauth2AccessToken.KEY_UID, loginInfoModelNewSL.getUid());
                            jSONObject2.put("imgUrl", loginInfoModelNewSL.getMobileSmallLogo());
                            if (z) {
                                jSONObject2.put(com.ximalaya.ting.android.host.xdcs.a.b.IS_LOGIN, Boolean.TRUE);
                                jSONObject2.put("isNew", loginInfoModelNewSL.isFirst());
                            }
                            if (!TextUtils.isEmpty(str)) {
                                jSONObject2.put("token", str);
                            }
                            jSONObject2.put("nickName", loginInfoModelNewSL.getNickname());
                            aVar.b(z.bp(jSONObject2));
                        } catch (JSONException e2) {
                            e2.printStackTrace();
                        }
                    }

                    @Override // com.ximalaya.ting.android.opensdk.b.c
                    public void onError(int i, String str) {
                        aVar.b(z.g(-1L, str));
                    }
                }, true);
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.ximalaya.ting.android.host.xdcs.a.b.IS_LOGIN, Boolean.FALSE);
            aVar.b(z.bp(jSONObject2));
        } catch (JSONException e2) {
            e2.printStackTrace();
            aVar.b(z.g(-1L, "JSONException"));
        }
    }
}
