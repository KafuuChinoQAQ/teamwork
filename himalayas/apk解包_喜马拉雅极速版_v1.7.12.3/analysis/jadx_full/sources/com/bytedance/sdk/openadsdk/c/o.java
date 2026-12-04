package com.bytedance.sdk.openadsdk.c;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class o extends g<com.bytedance.sdk.openadsdk.f.b.c.a> {
    private com.bytedance.sdk.openadsdk.core.o<a> l;

    public o(String str, String str2, e eVar, com.bytedance.sdk.openadsdk.core.o oVar, g.b bVar, g.a aVar) {
        super(str, str2, eVar, oVar, bVar, aVar);
        this.l = com.bytedance.sdk.openadsdk.core.n.f();
    }

    @Override // com.bytedance.sdk.openadsdk.c.g
    public h a(List<com.bytedance.sdk.openadsdk.f.b.c.a> list) {
        if (this.l == null) {
            this.l = com.bytedance.sdk.openadsdk.core.n.f();
        }
        if (list == null || list.size() == 0 || !com.bytedance.sdk.openadsdk.core.i.j.a()) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.f.b.c.a> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().f2068b);
            }
            jSONObject.put("stats_list", jSONArray);
        } catch (Exception unused) {
        }
        return this.l.a(jSONObject);
    }
}
