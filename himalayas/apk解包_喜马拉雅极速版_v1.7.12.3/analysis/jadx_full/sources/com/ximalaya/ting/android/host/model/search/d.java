package com.ximalaya.ting.android.host.model.search;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private String bookName;

    @com.google.gson.a.c("cover_path")
    private String coverPath;
    private String ebookCategoryName;
    private long id;
    private String itingDetail;
    private String itingRead;
    private long viewCount;

    public d(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setBookName(jSONObject.optString("bookName"));
            setCoverPath(jSONObject.optString("cover_path"));
            setEbookCategoryName(jSONObject.optString("ebookCategoryName"));
            setItingDetail(jSONObject.optString("itingDetail"));
            setItingRead(jSONObject.optString("itingRead"));
            setId(jSONObject.optLong("id"));
            setViewCount(jSONObject.optLong("viewCount"));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public d() {
    }

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public String getBookName() {
        return this.bookName;
    }

    public void setBookName(String str) {
        this.bookName = str;
    }

    public String getEbookCategoryName() {
        return this.ebookCategoryName;
    }

    public void setEbookCategoryName(String str) {
        this.ebookCategoryName = str;
    }

    public String getItingDetail() {
        return this.itingDetail;
    }

    public void setItingDetail(String str) {
        this.itingDetail = str;
    }

    public String getItingRead() {
        return this.itingRead;
    }

    public void setItingRead(String str) {
        this.itingRead = str;
    }

    public String getCoverPath() {
        return this.coverPath;
    }

    public void setCoverPath(String str) {
        this.coverPath = str;
    }

    public long getViewCount() {
        return this.viewCount;
    }

    public void setViewCount(long j) {
        this.viewCount = j;
    }
}
