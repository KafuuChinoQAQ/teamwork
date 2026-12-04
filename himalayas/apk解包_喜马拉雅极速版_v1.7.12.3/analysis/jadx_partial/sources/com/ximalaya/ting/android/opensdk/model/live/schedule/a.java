package com.ximalaya.ting.android.opensdk.model.live.schedule;

import com.google.gson.a.c;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    @c("avatar_url")
    private String avatarUrl;

    @c("id")
    private long liveAnnouncerId;

    @c("nickname")
    private String nickName;

    public long getLiveAnnouncerId() {
        return this.liveAnnouncerId;
    }

    public void setLiveAnnouncerId(long j) {
        this.liveAnnouncerId = j;
    }

    public String getNickName() {
        return this.nickName;
    }

    public void setNickName(String str) {
        this.nickName = str;
    }

    public String getAvatarUrl() {
        return this.avatarUrl;
    }

    public void setAvatarUrl(String str) {
        this.avatarUrl = str;
    }
}
