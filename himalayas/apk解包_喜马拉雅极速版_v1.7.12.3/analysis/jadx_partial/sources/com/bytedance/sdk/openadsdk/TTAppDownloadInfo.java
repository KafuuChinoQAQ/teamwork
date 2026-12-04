package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: classes.dex */
public class TTAppDownloadInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f1332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1333b;
    private long c;
    private long d;
    private String e;
    private String f;

    public long getId() {
        return this.f1332a;
    }

    public void setId(long j) {
        this.f1332a = j;
    }

    public int getInternalStatusKey() {
        return this.f1333b;
    }

    public void setInternalStatusKey(int i) {
        this.f1333b = i;
    }

    public long getTotalBytes() {
        return this.c;
    }

    public void setTotalBytes(long j) {
        this.c = j;
    }

    public long getCurrBytes() {
        return this.d;
    }

    public void setCurrBytes(long j) {
        this.d = j;
    }

    public String getFileName() {
        return this.e;
    }

    public void setFileName(String str) {
        this.e = str;
    }

    public String getAppName() {
        return this.f;
    }

    public void setAppName(String str) {
        this.f = str;
    }
}
