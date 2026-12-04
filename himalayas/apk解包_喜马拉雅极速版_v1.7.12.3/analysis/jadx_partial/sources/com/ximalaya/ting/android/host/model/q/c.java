package com.ximalaya.ting.android.host.model.q;

import com.ximalaya.ting.android.xmtrace.model.Event;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private List<f> data;
    private com.ximalaya.ting.android.host.model.r.a focusImageList;
    private String msg;
    private int ret;

    public c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.ret = jSONObject.optInt("ret", -1);
            this.msg = jSONObject.optString("msg", "");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(Event.DATA_TYPE_NORMAL);
            if (jSONArrayOptJSONArray != null) {
                this.data = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    this.data.add(new f(jSONArrayOptJSONArray.getString(i)));
                }
            }
            this.focusImageList = new com.ximalaya.ting.android.host.model.r.a(jSONObject.optString("focusImages"));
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

    public String getMsg() {
        return this.msg;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public com.ximalaya.ting.android.host.model.r.a getFocusImageList() {
        return this.focusImageList;
    }

    public void setFocusImageList(com.ximalaya.ting.android.host.model.r.a aVar) {
        this.focusImageList = aVar;
    }

    public List<f> getData() {
        return this.data;
    }

    public void setData(List<f> list) {
        this.data = list;
    }
}
