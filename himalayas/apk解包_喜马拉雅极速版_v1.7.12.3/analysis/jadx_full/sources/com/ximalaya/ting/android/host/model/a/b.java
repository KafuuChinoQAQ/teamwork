package com.ximalaya.ting.android.host.model.a;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private int albumId;
    private int id;
    private int status;
    private String tag;
    private int type;
    private int uid;
    private String url;
    private String urlLarge;
    private String urlMiddle;
    private String urlSmall;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public int getAlbumId() {
        return this.albumId;
    }

    public void setAlbumId(int i) {
        this.albumId = i;
    }

    public int getUid() {
        return this.uid;
    }

    public void setUid(int i) {
        this.uid = i;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getUrlSmall() {
        return this.urlSmall;
    }

    public void setUrlSmall(String str) {
        this.urlSmall = str;
    }

    public String getUrlMiddle() {
        return this.urlMiddle;
    }

    public void setUrlMiddle(String str) {
        this.urlMiddle = str;
    }

    public String getUrlLarge() {
        return this.urlLarge;
    }

    public void setUrlLarge(String str) {
        this.urlLarge = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getStatus() {
        return this.status;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public String getBigPath() {
        if (!TextUtils.isEmpty(getUrlLarge())) {
            return getUrlLarge();
        }
        if (!TextUtils.isEmpty(getUrlMiddle())) {
            return getUrlMiddle();
        }
        if (!TextUtils.isEmpty(getUrl())) {
            return getUrl();
        }
        if (TextUtils.isEmpty(getUrlSmall())) {
            return null;
        }
        return getUrlSmall();
    }

    public String getSmallPath() {
        if (!TextUtils.isEmpty(getUrlSmall())) {
            return getUrlSmall();
        }
        if (!TextUtils.isEmpty(getUrlMiddle())) {
            return getUrlMiddle();
        }
        if (!TextUtils.isEmpty(getUrl())) {
            return getUrl();
        }
        if (TextUtils.isEmpty(getUrlLarge())) {
            return null;
        }
        return getUrlLarge();
    }

    public String getMiddlePath() {
        if (!TextUtils.isEmpty(getUrlMiddle())) {
            return getUrlMiddle();
        }
        if (!TextUtils.isEmpty(getUrlSmall())) {
            return getUrlSmall();
        }
        if (!TextUtils.isEmpty(getUrl())) {
            return getUrl();
        }
        if (TextUtils.isEmpty(getUrlLarge())) {
            return null;
        }
        return getUrlLarge();
    }
}
