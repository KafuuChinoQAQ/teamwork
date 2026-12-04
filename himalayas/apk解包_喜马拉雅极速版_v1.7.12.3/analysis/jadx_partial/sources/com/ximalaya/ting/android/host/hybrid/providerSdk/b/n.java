package com.ximalaya.ting.android.host.hybrid.providerSdk.b;

import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.opensdk.model.advertis.Advertis;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class n extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    protected boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        String strS;
        super.a(pVar, jSONObject, aVar, component, str);
        final String strOptString = jSONObject.optString("token");
        final String strOptString2 = jSONObject.optString("businessType");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            aVar.b(z.g(-1L, "token不能为空或者businessType不能为空"));
            return;
        }
        if (pVar != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                HashMap map = new HashMap();
                map.put("token", strOptString);
                map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
                map.put("businessType", strOptString2);
                jSONObject2.put("sign", EncryptUtil.bH(BaseApplication.getMyApplicationContext()).d(BaseApplication.getMyApplicationContext(), map));
                jSONObject2.put("businessType", strOptString2);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            if ("1".equals(strOptString2)) {
                strS = com.ximalaya.ting.android.host.manager.c.a.b.TM().s("toutiaoSighAwardVideo", Advertis.AD_SOURCE_CSJ);
            } else {
                strS = com.ximalaya.ting.android.host.manager.c.a.b.TM().s("toutiaoInterestingVideo", Advertis.AD_SOURCE_CSJ);
            }
            com.ximalaya.ting.android.host.manager.c.p.Tc().a(pVar.getActivityContext(), strS, jSONObject2, new com.ximalaya.ting.android.host.manager.c.p.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.b.n.1
                @Override // com.ximalaya.ting.android.host.manager.c.p.b
                public void Qr() {
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        HashMap map2 = new HashMap();
                        map2.put("token", strOptString);
                        map2.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
                        map2.put("businessType", strOptString2);
                        jSONObject3.put("sign", EncryptUtil.bH(pVar.getActivityContext()).d(pVar.getActivityContext(), map2));
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                    aVar.b(z.bp(jSONObject3));
                }
            }, "1".equals(strOptString2) ? "toutiaoSighAwardVideo" : "toutiaoInterestingVideo");
        }
    }
}
