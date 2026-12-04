package com.ximalaya.ting.android.host.xdcs;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private String spanId;
    private String traceId;
    private String type;

    public String getSpanId() {
        return this.spanId;
    }

    public void setSpanId(String str) {
        this.spanId = str;
    }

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
        return "BaseEventKd [type=" + this.type + ", traceId=" + this.traceId + ", spanId=" + this.spanId + "]";
    }
}
