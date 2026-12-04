package com.ximalaya.ting.android.host.model.b;

import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    @com.google.gson.a.c("isShowMicroLessonEntrance")
    private boolean isShowMicroLessonEntrance;

    @com.google.gson.a.c(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)
    private String url;

    public boolean isShowMicroLessonEntrance() {
        return this.isShowMicroLessonEntrance;
    }

    public void setShowMicroLessonEntrance(boolean z) {
        this.isShowMicroLessonEntrance = z;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
