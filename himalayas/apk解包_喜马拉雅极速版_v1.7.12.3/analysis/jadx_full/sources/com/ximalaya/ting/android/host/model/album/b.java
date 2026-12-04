package com.ximalaya.ting.android.host.model.album;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private List<a> list;
    private int maxPageId;
    private int pageId;
    private int pageSize;
    private int totalCount;

    public int getPageId() {
        return this.pageId;
    }

    public void setPageId(int i) {
        this.pageId = i;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public int getMaxPageId() {
        return this.maxPageId;
    }

    public void setMaxPageId(int i) {
        this.maxPageId = i;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    public List<a> getList() {
        return this.list;
    }

    public void setList(List<a> list) {
        this.list = list;
    }

    public b() {
    }

    public b(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null) {
            return;
        }
        if (jSONObject.has("pageId")) {
            setPageId(jSONObject.optInt("pageId", -1));
        }
        if (jSONObject.has("pageSize")) {
            setPageSize(jSONObject.optInt("pageSize", -1));
        }
        if (jSONObject.has("maxPageId")) {
            setMaxPageId(jSONObject.optInt("pageSize", -1));
        }
        if (jSONObject.has("totalCount")) {
            setTotalCount(jSONObject.optInt("totalCount", -1));
        }
        if (!jSONObject.has("list") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("list")) == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        this.list = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                this.list.add(new a(jSONArrayOptJSONArray.getJSONObject(i)));
            } catch (JSONException e) {
                com.ximalaya.ting.android.xmutil.d.e("AlbumComment", com.ximalaya.ting.android.player.a.d.r(e));
            }
        }
    }
}
