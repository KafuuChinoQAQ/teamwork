package com.ximalaya.ting.android.host.model.f;

import com.ximalaya.ting.android.host.model.search.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String displayName;
    private int id;
    private boolean isChosed = false;
    private List<b> metadataValues = new ArrayList();
    private String name;
    private b parentMetadataValue;

    public a(JSONObject jSONObject, b bVar) {
        this.parentMetadataValue = bVar;
        this.id = jSONObject.optInt("id");
        this.displayName = jSONObject.optString("displayName");
        this.name = jSONObject.optString("name");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("metadataValues");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.metadataValues.add(new b(jSONArrayOptJSONArray.optJSONObject(i), this));
            }
        }
    }

    public b getParentMetadataValue() {
        return this.parentMetadataValue;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public List<b> getMetadataValues() {
        return this.metadataValues;
    }

    public void setMetadataValues(List<b> list) {
        this.metadataValues = list;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public boolean isChosed() {
        return this.isChosed;
    }

    public void setChosed(boolean z) {
        this.isChosed = z;
    }

    public static void defaultData(List<a> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (a aVar : list) {
            aVar.setChosed(true);
            Iterator<b> it = aVar.getMetadataValues().iterator();
            while (it.hasNext()) {
                it.next().setChosed(false);
            }
            if (aVar.getMetadataValues() != null) {
                Iterator<b> it2 = aVar.getMetadataValues().iterator();
                while (it2.hasNext()) {
                    defaultData(it2.next().getMetadatas());
                }
            }
        }
    }

    public static void defaultDataForSearch(List<a> list, List<i> list2) {
        if (list == null || list.isEmpty() || list2 == null || list2.isEmpty()) {
            return;
        }
        for (a aVar : list) {
            for (b bVar : aVar.getMetadataValues()) {
                for (i iVar : list2) {
                    if (iVar.getMetadataId() == aVar.getId() && iVar.getMetadataValueId() == bVar.getId()) {
                        bVar.setChosed(true);
                        aVar.setChosed(false);
                    }
                }
            }
            if (aVar.getMetadataValues() != null) {
                Iterator<b> it = aVar.getMetadataValues().iterator();
                while (it.hasNext()) {
                    defaultDataForSearch(it.next().getMetadatas(), list2);
                }
            }
        }
    }
}
