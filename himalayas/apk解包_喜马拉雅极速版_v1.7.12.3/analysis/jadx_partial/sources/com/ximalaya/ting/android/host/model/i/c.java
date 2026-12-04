package com.ximalaya.ting.android.host.model.i;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    public long createdAt;
    public int forDevice;
    public int id;
    public boolean isShow;
    public String logo;
    public int orderNum;
    public String subtitle;
    public String title;
    public long updatedAt;
    public String url;

    public c() {
        this.url = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        this.forDevice = 1;
    }

    public c(int i, String str, String str2, String str3, String str4, int i2, boolean z, long j, long j2, int i3) {
        this.url = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
        this.forDevice = 1;
        this.id = i;
        this.title = str;
        this.subtitle = str2;
        this.logo = str3;
        this.url = str4;
        this.orderNum = i2;
        this.isShow = z;
        this.createdAt = j;
        this.updatedAt = j2;
        this.forDevice = i3;
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public String getUrl() {
        String str = this.url;
        return str == null ? com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT : str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public int getOrderNum() {
        return this.orderNum;
    }

    public void setOrderNum(int i) {
        this.orderNum = i;
    }

    public boolean isShow() {
        return this.isShow;
    }

    public void setShow(boolean z) {
        this.isShow = z;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(long j) {
        this.createdAt = j;
    }

    public long getUpdatedAt() {
        return this.updatedAt;
    }

    public void setUpdatedAt(long j) {
        this.updatedAt = j;
    }

    public int getForDevice() {
        return this.forDevice;
    }

    public void setForDevice(int i) {
        this.forDevice = i;
    }
}
