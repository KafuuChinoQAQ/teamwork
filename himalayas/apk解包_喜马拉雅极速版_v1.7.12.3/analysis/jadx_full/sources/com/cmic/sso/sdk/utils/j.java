package com.cmic.sso.sdk.utils;

import com.cmic.sso.sdk.auth.TokenListener;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConcurrentHashMap<String, TokenListener> f2760a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<String, Boolean> f2761b = new ConcurrentHashMap<>();

    public static void a(String str, TokenListener tokenListener) {
        if (str == null || tokenListener == null) {
            return;
        }
        f2760a.put(str, tokenListener);
    }

    public static boolean a() {
        return f2760a.isEmpty();
    }

    public static boolean a(String str) {
        if (str != null) {
            return !f2760a.containsKey(str);
        }
        return true;
    }

    public static boolean b(String str) {
        if (str != null) {
            return f2761b.containsKey(str);
        }
        return false;
    }

    public static void c(String str) {
        if (str != null) {
            f2761b.put(str, true);
        }
    }

    public static void d(String str) {
        if (str != null) {
            f2760a.remove(str);
            f2761b.remove(str);
        }
    }

    public static TokenListener e(String str) {
        if (str != null) {
            return f2760a.get(str);
        }
        return null;
    }
}
