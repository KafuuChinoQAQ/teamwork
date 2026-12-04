package com.ximalaya.ting.android.player.a;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private String parentSpanId;
    private a props;
    private int seqId;
    private String spanId;
    private String traceId;
    private long ts;
    private String type;
    private String viewId;

    public String getViewId() {
        return this.viewId;
    }

    public String getParentSpanId() {
        return this.parentSpanId;
    }

    public int getSeqId() {
        return this.seqId;
    }

    public String getSpanId() {
        return this.spanId;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public long getTs() {
        return this.ts;
    }

    public void setTs(long j) {
        this.ts = j;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public a getProps() {
        return this.props;
    }

    public void setProps(a aVar) {
        this.props = aVar;
    }

    public String toString() {
        return super.toString() + "CdnEvent [props=" + this.props + "]";
    }
}
