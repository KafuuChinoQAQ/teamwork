package com.bytedance.sdk.openadsdk.c;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.r;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.t;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public static void a(com.bytedance.sdk.openadsdk.core.e.k kVar) {
    }

    public static void a(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, Map<String, Object> map) {
        Context contextA = context == null ? com.bytedance.sdk.openadsdk.core.n.a() : context;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("device", com.bytedance.sdk.openadsdk.utils.i.d(contextA).toString());
            jSONObject2.put("is_cache", kVar.S() ? 1 : 0);
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("ad_extra_data", jSONObject2.toString());
            jSONObject.putOpt("log_extra", kVar.M());
            double dCurrentTimeMillis = System.currentTimeMillis() / 1000;
            double dG = ah.g(kVar.M());
            Double.isNaN(dCurrentTimeMillis);
            float fFloatValue = Double.valueOf(dCurrentTimeMillis - dG).floatValue();
            if (fFloatValue <= 0.0f) {
                fFloatValue = 0.0f;
            }
            jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.core.n.c().a(a.a(contextA, str, com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW, kVar.J(), jSONObject));
        String strA = com.bytedance.sdk.openadsdk.core.i.a(com.bytedance.sdk.openadsdk.core.n.a());
        if (!TextUtils.isEmpty(strA)) {
            com.bytedance.sdk.openadsdk.core.n.g().a(strA, kVar.E(), true);
        }
        if (t.c()) {
            t.c("AdEvent", "show " + kVar.J());
        }
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.i.a(context))) {
            return;
        }
        r.b(com.bytedance.sdk.openadsdk.core.i.a(context)).c("AdShow");
    }

    public static void a(com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("device", com.bytedance.sdk.openadsdk.utils.i.d(com.bytedance.sdk.openadsdk.core.n.a()).toString());
            if (str2.equals("download_creative_duration")) {
                jSONObject2.put("download_creative_duration", j);
            } else if (str2.equals("load_ad_duration")) {
                jSONObject2.put("load_ad_duration", j);
            }
            jSONObject.put("ad_extra_data", jSONObject2.toString());
            jSONObject.putOpt("log_extra", kVar.M());
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.core.n.c().a(a.a(com.bytedance.sdk.openadsdk.core.n.a(), str, str2, kVar.J(), jSONObject));
    }

    public static void a(com.bytedance.sdk.openadsdk.core.e.k kVar, String str, Map<String, Object> map) {
        Context contextA = com.bytedance.sdk.openadsdk.core.n.a();
        JSONObject jSONObject = new JSONObject();
        if (map != null && map.size() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("device", com.bytedance.sdk.openadsdk.utils.i.d(contextA).toString());
                Object objRemove = map.remove("total_time");
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                if (objRemove instanceof Long) {
                    jSONObject.put("duration", objRemove);
                } else {
                    jSONObject.put("duration", 0);
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
            c(contextA, kVar, str, "load_ad_duration", jSONObject);
            return;
        }
        c(contextA, kVar, str, "load_ad_duration");
    }

    public static void a(Context context, String str, com.bytedance.sdk.openadsdk.core.e.k kVar, com.bytedance.sdk.openadsdk.core.e.e eVar, String str2, boolean z, Map<String, Object> map) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.n.a();
        }
        JSONObject jSONObject = new JSONObject();
        if (eVar != null) {
            try {
                JSONObject jSONObjectA = eVar.a();
                jSONObjectA.put("device", com.bytedance.sdk.openadsdk.utils.i.d(context).toString());
                jSONObjectA.put("is_valid", z);
                if (map != null) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        jSONObjectA.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("ad_extra_data", jSONObjectA.toString());
            } catch (JSONException unused) {
            }
        }
        jSONObject.putOpt("log_extra", kVar.M());
        double dCurrentTimeMillis = System.currentTimeMillis() / 1000;
        double dG = ah.g(kVar.M());
        Double.isNaN(dCurrentTimeMillis);
        float fFloatValue = Double.valueOf(dCurrentTimeMillis - dG).floatValue();
        if (fFloatValue <= 0.0f) {
            fFloatValue = 0.0f;
        }
        jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
        com.bytedance.sdk.openadsdk.core.n.c().a(a.a(context, str2, str, kVar.J(), jSONObject));
        String strA = com.bytedance.sdk.openadsdk.core.i.a(com.bytedance.sdk.openadsdk.core.n.a());
        if (!TextUtils.isEmpty(strA) && com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK.equals(str)) {
            com.bytedance.sdk.openadsdk.core.n.g().a(strA, kVar.F(), true);
        }
        if (t.c()) {
            t.c("AdEvent", str + " " + kVar.J());
        }
    }

    public static void b(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, Map<String, Object> map) {
        if (context == null) {
            context = com.bytedance.sdk.openadsdk.core.n.a();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("log_extra", kVar.M());
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.core.n.c().a(a.a(context, str, "render_h5_detect", kVar.J(), jSONObject));
    }

    public static void a(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ad_extra_data", jSONObject.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            c(context, kVar, str, str2, jSONObject2);
            return;
        }
        c(context, kVar, str, str2);
    }

    public static void a(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && map.size() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
            c(context, kVar, str, str2, jSONObject);
            return;
        }
        c(context, kVar, str, str2);
    }

    public static void a(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar) {
        c(context, kVar, "install_warn", "install_again");
    }

    public static void c(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && map.size() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
            c(context, kVar, "install_warn", str, jSONObject);
            return;
        }
        c(context, kVar, "install_warn", str);
    }

    public static void b(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && map.size() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
            c(context, kVar, str, str2, jSONObject);
            return;
        }
        c(context, kVar, str, str2);
    }

    public static void c(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && map.size() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
            c(context, kVar, str, str2, jSONObject);
            return;
        }
        c(context, kVar, str, str2);
    }

    public static void a(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, int i, String str3, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("fail_status", i);
            jSONObject.put("fail_msg", str3);
            if (map != null) {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void d(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
            c(context, kVar, str, str2, jSONObject);
            return;
        }
        c(context, kVar, str, str2);
    }

    public static void a(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, int i, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ext_value", i);
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void e(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
            c(context, kVar, str, str2, jSONObject);
            return;
        }
        c(context, kVar, str, str2);
    }

    public static void f(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
            c(context, kVar, str, str2, jSONObject);
            return;
        }
        c(context, kVar, str, str2);
    }

    public static void g(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
            c(context, kVar, str, str2, jSONObject);
            return;
        }
        c(context, kVar, str, str2);
    }

    public static void h(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("ad_extra_data", jSONObject2.toString());
            } catch (Exception unused) {
            }
            c(context, kVar, str, str2, jSONObject);
            return;
        }
        c(context, kVar, str, str2);
    }

    public static void i(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("refer", "auto_control");
            if (map != null && map.size() > 0) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void a(com.bytedance.sdk.openadsdk.core.e.k kVar, List<FilterWord> list) {
        com.bytedance.sdk.openadsdk.dislike.a.a().a(kVar, list);
        if (t.c()) {
            t.c("AdEvent", "tt_dislike_icon " + kVar.J());
        }
    }

    public static void a(Context context, long j, com.bytedance.sdk.openadsdk.core.e.k kVar) {
        if (context == null || kVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("skip_duration", j);
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        c(context, kVar, "splash_ad", "skip", jSONObject);
    }

    public static void a(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str) {
        c(context, kVar, str, "click_close");
    }

    public static void j(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                t.b(th.toString());
            }
        }
        jSONObject2.put("ad_extra_data", jSONObject.toString());
        c(context, kVar, str, str2, jSONObject2);
    }

    public static void k(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                t.b(th.toString());
            }
        }
        jSONObject2.put("ad_extra_data", jSONObject.toString());
        c(context, kVar, str, str2, jSONObject2);
    }

    public static void l(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        m(context, kVar, str, str2, map);
    }

    public static void m(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Throwable th) {
                t.b(th.toString());
            }
        }
        jSONObject2.put("ad_extra_data", jSONObject.toString());
        c(context, kVar, str, str2, jSONObject2);
    }

    public static void a(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, long j, int i, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("duration", j);
            jSONObject.put("percent", i);
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void n(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        jSONObject.put("ad_extra_data", jSONObject2.toString());
        c(context, kVar, str, str2, jSONObject);
    }

    public static void o(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        jSONObject.put("ad_extra_data", jSONObject2.toString());
        c(context, kVar, str, str2, jSONObject);
    }

    public static void a(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2) {
        c(context, kVar, str, str2);
    }

    public static void b(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2) {
        c(context, kVar, str, str2);
    }

    public static void p(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Exception unused) {
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void q(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("refer", str2);
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (Throwable unused) {
        }
        c(context, kVar, str, "click_open", jSONObject);
    }

    private static void c(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("log_extra", kVar.M());
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.core.n.c().a(a.a(context, str, str2, kVar.J(), jSONObject));
        if (t.c()) {
            t.c("AdEvent", "tag: " + str + "label: " + str2 + " " + kVar.J());
        }
    }

    private static void c(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, JSONObject jSONObject) {
        if (kVar == null) {
            return;
        }
        if (jSONObject != null) {
            try {
                jSONObject.putOpt("log_extra", kVar.M());
            } catch (JSONException unused) {
            }
        }
        com.bytedance.sdk.openadsdk.core.n.c().a(a.a(context, str, str2, kVar.J(), jSONObject));
        if (t.c()) {
            t.c("AdEvent", "tag: " + str + "label: " + str2 + " " + kVar.J());
        }
    }

    public static void a(Context context, String str, long j) {
        com.bytedance.sdk.openadsdk.core.c.c.a(context, str, j);
    }

    public static void a(String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                String strOptString = jSONObject.optString("ad_extra_data", null);
                if (strOptString != null) {
                    jSONObject2 = new JSONObject(strOptString);
                }
                jSONObject2.put("device", com.bytedance.sdk.openadsdk.utils.i.d(com.bytedance.sdk.openadsdk.core.n.a()).toString());
                jSONObject.put("ad_extra_data", jSONObject2.toString());
                jSONObject.put("tag", str2);
                if (com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_CLICK.equals(str3)) {
                    String strOptString2 = jSONObject.optString("log_extra");
                    double dCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    double dG = ah.g(strOptString2);
                    Double.isNaN(dCurrentTimeMillis);
                    float fFloatValue = Double.valueOf(dCurrentTimeMillis - dG).floatValue();
                    if (fFloatValue <= 0.0f) {
                        fFloatValue = 0.0f;
                    }
                    jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                }
            } catch (JSONException unused) {
            }
        }
        com.bytedance.sdk.openadsdk.core.n.c().a(a.a(str, str2, str3, j, j2, jSONObject));
        if (t.c()) {
            t.c("AdEvent", "sendJsAdEvent");
        }
    }

    public static void b(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        c(context, kVar, str, str2, jSONObject);
    }

    public static void r(Context context, com.bytedance.sdk.openadsdk.core.e.k kVar, String str, String str2, Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("ad_extra_data", jSONObject2.toString());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        c(context, kVar, str, str2, jSONObject);
    }
}
