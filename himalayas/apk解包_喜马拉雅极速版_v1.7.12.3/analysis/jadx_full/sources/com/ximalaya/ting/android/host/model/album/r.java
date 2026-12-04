package com.ximalaya.ting.android.host.model.album;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class r implements Serializable {
    public static final String REC_REASON_TYPE_RECSYS = "RECSYS";
    public static final String REC_REASON_TYPE_TAG = "TAG";
    private static final long serialVersionUID = 1;
    private String recReason;
    private String recReasonType;
    private String recSrc;
    private String recTrack;

    public String getRecReason() {
        return this.recReason;
    }

    public void setRecReason(String str) {
        this.recReason = str;
    }

    public String getRecSrc() {
        return this.recSrc;
    }

    public void setRecSrc(String str) {
        this.recSrc = str;
    }

    public String getRecTrack() {
        return this.recTrack;
    }

    public void setRecTrack(String str) {
        this.recTrack = str;
    }

    public String getRecReasonType() {
        return this.recReasonType;
    }

    public void setRecReasonType(String str) {
        this.recReasonType = str;
    }
}
