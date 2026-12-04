package com.ximalaya.ting.android.host.data.model.live;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    @com.google.gson.a.c("cityId")
    private int cityId;

    @com.google.gson.a.c("cityName")
    private String cityName;

    @com.google.gson.a.c("countryCode")
    private int countryCode;

    @com.google.gson.a.c("countryName")
    private String countryName;

    @com.google.gson.a.c("provinceCode")
    private int provinceCode;

    @com.google.gson.a.c("provinceName")
    private String provinceName;

    public int getCountryCode() {
        return this.countryCode;
    }

    public void setCountryCode(int i) {
        this.countryCode = i;
    }

    public String getCountryName() {
        return this.countryName;
    }

    public void setCountryName(String str) {
        this.countryName = str;
    }

    public int getProvinceCode() {
        return this.provinceCode;
    }

    public void setProvinceCode(int i) {
        this.provinceCode = i;
    }

    public String getProvinceName() {
        return this.provinceName;
    }

    public void setProvinceName(String str) {
        this.provinceName = str;
    }

    public int getCityId() {
        return this.cityId;
    }

    public void setCityId(int i) {
        this.cityId = i;
    }

    public String getCityName() {
        return this.cityName;
    }

    public void setCityName(String str) {
        this.cityName = str;
    }
}
