package com.ximalaya.ting.android.host.model.setting;

import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    @com.google.gson.a.c("buttonText")
    private String buttonText;

    @com.google.gson.a.c("tips")
    private String tips;

    @com.google.gson.a.c(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)
    private String url;

    @com.google.gson.a.c("vipCouponButtonText")
    private String vipCouponButtonText;

    @com.google.gson.a.c("vipCouponButtonUrl")
    private String vipCouponButtonUrl;

    public String getTips() {
        return this.tips;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getUrl() {
        return this.url;
    }

    public void setTips(String str) {
        this.tips = str;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public String getVipCouponButtonText() {
        return this.vipCouponButtonText;
    }

    public String getVipCouponButtonUrl() {
        return this.vipCouponButtonUrl;
    }
}
