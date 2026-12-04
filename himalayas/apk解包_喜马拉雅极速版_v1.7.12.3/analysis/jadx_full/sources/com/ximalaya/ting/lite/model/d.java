package com.ximalaya.ting.lite.model;

import com.ximalaya.ting.android.host.util.a.l;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    com.ximalaya.ting.android.host.model.search.g currentSelected;
    List<com.ximalaya.ting.android.host.model.search.g> docs;
    int numFound;

    public List<com.ximalaya.ting.android.host.model.search.g> getDocs() {
        return this.docs;
    }

    public void setDocs(List<com.ximalaya.ting.android.host.model.search.g> list) {
        this.docs = list;
    }

    public int getNumFound() {
        return this.numFound;
    }

    public void setNumFound(int i) {
        this.numFound = i;
    }

    public static d parse(String str, com.ximalaya.ting.android.host.model.search.g gVar, int i) {
        JSONObject jSONObject;
        d dVar = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            e.printStackTrace();
            jSONObject = null;
        }
        if (jSONObject != null) {
            dVar = new d();
            dVar.setNumFound(i);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("docs");
            if (jSONArrayOptJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                com.ximalaya.ting.android.host.model.search.g gVar2 = new com.ximalaya.ting.android.host.model.search.g(-1, "全部");
                gVar2.setCount(i);
                arrayList.add(gVar2);
                boolean z = false;
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    com.ximalaya.ting.android.host.model.search.g gVar3 = com.ximalaya.ting.android.host.model.search.g.parse(jSONArrayOptJSONArray.optString(i2));
                    if (gVar3 != null) {
                        if (!z && gVar != null) {
                            boolean zEquals = gVar.equals(gVar3);
                            gVar3.setSelected(zEquals);
                            if (zEquals) {
                                dVar.setCurrentSelected(gVar3);
                                z = true;
                            }
                        } else {
                            gVar3.setSelected(false);
                        }
                        arrayList.add(gVar3);
                    }
                }
                if (!z && !l.c(arrayList)) {
                    int iIndexOf = arrayList.indexOf(new com.ximalaya.ting.android.host.model.search.g(-1, "全部"));
                    if (iIndexOf > 0) {
                        com.ximalaya.ting.android.host.model.search.g gVar4 = arrayList.get(iIndexOf);
                        gVar4.setSelected(true);
                        dVar.setCurrentSelected(gVar4);
                    } else {
                        com.ximalaya.ting.android.host.model.search.g gVar5 = arrayList.get(0);
                        if (gVar5 != null) {
                            gVar5.setSelected(true);
                            dVar.setCurrentSelected(gVar5);
                        }
                    }
                }
                dVar.setDocs(arrayList);
            }
        }
        return dVar;
    }

    public com.ximalaya.ting.android.host.model.search.g getCurrentSelected() {
        return this.currentSelected;
    }

    public void setCurrentSelected(com.ximalaya.ting.android.host.model.search.g gVar) {
        this.currentSelected = gVar;
    }
}
