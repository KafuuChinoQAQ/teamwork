package com.ximalaya.ting.android.host.xdcs;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private String traceId;
    private String type;

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }

    public String toString() {
        return "BaseEvent2 [type=" + this.type + ", traceId=" + this.traceId + "]";
    }
}
