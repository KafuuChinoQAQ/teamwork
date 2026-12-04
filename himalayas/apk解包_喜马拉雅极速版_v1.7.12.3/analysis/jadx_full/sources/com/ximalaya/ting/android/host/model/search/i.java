package com.ximalaya.ting.android.host.model.search;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private int metadataId;
    private int metadataValueId;

    public i(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("metadataId")) {
                setMetadataId(jSONObject.optInt("metadataId"));
            }
            if (jSONObject.has("metadataValueId")) {
                setMetadataValueId(jSONObject.optInt("metadataValueId"));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public i() {
    }

    public int getMetadataId() {
        return this.metadataId;
    }

    public void setMetadataId(int i) {
        this.metadataId = i;
    }

    public int getMetadataValueId() {
        return this.metadataValueId;
    }

    public void setMetadataValueId(int i) {
        this.metadataValueId = i;
    }
}
