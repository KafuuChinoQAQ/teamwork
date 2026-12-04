package com.ximalaya.ting.android.host.model.album;

import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class q<T> {

    @com.google.gson.a.c(value = "pageId", zk = {"pageNo"})
    private int pageNo;

    @com.google.gson.a.c("pageSize")
    private int pageSize;

    @com.google.gson.a.c(value = "result", zk = {"list"})
    private List<T> result;

    @com.google.gson.a.c("totalCount")
    private int totalCount;

    @com.google.gson.a.c(value = "totalPage", zk = {"maxPageId"})
    private int totalPage;

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public int getPageNo() {
        return this.pageNo;
    }

    public void setPageNo(int i) {
        this.pageNo = i;
    }

    public int getTotalPage() {
        return this.totalPage;
    }

    public void setTotalPage(int i) {
        this.totalPage = i;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    public List<T> getResult() {
        return this.result;
    }

    public void setResult(List<T> list) {
        this.result = list;
    }

    public boolean hasMore() {
        return this.pageNo < this.totalPage;
    }

    public static <T> q<T> parsePageList(JSONObject jSONObject, Class<T> cls) {
        Object objFromJson;
        if (jSONObject == null) {
            return null;
        }
        q<T> qVar = new q<>();
        qVar.setPageSize(jSONObject.optInt("pageSize"));
        qVar.setTotalPage(jSONObject.optInt("totalPage"));
        qVar.setTotalCount(jSONObject.optInt("totalCount"));
        qVar.setPageNo(jSONObject.optInt(jSONObject.has("pageId") ? "pageId" : "pageNo"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(jSONObject.has("result") ? "result" : "list");
        if (jSONArrayOptJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString) && (objFromJson = new Gson().fromJson(strOptString, (Class<Object>) cls)) != null) {
                    arrayList.add(objFromJson);
                }
            }
            qVar.setResult(arrayList);
        }
        return qVar;
    }
}
