package com.bytedance.sdk.a.d;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1261b;

    public a(String str, String str2) {
        this.f1260a = str;
        this.f1261b = str2;
    }

    public final String getName() {
        return this.f1260a;
    }

    public final String getValue() {
        return this.f1261b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return TextUtils.equals(this.f1260a, aVar.f1260a) && TextUtils.equals(this.f1261b, aVar.f1261b);
    }

    public int hashCode() {
        return (this.f1260a.hashCode() * 31) + this.f1261b.hashCode();
    }

    public String toString() {
        return "Header[name=" + this.f1260a + ",value=" + this.f1261b + "]";
    }
}
