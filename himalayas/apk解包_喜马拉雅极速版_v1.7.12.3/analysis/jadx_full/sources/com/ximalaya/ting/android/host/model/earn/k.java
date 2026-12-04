package com.ximalaya.ting.android.host.model.earn;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class k {

    @com.google.gson.a.c("image")
    public String image;

    @com.google.gson.a.c("reward")
    public String reward;

    @com.google.gson.a.c("status")
    public boolean status;

    public boolean isNoLoginGuideCanShow() {
        if (TextUtils.isEmpty(this.image) || com.ximalaya.ting.android.host.manager.a.c.SI()) {
            return false;
        }
        return this.status;
    }

    public boolean isHasLoginGuideCanShow() {
        if (!TextUtils.isEmpty(this.reward) && com.ximalaya.ting.android.host.manager.a.c.SI()) {
            return this.status;
        }
        return false;
    }
}
