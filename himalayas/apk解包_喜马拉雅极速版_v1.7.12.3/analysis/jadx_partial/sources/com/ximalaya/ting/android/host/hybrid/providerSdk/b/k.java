package com.ximalaya.ting.android.host.hybrid.providerSdk.b;

import android.content.Context;
import android.os.Build;
import com.coloros.mcssdk.mode.CommandMessage;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.r;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class k extends b {
    com.ximalaya.ting.android.host.manager.f.b bQd;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.b.b, com.ximalaya.ting.android.hybridview.e.c
    public void a(final p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("type");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(CommandMessage.PARAMS);
        if (strOptString == null || jSONObjectOptJSONObject == null) {
            aVar.b(z.g(-1L, "参数错误"));
        }
        long jOptLong = jSONObjectOptJSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.ALBUMID, -1L);
        r.a(pVar.getActivityContext(), strOptString, jOptLong == -1 ? jSONObject.optLong("activityId") : jOptLong, jSONObjectOptJSONObject.optLong(com.ximalaya.ting.android.host.xdcs.a.b.COUPON_ID), 28);
        this.bQd = new com.ximalaya.ting.android.host.manager.f.b() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.b.k.1
            @Override // com.ximalaya.ting.android.host.manager.f.b
            public void gB(String str2) {
                JSONObject jSONObjectC = k.this.c(pVar.getActivityContext(), 0, str2);
                if (jSONObjectC != null) {
                    aVar.b(z.bp(jSONObjectC));
                }
                com.ximalaya.ting.android.host.manager.f.Sq().Sr();
                k.this.o(pVar);
            }

            @Override // com.ximalaya.ting.android.host.manager.f.b
            public void gC(String str2) {
                com.ximalaya.ting.android.xmutil.d.d("ShareForCouponAction", "onShareFail IN");
                JSONObject jSONObjectC = k.this.c(pVar.getActivityContext(), -1, str2);
                if (jSONObjectC != null) {
                    aVar.b(z.a(-1L, "onShareFail", jSONObjectC));
                }
                com.ximalaya.ting.android.host.manager.f.Sq().Sr();
                k.this.o(pVar);
            }
        };
        com.ximalaya.ting.android.host.manager.f.Sq().a(this.bQd);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.b.b, com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        com.ximalaya.ting.android.host.manager.f.Sq().Sr();
        this.bQd = null;
        super.b(pVar);
    }

    @Override // com.ximalaya.ting.android.host.hybrid.providerSdk.b.b, com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        com.ximalaya.ting.android.host.manager.f.Sq().Sr();
        this.bQd = null;
        super.a(pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject c(Context context, int i, String str) {
        com.ximalaya.ting.android.xmutil.d.d("ShareForCouponAction", "createMultiShareResult IN");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret", i);
            if (i == 0) {
                jSONObject.put("msg", "分享成功");
            } else {
                jSONObject.put("msg", "分享失败");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("device", "android");
            jSONObject2.put("deviceId", com.ximalaya.ting.android.host.util.a.c.getDeviceToken(context));
            jSONObject2.put("appVersion", CommonRequestM.getInstanse().getVersionName());
            jSONObject2.put("osVersion", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject2.put("channel", str);
            jSONObject.put("data", jSONObject2);
            return jSONObject;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
