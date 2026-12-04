package com.ximalaya.ting.android.host.hybrid.providerSdk.l;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.CommandMessage;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.mm.opensdk.modelbiz.OpenWebview;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.util.a.h;
import com.ximalaya.ting.android.host.util.b.e;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.net.URLDecoder;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends com.ximalaya.ting.android.hybridview.e.c {
    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, final com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        String strOptString = jSONObject.optString(CommandMessage.PARAMS);
        String strOptString2 = jSONObject.optString("type");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            aVar.b(z.g(-1L, "参数错误"));
            return;
        }
        if ("aliPay".equals(strOptString2)) {
            a(true, strOptString, new com.ximalaya.ting.android.routeservice.service.pay.a.InterfaceC0289a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.l.b.1
                @Override // com.ximalaya.ting.android.routeservice.service.pay.a.InterfaceC0289a
                public void a(com.ximalaya.ting.android.routeservice.service.pay.b bVar) {
                    if (bVar != null && bVar.retCode == 1) {
                        aVar.b(z.ajq());
                        return;
                    }
                    CrashReport.postCatchedException(new Exception("签约自动续费(支付宝)ERROR：" + bVar.errorMsg));
                    aVar.b(z.g(-1L, bVar.errorMsg));
                }
            });
            return;
        }
        if ("wxPay".equals(strOptString2)) {
            a(pVar, true, strOptString, new com.ximalaya.ting.android.routeservice.service.pay.a.InterfaceC0289a() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.l.b.2
                @Override // com.ximalaya.ting.android.routeservice.service.pay.a.InterfaceC0289a
                public void a(com.ximalaya.ting.android.routeservice.service.pay.b bVar) {
                    if (bVar != null && bVar.retCode == 1) {
                        aVar.b(z.ajq());
                        return;
                    }
                    CrashReport.postCatchedException(new Exception("签约自动续费(微信)ERROR：" + bVar.errorMsg));
                    aVar.b(z.g(-1L, bVar.errorMsg));
                }
            });
            return;
        }
        aVar.b(z.g(-1L, "不支持支付type：" + strOptString2));
    }

    public void a(boolean z, String str, com.ximalaya.ting.android.routeservice.service.pay.a.InterfaceC0289a interfaceC0289a) {
        try {
            if (h.ar(BaseApplication.getMyApplicationContext(), "com.eg.android.AlipayGphone")) {
                if (z) {
                    str = URLDecoder.decode(str, "utf-8");
                }
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(CommandMessage.PARAMS)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(CommandMessage.PARAMS);
                    if (jSONObject2 == null || !jSONObject2.has("payInfo")) {
                        return;
                    }
                    Uri uri = Uri.parse("alipays://platformapi/startapp?appId=20000067&url=" + URLEncoder.encode("https://openapi.alipay.com/gateway.do?" + jSONObject2.optString("payInfo"), "UTF-8"));
                    Activity topActivity = BaseApplication.getTopActivity();
                    if (topActivity != null) {
                        topActivity.startActivity(new Intent("android.intent.action.VIEW", uri));
                        com.ximalaya.ting.android.routeservice.service.pay.b bVar = new com.ximalaya.ting.android.routeservice.service.pay.b();
                        bVar.retCode = 1;
                        bVar.errorMsg = "前往第三方签约中";
                        interfaceC0289a.a(bVar);
                        return;
                    }
                    return;
                }
                com.ximalaya.ting.android.routeservice.service.pay.b bVar2 = new com.ximalaya.ting.android.routeservice.service.pay.b();
                bVar2.retCode = -1;
                bVar2.errorMsg = "参数错误";
                interfaceC0289a.a(bVar2);
                return;
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ret", -1);
            jSONObject3.put("msg", "请先安装支付宝app");
            com.ximalaya.ting.android.routeservice.service.pay.b bVar3 = new com.ximalaya.ting.android.routeservice.service.pay.b();
            bVar3.retCode = -1;
            bVar3.errorMsg = jSONObject3.toString();
            interfaceC0289a.a(bVar3);
        } catch (Exception e) {
            com.ximalaya.ting.android.routeservice.service.pay.b bVar4 = new com.ximalaya.ting.android.routeservice.service.pay.b();
            bVar4.retCode = -1;
            bVar4.errorMsg = e.getMessage();
            interfaceC0289a.a(bVar4);
        }
    }

    public void a(final p pVar, boolean z, String str, com.ximalaya.ting.android.routeservice.service.pay.a.InterfaceC0289a interfaceC0289a) {
        try {
            if (!h.ar(BaseApplication.getMyApplicationContext(), "com.tencent.mm")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ret", -1);
                jSONObject.put("msg", "请先安装微信app");
                com.ximalaya.ting.android.routeservice.service.pay.b bVar = new com.ximalaya.ting.android.routeservice.service.pay.b();
                bVar.retCode = -1;
                bVar.errorMsg = jSONObject.toString();
                interfaceC0289a.a(bVar);
                return;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(CommandMessage.PARAMS);
            String strOptString = jSONObjectOptJSONObject.optString("payInfo");
            final String strOptString2 = jSONObjectOptJSONObject.optString("returnUrl");
            if (TextUtils.isEmpty(strOptString2)) {
                strOptString2 = e.aad().aeT();
            }
            IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(BaseApplication.getMyApplicationContext(), "wx0e84b03479970203", true);
            iwxapiCreateWXAPI.registerApp("wx0e84b03479970203");
            OpenWebview.Req req = new OpenWebview.Req();
            req.url = strOptString;
            if (z) {
                com.ximalaya.ting.android.wxcallback.wxsharelogin.c.arR().a(new com.ximalaya.ting.android.wxcallback.wxsharelogin.d("7") { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.l.b.3
                    @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.b
                    public void a(boolean z2, String str2, int i) {
                        if (!"from=weixin_papay".equals(str2) || pVar.getActivityContext() == null) {
                            return;
                        }
                        pVar.getActivityContext().runOnUiThread(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.l.b.3.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (pVar.getActivityContext() instanceof MainActivity) {
                                    ((MainActivity) pVar.getActivityContext()).Mj();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("extra_url", strOptString2);
                                    ((MainActivity) pVar.getActivityContext()).a(NativeHybridFragment.class, bundle);
                                }
                            }
                        });
                    }
                });
            }
            iwxapiCreateWXAPI.openWXApp();
            iwxapiCreateWXAPI.sendReq(req);
            com.ximalaya.ting.android.routeservice.service.pay.b bVar2 = new com.ximalaya.ting.android.routeservice.service.pay.b();
            bVar2.retCode = 1;
            bVar2.errorMsg = "前往第三方签约中";
            interfaceC0289a.a(bVar2);
        } catch (Exception e) {
            com.ximalaya.ting.android.routeservice.service.pay.b bVar3 = new com.ximalaya.ting.android.routeservice.service.pay.b();
            bVar3.retCode = -1;
            bVar3.errorMsg = e.getMessage();
            interfaceC0289a.a(bVar3);
        }
    }
}
