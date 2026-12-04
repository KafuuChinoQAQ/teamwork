package com.ximalaya.ting.android.host.model.search;

import com.coloros.mcssdk.mode.Message;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    private int breakSecond;
    private int id;
    private String title;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getBreakSecond() {
        return this.breakSecond;
    }

    public void setBreakSecond(int i) {
        this.breakSecond = i;
    }

    public k(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setTitle(jSONObject.optString(Message.TITLE));
            setBreakSecond(jSONObject.optInt("breakSecond"));
            setId(jSONObject.optInt("id"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }
}
