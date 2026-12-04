package com.cmcm.cmgame.gamedata.b;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @com.google.gson.a.c("banner_id")
    private String bannerId;

    @com.google.gson.a.c("full_video_id")
    private String fullVideoId;

    @com.google.gson.a.c("inter_end_id")
    private final String interEndId;

    @com.google.gson.a.c("inter_id")
    private final String interId;

    @com.google.gson.a.c("native_banner_id")
    private String native_banner_id;

    @com.google.gson.a.c("reward_video_id")
    private String rewardVideoId;

    @com.google.gson.a.c("loading_native_id")
    private String loading_native_id = "";

    @com.google.gson.a.c("express_banner_id")
    private String expressBannerId = "";

    @com.google.gson.a.c("express_interaction_id")
    private String expressInteractionId = "";

    public final String getRewardVideoId() {
        return this.rewardVideoId;
    }

    public final void setRewardVideoId(String str) {
        this.rewardVideoId = str;
    }

    public final String getFullVideoId() {
        return this.fullVideoId;
    }

    public final void setFullVideoId(String str) {
        this.fullVideoId = str;
    }

    public final String getBannerId() {
        return this.bannerId;
    }

    public final void setBannerId(String str) {
        this.bannerId = str;
    }

    public final String getInterId() {
        return this.interId;
    }

    public final String getInterEndId() {
        return this.interEndId;
    }

    public final String getNative_banner_id() {
        return this.native_banner_id;
    }

    public final void setNative_banner_id(String str) {
        this.native_banner_id = str;
    }

    public final String getLoading_native_id() {
        return this.loading_native_id;
    }

    public final void setLoading_native_id(String str) {
        this.loading_native_id = str;
    }

    public final String getExpressBannerId() {
        return this.expressBannerId;
    }

    public final void setExpressBannerId(String str) {
        this.expressBannerId = str;
    }

    public final String getExpressInteractionId() {
        return this.expressInteractionId;
    }

    public final void setExpressInteractionId(String str) {
        this.expressInteractionId = str;
    }
}
