package com.ximalaya.ting.android.host.hybrid.providerSdk.p;

import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        boolean zIsWXAppInstalled;
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString("id");
        String strOptString2 = jSONObject.optString("path");
        int iOptInt = jSONObject.optInt("type", 0);
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(pVar.getActivityContext(), com.ximalaya.ting.android.wxcallback.wxsharelogin.a.WEIXIN_APP_ID);
        iwxapiCreateWXAPI.registerApp(com.ximalaya.ting.android.wxcallback.wxsharelogin.a.WEIXIN_APP_ID);
        try {
            zIsWXAppInstalled = iwxapiCreateWXAPI.isWXAppInstalled();
        } catch (Exception e) {
            e.printStackTrace();
            zIsWXAppInstalled = true;
        }
        if (!zIsWXAppInstalled) {
            aVar.b(z.g(-1L, "没有安装微信"));
            return;
        }
        WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
        req.userName = strOptString;
        req.path = strOptString2;
        req.miniprogramType = iOptInt;
        req.transaction = "8";
        com.ximalaya.ting.android.wxcallback.wxsharelogin.c.arR().a(new com.ximalaya.ting.android.wxcallback.wxsharelogin.e(req.transaction) { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.p.e.1
            @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.b
            public void a(boolean z, String str2, int i) {
            }

            @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.d, com.ximalaya.ting.android.wxcallback.wxsharelogin.b
            public void onResp(BaseResp baseResp) {
                if (baseResp.getType() == 19) {
                    boolean z = baseResp.errCode == 0;
                    String str2 = baseResp instanceof WXLaunchMiniProgram.Resp ? ((WXLaunchMiniProgram.Resp) baseResp).extMsg : "";
                    if (z) {
                        com.ximalaya.ting.android.xmutil.d.d("OpenMiniProgramAction", "return data" + str2);
                    }
                }
            }
        });
        if (!iwxapiCreateWXAPI.sendReq(req)) {
            aVar.b(z.g(-1L, "打开失败"));
        } else {
            aVar.b(z.ajq());
        }
    }
}
