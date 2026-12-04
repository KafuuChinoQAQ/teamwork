package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.ac;
import com.bytedance.sdk.openadsdk.utils.ah;
import com.bytedance.sdk.openadsdk.utils.ai;
import com.coloros.mcssdk.mode.Message;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import com.vivo.push.util.VivoPushException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class p implements o<com.bytedance.sdk.openadsdk.c.a> {
    private static boolean g = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1802a;
    private long e;
    private int f;
    private final ExecutorService c = Executors.newFixedThreadPool(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f1803b = g();
    private final String d = j();

    private int a(int i) {
        return VivoPushException.REASON_CODE_ACCESS;
    }

    private static String b(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i != 480) {
            return i != 640 ? "mdpi" : "xxxhdpi";
        }
        return "xxhdpi";
    }

    p(Context context) {
        this.f1802a = context;
    }

    private JSONObject a(AdSlot adSlot, com.bytedance.sdk.openadsdk.core.e.l lVar, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            String strB = (lVar == null || TextUtils.isEmpty(lVar.f1676a)) ? ah.b() : lVar.f1676a;
            if (i == 7) {
                if (lVar != null && lVar.f1677b > 0) {
                    jSONObject2.put("req_type", lVar.f1677b);
                }
            } else if (i == 8 && lVar != null && lVar.c > 0) {
                jSONObject2.put("req_type", lVar.c);
            }
            try {
                String strF = n.h().f();
                String strG = n.h().g();
                if (!TextUtils.isEmpty(strF) && !TextUtils.isEmpty(strG)) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(com.ximalaya.ting.android.hybridview.e.a.cHK, strF);
                    jSONObject3.put("param", strG);
                    jSONObject2.put("abtest", jSONObject3);
                }
            } catch (Throwable unused) {
            }
            jSONObject2.put("request_id", strB);
            jSONObject2.put("ad_sdk_version", "2.8.0.2");
            jSONObject2.put("source_type", "app");
            jSONObject2.put("app", b());
            JSONObject jSONObjectD = com.bytedance.sdk.openadsdk.utils.i.d(this.f1802a);
            if (jSONObjectD != null) {
                if (!n.h().D() && !com.bytedance.sdk.openadsdk.downloadnew.a.d.b()) {
                    jSONObjectD.remove("free_space");
                }
                jSONObjectD.put("orientation", adSlot.getOrientation());
            }
            jSONObject2.put("device", jSONObjectD);
            jSONObject2.put(com.ximalaya.ting.android.host.xdcs.a.b.USER, d());
            jSONObject2.put("ua", q.f1816a);
            jSONObject2.put("ip", e());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(a(adSlot, i, lVar));
            jSONObject2.put("adslots", jSONArray);
            a(jSONObject2, lVar);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject2.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (adSlot.getCodeId() != null && strB != null) {
                strConcat = String.valueOf(jCurrentTimeMillis).concat(adSlot.getCodeId()).concat(strB);
            }
            jSONObject2.put("req_sign", com.bytedance.sdk.openadsdk.utils.j.a(strConcat));
            String strK = k();
            String strA = com.bytedance.sdk.openadsdk.core.a.a(jSONObject2.toString(), d(strK));
            String str = 2 + strK + strA;
            if (b(strA)) {
                jSONObject.put(Message.MESSAGE, str);
                jSONObject.put("cypher", 2);
            } else {
                jSONObject.put(Message.MESSAGE, jSONObject2.toString());
                jSONObject.put("cypher", 0);
            }
            jSONObject.put("ad_sdk_version", "2.8.0.2");
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    private void a(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.e.l lVar) {
        if (lVar == null || lVar.d == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", lVar.d);
        } catch (Exception unused) {
        }
    }

    private boolean a(String str) {
        if (com.bytedance.sdk.openadsdk.core.c.b.a()) {
            return true;
        }
        if (!com.bytedance.sdk.openadsdk.core.c.b.a(str)) {
            return false;
        }
        String strB = com.bytedance.sdk.openadsdk.core.c.b.b();
        if (!TextUtils.isEmpty(strB)) {
            com.bytedance.sdk.openadsdk.c.d.a(this.f1802a, strB, System.currentTimeMillis());
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.e.l lVar, final int i, final o.b bVar) {
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            if (bVar != null) {
                bVar.a(1000, "广告请求开关已关闭,请联系穿山甲管理员");
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.core.i.i.a((com.bytedance.sdk.openadsdk.core.i.e) null).c();
        com.bytedance.sdk.openadsdk.core.i.f.a().b();
        com.bytedance.sdk.openadsdk.core.i.b.a().b();
        if (bVar == null) {
            return;
        }
        if (a(adSlot.getCodeId())) {
            bVar.a(-8, g.a(-8));
            return;
        }
        final JSONObject jSONObjectA = a(adSlot, lVar, i);
        if (jSONObjectA == null) {
            bVar.a(-9, g.a(-9));
        } else {
            new com.bytedance.sdk.a.b.f(1, "https://is.snssdk.com/api/ad/union/sdk/get_ads/", jSONObjectA, new com.bytedance.sdk.a.d.p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.p.1
                @Override // com.bytedance.sdk.a.d.p.a
                public void a(com.bytedance.sdk.a.d.p<JSONObject> pVar) {
                    long jLongValue;
                    boolean z;
                    try {
                        jLongValue = ((Long) pVar.a("extra_time_start")).longValue();
                        z = true;
                    } catch (Throwable unused) {
                        jLongValue = 0;
                        z = false;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObjectE = p.this.e(pVar.f1294a);
                    if (jSONObjectE == null) {
                        p.this.a(bVar);
                        p.this.a(pVar.e, adSlot.getCodeId(), i, null, -1, "mate parse_fail");
                        return;
                    }
                    try {
                        a aVarA = a.a(jSONObjectE, adSlot);
                        i.a(p.this.f1802a, aVarA.i);
                        if (aVarA.d != 20000) {
                            bVar.a(aVarA.d, aVarA.e);
                            p.this.a(pVar.e, adSlot.getCodeId(), i, aVarA, aVarA.d, String.valueOf(aVarA.f));
                            return;
                        }
                        if (aVarA.h == null) {
                            p.this.a(bVar);
                            p.this.a(pVar.e, adSlot.getCodeId(), i, aVarA, -1, "parse_fail");
                            return;
                        }
                        aVarA.h.c(jSONObjectE.toString());
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        bVar.a(aVarA.h);
                        if (!z || aVarA.h.c() == null || aVarA.h.c().isEmpty()) {
                            return;
                        }
                        com.bytedance.sdk.openadsdk.core.e.k kVar = aVarA.h.c().get(0);
                        String strB = ah.b(i);
                        HashMap map = new HashMap();
                        if (lVar != null && lVar.f > 0) {
                            map.put("client_start_time", Long.valueOf(jLongValue - lVar.f));
                            map.put("load_ts", Long.valueOf(lVar.f));
                            map.put("total_time", Long.valueOf(jCurrentTimeMillis2 - lVar.f));
                        }
                        map.put("request_ts", Long.valueOf(jLongValue));
                        map.put("s_revice_ts", Long.valueOf(aVarA.f1811b));
                        map.put("s_send_ts", Long.valueOf(aVarA.c));
                        map.put("c_revice_ts", Long.valueOf(jCurrentTimeMillis));
                        map.put("c_end_ts", Long.valueOf(jCurrentTimeMillis2));
                        map.put("network_time", Long.valueOf(pVar.f));
                        map.put("go_time", Long.valueOf(aVarA.f1811b - jLongValue));
                        map.put("sever_time", Integer.valueOf(aVarA.f1810a));
                        map.put("back_time", Long.valueOf(jCurrentTimeMillis - aVarA.c));
                        map.put("client_end_time", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis));
                        com.bytedance.sdk.openadsdk.c.d.a(kVar, strB, map);
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.utils.t.c("NetApiImpl", "get ad error: ", th);
                        p.this.a(bVar);
                        p.this.a(pVar.e, adSlot.getCodeId(), i, null, -1, "parse_fail");
                    }
                }

                @Override // com.bytedance.sdk.a.d.p.a
                public void b(com.bytedance.sdk.a.d.p<JSONObject> pVar) {
                    int i2;
                    com.bytedance.sdk.a.f.a aVar = pVar.aFR;
                    if (aVar instanceof com.bytedance.sdk.a.f.f) {
                        p.this.a(bVar);
                        p.this.a(pVar.e, adSlot.getCodeId(), i, null, -1, g.a(-1));
                        return;
                    }
                    String strA = g.a(-2);
                    if (aVar == null || pVar == null) {
                        i2 = -2;
                    } else {
                        int i3 = (int) pVar.h;
                        strA = aVar.getMessage();
                        i2 = i3;
                    }
                    bVar.a(i2, strA);
                    p.this.a(pVar.e, adSlot.getCodeId(), i, null, i2, aVar instanceof com.bytedance.sdk.a.f.h ? "SocketTimeout" : strA);
                }
            }) { // from class: com.bytedance.sdk.openadsdk.core.p.2
                @Override // com.bytedance.sdk.a.d.c
                public Map<String, String> getHeaders() throws com.bytedance.sdk.a.f.b {
                    HashMap map = new HashMap();
                    map.put("ss-sign", r.b(i.a(p.this.f1802a)).d(jSONObjectA.toString()));
                    return map;
                }
            }.setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().fh(a(i)).fi(0)).setUserAgent(q.f1816a).setShouldCache(false).addExtra("extra_time_start", Long.valueOf(System.currentTimeMillis())).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1802a).e());
        }
    }

    private boolean b(String str) {
        return !TextUtils.isEmpty(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j, String str, int i, a aVar, int i2, String str2) {
        if (com.bytedance.sdk.openadsdk.core.i.j.a()) {
            if (TextUtils.isEmpty(str2)) {
                str2 = g.a(i2);
            }
            com.bytedance.sdk.openadsdk.f.a.c cVarG = new com.bytedance.sdk.openadsdk.f.a.c().a(i).b(i2).g(str2);
            com.bytedance.sdk.openadsdk.core.e.k kVar = null;
            String strM = "";
            String string = "";
            if (aVar != null) {
                try {
                    if (aVar.h != null && aVar.h.c() != null && aVar.h.c().size() > 0) {
                        kVar = aVar.h.c().get(0);
                        strM = kVar.M();
                        if (!TextUtils.isEmpty(strM)) {
                            try {
                                string = new JSONObject(strM).getString("req_id");
                            } catch (Throwable unused) {
                            }
                        }
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.utils.t.c("NetApiImpl", "uploadAdTypeTimeOutEvent throws exception ", th);
                }
            }
            if (TextUtils.isEmpty(string) && aVar != null && aVar.h != null) {
                string = aVar.h.a();
            }
            cVarG.f(string).d(kVar != null ? kVar.J() : "").h(strM).c(str).a(j).b(aVar != null ? aVar.f1810a : 0L);
            com.bytedance.sdk.openadsdk.f.a.a().e(cVarG);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.core.o
    public com.bytedance.sdk.openadsdk.c.h a(List<com.bytedance.sdk.openadsdk.c.a> list) {
        com.bytedance.sdk.a.d.p pVar = null;
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        boolean z = false;
        try {
            a(list.get(0));
            jSONObject.put("header", f());
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.c.a> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().f1432b);
            }
            jSONObject.put(com.ximalaya.ting.android.host.xdcs.a.b.APP_NAME_EVENT, jSONArray);
            jSONObject.put("_gen_time", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String strA = com.bytedance.sdk.openadsdk.core.a.a(jSONObject.toString(), com.bytedance.sdk.openadsdk.core.b.b());
        String string = !b(strA) ? jSONObject.toString() : strA;
        com.bytedance.sdk.openadsdk.utils.t.b("adevent", "adevent is :" + jSONObject.toString());
        final Map<String, String> mapC = c(string);
        com.bytedance.sdk.a.b.i iVarUU = com.bytedance.sdk.a.b.i.uU();
        new com.bytedance.sdk.a.b.f(1, "https://extlog.snssdk.com/service/2/app_log/", string, iVarUU) { // from class: com.bytedance.sdk.openadsdk.core.p.3
            @Override // com.bytedance.sdk.a.d.c
            public Map<String, String> getHeaders() throws com.bytedance.sdk.a.f.b {
                return mapC;
            }
        }.setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().fh(VivoPushException.REASON_CODE_ACCESS)).setUserAgent(q.f1816a).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1802a).d());
        try {
            pVar = iVarUU.get();
        } catch (Throwable unused2) {
        }
        boolean z2 = pVar != null && b((JSONObject) pVar.f1294a);
        String message = "error unknown";
        int i = pVar != null ? (int) pVar.h : 0;
        if (!z2 && i == 200) {
            message = "server say not success";
            z = true;
        } else if (pVar != null && pVar.aFR != null) {
            message = pVar.aFR.getMessage();
        }
        return new com.bytedance.sdk.openadsdk.c.h(z2, i, message, z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(com.bytedance.sdk.openadsdk.core.e.k kVar, List<FilterWord> list) {
        JSONObject jSONObjectB;
        if (com.bytedance.sdk.openadsdk.core.i.j.a() && (jSONObjectB = b(kVar, list)) != null) {
            new com.bytedance.sdk.a.b.h(1, "https://is.snssdk.com/api/ad/union/dislike_event/", ah.a(jSONObjectB), null).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().fh(VivoPushException.REASON_CODE_ACCESS)).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1802a).d());
        }
    }

    private JSONObject b(com.bytedance.sdk.openadsdk.core.e.k kVar, List<FilterWord> list) {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.sdk.openadsdk.utils.c cVarA = com.bytedance.sdk.openadsdk.utils.d.a(this.f1802a);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(com.ximalaya.ting.android.hybridview.e.a.ACTION, "dislike");
            jSONObject2.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", "2.8.0.2");
            if (cVarA != null) {
                jSONObject2.put("latitude", cVarA.f2310a);
                jSONObject2.put("longitude", cVarA.f2311b);
            }
            jSONObject2.put("extra", kVar.M());
            jSONObject2.put("filter_words", b(list));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONArray b(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().getId());
        }
        return jSONArray;
    }

    private Map<String, String> c(String str) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        if (b(str)) {
            map.put("Content-Encoding", "union_sdk_encode");
        }
        return map;
    }

    private boolean b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString(Message.MESSAGE).equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(o.b bVar) {
        bVar.a(-1, g.a(-1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(o.c cVar) {
        cVar.a(-1, g.a(-1));
    }

    private JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", h.b().d());
            jSONObject.put("name", h.b().e());
            c(jSONObject);
            d(jSONObject);
            jSONObject.put("is_paid_app", h.b().f());
            jSONObject.put("apk_sign", r.b(i.a(this.f1802a)).a());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private String c() {
        return com.bytedance.sdk.openadsdk.utils.i.a();
    }

    private JSONObject d() {
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject, "keywords", h.b().g());
            JSONArray jSONArrayA = com.bytedance.sdk.openadsdk.utils.p.a(this.f1802a, this.c);
            if (jSONArrayA != null) {
                jSONObject.put("app_list", jSONArrayA);
            }
            a(jSONObject, "data", h.b().h());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private void c(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", ah.d());
            jSONObject.put("version_code", ah.e());
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.cHK, ah.f());
        } catch (Exception unused) {
        }
    }

    private void d(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.utils.c cVarA = com.bytedance.sdk.openadsdk.utils.d.a(this.f1802a);
        if (cVarA != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("latitude", cVarA.f2310a);
                jSONObject2.put("longitude", cVarA.f2311b);
                jSONObject.put("geo", jSONObject2);
            } catch (Exception unused) {
            }
        }
    }

    private String e() {
        return com.bytedance.sdk.openadsdk.utils.i.a(true);
    }

    private JSONObject a(AdSlot adSlot, int i, com.bytedance.sdk.openadsdk.core.e.l lVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", adSlot.getCodeId());
            jSONObject.put("adtype", i);
            int adCount = 1;
            if (lVar != null) {
                jSONObject.put("render_method", lVar.e);
            } else {
                jSONObject.put("render_method", 1);
            }
            jSONObject.put("ptpl_ids", n.h().h(adSlot.getCodeId()));
            jSONObject.put("pos", AdSlot.getPosition(i));
            a(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (adSlot.getNativeAdType() > 0 || i == 9 || i == 5) {
                jSONObject.put("is_origin_ad", true);
            }
            int adCount2 = adSlot.getAdCount();
            if (adCount2 < 1) {
                adCount2 = 1;
            }
            if (adCount2 > 3) {
                adCount2 = 3;
            }
            if (i != 7 && i != 8) {
                adCount = adCount2;
            }
            if (lVar != null && lVar.d != null) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put("ad_count", adCount);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void a(JSONObject jSONObject, String str, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void a(com.bytedance.sdk.openadsdk.c.a aVar) {
        if (aVar == null || aVar.f1432b == null) {
            return;
        }
        String strOptString = aVar.f1432b.optString("log_extra", "");
        long jE = ah.e(strOptString);
        int iF = ah.f(strOptString);
        if (jE == 0) {
            jE = this.e;
        }
        this.e = jE;
        if (iF == 0) {
            iF = this.f;
        }
        this.f = iF;
    }

    @SuppressLint({"HardwareIds"})
    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ua", q.f1816a);
            jSONObject.put("udid", i.d(this.f1802a));
            jSONObject.put("openudid", i.c(this.f1802a));
            jSONObject.put("oaid", com.bytedance.sdk.openadsdk.utils.x.a());
            jSONObject.put("ad_sdk_version", "2.8.0.2");
            jSONObject.put("sim_op", a(this.f1802a));
            jSONObject.put("root", this.f1803b ? 1 : 0);
            jSONObject.put(com.umeng.commonsdk.proguard.e.L, i());
            jSONObject.put(com.umeng.commonsdk.proguard.e.P, com.bytedance.sdk.openadsdk.utils.w.f(this.f1802a));
            jSONObject.put(com.umeng.commonsdk.proguard.e.w, "Android");
            jSONObject.put(com.umeng.commonsdk.proguard.e.x, Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(com.umeng.commonsdk.proguard.e.af, this.d);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put(com.umeng.commonsdk.proguard.e.E, Build.BRAND);
            jSONObject.put(com.umeng.commonsdk.proguard.e.G, Build.MANUFACTURER);
            jSONObject.put(com.umeng.commonsdk.proguard.e.M, Locale.getDefault().getLanguage());
            jSONObject.put(com.umeng.commonsdk.proguard.e.y, ai.d(this.f1802a) + com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu + ai.c(this.f1802a));
            jSONObject.put("display_density", b(ai.f(this.f1802a)));
            jSONObject.put("density_dpi", ai.f(this.f1802a));
            jSONObject.put(com.umeng.commonsdk.proguard.e.z, c());
            jSONObject.put("device_id", i.a(this.f1802a));
            jSONObject.put("aid", "1371");
            jSONObject.put("rom", h());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("build_serial", i.i(this.f1802a));
            jSONObject.put("ut", this.f);
            jSONObject.put(Oauth2AccessToken.KEY_UID, this.e);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static boolean g() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Exception unused) {
            return false;
        }
    }

    private static String a(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return telephonyManager == null ? "" : telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String h() {
        StringBuilder sb = new StringBuilder();
        try {
            if (ac.e()) {
                sb.append("MIUI-");
            } else if (ac.b()) {
                sb.append("FLYME-");
            } else {
                String strN = ac.n();
                if (ac.a(strN)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strN)) {
                    sb.append(strN);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    private static int i() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    private String j() {
        if (com.bytedance.sdk.openadsdk.utils.i.b(this.f1802a)) {
            return "tv";
        }
        return com.bytedance.sdk.openadsdk.utils.i.a(this.f1802a) ? "android_pad" : "android";
    }

    private String k() {
        String strA = com.bytedance.sdk.openadsdk.core.a.a();
        return strA == null ? com.bytedance.sdk.openadsdk.core.b.a() : strA;
    }

    private String d(String str) {
        String strA = com.bytedance.sdk.openadsdk.core.a.a(str);
        if (str != null) {
            return strA;
        }
        String strA2 = com.bytedance.sdk.openadsdk.core.b.a();
        return strA2.concat(strA2).substring(8, 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    public JSONObject e(JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            if (g) {
                int iOptInt = jSONObject.optInt("cypher", -1);
                String strOptString = jSONObject.optString(Message.MESSAGE);
                String strB = iOptInt == 1 ? com.bytedance.sdk.openadsdk.core.a.b(strOptString, com.bytedance.sdk.openadsdk.core.b.a()) : strOptString;
                if (iOptInt == 2 && !TextUtils.isEmpty(strOptString) && strOptString.length() >= 17) {
                    strB = com.bytedance.sdk.openadsdk.core.a.b(strOptString.substring(17), d(strOptString.substring(1, 17)));
                }
                if (TextUtils.isEmpty(strB)) {
                    jSONObject2 = jSONObject;
                } else {
                    try {
                        jSONObject2 = new JSONObject(strB);
                    } catch (Throwable unused) {
                        jSONObject2 = jSONObject;
                    }
                }
            } else {
                jSONObject2 = jSONObject;
            }
        } catch (Exception unused2) {
            jSONObject2 = jSONObject;
        }
        return g ? jSONObject2 : jSONObject;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f1810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f1811b;
        final long c;
        final int d;
        final String e;
        final int f;
        final String g;
        public final com.bytedance.sdk.openadsdk.core.e.a h;
        final String i;

        private a(String str, int i, int i2, String str2, int i3, String str3, com.bytedance.sdk.openadsdk.core.e.a aVar, long j, long j2) {
            this.f1810a = i;
            this.d = i2;
            this.e = str2;
            this.g = str3;
            this.h = aVar;
            this.i = str;
            this.f = i3;
            this.f1811b = j;
            this.c = j2;
        }

        public static a a(JSONObject jSONObject) {
            return a(jSONObject, null);
        }

        public static a a(JSONObject jSONObject, AdSlot adSlot) {
            String strOptString = jSONObject.optString("did");
            int iOptInt = jSONObject.optInt("processing_time_ms");
            long jOptLong = jSONObject.optLong("s_receive_ts");
            long jOptLong2 = jSONObject.optLong("s_send_ts");
            int iOptInt2 = jSONObject.optInt("status_code");
            String strOptString2 = jSONObject.optString("desc");
            String strOptString3 = jSONObject.optString("request_id");
            int iOptInt3 = jSONObject.optInt("reason");
            com.bytedance.sdk.openadsdk.core.e.a aVarA = com.bytedance.sdk.openadsdk.core.c.a(jSONObject, adSlot);
            if (aVarA != null) {
                aVarA.a(jSONObject.optLong("request_after"));
            }
            return new a(strOptString, iOptInt, iOptInt2, strOptString2, iOptInt3, strOptString3, aVarA, jOptLong, jOptLong2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(JSONObject jSONObject, final o.c cVar) {
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            if (cVar != null) {
                cVar.a(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            }
        } else {
            if (jSONObject == null || cVar == null) {
                return;
            }
            new com.bytedance.sdk.a.b.f(1, "https://is.snssdk.com/api/ad/union/sdk/reward_video/reward/", ah.a(jSONObject), new com.bytedance.sdk.a.d.p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.p.4
                @Override // com.bytedance.sdk.a.d.p.a
                public void a(com.bytedance.sdk.a.d.p<JSONObject> pVar) {
                    if (pVar == null || pVar.f1294a == null) {
                        p.this.a(cVar);
                        return;
                    }
                    int iOptInt = pVar.f1294a.optInt("cypher", -1);
                    String strOptString = pVar.f1294a.optString(Message.MESSAGE);
                    JSONObject jSONObject2 = pVar.f1294a;
                    String strK = null;
                    if (iOptInt == 1) {
                        strK = com.bytedance.sdk.openadsdk.core.a.b(strOptString, com.bytedance.sdk.openadsdk.core.b.a());
                    } else if (iOptInt == 2) {
                        strK = ah.k(strOptString);
                    }
                    if (!TextUtils.isEmpty(strK)) {
                        try {
                            jSONObject2 = new JSONObject(strK);
                        } catch (Throwable unused) {
                        }
                    }
                    c cVarA = c.a(jSONObject2);
                    if (cVarA.f1814a != 20000) {
                        cVar.a(cVarA.f1814a, g.a(cVarA.f1814a));
                    } else if (cVarA.c == null) {
                        p.this.a(cVar);
                    } else {
                        cVar.a(cVarA);
                    }
                }

                @Override // com.bytedance.sdk.a.d.p.a
                public void b(com.bytedance.sdk.a.d.p<JSONObject> pVar) {
                    String strA = g.a(-2);
                    int i = pVar != null ? (int) pVar.h : -2;
                    if (pVar != null && pVar.aFR != null) {
                        strA = pVar.aFR.getMessage();
                    }
                    cVar.a(i, strA);
                }
            }).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().fh(VivoPushException.REASON_CODE_ACCESS)).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1802a).d());
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1815b;
        public final com.bytedance.sdk.openadsdk.core.e.q c;

        private c(int i, boolean z, com.bytedance.sdk.openadsdk.core.e.q qVar) {
            this.f1814a = i;
            this.f1815b = z;
            this.c = qVar;
        }

        public static c a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("code");
            boolean zOptBoolean = jSONObject.optBoolean("verify");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.e.q qVar = new com.bytedance.sdk.openadsdk.core.e.q();
            if (jSONObjectOptJSONObject != null) {
                try {
                    qVar.a(jSONObjectOptJSONObject.optInt("reason"));
                    qVar.b(jSONObjectOptJSONObject.optInt("corp_type"));
                    qVar.c(jSONObjectOptJSONObject.optInt("reward_amount"));
                    qVar.a(jSONObjectOptJSONObject.optString("reward_name"));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            return new c(iOptInt, zOptBoolean, qVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(int i, String str, String str2, Bitmap bitmap) {
        if (com.bytedance.sdk.openadsdk.core.i.j.a() && bitmap != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                String strA = com.bytedance.sdk.openadsdk.utils.j.a(str + Constants.COLON_SEPARATOR + i + Constants.COLON_SEPARATOR + str2);
                jSONObject.put("rit", i);
                jSONObject.put("req_id", str);
                jSONObject.put("ad_id", str2);
                jSONObject.put("sign", strA);
                jSONObject.put("image", com.bytedance.sdk.openadsdk.utils.f.a(bitmap));
            } catch (Throwable unused) {
            }
            new com.bytedance.sdk.a.b.f(1, "https://is.snssdk.com/union/service/sdk/upload/v2/", ah.a(jSONObject), (com.bytedance.sdk.a.d.p.a<JSONObject>) null).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().fh(VivoPushException.REASON_CODE_ACCESS)).setShouldCache(false).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1802a).d());
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                bitmap.recycle();
            } catch (Throwable unused2) {
            }
        }
    }

    private JSONObject a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            String strA = com.bytedance.sdk.openadsdk.core.a.a(str, com.bytedance.sdk.openadsdk.core.b.a());
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            String upperCase = com.bytedance.sdk.openadsdk.utils.j.a("id=" + strA + "&timestamp=" + iCurrentTimeMillis + "&ext=" + str2).toUpperCase();
            jSONObject.put("id", strA);
            jSONObject.put(com.ximalaya.ting.android.hybridview.e.a.a.cIf, iCurrentTimeMillis);
            jSONObject.put("sign", upperCase);
            jSONObject.put("ext", str2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.core.o
    public void a(String str, String str2, final o.a aVar) {
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            if (aVar != null) {
                aVar.a(false, -1L, 0L);
            }
        } else {
            if (str == null || str2 == null || aVar == null) {
                return;
            }
            new com.bytedance.sdk.a.b.f(1, "https://is.snssdk.com/api/ad/union/sdk/material/check/", ah.a(a(str, str2)), new com.bytedance.sdk.a.d.p.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.p.5
                @Override // com.bytedance.sdk.a.d.p.a
                public void a(com.bytedance.sdk.a.d.p<JSONObject> pVar) {
                    long j;
                    long j2;
                    boolean z;
                    if (pVar.f1294a != null) {
                        b bVarA = b.a(pVar.f1294a);
                        long j3 = bVarA.f1812a;
                        long j4 = pVar.f;
                        z = bVarA.f1813b;
                        j = j3;
                        j2 = j4;
                    } else {
                        j = -1;
                        j2 = 0;
                        z = false;
                    }
                    aVar.a(z, j, j2);
                }

                @Override // com.bytedance.sdk.a.d.p.a
                public void b(com.bytedance.sdk.a.d.p<JSONObject> pVar) {
                    aVar.a(false, pVar.h != 0 ? pVar.h : -1L, pVar.f);
                }
            }).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().fh(TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_BAD_INTERLEAVING)).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1802a).d());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.core.o
    public com.bytedance.sdk.openadsdk.c.h a(JSONObject jSONObject) {
        boolean z;
        if (!com.bytedance.sdk.openadsdk.core.i.j.a() || jSONObject == null || jSONObject.length() <= 0) {
            return null;
        }
        com.bytedance.sdk.a.b.i iVarUU = com.bytedance.sdk.a.b.i.uU();
        boolean z2 = true;
        new com.bytedance.sdk.a.b.f(1, "https://is.snssdk.com/api/ad/union/sdk/stats/batch/", ah.a(jSONObject), iVarUU).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().fh(VivoPushException.REASON_CODE_ACCESS)).setUserAgent(q.f1816a).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1802a).d());
        String message = "error unknown";
        int i = 0;
        try {
            com.bytedance.sdk.a.d.p pVar = iVarUU.get();
            if (pVar == null) {
                return new com.bytedance.sdk.openadsdk.c.h(false, 0, "error unknown", false);
            }
            if (pVar.f1294a != 0) {
                int iOptInt = ((JSONObject) pVar.f1294a).optInt("code", -1);
                message = ((JSONObject) pVar.f1294a).optString("data", "");
                z = iOptInt == 20000;
                if (iOptInt != 60005) {
                    z2 = false;
                }
            } else {
                z2 = false;
                z = false;
            }
            try {
                i = (int) pVar.h;
                if (pVar.aFR != null) {
                    message = pVar.aFR.getMessage();
                }
            } catch (Throwable unused) {
            }
            return new com.bytedance.sdk.openadsdk.c.h(z, i, message, z2);
        } catch (Throwable unused2) {
            z2 = false;
            z = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.core.o
    public boolean a(JSONObject jSONObject, int i) {
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            return false;
        }
        if (jSONObject == null || jSONObject.length() <= 0) {
            return true;
        }
        com.bytedance.sdk.a.b.i iVarUU = com.bytedance.sdk.a.b.i.uU();
        new com.bytedance.sdk.a.b.f(1, "https://i.snssdk.com/inspect/aegis/client/page/", jSONObject, iVarUU).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().fh(VivoPushException.REASON_CODE_ACCESS).fi(i)).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1802a).d());
        try {
            com.bytedance.sdk.a.d.p pVar = iVarUU.get();
            if (pVar == null || pVar.f1294a == 0) {
                return false;
            }
            return "success".equals(((JSONObject) pVar.f1294a).optString("status", "success"));
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.openadsdk.core.o
    public com.bytedance.sdk.openadsdk.core.e.o a() {
        com.bytedance.sdk.a.d.p pVar;
        if (!com.bytedance.sdk.openadsdk.core.i.j.a()) {
            return null;
        }
        com.bytedance.sdk.a.b.i iVarUU = com.bytedance.sdk.a.b.i.uU();
        new com.bytedance.sdk.a.b.j(0, "https://sf3-ttcdn-tos.pstatp.com/obj/ad-pattern/renderer/package.json", iVarUU).setRetryPolicy(com.bytedance.sdk.openadsdk.g.e.b().fh(VivoPushException.REASON_CODE_ACCESS)).setShouldCache(false).build(com.bytedance.sdk.openadsdk.g.e.a(this.f1802a).d());
        try {
            pVar = iVarUU.get();
        } catch (Exception unused) {
            pVar = null;
        }
        if (pVar == null || !pVar.a()) {
            return null;
        }
        return com.bytedance.sdk.openadsdk.core.e.o.d((String) pVar.f1294a);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f1812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f1813b;

        private b(int i, boolean z) {
            this.f1812a = i;
            this.f1813b = z;
        }

        public static b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new b(jSONObject.optInt("error_code"), jSONObject.optBoolean("result"));
        }
    }
}
