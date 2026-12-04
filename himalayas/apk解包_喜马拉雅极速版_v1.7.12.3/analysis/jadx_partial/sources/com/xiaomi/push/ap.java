package com.xiaomi.push;

/* JADX INFO: loaded from: classes.dex */
public class ap implements ar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4504b;

    public ap(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.f4503a = str;
        this.f4504b = str2;
    }

    @Override // com.xiaomi.push.ar
    public String a() {
        return this.f4503a;
    }

    @Override // com.xiaomi.push.ar
    public String b() {
        return this.f4504b;
    }
}
