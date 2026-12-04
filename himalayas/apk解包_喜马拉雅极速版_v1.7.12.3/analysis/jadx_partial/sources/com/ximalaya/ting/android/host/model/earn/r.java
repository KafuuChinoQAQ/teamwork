package com.ximalaya.ting.android.host.model.earn;

import com.sina.weibo.sdk.auth.Oauth2AccessToken;

/* JADX INFO: loaded from: classes2.dex */
public class r {

    @com.google.gson.a.c("activtyId")
    public String activtyId;

    @com.google.gson.a.c("currentTimeMillis")
    public String currentTimeMillis;

    @com.google.gson.a.c("showBall")
    public boolean isCanCreateCoin;

    @com.google.gson.a.c("generateTime")
    public long lastTimeMillis;

    @com.google.gson.a.c(com.ximalaya.ting.android.hybridview.e.a.a.cIe)
    public String signature;

    @com.google.gson.a.c("nativeListenTime")
    public int totalListenTime;

    @com.google.gson.a.c(Oauth2AccessToken.KEY_UID)
    public String uid;
}
