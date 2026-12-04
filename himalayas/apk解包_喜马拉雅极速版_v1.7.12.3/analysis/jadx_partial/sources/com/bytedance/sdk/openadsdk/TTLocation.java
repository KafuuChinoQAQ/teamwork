package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: classes.dex */
public class TTLocation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f1338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f1339b;

    public TTLocation(double d, double d2) {
        this.f1338a = 0.0d;
        this.f1339b = 0.0d;
        this.f1338a = d;
        this.f1339b = d2;
    }

    public double getLatitude() {
        return this.f1338a;
    }

    public void setLatitude(double d) {
        this.f1338a = d;
    }

    public double getLongitude() {
        return this.f1339b;
    }

    public void setLongitude(double d) {
        this.f1339b = d;
    }
}
