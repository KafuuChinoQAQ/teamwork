package com.ximalaya.ting.android.configurecenter.b;

import com.google.gson.Gson;
import com.google.gson.n;
import com.google.gson.p;
import com.ximalaya.ting.android.configurecenter.base.ICreateSignature;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class c {

    @com.google.gson.a.c("json")
    public android.support.v4.f.a<String, e> groups;
    public String json;
    public String msg;
    public int ret;
    public String signature;

    public static c createConfig(String str, ICreateSignature iCreateSignature) {
        c cVar = new c();
        try {
            JSONObject jSONObject = new JSONObject(str);
            cVar.ret = jSONObject.getInt("ret");
            if (cVar.ret != 0) {
                return null;
            }
            cVar.signature = jSONObject.getString(com.ximalaya.ting.android.hybridview.e.a.a.cIe);
            cVar.json = jSONObject.getString("json");
            HashMap map = new HashMap();
            map.put("json", cVar.json);
            if (!cVar.signature.equals(iCreateSignature.createSignature(map))) {
                return null;
            }
            cVar.groups = (android.support.v4.f.a) new Gson().fromJson(cVar.json, new com.google.gson.c.a<android.support.v4.f.a<String, e>>() { // from class: com.ximalaya.ting.android.configurecenter.b.c.1
            }.getType());
            return cVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static d parseBatchDiffData(String str, ICreateSignature iCreateSignature) {
        c cVar = new c();
        try {
            n nVarZc = new p().bX(str).zc();
            cVar.ret = nVarZc.bU("ret").getAsInt();
            if (cVar.ret != 0) {
                return null;
            }
            cVar.signature = nVarZc.bU(com.ximalaya.ting.android.hybridview.e.a.a.cIe).yW();
            String string = nVarZc.bU("json").zc().toString();
            HashMap map = new HashMap();
            map.put("json", string);
            if (!cVar.signature.equals(iCreateSignature.createSignature(map))) {
                return null;
            }
            d dVar = new d();
            dVar.diff = (android.support.v4.f.a) new Gson().fromJson(string, new com.google.gson.c.a<android.support.v4.f.a<String, d.a>>() { // from class: com.ximalaya.ting.android.configurecenter.b.c.2
            }.getType());
            if (dVar.diff == null || dVar.diff.size() <= 0) {
                return null;
            }
            return dVar;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean mergeCacheAndLocal(d dVar, android.support.v4.f.a<String, e> aVar) throws Exception {
        boolean z = false;
        for (Map.Entry<String, d.a> entry : dVar.diff.entrySet()) {
            try {
                d.a value = entry.getValue();
                value.gourpName = entry.getKey();
                value.parseDiffItems();
                if (value.diffItems != null && value.diffItems.size() > 0) {
                    e eVar = aVar.get(entry.getKey());
                    if (eVar == null) {
                        eVar = new e();
                    }
                    eVar.version = value.version;
                    List<f> list = value.diffItems.get("addItems");
                    if (list != null && list.size() > 0) {
                        try {
                            eVar.items.addAll(list);
                            z = true;
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            e.printStackTrace();
                        }
                    }
                    List<f> list2 = value.diffItems.get("updateItems");
                    if (list2 != null && list2.size() > 0) {
                        for (f fVar : list2) {
                            for (f fVar2 : eVar.items) {
                                if (fVar2.name.equals(fVar.name)) {
                                    fVar2.update(fVar);
                                }
                            }
                        }
                        z = true;
                    }
                    List<f> list3 = value.diffItems.get("deleteItems");
                    if (list3 != null && list3.size() > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (f fVar3 : list3) {
                            for (f fVar4 : eVar.items) {
                                if (fVar4.name.equals(fVar3.name)) {
                                    arrayList.add(fVar4);
                                }
                            }
                        }
                        if (arrayList.size() > 0) {
                            eVar.items.removeAll(arrayList);
                        }
                        z = true;
                    }
                    aVar.put(entry.getKey(), eVar);
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return z;
    }
}
