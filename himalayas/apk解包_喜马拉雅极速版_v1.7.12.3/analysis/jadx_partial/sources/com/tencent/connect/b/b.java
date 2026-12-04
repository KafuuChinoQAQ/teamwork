package com.tencent.connect.b;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f3515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f3516b;
    private String c;
    private int d = 1;
    private long e = -1;

    public b(String str) {
        this.f3515a = str;
    }

    public boolean isSessionValid() {
        return this.f3516b != null && System.currentTimeMillis() < this.e;
    }

    public String getAppId() {
        return this.f3515a;
    }

    public String getAccessToken() {
        return this.f3516b;
    }

    public void G(String str, String str2) throws NumberFormatException {
        this.f3516b = str;
        this.e = 0L;
        if (str2 != null) {
            this.e = System.currentTimeMillis() + (Long.parseLong(str2) * 1000);
        }
    }

    public String getOpenId() {
        return this.c;
    }

    public void et(String str) {
        this.c = str;
    }
}
