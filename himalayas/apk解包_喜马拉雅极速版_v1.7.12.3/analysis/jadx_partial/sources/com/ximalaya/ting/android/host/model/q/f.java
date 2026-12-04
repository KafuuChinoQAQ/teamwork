package com.ximalaya.ting.android.host.model.q;

import com.coloros.mcssdk.mode.Message;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private int count;
    private List<g> list;
    private int ret;
    private String title;

    public f(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.ret = jSONObject.optInt("ret", -1);
            this.count = jSONObject.optInt("count", 0);
            this.title = jSONObject.optString(Message.TITLE);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("list");
            if (jSONArrayOptJSONArray != null) {
                this.list = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.list.add(new g(jSONArrayOptJSONArray.getString(i)));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getRet() {
        return this.ret;
    }

    public void setRet(int i) {
        this.ret = i;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public List<g> getList() {
        return this.list;
    }

    public void setList(List<g> list) {
        this.list = list;
    }
}
