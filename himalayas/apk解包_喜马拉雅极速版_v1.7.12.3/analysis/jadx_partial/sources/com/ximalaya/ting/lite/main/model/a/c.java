package com.ximalaya.ting.lite.main.model.a;

import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    @com.google.gson.a.c("icon")
    public String icon;

    @com.google.gson.a.c("isEnterNeedLogin")
    public boolean isEnterNeedLogin;

    @com.google.gson.a.c("isLinkNeedTimeStamp")
    public boolean isLinkNeedTimeStamp;

    @com.google.gson.a.c("labelText")
    public String labelText;

    @com.google.gson.a.c(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)
    private String linkUrl;

    @com.google.gson.a.c(Message.TITLE)
    public String title;

    public boolean isShowLabel() {
        return !TextUtils.isEmpty(this.labelText);
    }

    public boolean checkParams() {
        return (TextUtils.isEmpty(this.title) || TextUtils.isEmpty(this.icon) || TextUtils.isEmpty(this.linkUrl)) ? false : true;
    }

    public String getTrackUrl() {
        return this.linkUrl;
    }

    public String getLinkUrl() {
        if (TextUtils.isEmpty(this.linkUrl)) {
            return "";
        }
        if (this.isLinkNeedTimeStamp && (this.linkUrl.startsWith("http") || this.linkUrl.startsWith("https"))) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.linkUrl);
            sb.append(this.linkUrl.endsWith("/") ? "ts-" : "/ts-");
            sb.append(System.currentTimeMillis());
            return sb.toString();
        }
        return this.linkUrl;
    }
}
