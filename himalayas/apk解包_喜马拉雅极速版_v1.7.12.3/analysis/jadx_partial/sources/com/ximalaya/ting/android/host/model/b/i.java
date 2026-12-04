package com.ximalaya.ting.android.host.model.b;

import com.coloros.mcssdk.mode.Message;

/* JADX INFO: loaded from: classes2.dex */
public class i {

    @com.google.gson.a.c("icon")
    private String icon;

    @com.google.gson.a.c("link")
    private String link;

    @com.google.gson.a.c("status")
    private String status;

    @com.google.gson.a.c("subtitle")
    private String subtitle;

    @com.google.gson.a.c(Message.TITLE)
    private String title;

    public String getTitle() {
        return this.title;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getLink() {
        return this.link;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getStatus() {
        return this.status;
    }
}
