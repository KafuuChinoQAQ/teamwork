package com.ximalaya.ting.android.host.model.ad;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private String coverPath;
    private String desc;
    private String linkUrl;
    private int typeId;

    public String getCoverPath() {
        return this.coverPath;
    }

    public void setCoverPath(String str) {
        this.coverPath = str;
    }

    public String getDesc() {
        return this.desc;
    }

    public void setDesc(String str) {
        this.desc = str;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public int getTypeId() {
        return this.typeId;
    }

    public void setTypeId(int i) {
        this.typeId = i;
    }

    public h initBubbleAd(JSONObject jSONObject) {
        if (jSONObject != null) {
            setCoverPath(jSONObject.optString("coverPath"));
            setDesc(jSONObject.optString("desc"));
            setLinkUrl(jSONObject.optString("linkUrl"));
            setTypeId(jSONObject.optInt("typeId"));
        }
        return this;
    }
}
