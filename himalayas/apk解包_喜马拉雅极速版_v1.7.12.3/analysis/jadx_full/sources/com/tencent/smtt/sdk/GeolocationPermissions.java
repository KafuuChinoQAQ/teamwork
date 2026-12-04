package com.tencent.smtt.sdk;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class GeolocationPermissions {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static GeolocationPermissions f3588a;

    private static synchronized GeolocationPermissions a() {
        if (f3588a == null) {
            f3588a = new GeolocationPermissions();
        }
        return f3588a;
    }

    public static GeolocationPermissions getInstance() {
        return a();
    }

    public void allow(String str) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.GeolocationPermissions.getInstance().allow(str);
        } else {
            caVarA.c().g(str);
        }
    }

    public void clear(String str) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.GeolocationPermissions.getInstance().clear(str);
        } else {
            caVarA.c().f(str);
        }
    }

    public void clearAll() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.GeolocationPermissions.getInstance().clearAll();
        } else {
            caVarA.c().o();
        }
    }

    public void getAllowed(String str, ValueCallback<Boolean> valueCallback) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.GeolocationPermissions.getInstance().getAllowed(str, valueCallback);
        } else {
            caVarA.c().c(str, valueCallback);
        }
    }

    public void getOrigins(ValueCallback<Set<String>> valueCallback) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            android.webkit.GeolocationPermissions.getInstance().getOrigins(valueCallback);
        } else {
            caVarA.c().b(valueCallback);
        }
    }
}
