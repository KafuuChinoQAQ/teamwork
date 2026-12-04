package com.ximalaya.ting.android.host.model.b;

import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    @com.google.gson.a.c("isShowEntrance")
    private boolean isShowEntrance;

    @com.google.gson.a.c(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)
    private String url;

    public boolean isShowEntrance() {
        return this.isShowEntrance;
    }

    public void setShowEntrance(boolean z) {
        this.isShowEntrance = z;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
