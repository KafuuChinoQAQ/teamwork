package com.alipay.sdk.e;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.app.j;
import com.alipay.sdk.i.n;
import com.alipay.sdk.i.o;
import com.coloros.mcssdk.mode.CommandMessage;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    protected boolean r = true;
    protected boolean s = true;

    protected abstract JSONObject a() throws JSONException;

    protected String b() {
        return "4.9.0";
    }

    protected Map<String, String> b(boolean z, String str) {
        HashMap map = new HashMap();
        map.put("msp-gzip", String.valueOf(z));
        map.put("Operation-Type", "alipay.msp.cashier.dispatch.bytes");
        map.put("content-type", "application/octet-stream");
        map.put("Version", "2.0");
        map.put("AppId", "TAOBAO");
        map.put("Msp-Param", a.a(str));
        map.put("des-mode", "CBC");
        return map;
    }

    protected String c() throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        map.put("device", Build.MODEL);
        map.put("namespace", "com.alipay.mobilecashier");
        map.put("api_name", "com.alipay.mcpay");
        map.put("api_version", b());
        return a(map, new HashMap<>());
    }

    protected static JSONObject a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", str);
        jSONObject2.put("method", str2);
        jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.ACTION, jSONObject2);
        return jSONObject;
    }

    protected String d(String str, JSONObject jSONObject) {
        com.alipay.sdk.g.b bVarUh = com.alipay.sdk.g.b.uh();
        com.alipay.sdk.h.b bVarAg = com.alipay.sdk.h.b.ag(bVarUh.b());
        JSONObject jSONObjectA = com.alipay.sdk.i.c.a(new JSONObject(), jSONObject);
        try {
            jSONObjectA.put("tid", bVarAg.a());
            jSONObjectA.put("user_agent", bVarUh.ui().a(bVarAg));
            jSONObjectA.put("has_alipay", o.d(bVarUh.b(), j.f1143a));
            jSONObjectA.put("has_msp_app", o.a(bVarUh.b()));
            jSONObjectA.put("external_info", str);
            jSONObjectA.put("app_key", "2014052600006128");
            jSONObjectA.put("utdid", bVarUh.e());
            jSONObjectA.put("new_client_key", bVarAg.b());
            jSONObjectA.put("pa", bVarUh.ui().a(bVarUh.b()));
        } catch (Throwable th) {
            com.alipay.sdk.i.d.a(th);
        }
        return jSONObjectA.toString();
    }

    private static boolean a(com.alipay.sdk.d.a.b bVar) {
        return Boolean.valueOf(a(bVar, "msp-gzip")).booleanValue();
    }

    private static String a(com.alipay.sdk.d.a.b bVar, String str) {
        List<String> list;
        if (bVar == null || str == null || bVar.f1155a == null || (list = bVar.f1155a.get(str)) == null) {
            return null;
        }
        return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, list);
    }

    protected String a(HashMap<String, String> map, HashMap<String, String> map2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject2.put(entry.getKey(), entry.getValue());
            }
        }
        if (map2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                jSONObject3.put(entry2.getKey(), entry2.getValue());
            }
            jSONObject2.put(CommandMessage.PARAMS, jSONObject3);
        }
        jSONObject.put("data", jSONObject2);
        return jSONObject.toString();
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data");
            if (!jSONObject.has(CommandMessage.PARAMS)) {
                return false;
            }
            String strOptString = jSONObject.getJSONObject(CommandMessage.PARAMS).optString("public_key", null);
            if (TextUtils.isEmpty(strOptString)) {
                return false;
            }
            com.alipay.sdk.g.b.uh().ui().a(strOptString);
            return true;
        } catch (JSONException e) {
            com.alipay.sdk.i.d.a(e);
            return false;
        }
    }

    public b af(Context context) throws Throwable {
        return w(context, "");
    }

    public b w(Context context, String str) throws Throwable {
        return e(context, str, n.a(context));
    }

    public b e(Context context, String str, String str2) throws Throwable {
        return b(context, str, str2, true);
    }

    protected b b(Context context, String str, String str2, boolean z) throws Throwable {
        com.alipay.sdk.i.d.b("", "PacketTask::request url >" + str2);
        c cVar = new c(this.s);
        d dVarA = cVar.a(new b(c(), d(str, a())), this.r);
        com.alipay.sdk.d.a.b bVarA = com.alipay.sdk.d.a.a(context, new com.alipay.sdk.d.a.C0044a(str2, b(dVarA.a(), str), dVarA.b()));
        if (bVarA == null) {
            throw new RuntimeException("Response is null.");
        }
        b bVarA2 = cVar.a(new d(a(bVarA), bVarA.c));
        return (bVarA2 != null && a(bVarA2.a()) && z) ? b(context, str, str2, false) : bVarA2;
    }
}
