package com.bytedance.sdk.openadsdk.h.f;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2168b = 204800;
    public String c;

    public b a(String str) {
        this.f2167a = str;
        return this;
    }

    public b a(int i) {
        if (i > 0) {
            this.f2168b = i;
        }
        return this;
    }

    public b b(String str) {
        this.c = str;
        return this;
    }

    public String toString() {
        return "VideoUrlModel{url='" + this.f2167a + "', maxPreloadSize=" + this.f2168b + ", fileNameKey='" + this.c + "'}";
    }
}
