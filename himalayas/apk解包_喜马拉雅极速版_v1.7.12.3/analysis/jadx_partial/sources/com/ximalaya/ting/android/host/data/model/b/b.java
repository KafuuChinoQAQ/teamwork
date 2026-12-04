package com.ximalaya.ting.android.host.data.model.b;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private List<a> list;

    public b() {
    }

    public b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.list = new ArrayList();
            JSONArray jSONArrayOptJSONArray = null;
            if (jSONObject.has("list")) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
            } else if (jSONObject.has("data")) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
            }
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.list.add(new a(jSONArrayOptJSONArray.getString(i)));
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public List<a> getList() {
        return this.list;
    }

    public void setList(List<a> list) {
        this.list = list;
    }
}
