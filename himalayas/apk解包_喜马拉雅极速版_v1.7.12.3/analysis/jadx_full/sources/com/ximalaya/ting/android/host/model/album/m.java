package com.ximalaya.ting.android.host.model.album;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private int metadataValueId;
    private int tagId;
    private String tagName;

    public m(String str, int i, int i2) {
        this.tagId = i;
        this.tagName = str;
        this.metadataValueId = i2;
    }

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

    public int getMetadataValueId() {
        return this.metadataValueId;
    }

    public void setMetadataValueId(int i) {
        this.metadataValueId = i;
    }
}
