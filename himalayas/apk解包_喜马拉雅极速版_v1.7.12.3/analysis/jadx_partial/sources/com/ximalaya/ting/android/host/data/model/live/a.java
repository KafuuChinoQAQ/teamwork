package com.ximalaya.ting.android.host.data.model.live;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static final int ITEM_BLANK = 1;
    public static final int ITEM_DONW = 2;
    public static final int ITEM_NORMAL = 0;
    public static final int ITEM_UP = 3;
    private int id = -1;
    private String name;
    private int showKind;

    public a(String str) {
        this.showKind = 1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            setId(jSONObject.getInt("id"));
            setName(jSONObject.getString("name"));
            if (this.name != null && !"".equals(this.name) && this.id != -1) {
                this.showKind = 0;
            } else {
                this.showKind = 1;
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public a(int i) {
        this.showKind = 1;
        this.showKind = i;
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

    public int getShowKind() {
        return this.showKind;
    }
}
