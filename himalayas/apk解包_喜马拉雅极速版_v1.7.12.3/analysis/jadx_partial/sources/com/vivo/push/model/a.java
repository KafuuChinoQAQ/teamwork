package com.vivo.push.model;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4333b;

    public a(String str, String str2) {
        this.f4332a = str;
        this.f4333b = str2;
    }

    public final String a() {
        return this.f4332a;
    }

    public final String b() {
        return this.f4333b;
    }

    public final int hashCode() {
        String str = this.f4332a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f4332a;
        if (str == null) {
            if (aVar.f4332a != null) {
                return false;
            }
        } else if (!str.equals(aVar.f4332a)) {
            return false;
        }
        return true;
    }

    public final String toString() {
        return "ConfigItem{mKey='" + this.f4332a + "', mValue='" + this.f4333b + "'}";
    }
}
