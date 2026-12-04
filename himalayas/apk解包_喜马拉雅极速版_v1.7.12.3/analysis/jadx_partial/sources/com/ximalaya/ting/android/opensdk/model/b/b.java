package com.ximalaya.ting.android.opensdk.model.b;

import com.google.gson.a.c;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    @c("content_type")
    private String contentType;

    @c("id")
    private long dataId;
    private String title;

    public long getDataId() {
        return this.dataId;
    }

    public void setDataId(long j) {
        this.dataId = j;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContentType() {
        return this.contentType;
    }

    public void setContentType(String str) {
        this.contentType = str;
    }

    public String toString() {
        return "RankItem [dataId=" + this.dataId + ", title=" + this.title + ", contentType=" + this.contentType + "]";
    }
}
