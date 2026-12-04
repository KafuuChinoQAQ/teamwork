package com.ximalaya.ting.android.opensdk.model.live.a;

import com.google.gson.a.c;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    @c("created_at")
    private long createdAt;

    @c("province_code")
    private long provinceCode;

    @c("id")
    private long provinceId;

    @c("province_name")
    private String provinceName;

    public long getProvinceId() {
        return this.provinceId;
    }

    public void setProvinceId(long j) {
        this.provinceId = j;
    }

    public long getProvinceCode() {
        return this.provinceCode;
    }

    public void setProvinceCode(long j) {
        this.provinceCode = j;
    }

    public String getProvinceName() {
        return this.provinceName;
    }

    public void setProvinceName(String str) {
        this.provinceName = str;
    }

    public long getCreatedAt() {
        return this.createdAt;
    }

    public void setCreatedAt(long j) {
        this.createdAt = j;
    }
}
