package com.ximalaya.ting.android.host.model.search;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f extends com.ximalaya.ting.android.opensdk.model.c.b {

    @com.google.gson.a.c(com.ximalaya.ting.lite.main.model.album.h.RECOMMEND_TYPE_KEYWORD)
    private String keyword;

    @com.google.gson.a.c("recallCount")
    private int recallCount;

    public f() {
    }

    public f(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setHighlightKeyword(jSONObject.optString("highlightKeyword"));
            setQueryId(jSONObject.optLong("id"));
            setKeyword(jSONObject.optString(com.ximalaya.ting.lite.main.model.album.h.RECOMMEND_TYPE_KEYWORD));
            setRecallCount(jSONObject.optInt("recallCount"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.ximalaya.ting.android.opensdk.model.c.b
    public String getKeyword() {
        return this.keyword;
    }

    @Override // com.ximalaya.ting.android.opensdk.model.c.b
    public void setKeyword(String str) {
        this.keyword = str;
    }

    public int getRecallCount() {
        return this.recallCount;
    }

    public void setRecallCount(int i) {
        this.recallCount = i;
    }
}
