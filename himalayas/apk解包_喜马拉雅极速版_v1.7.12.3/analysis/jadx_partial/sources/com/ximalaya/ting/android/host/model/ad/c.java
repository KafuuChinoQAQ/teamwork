package com.ximalaya.ting.android.host.model.ad;

/* JADX INFO: loaded from: classes2.dex */
public class c extends g {
    public static final String TYPE_TOUTIAO_CLICK = "click";
    public static final String TYPE_TOUTIAO_NO_AD = "noAd";
    public static final String TYPE_TOUTIAO_REQUEST_SDK = "requestAd";
    public static final String TYPE_TOUTIAO_SHOW = "show";
    public static final String TYPE_TOUTIAO_SHOW_READY = "showReady";
    private String adSource;
    private String appId;
    private String toutiaoType;

    public c(String str, String str2) {
        this.adSource = "10014";
        this.appId = "1463";
        setPositionName(str);
        this.toutiaoType = str2;
    }

    public c(String str, String str2, int i) {
        this.adSource = "10014";
        this.appId = "1463";
        setPositionName(str);
        this.toutiaoType = str2;
        this.adSource = i + "";
    }

    public String getToutiaoType() {
        return this.toutiaoType;
    }

    public void setToutiaoType(String str) {
        this.toutiaoType = str;
    }
}
