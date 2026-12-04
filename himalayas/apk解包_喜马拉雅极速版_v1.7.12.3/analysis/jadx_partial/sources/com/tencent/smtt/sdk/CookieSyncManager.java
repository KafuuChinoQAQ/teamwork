package com.tencent.smtt.sdk;

import android.content.Context;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class CookieSyncManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static android.webkit.CookieSyncManager f3584a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static CookieSyncManager f3585b = null;
    private static boolean c = false;

    private CookieSyncManager(Context context) {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            return;
        }
        caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_createInstance", new Class[]{Context.class}, context);
        c = true;
    }

    public static synchronized CookieSyncManager createInstance(Context context) {
        f3584a = android.webkit.CookieSyncManager.createInstance(context);
        if (f3585b == null || !c) {
            f3585b = new CookieSyncManager(context.getApplicationContext());
        }
        return f3585b;
    }

    public static synchronized CookieSyncManager getInstance() {
        if (f3585b == null) {
            throw new IllegalStateException("CookieSyncManager::createInstance() needs to be called before CookieSyncManager::getInstance()");
        }
        return f3585b;
    }

    public void startSync() {
        ca caVarA = ca.a();
        if (caVarA != null && caVarA.b()) {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_startSync", new Class[0], new Object[0]);
            return;
        }
        f3584a.startSync();
        try {
            Field declaredField = Class.forName("android.webkit.WebSyncManager").getDeclaredField("mSyncThread");
            declaredField.setAccessible(true);
            ((Thread) declaredField.get(f3584a)).setUncaughtExceptionHandler(new t());
        } catch (Exception unused) {
        }
    }

    public void stopSync() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            f3584a.stopSync();
        } else {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_stopSync", new Class[0], new Object[0]);
        }
    }

    public void sync() {
        ca caVarA = ca.a();
        if (caVarA == null || !caVarA.b()) {
            f3584a.sync();
        } else {
            caVarA.c().b().invokeStaticMethod("com.tencent.tbs.tbsshell.WebCoreProxy", "cookieSyncManager_Sync", new Class[0], new Object[0]);
        }
    }
}
