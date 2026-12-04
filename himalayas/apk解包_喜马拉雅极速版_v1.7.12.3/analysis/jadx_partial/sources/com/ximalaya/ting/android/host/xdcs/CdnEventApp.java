package com.ximalaya.ting.android.host.xdcs;

import android.support.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class CdnEventApp extends EventRecordApp {
    private CdnUserAppInfo props;
    private String spanId;
    private String traceId;
    private String type;

    public CdnUserAppInfo getProps() {
        return this.props;
    }

    public void setProps(CdnUserAppInfo cdnUserAppInfo) {
        this.props = cdnUserAppInfo;
    }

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
        return "CdnEventApp [props=" + this.props + ", type=" + this.type + ", traceId=" + this.traceId + ", spanId=" + this.spanId + "]";
    }
}
