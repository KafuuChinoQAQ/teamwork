package com.ximalaya.ting.android.host.hybrid.providerSdk.b;

import android.content.Context;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        Context myApplicationContext = BaseApplication.getMyApplicationContext();
        if (myApplicationContext == null) {
            if (aVar != null) {
                aVar.b(z.ajr());
                return;
            }
            return;
        }
        JSONObject jSONObjectCJ = cJ(myApplicationContext);
        if (jSONObjectCJ != null) {
            aVar.b(z.bp(jSONObjectCJ));
        } else if (aVar != null) {
            aVar.b(z.ajr());
        }
    }

    private JSONObject cJ(Context context) {
        if (context == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("currentTimeMillis", com.ximalaya.ting.android.host.c.j.Re().cR(context) + "");
        map.put("gameTime", com.ximalaya.ting.android.host.c.c.QT().cN(context) + "");
        map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        map.put("activtyId", "gameTimeAward");
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, EncryptUtil.bH(context).d(context, map));
        try {
            return new JSONObject(map);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
