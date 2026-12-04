package com.tencent.smtt.sdk;

import java.io.File;
import java.io.InputStream;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class CacheManager {
    @Deprecated
    public static boolean cacheDisabled() {
        ca caVarA = ca.a();
        if (caVarA != null && caVarA.b()) {
            return ((Boolean) caVarA.c().c()).booleanValue();
        }
        Object objA = com.tencent.smtt.utils.r.a("android.webkit.CacheManager", "cacheDisabled");
        if (objA == null) {
            return false;
        }
        return ((Boolean) objA).booleanValue();
    }

    public static InputStream getCacheFile(String str, boolean z) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            return null;
        }
        return caVarA.c().a(str, z);
    }

    public static Object getCacheFile(String str, Map<String, String> map) {
        ca caVarA = ca.a();
        if (caVarA != null && caVarA.b()) {
            return caVarA.c().g();
        }
        try {
            return com.tencent.smtt.utils.r.a(Class.forName("android.webkit.CacheManager"), "getCacheFile", (Class<?>[]) new Class[]{String.class, Map.class}, str, map);
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public static File getCacheFileBaseDir() {
        ca caVarA = ca.a();
        return (File) ((caVarA == null || !caVarA.b()) ? com.tencent.smtt.utils.r.a("android.webkit.CacheManager", "getCacheFileBaseDir") : caVarA.c().g());
    }
}
