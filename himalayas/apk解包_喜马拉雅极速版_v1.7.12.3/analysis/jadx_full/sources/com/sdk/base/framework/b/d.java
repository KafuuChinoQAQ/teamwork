package com.sdk.base.framework.b;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static long c = 60000;
    private static final ConcurrentHashMap<String, Boolean> d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.sdk.base.framework.b.a.c<String, String> f3005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3006b;

    static {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = new ConcurrentHashMap<>(10);
        d = concurrentHashMap;
        concurrentHashMap.put(k.f3012a.toString(), true);
        new ConcurrentHashMap(10);
    }

    public d() {
        this(102400, 60000L);
    }

    private d(int i, long j) {
        this.f3006b = 102400;
        this.f3006b = 102400;
        c = 60000L;
        this.f3005a = new e(this, this.f3006b);
    }

    public static long a() {
        return c;
    }

    @SuppressLint({"DefaultLocale"})
    public static boolean b(String str) {
        Boolean bool;
        if (TextUtils.isEmpty(str) || (bool = d.get(str.toUpperCase())) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String a(String str) {
        if (str != null) {
            return this.f3005a.a(str);
        }
        return null;
    }

    public final void a(String str, String str2, long j) {
        if (str == null || str2 == null || j < 1) {
            return;
        }
        this.f3005a.a(str, str2, System.currentTimeMillis() + j);
    }
}
