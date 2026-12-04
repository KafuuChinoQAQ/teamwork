package com.bytedance.sdk.openadsdk.core.i;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f1740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HashMap<String, d> f1741b = new HashMap<>();

    private c() {
    }

    public static c a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            c cVar = new c();
            cVar.a(jSONObject.optString("cip"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("dns");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    d dVarA = d.a(jSONArrayOptJSONArray.getJSONObject(i));
                    cVar.b().put(dVarA.a(), dVarA);
                }
            } else {
                d dVarA2 = d.a(jSONObject);
                cVar.b().put(dVarA2.a(), dVarA2);
            }
            return cVar;
        } catch (Exception unused) {
            return null;
        }
    }

    public String a() {
        return this.f1740a;
    }

    public void a(String str) {
        this.f1740a = str;
    }

    public HashMap<String, d> b() {
        return this.f1741b;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cip", a());
            JSONArray jSONArray = new JSONArray();
            if (b() != null) {
                Iterator<Map.Entry<String, d>> it = b().entrySet().iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().getValue().h());
                }
            }
            jSONObject.put("dns", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
