package com.ximalaya.ting.android.host.model.b;

import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes2.dex */
public class l {

    @com.google.gson.a.c("checkInReminder")
    private String checkInReminder;

    @com.google.gson.a.c("checkInReward")
    private String checkInReward;

    @com.google.gson.a.c("iconPath")
    private String iconPath;

    @com.google.gson.a.c("playDuration")
    private long playDuration;

    @com.google.gson.a.c("rewardType")
    private int rewardType;

    @com.google.gson.a.c("serverDate")
    private String serverDate;

    @com.google.gson.a.c(com.ximalaya.ting.android.hybridview.e.a.a.cIe)
    private String signature;

    @com.google.gson.a.c(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)
    private String url;

    public String getIconPath() {
        return this.iconPath;
    }

    public String getCheckInReminder() {
        return this.checkInReminder;
    }

    public String getCheckInReward() {
        return this.checkInReward;
    }

    public String getServerDate() {
        return this.serverDate;
    }

    public void setServerDate(String str) {
        this.serverDate = str;
    }

    public long getPlayDuration() {
        return this.playDuration;
    }

    public void setPlayDuration(long j) {
        this.playDuration = j;
    }

    public String getSignature() {
        return this.signature;
    }

    public void setSignature(String str) {
        this.signature = str;
    }

    public int getRewardType() {
        return this.rewardType;
    }

    public void setRewardType(int i) {
        this.rewardType = i;
    }

    public String getJumpUrl() {
        return this.url;
    }

    public void setJumpUrl(String str) {
        this.url = str;
    }
}
