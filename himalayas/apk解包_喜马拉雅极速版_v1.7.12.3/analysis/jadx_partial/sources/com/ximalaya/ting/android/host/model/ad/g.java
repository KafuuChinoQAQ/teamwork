package com.ximalaya.ting.android.host.model.ad;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private String adItemId;
    private Integer finishSeconds;
    private String logType;
    private String positionName;
    private Integer totalSeconds;

    public g() {
    }

    public g(g gVar) {
        this.adItemId = gVar.adItemId;
        this.logType = gVar.logType;
        this.positionName = gVar.positionName;
        this.totalSeconds = gVar.totalSeconds;
        this.finishSeconds = gVar.finishSeconds;
        if (this.finishSeconds.intValue() > this.totalSeconds.intValue()) {
            this.finishSeconds = this.totalSeconds;
        }
    }

    public String getAdItemId() {
        return this.adItemId;
    }

    public void setAdItemId(String str) {
        this.adItemId = str;
    }

    public Integer getTotalSeconds() {
        return this.totalSeconds;
    }

    public void setTotalSeconds(Integer num) {
        this.totalSeconds = num;
    }

    public Integer getFinishSeconds() {
        return this.finishSeconds;
    }

    public void setFinishSeconds(Integer num) {
        this.finishSeconds = num;
    }

    public String getLogType() {
        return this.logType;
    }

    public void setLogType(String str) {
        this.logType = str;
    }

    public String getPositionName() {
        return this.positionName;
    }

    public void setPositionName(String str) {
        this.positionName = str;
    }
}
