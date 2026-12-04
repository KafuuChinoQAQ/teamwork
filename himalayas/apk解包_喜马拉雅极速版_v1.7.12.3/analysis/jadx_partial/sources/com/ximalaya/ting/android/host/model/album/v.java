package com.ximalaya.ting.android.host.model.album;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class v {

    @com.google.gson.a.c(value = "metadataList", zk = {"metadataValueList"})
    private List<com.ximalaya.ting.android.host.model.search.i> metadataList;
    private int tagId;
    private String tagName;

    public int getTagId() {
        return this.tagId;
    }

    public void setTagId(int i) {
        this.tagId = i;
    }

    public String getTagName() {
        return this.tagName;
    }

    public void setTagName(String str) {
        this.tagName = str;
    }

    public List<com.ximalaya.ting.android.host.model.search.i> getMetadataList() {
        return this.metadataList;
    }

    public void setMetadataList(List<com.ximalaya.ting.android.host.model.search.i> list) {
        this.metadataList = list;
    }
}
