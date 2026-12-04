package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.e.f;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static Map<String, String> a(Context context) {
        com.alipay.b.a.a.d.b bVarUn = com.alipay.b.a.a.d.b.un();
        HashMap map = new HashMap();
        f fVarA = com.alipay.apmobilesecuritysdk.e.e.a(context);
        String strA = bVarUn.a(context);
        String strB = bVarUn.b(context);
        String strAk = bVarUn.ak(context);
        String strS = bVarUn.s(context);
        String strR = bVarUn.r(context);
        if (fVarA != null) {
            if (com.alipay.b.a.a.a.a.a(strA)) {
                strA = fVarA.a();
            }
            if (com.alipay.b.a.a.a.a.a(strB)) {
                strB = fVarA.b();
            }
            if (com.alipay.b.a.a.a.a.a(strAk)) {
                strAk = fVarA.c();
            }
            if (com.alipay.b.a.a.a.a.a(strS)) {
                strS = fVarA.d();
            }
            if (com.alipay.b.a.a.a.a.a(strR)) {
                strR = fVarA.e();
            }
        }
        f fVar = new f(strA, strB, strAk, strS, strR);
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("imei", fVar.a());
                jSONObject.put("imsi", fVar.b());
                jSONObject.put("mac", fVar.c());
                jSONObject.put(com.umeng.commonsdk.proguard.e.X, fVar.d());
                jSONObject.put("gsi", fVar.e());
                String string = jSONObject.toString();
                com.alipay.apmobilesecuritysdk.f.a.a("device_feature_file_name", "device_feature_file_key", string);
                com.alipay.apmobilesecuritysdk.f.a.a(context, "device_feature_prefs_name", "device_feature_prefs_key", string);
            } catch (Exception e) {
                com.alipay.apmobilesecuritysdk.c.a.a(e);
            }
        }
        map.put("AD1", strA);
        map.put("AD2", strB);
        map.put("AD3", bVarUn.j(context));
        map.put("AD5", bVarUn.l(context));
        map.put("AD6", bVarUn.n(context));
        map.put("AD7", bVarUn.o(context));
        map.put("AD8", strAk);
        map.put("AD9", bVarUn.al(context));
        map.put("AD10", strR);
        map.put("AD11", bVarUn.d());
        map.put("AD12", bVarUn.f());
        map.put("AD13", bVarUn.g());
        map.put("AD14", bVarUn.i());
        map.put("AD15", bVarUn.j());
        map.put("AD16", bVarUn.k());
        map.put("AD17", "");
        map.put("AD18", strS);
        map.put("AD19", bVarUn.t(context));
        map.put("AD20", bVarUn.n());
        map.put("AD22", "");
        map.put("AD23", bVarUn.p());
        map.put("AD24", com.alipay.b.a.a.a.a.g(bVarUn.k(context)));
        map.put("AD26", bVarUn.g(context));
        map.put("AD27", bVarUn.w());
        map.put("AD28", bVarUn.y());
        map.put("AD29", bVarUn.A());
        map.put("AD30", bVarUn.x());
        map.put("AD31", bVarUn.z());
        map.put("AD32", bVarUn.u());
        map.put("AD33", bVarUn.up());
        map.put("AD34", bVarUn.ap(context));
        map.put("AD35", bVarUn.aq(context));
        map.put("AD36", bVarUn.an(context));
        map.put("AD37", bVarUn.s());
        map.put("AD38", bVarUn.q());
        map.put("AD39", bVarUn.c(context));
        map.put("AD40", bVarUn.d(context));
        map.put("AD41", bVarUn.b());
        map.put("AD42", bVarUn.c());
        map.put("AL3", bVarUn.am(context));
        return map;
    }
}
