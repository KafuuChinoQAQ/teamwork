package com.ximalaya.ting.android.host.model.f;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private String displayName;
    private int id;
    private boolean isChosed = false;
    private List<a> metadatas = new ArrayList();
    private String name;
    private a parentMetadata;

    public b(JSONObject jSONObject, a aVar) {
        this.id = jSONObject.optInt("id");
        this.displayName = jSONObject.optString("displayName");
        this.name = jSONObject.optString("name");
        this.parentMetadata = aVar;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("metadatas");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.metadatas.add(new a(jSONArrayOptJSONArray.optJSONObject(i), this));
            }
        }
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

    public List<a> getMetadatas() {
        return this.metadatas;
    }

    public void setMetadataValues(List<a> list) {
        this.metadatas = list;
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

    public a getParentMetadata() {
        return this.parentMetadata;
    }
}
