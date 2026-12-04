package com.ximalaya.ting.android.host.model.q;

import android.widget.TextView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private int id;
    private String key;
    private String name;
    private transient TextView textView;

    public d() {
    }

    public d(String str) {
        this();
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.id = jSONObject.optInt("id");
            this.name = jSONObject.optString("name");
            this.key = jSONObject.optString(com.ximalaya.ting.android.hybridview.e.a.KEY);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        this.key = str;
    }
}
