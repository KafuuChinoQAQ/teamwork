package com.sdk.base.framework.b;

/* JADX WARN: $VALUES field not found */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f3012a = new k("GET", 0, "GET");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f3013b = new k("POST", 1, "POST");
    private static k c = new k("PUT", 2, "PUT");
    private static k d = new k("HEAD", 3, "HEAD");
    private static k e = new k("MOVE", 4, "MOVE");
    private static k f = new k("COPY", 5, "COPY");
    private static k g = new k("DELETE", 6, "DELETE");
    private static k h = new k("OPTIONS", 7, "OPTIONS");
    private static k i = new k("TRACE", 8, "TRACE");
    private static k j = new k("CONNECT", 9, "CONNECT");
    private final String k;

    static {
        k[] kVarArr = {f3012a, f3013b, c, d, e, f, g, h, i, j};
    }

    private k(String str, int i2, String str2) {
        super(str, i2);
        this.k = str2;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.k;
    }
}
