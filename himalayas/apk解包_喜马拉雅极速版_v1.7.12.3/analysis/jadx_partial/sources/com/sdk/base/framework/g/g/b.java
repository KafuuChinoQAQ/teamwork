package com.sdk.base.framework.g.g;

import android.net.Uri;
import com.sdk.base.framework.b.a.c;
import com.sdk.base.framework.d.d;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.sdk.base.framework.d.b f3054a;

    static {
        b.class.getSimpleName();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:18:? A[RETURN, SYNTHETIC] */
    public static String a(int i) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArray;
        if (i != 101005) {
            switch (i) {
                case 302001:
                    jSONObject = d();
                    break;
                case 302002:
                    jSONObject = c();
                    break;
                case 302003:
                    jSONObject = new JSONObject();
                    jSONObject.put("clientTimeOut", f3054a.b());
                    jSONObject.put("type", 2);
                    jSONArray = new JSONArray();
                    jSONArray.put(f3054a.c().a());
                    break;
                default:
                    jSONObject = null;
                    break;
            }
            if (jSONObject != null) {
                return jSONObject.toString();
            }
            return "";
        }
        jSONObject = new JSONObject();
        jSONObject.put("clientTimeOut", f3054a.b());
        jSONObject.put("type", 1);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, 2);
        jSONObject2.put("time", 3);
        jSONObject.put("fieldType", jSONObject2);
        jSONArray = new JSONArray();
        for (d dVar : f3054a.c().b()) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL, dVar.a());
            jSONObject3.put("time", dVar.b());
            jSONArray.put(jSONObject3);
        }
        jSONObject.put("content", jSONArray);
        if (jSONObject != null) {
            return jSONObject.toString();
        }
        return "";
    }

    public static void a() {
        f3054a = new com.sdk.base.framework.d.b();
    }

    public static void a(String str) {
        try {
            List<String> listC = f3054a.c().c();
            listC.add(str);
            f3054a.c().b(listC);
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, long j) {
        try {
            if (c.b(str).booleanValue() && c.a(f3054a.a()).booleanValue()) {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("sequenceNumber");
                String queryParameter2 = uri.getQueryParameter("ret_url");
                if (c.b(queryParameter2).booleanValue()) {
                    queryParameter = Uri.parse(com.sdk.base.framework.g.j.d.a(queryParameter2)).getQueryParameter("seq");
                }
                f3054a.a(queryParameter);
            }
            List<d> listB = f3054a.c().b();
            d dVar = new d();
            dVar.a(str);
            dVar.a(j);
            listB.add(dVar);
            f3054a.c().a(listB);
        } catch (Throwable unused) {
        }
    }

    public static com.sdk.base.framework.d.b b() {
        if (f3054a == null) {
            a();
        }
        return f3054a;
    }

    public static void b(String str) {
        try {
            List<String> listD = f3054a.c().d();
            listD.add(str);
            f3054a.c().c(listD);
        } catch (Throwable unused) {
        }
    }

    private static JSONObject c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("clientTimeOut", f3054a.b());
        jSONObject.put("type", 2);
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = f3054a.c().d().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("content", jSONArray);
        return jSONObject;
    }

    public static void c(String str) {
        try {
            f3054a.c().a(str);
        } catch (Throwable unused) {
        }
    }

    private static JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("clientTimeOut", f3054a.b());
        jSONObject.put("type", 2);
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = f3054a.c().c().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        jSONObject.put("content", jSONArray);
        return jSONObject;
    }
}
