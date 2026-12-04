package com.ximalaya.ting.android.host.f;

import android.content.Context;
import android.text.TextUtils;
import com.e.a.a.a.a.c;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.host.util.b.e;
import com.ximalaya.ting.android.routeservice.service.f.b;
import com.ximalaya.ting.android.xmutil.d;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a extends com.e.a.a.a.b.a {
    public a(Context context, String str) {
        super(context, str);
    }

    @Override // com.e.a.a.a.b.a
    protected void a(String str, final com.e.a.a.a.b.a.InterfaceC0107a interfaceC0107a) {
        if (TextUtils.isEmpty(getUrl())) {
            d.e("MyStatisticsService", "upload url is empty!!!");
            if (interfaceC0107a != null) {
                interfaceC0107a.cL(-1, -1);
                return;
            }
            return;
        }
        b bVar = (b) com.ximalaya.ting.android.routeservice.a.arl().x(b.class);
        if (bVar != null) {
            bVar.a(e.aad().abZ(), str, new com.ximalaya.ting.android.routeservice.service.f.a<String>() { // from class: com.ximalaya.ting.android.host.f.a.1
                @Override // com.ximalaya.ting.android.routeservice.service.f.a
                public void onSuccess(String str2) {
                    d.i("statistics", "success: " + str2);
                    com.e.a.a.a.b.a.InterfaceC0107a interfaceC0107a2 = interfaceC0107a;
                    if (interfaceC0107a2 != null) {
                        interfaceC0107a2.cL(200, 0);
                    }
                }

                @Override // com.ximalaya.ting.android.routeservice.service.f.a
                public void onError(int i, String str2) {
                    d.i("statistics", "error: " + str2);
                    com.e.a.a.a.b.a.InterfaceC0107a interfaceC0107a2 = interfaceC0107a;
                    if (interfaceC0107a2 != null) {
                        interfaceC0107a2.cL(-1, -1);
                    }
                }
            });
        }
    }

    public void k(String str, Map<String, Object> map) {
        com.e.a.a.a.a.a aVar = new com.e.a.a.a.a.a();
        aVar.action = str;
        a(aVar, map);
        c cVar = new c();
        cVar.dGg = aVar;
        cVar.ts = System.currentTimeMillis();
        cVar.type = "H5ACTION";
        push(cVar);
    }

    public void E(Map<String, Object> map) {
        com.e.a.a.a.a.a aVar = new com.e.a.a.a.a.a();
        a(aVar, map);
        c cVar = new c();
        cVar.dGg = aVar;
        cVar.ts = System.currentTimeMillis();
        cVar.type = "JSSDKACTION";
        com.ximalaya.ting.android.host.hybrid.providerSdk.c.Qp().a(cVar);
    }

    private void a(com.e.a.a.a.a.a aVar, Map<String, Object> map) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                aVar.dGc = Long.valueOf(System.currentTimeMillis());
                if (map.containsKey("compid")) {
                    aVar.dFP = (String) map.remove("compid");
                }
                if (map.containsKey("pageid")) {
                    aVar.dFR = (String) map.remove("pageid");
                }
                if (map.containsKey("note")) {
                    aVar.dFO = map.remove("note") + "";
                }
                if (map.containsKey("runloop")) {
                    aVar.dFN = (Long) map.remove("runloop");
                }
                if (map.containsKey(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY)) {
                    aVar.category = map.remove(com.ximalaya.ting.android.host.xdcs.a.b.CATEGORY) + "";
                }
                if (map.containsKey("jsv")) {
                    aVar.dFV = map.remove("jsv") + "";
                }
                if (map.containsKey("compv")) {
                    aVar.dFQ = map.remove("compv") + "";
                }
                if (map.containsKey("directload")) {
                    aVar.dFU = (Boolean) map.remove("directload");
                }
                if (map.containsKey("type")) {
                    aVar.type = map.remove("type") + "";
                }
                if (map.containsKey("redirect")) {
                    aVar.dFT = (Integer) map.remove("redirect");
                }
                if (map.containsKey("scheme")) {
                    aVar.scheme = (String) map.remove("scheme");
                }
                if (map.containsKey("function")) {
                    aVar.function = (String) map.remove("function");
                }
                if (map.containsKey("size")) {
                    aVar.dFW = (Long) map.remove("size");
                }
                if (map.containsKey("downsuc")) {
                    aVar.dFX = (Boolean) map.remove("downsuc");
                }
                if (map.containsKey("verifysuc")) {
                    aVar.dFY = (Boolean) map.remove("verifysuc");
                }
                if (map.containsKey("assemblesuc")) {
                    aVar.dFZ = (Boolean) map.remove("assemblesuc");
                }
                if (map.containsKey("suc")) {
                    aVar.dFS = (Boolean) map.remove("suc");
                }
                if (map.containsKey(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME)) {
                    aVar.filename = map.remove(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME) + "";
                }
                if (map.containsKey("compurl")) {
                    aVar.dGa = map.remove("compurl") + "";
                }
                if (map.containsKey("uploadtime")) {
                    aVar.dGd = (Long) map.remove("uploadtime");
                }
                if (map.containsKey(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)) {
                    aVar.url = (String) map.remove(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
                }
                if (map.containsKey("code")) {
                    aVar.dGb = (Integer) map.remove("code");
                }
                if (map.containsKey("status")) {
                    aVar.status = (String) map.remove("status");
                }
                if (map.containsKey("apptype")) {
                    aVar.dGe = (String) map.remove("apptype");
                }
                if (map.containsKey("appid")) {
                    aVar.appid = (String) map.remove("appid");
                }
            } catch (Throwable th) {
                d.e("statistic", "convert data type error: " + th.getMessage());
            }
        }
    }
}
