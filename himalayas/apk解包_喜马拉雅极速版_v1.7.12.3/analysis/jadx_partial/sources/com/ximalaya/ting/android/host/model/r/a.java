package com.ximalaya.ting.android.host.model.r;

import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.google.gson.a.c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    @c("list")
    private List<com.ximalaya.ting.android.host.model.q.a> list;

    @c(Message.TITLE)
    private String title;
    private final String TITLE = Message.TITLE;
    private final String LIST = "list";

    public a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject = null;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (jSONObject == null) {
            return;
        }
        this.list = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.list.add(new com.ximalaya.ting.android.host.model.q.a(jSONArrayOptJSONArray.optString(i)));
            }
        }
    }

    public a(JSONArray jSONArray) {
        if (jSONArray != null) {
            this.list = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                this.list.add(new com.ximalaya.ting.android.host.model.q.a(jSONArray.optString(i)));
            }
        }
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public List<com.ximalaya.ting.android.host.model.q.a> getList() {
        return this.list;
    }

    public void setList(List<com.ximalaya.ting.android.host.model.q.a> list) {
        this.list = list;
    }
}
