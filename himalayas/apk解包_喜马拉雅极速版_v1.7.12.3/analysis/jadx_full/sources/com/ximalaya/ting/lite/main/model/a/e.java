package com.ximalaya.ting.lite.main.model.a;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class e {

    @com.google.gson.a.c("image")
    public String image;

    @com.google.gson.a.c("name")
    public String name;

    @com.google.gson.a.c("showTimesOneDay")
    public int showTimesOneDay;

    @com.google.gson.a.c("targetUrl")
    public String targetUrl;

    public boolean checkParams() {
        return (TextUtils.isEmpty(this.targetUrl) || TextUtils.isEmpty(this.image)) ? false : true;
    }
}
