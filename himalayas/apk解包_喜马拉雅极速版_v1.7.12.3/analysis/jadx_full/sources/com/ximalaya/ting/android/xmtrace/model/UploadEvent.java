package com.ximalaya.ting.android.xmtrace.model;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UploadEvent extends BaseModel {
    public static final String MANUAL_TRACE_SERVICE_ID = "manualTrace";
    public String bundle;
    public String bundleVersion;
    public int cid;
    public long clientTime;
    public int dataId;
    public List<ConfigModel.GRes> gres;
    public boolean isManual;
    public int metaId;
    public Map<String, String> props;
    public long seq;
    public String serviceId;
    public long sessionId;
    public transient boolean uploadAtOnce;

    public UploadEvent(String str, long j, int i, int i2, Map<String, String> map, boolean z, long j2, List<ConfigModel.GRes> list, long j3, int i3) {
        this.serviceId = str;
        this.clientTime = j;
        this.dataId = i;
        this.metaId = i2;
        this.props = map;
        this.isManual = z;
        this.sessionId = j2;
        this.gres = list;
        this.seq = j3;
        this.cid = i3;
    }

    public void setServiceId(String str) {
        this.serviceId = str;
    }

    public void setClientTime(long j) {
        this.clientTime = j;
    }

    public void setDataId(int i) {
        this.dataId = i;
    }

    public void setProps(Map<String, String> map) {
        this.props = map;
    }

    public void setBundle(String str) {
        this.bundle = str;
    }

    public void setBundleVersion(String str) {
        this.bundleVersion = str;
    }

    public void setMetaId(int i) {
        this.metaId = i;
    }

    public void setSessionId(long j) {
        this.sessionId = j;
    }

    public void setCid(int i) {
        this.cid = i;
    }

    public int getDataId() {
        return this.dataId;
    }

    public boolean isManual() {
        return this.isManual;
    }

    public void setUploadAtOnce(boolean z) {
        this.uploadAtOnce = z;
    }

    public boolean isUploadAtOnce() {
        return this.uploadAtOnce;
    }
}
