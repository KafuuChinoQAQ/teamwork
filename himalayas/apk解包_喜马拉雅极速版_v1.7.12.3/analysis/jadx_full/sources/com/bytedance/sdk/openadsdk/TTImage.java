package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: classes.dex */
public class TTImage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1337b;
    private String c;

    public TTImage(int i, int i2, String str) {
        this.f1336a = i;
        this.f1337b = i2;
        this.c = str;
    }

    public int getHeight() {
        return this.f1336a;
    }

    public int getWidth() {
        return this.f1337b;
    }

    public String getImageUrl() {
        return this.c;
    }

    public boolean isValid() {
        String str;
        return this.f1336a > 0 && this.f1337b > 0 && (str = this.c) != null && str.length() > 0;
    }
}
