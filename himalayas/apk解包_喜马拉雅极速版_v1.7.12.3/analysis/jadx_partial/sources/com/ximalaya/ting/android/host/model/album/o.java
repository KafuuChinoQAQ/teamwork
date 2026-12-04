package com.ximalaya.ting.android.host.model.album;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class o {
    private String grouponAlbumDisplayPrice;
    private double grouponAlbumPrice;
    private String grouponPageUrl;

    public String getGrouponAlbumDisplayPrice() {
        return this.grouponAlbumDisplayPrice;
    }

    public void setGrouponAlbumDisplayPrice(String str) {
        this.grouponAlbumDisplayPrice = str;
    }

    public double getGrouponAlbumPrice() {
        return this.grouponAlbumPrice;
    }

    public void setGrouponAlbumPrice(double d) {
        this.grouponAlbumPrice = d;
    }

    public String getGrouponPageUrl() {
        return this.grouponPageUrl;
    }

    public void setGrouponPageUrl(String str) {
        this.grouponPageUrl = str;
    }

    public o initGrouponInfo(JSONObject jSONObject) {
        if (jSONObject != null) {
            setGrouponAlbumDisplayPrice(jSONObject.optString("grouponAlbumDisplayPrice"));
            setGrouponAlbumPrice(jSONObject.optDouble("grouponAlbumPrice"));
            setGrouponPageUrl(jSONObject.optString("grouponPageUrl"));
        }
        return this;
    }
}
