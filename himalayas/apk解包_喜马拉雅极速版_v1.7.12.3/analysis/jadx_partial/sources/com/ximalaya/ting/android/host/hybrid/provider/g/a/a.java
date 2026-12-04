package com.ximalaya.ting.android.host.hybrid.provider.g.a;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import com.ximalaya.ting.android.host.hybridviewmodule.HybridViewApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.hybridview.component.Component;
import com.ximalaya.ting.android.hybridview.e.c;
import com.ximalaya.ting.android.hybridview.e.d;
import com.ximalaya.ting.android.hybridview.f;
import com.ximalaya.ting.android.hybridview.p;
import com.ximalaya.ting.android.hybridview.z;
import com.ximalaya.ting.android.opensdk.httputil.b;
import com.ximalaya.ting.android.opensdk.httputil.g;
import com.ximalaya.ting.android.opensdk.httputil.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.aa;
import okhttp3.ac;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends c {
    private static Map<aa, d.a> bNJ = new HashMap();
    private static Map<p, List<aa>> bNK = new HashMap();
    private static Map<aa, C0213a> bNL = new HashMap();

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public boolean PE() {
        return false;
    }

    private aa.a addHeader(aa.a aVar, Map<String, String> map) {
        String userAgent;
        if (aVar == null) {
            return null;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        try {
            userAgent = CommonRequestM.getInstanse().getUserAgent();
        } catch (Exception unused) {
            userAgent = "";
        }
        aVar.oy("user-agent");
        StringBuilder sb = new StringBuilder();
        sb.append(f.getUserAgent());
        sb.append(TextUtils.isEmpty(userAgent) ? "" : " " + userAgent);
        map.put("user-agent", sb.toString());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            aVar.bA(entry.getKey(), entry.getValue());
        }
        return aVar;
    }

    private aa a(C0213a c0213a, Object obj, String str, Class<?> cls, Map<String, String> map, d.a aVar) {
        aa.a aVarN;
        String str2 = c0213a.url;
        try {
            if ("post".equalsIgnoreCase(str)) {
                if (obj != null && (obj instanceof String)) {
                    aVarN = com.ximalaya.ting.android.opensdk.httputil.a.q(str2, (String) obj, "application/json");
                } else if (obj != null) {
                    aVarN = com.ximalaya.ting.android.opensdk.httputil.a.m(str2, (Map) obj);
                } else {
                    aVarN = com.ximalaya.ting.android.opensdk.httputil.a.m(str2, new HashMap());
                }
            } else if ("get".equalsIgnoreCase(str)) {
                if (obj != null) {
                    aVarN = com.ximalaya.ting.android.opensdk.httputil.a.d(str2, (Map) obj);
                } else {
                    aVarN = com.ximalaya.ting.android.opensdk.httputil.a.kY(str2);
                }
            } else if (!"put".equalsIgnoreCase(str)) {
                aVarN = null;
            } else if (obj != null && (obj instanceof String)) {
                aVarN = com.ximalaya.ting.android.opensdk.httputil.a.r(str2, (String) obj, "application/json");
            } else if (obj != null) {
                aVarN = com.ximalaya.ting.android.opensdk.httputil.a.n(str2, (Map) obj);
            } else {
                aVarN = com.ximalaya.ting.android.opensdk.httputil.a.n(str2, new HashMap());
            }
            if (aVarN != null) {
                return addHeader(CommonRequestM.getInstanse().addHeader(aVarN, map), map).aDB();
            }
            return null;
        } catch (m e) {
            if (aVar == null) {
                return null;
            }
            aVar.b(z.g(e.getErrorCode(), e.getMessage()));
            return null;
        }
    }

    protected void b(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        a(pVar, jSONObject, aVar, "post", component, str);
    }

    protected void c(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        a(pVar, jSONObject, aVar, "put", component, str);
    }

    private void a(p pVar, JSONObject jSONObject, d.a aVar, String str, Component component, String str2) {
        aa aaVarA;
        C0213a c0213a = new C0213a(pVar, jSONObject, component, str2);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        Map<String, String> map = new HashMap<>();
        boolean z = false;
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            boolean z2 = false;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObjectOptJSONObject.has(next) ? jSONObjectOptJSONObject.opt(next).toString() : "";
                if ("Content-Type".equals(next)) {
                    if (!TextUtils.isEmpty(string) && string.contains("application/x-www-form-urlencoded")) {
                        z2 = false;
                    } else if (!TextUtils.isEmpty(string) && string.contains("application/json")) {
                        z2 = true;
                    }
                }
                map.put(next, string);
            }
            z = z2;
        }
        if (z) {
            aaVarA = a(c0213a, jSONObject.optString("data"), str, (Class<?>) null, map, aVar);
        } else {
            HashMap map2 = new HashMap();
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    map2.put(next2, jSONObjectOptJSONObject2.optString(next2));
                }
            }
            aaVarA = a(c0213a, map2, str, (Class<?>) null, map, aVar);
        }
        a(pVar, c0213a, aaVarA, aVar);
    }

    protected void d(p pVar, JSONObject jSONObject, d.a aVar, Component component, String str) {
        C0213a c0213a = new C0213a(pVar, jSONObject, component, str);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("header");
        Map<String, String> map = new HashMap<>();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObjectOptJSONObject.has(next) ? jSONObjectOptJSONObject.opt(next).toString() : "");
            }
        }
        HashMap map2 = new HashMap();
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject2 != null) {
            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                map2.put(next2, jSONObjectOptJSONObject2.optString(next2));
            }
        }
        a(pVar, c0213a, a(c0213a, map2, "get", (Class<?>) null, map, aVar), aVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void a(p pVar) {
        super.a(pVar);
        c(pVar);
    }

    @Override // com.ximalaya.ting.android.hybridview.e.c
    public void b(p pVar) {
        super.b(pVar);
        c(pVar);
    }

    private void a(p pVar, C0213a c0213a, final aa aaVar, d.a aVar) {
        if (aaVar == null) {
            return;
        }
        bNJ.put(aaVar, aVar);
        List<aa> arrayList = bNK.get(pVar);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            bNK.put(pVar, arrayList);
        }
        arrayList.add(aaVar);
        bNL.put(aaVar, c0213a);
        b.akQ().a(aaVar, new g() { // from class: com.ximalaya.ting.android.host.hybrid.provider.g.a.a.1
            @Override // com.ximalaya.ting.android.opensdk.httputil.g
            public void s(int i, String str) {
                a.this.a(aaVar, i, str, -1L);
            }

            @Override // com.ximalaya.ting.android.opensdk.httputil.g
            public void a(ac acVar) {
                long jContentLength = acVar.aDE().contentLength();
                com.ximalaya.ting.android.opensdk.httputil.c cVar = new com.ximalaya.ting.android.opensdk.httputil.c(acVar);
                try {
                    String strAkU = cVar.akU();
                    a.this.a(aaVar, cVar.getStatusCode(), strAkU.trim(), jContentLength <= 0 ? strAkU.length() : jContentLength);
                } catch (IOException e) {
                    e.printStackTrace();
                    a.this.a(aaVar, -1, "数据解析异常", -1L);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(aa aaVar, int i, String str, long j) {
        String str2;
        String str3;
        int i2;
        com.ximalaya.ting.android.hybridview.e.c.a.a aVar;
        Map<aa, d.a> map = bNJ;
        if (map == null || map.isEmpty() || aaVar == null) {
            return;
        }
        d.a aVarRemove = bNJ.remove(aaVar);
        if (aVarRemove == null) {
            return;
        }
        int i3 = 0;
        String strOptString = "";
        int i4 = i;
        if (i4 == 604) {
            i3 = -1;
            str3 = str;
            i2 = i4;
        } else {
            if (TextUtils.isEmpty(str) || !str.trim().startsWith("{")) {
                str2 = str;
            } else {
                try {
                    str2 = str;
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        strOptString = jSONObject.optString("msg", "");
                        i4 = (jSONObject.has("ret") && jSONObject.optInt("ret") == 50) ? 401 : i4;
                    } catch (JSONException unused) {
                    }
                } catch (JSONException unused2) {
                    str2 = str;
                }
            }
            if (i4 < 400 || !TextUtils.isEmpty(strOptString)) {
                str3 = strOptString;
                i2 = i4;
            } else {
                i2 = i4;
                str3 = str2;
            }
        }
        C0213a c0213a = bNL.get(aaVar);
        if ("string".equals(c0213a.bNV)) {
            aVar = new com.ximalaya.ting.android.hybridview.e.c.a.a(i3, i2, str3, str, 1);
        } else {
            aVar = new com.ximalaya.ting.android.hybridview.e.c.a.a(i3, i2, str3, str);
        }
        aVarRemove.b(aVar);
        HashMap map2 = new HashMap();
        map2.put("compid", c0213a.bNU == null ? "" : c0213a.bNU.getID());
        map2.put("compv", c0213a.bNU == null ? "" : c0213a.bNU.getVersion());
        map2.put("pageid", c0213a.scheme);
        map2.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, c0213a.url);
        map2.put("jsv", com.ximalaya.ting.android.hybridview.b.aiR());
        if (i3 == 0 && i2 < 400) {
            map2.put("note", "statucode = " + i2);
            map2.put("size", Long.valueOf(j));
            f("httpsuc", map2);
        } else {
            map2.put("note", str3);
            map2.put("code", Integer.valueOf(i2));
            f("httpfail", map2);
        }
        a(c0213a.bNT, aaVar);
    }

    private static void f(String str, Map<String, Object> map) {
        HybridViewApplication.QL().k(str, map);
    }

    public void a(final aa aaVar, final String str) {
        int iOptInt;
        final String strOptString;
        final int i;
        try {
            JSONObject jSONObject = new JSONObject(str);
            iOptInt = jSONObject.optInt("ret", 0);
            try {
                strOptString = jSONObject.optString("msg", "");
                i = iOptInt;
            } catch (JSONException e) {
                e = e;
                e.printStackTrace();
                strOptString = "";
                i = iOptInt;
            }
        } catch (JSONException e2) {
            e = e2;
            iOptInt = 0;
        }
        final boolean z = i == 0;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.provider.g.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                d.a aVar;
                z zVar;
                if (a.bNJ.isEmpty() || (aVar = (d.a) a.bNJ.remove(aaVar)) == null) {
                    return;
                }
                C0213a c0213a = (C0213a) a.bNL.get(aaVar);
                if (z) {
                    if ("string".equals(c0213a.bNV)) {
                        zVar = z.d(str, 1);
                    } else {
                        zVar = z.bp(str);
                    }
                } else if ("string".equals(c0213a.bNV)) {
                    zVar = new z(i, strOptString, str, 1);
                } else {
                    zVar = new z(i, strOptString, str);
                }
                aVar.b(zVar);
                a.this.a(c0213a.bNT, aaVar);
            }
        });
    }

    public void a(final aa aaVar, final int i, final String str) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.ximalaya.ting.android.host.hybrid.provider.g.a.a.3
            @Override // java.lang.Runnable
            public void run() {
                d.a aVar;
                if (a.bNJ.isEmpty() || (aVar = (d.a) a.bNJ.remove(aaVar)) == null) {
                    return;
                }
                C0213a c0213a = (C0213a) a.bNL.get(aaVar);
                aVar.b(z.g(i, str));
                a.this.a(c0213a.bNT, aaVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(p pVar, aa aaVar) {
        List<aa> list;
        if (aaVar == null || bNL.isEmpty() || bNL.remove(aaVar) == null || (list = bNK.get(pVar)) == null || list.isEmpty()) {
            return;
        }
        list.remove(aaVar);
    }

    protected void c(p pVar) {
        List<aa> list = bNK.get(pVar);
        if (list != null) {
            for (aa aaVar : list) {
                bNJ.remove(aaVar);
                bNL.remove(aaVar);
            }
            bNK.remove(pVar);
        }
    }

    /* JADX INFO: renamed from: com.ximalaya.ting.android.host.hybrid.provider.g.a.a$a, reason: collision with other inner class name */
    private static class C0213a {
        private p bNT;
        private Component bNU;
        private String bNV;
        private String bNW;
        private String scheme;
        private String url;

        C0213a(p pVar, JSONObject jSONObject, Component component, String str) {
            this.bNT = pVar;
            this.url = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
            this.bNV = jSONObject.optString("dataType");
            this.bNW = jSONObject.optString("cache");
            this.bNU = component;
            this.scheme = str;
        }
    }
}
