package com.ximalaya.ting.android.host.hybrid.providerSdk.b;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.Gson;
import com.tencent.mm.opensdk.modelbase.BaseReq;
import com.tencent.mm.opensdk.modelbase.BaseResp;
import com.tencent.mm.opensdk.modelbiz.SubscribeMessage;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class o extends com.ximalaya.ting.android.hybridview.e.c {
    public static final String TAG = "WxSubscibeAction";
    private int bQl = 0;

    @Override // com.ximalaya.ting.android.hybridview.e.c
    protected boolean PE() {
        return false;
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar, JSONObject jSONObject, com.ximalaya.ting.android.hybridview.e.d.a aVar, Component component, String str) {
        super.a(pVar, jSONObject, aVar, component, str);
        int iOptInt = jSONObject.optInt("scene", -1);
        if (iOptInt == -1) {
            aVar.b(z.g(-1L, "参数错误"));
            return;
        }
        String strOptString = jSONObject.optString("templateId");
        if (TextUtils.isEmpty(strOptString)) {
            aVar.b(z.g(-1L, "参数错误"));
            return;
        }
        String strOptString2 = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        if (!TextUtils.isEmpty(strOptString2) && !strOptString2.startsWith("http")) {
            aVar.b(z.g(-1L, "参数错误"));
            return;
        }
        String strOptString3 = jSONObject.optString(Message.TITLE);
        if (TextUtils.isEmpty(strOptString3) || strOptString3.length() > 15) {
            aVar.b(z.g(-1L, "参数错误"));
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("content");
        if (jSONObjectOptJSONObject != null) {
            String strOptString4 = jSONObjectOptJSONObject.optString("value");
            String strOptString5 = jSONObjectOptJSONObject.optString("color");
            SubscribeMessage.Req req = new SubscribeMessage.Req();
            req.scene = iOptInt;
            req.templateID = strOptString;
            this.bQl = new Random().nextInt(1000);
            req.reserved = String.valueOf(this.bQl);
            WXAPIFactory.createWXAPI(pVar.getActivityContext(), "wx0e84b03479970203", false).sendReq(req);
            com.ximalaya.ting.android.wxcallback.wxsharelogin.c.arR().a(new AnonymousClass1(aVar, strOptString, strOptString2, iOptInt, strOptString3, strOptString4, strOptString5, pVar));
            return;
        }
        aVar.b(z.g(-1L, "参数错误"));
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.b.o$1, reason: invalid class name */
    class AnonymousClass1 implements com.ximalaya.ting.android.wxcallback.wxsharelogin.b {
        final /* synthetic */ String bKY;
        final /* synthetic */ com.ximalaya.ting.android.hybridview.e.d.a bNi;
        final /* synthetic */ p bNj;
        final /* synthetic */ String bQm;
        final /* synthetic */ int bQn;
        final /* synthetic */ String bQo;
        final /* synthetic */ String bQp;
        final /* synthetic */ String val$url;

        @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.b
        public void a(boolean z, String str, int i) {
        }

        @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.b
        public String getKey() {
            return "18";
        }

        @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.b
        public void onReq(BaseReq baseReq) {
        }

        AnonymousClass1(com.ximalaya.ting.android.hybridview.e.d.a aVar, String str, String str2, int i, String str3, String str4, String str5, p pVar) {
            this.bNi = aVar;
            this.bQm = str;
            this.val$url = str2;
            this.bQn = i;
            this.bKY = str3;
            this.bQo = str4;
            this.bQp = str5;
            this.bNj = pVar;
        }

        @Override // com.ximalaya.ting.android.wxcallback.wxsharelogin.b
        public void onResp(BaseResp baseResp) {
            if (baseResp.errCode == 0) {
                String str = baseResp.openId;
                if ((baseResp instanceof SubscribeMessage.Resp) && "cancel".equals(((SubscribeMessage.Resp) baseResp).action)) {
                    this.bNi.b(z.g(-1L, "用户取消"));
                    return;
                } else {
                    CommonRequestM.getInstanse();
                    CommonRequestM.getPassportNonceRequest(null, new C02181(str));
                    return;
                }
            }
            this.bNi.b(z.g(-1L, baseResp.errStr));
        }

        /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.providerSdk.b.o$1$1, reason: invalid class name and collision with other inner class name */
        class C02181 implements com.ximalaya.ting.android.opensdk.b.c<String> {
            final /* synthetic */ String bQr;

            C02181(String str) {
                this.bQr = str;
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onSuccess(String str) {
                if (TextUtils.isEmpty(str)) {
                    AnonymousClass1.this.bNi.b(z.g(-1L, "接口请求出错"));
                    return;
                }
                try {
                    final HashMap map = new HashMap();
                    map.put("touser", this.bQr);
                    map.put("templateId", AnonymousClass1.this.bQm);
                    if (!TextUtils.isEmpty(AnonymousClass1.this.val$url)) {
                        map.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, AnonymousClass1.this.val$url);
                    }
                    map.put("scene", String.valueOf(AnonymousClass1.this.bQn));
                    map.put(Message.TITLE, AnonymousClass1.this.bKY);
                    map.put("contentValue", AnonymousClass1.this.bQo);
                    map.put("contentColor", AnonymousClass1.this.bQp);
                    map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIg, str);
                    map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, o.k(AnonymousClass1.this.bNj.getActivityContext(), map));
                    map.put("thirdpartyId", "10");
                    AsyncTask.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.b.o.1.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            String json = new Gson().toJson(map, new com.google.gson.c.a<Map<String, String>>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.b.o.1.1.1.1
                            }.getType());
                            CommonRequestM.getInstanse();
                            CommonRequestM.postWeiXinMessage(null, new com.ximalaya.ting.android.opensdk.b.c<String>() { // from class: com.ximalaya.ting.android.host.hybrid.providerSdk.b.o.1.1.1.2
                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                public void onSuccess(String str2) {
                                    try {
                                        JSONObject jSONObject = new JSONObject(str2);
                                        int iOptInt = jSONObject.optInt("ret", -1);
                                        String string = jSONObject.getString("msg");
                                        if (iOptInt == 0) {
                                            JSONObject jSONObject2 = new JSONObject();
                                            jSONObject2.put("openid", C02181.this.bQr);
                                            AnonymousClass1.this.bNi.b(z.bp(jSONObject2));
                                        } else {
                                            AnonymousClass1.this.bNi.b(z.g(-1L, string));
                                        }
                                    } catch (JSONException e) {
                                        e.printStackTrace();
                                    }
                                }

                                @Override // com.ximalaya.ting.android.opensdk.b.c
                                public void onError(int i, String str2) {
                                    Log.d(o.TAG, str2);
                                    AnonymousClass1.this.bNi.b(z.g(-1L, str2));
                                }
                            }, json);
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // com.ximalaya.ting.android.opensdk.b.c
            public void onError(int i, String str) {
                Log.d(o.TAG, str);
                AnonymousClass1.this.bNi.b(z.g(-1L, str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k(Context context, Map<String, String> map) {
        return EncryptUtil.bH(context).createLoginParamSign(MainApplication.getMyApplicationContext(), 1 != com.ximalaya.ting.android.opensdk.a.a.environmentId, map);
    }
}
