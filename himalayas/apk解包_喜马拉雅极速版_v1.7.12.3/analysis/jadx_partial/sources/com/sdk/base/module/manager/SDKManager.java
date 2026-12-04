package com.sdk.base.module.manager;

import android.content.Context;
import android.support.annotation.Keep;
import com.sdk.base.api.CallBack;
import com.sdk.base.framework.d.f;
import com.sdk.base.module.a.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class SDKManager {
    private static boolean closePermission = false;
    private static boolean isStrong = true;
    protected static Context mContext = null;
    private static String statisticalTestHost = "";
    private static String testHost = "";
    private static boolean useCache = true;

    public static void closePermission(boolean z) {
        closePermission = z;
    }

    public static Context getContext() {
        return mContext;
    }

    public static String getStatisticalTestHost() {
        return statisticalTestHost;
    }

    public static String getTestHost() {
        return testHost;
    }

    @Keep
    public static void init(Context context, String str) {
        mContext = context;
        a aVarA = a.a(context);
        Boolean.valueOf(com.sdk.base.framework.g.a.a.c());
        aVarA.a(null, str);
    }

    @Keep
    public static void init(Context context, String str, String str2) {
        mContext = context;
        a aVarA = a.a(context);
        Boolean.valueOf(com.sdk.base.framework.g.a.a.c());
        aVarA.a(str, str2);
    }

    public static boolean isClosePermission() {
        return closePermission;
    }

    public static boolean isIsStrong() {
        return isStrong;
    }

    @Keep
    public static void setDebug(boolean z) {
        f.f3030b = z;
    }

    public static void setDebugHead(boolean z) {
        f.d = z;
    }

    public static void setIsStrong(boolean z) {
        isStrong = z;
    }

    public static void setStatisticalTestHost(String str) {
        statisticalTestHost = str;
    }

    public static void setTestHost(String str) {
        testHost = str;
    }

    public static void setUseCache(boolean z) {
        useCache = z;
    }

    protected static <T> void toFailed(CallBack<T> callBack, int i, String str) {
        if (callBack != null) {
            callBack.onFailed(1, i, str, null);
        }
    }

    public static boolean useCache() {
        return useCache;
    }
}
