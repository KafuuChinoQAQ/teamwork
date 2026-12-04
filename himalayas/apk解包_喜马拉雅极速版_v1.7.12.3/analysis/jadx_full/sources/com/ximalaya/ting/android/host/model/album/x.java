package com.ximalaya.ting.android.host.model.album;

import com.tencent.smtt.sdk.TbsVideoCacheTask;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class x {

    @com.google.gson.a.c("bubbleContent")
    public String bubbleContent;

    @com.google.gson.a.c("isShowButton")
    public boolean isShowCheckInShareButton;

    @com.google.gson.a.c(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL)
    public String url;

    public x(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.isShowCheckInShareButton = jSONObject.optBoolean("isShowButton");
        this.url = jSONObject.optString(TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_URL);
        this.bubbleContent = jSONObject.optString("bubbleContent");
    }
}
