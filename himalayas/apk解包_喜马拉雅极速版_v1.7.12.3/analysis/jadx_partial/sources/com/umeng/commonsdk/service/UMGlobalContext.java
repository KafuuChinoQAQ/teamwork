package com.umeng.commonsdk.service;

import android.content.Context;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.proguard.e;
import com.umeng.commonsdk.utils.UMUtils;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public class UMGlobalContext {
    private static final String TAG = "UMGlobalContext";
    private String mAppVersion;
    private String mAppkey;
    private Context mApplicationContext;
    private String mChannel;
    private int mDeviceType;
    private boolean mIsDebugMode;
    private boolean mIsMainProcess;
    private String mModules;
    private String mProcessName;
    private String mPushSecret;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f4130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4131b;
        public String c;
        public String d;
        public String e;
        public String f;
        public boolean g;
        public String h;
        public String i;
        public boolean j;
    }

    public boolean hasInternalModule() {
        return true;
    }

    private UMGlobalContext() {
        this.mProcessName = "unknown";
    }

    public static UMGlobalContext newUMGlobalContext(a aVar) {
        getInstance();
        b.f4132a.mDeviceType = aVar.f4131b;
        b.f4132a.mPushSecret = aVar.c;
        b.f4132a.mAppkey = aVar.d;
        b.f4132a.mChannel = aVar.e;
        b.f4132a.mModules = aVar.f;
        b.f4132a.mIsDebugMode = aVar.g;
        b.f4132a.mProcessName = aVar.h;
        b.f4132a.mAppVersion = aVar.i;
        b.f4132a.mIsMainProcess = aVar.j;
        if (aVar.f4130a != null) {
            b.f4132a.mApplicationContext = aVar.f4130a.getApplicationContext();
        }
        return b.f4132a;
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final UMGlobalContext f4132a = new UMGlobalContext();

        private b() {
        }
    }

    public static UMGlobalContext getInstance() {
        return b.f4132a;
    }

    public static Context getAppContext(Context context) {
        if (context != null) {
            Context context2 = b.f4132a.mApplicationContext;
            return context2 != null ? context2 : context.getApplicationContext();
        }
        return b.f4132a.mApplicationContext;
    }

    public Context getAppContextDirectly() {
        return this.mApplicationContext;
    }

    public int getDeviceType() {
        return this.mDeviceType;
    }

    public String getPushSecret() {
        return this.mPushSecret;
    }

    public String getAppkey() {
        return this.mAppkey;
    }

    public String getChannel() {
        return this.mChannel;
    }

    public boolean hasVisualSdk() {
        return this.mModules.contains("v");
    }

    public boolean hasVisualDebugSdk() {
        return this.mModules.contains(com.ximalaya.ting.android.host.hybrid.provider.h.c.b.bOu);
    }

    public boolean hasAnalyticsSdk() {
        return this.mModules.contains(e.al);
    }

    public boolean hasPushSdk() {
        return this.mModules.contains(e.ao);
    }

    public boolean hasShareSdk() {
        return this.mModules.contains(e.ap);
    }

    public boolean hasErrorSdk() {
        return this.mModules.contains("e");
    }

    public boolean hasOplusModule() {
        return this.mModules.contains("o");
    }

    public boolean isDebugMode() {
        return this.mIsDebugMode;
    }

    public String getProcessName(Context context) {
        if (context != null) {
            if (b.f4132a.mApplicationContext != null) {
                return this.mProcessName;
            }
            return UMFrUtils.getCurrentProcessName(context);
        }
        return b.f4132a.mProcessName;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public boolean isMainProcess(Context context) {
        if (context != null && b.f4132a.mApplicationContext == null) {
            return UMUtils.isMainProgress(context.getApplicationContext());
        }
        return b.f4132a.mIsMainProcess;
    }

    public String toString() {
        if (b.f4132a.mApplicationContext == null) {
            return "uninitialized.";
        }
        StringBuilder sb = new StringBuilder("[");
        sb.append("devType:" + this.mDeviceType + Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("appkey:" + this.mAppkey + Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("channel:" + this.mChannel + Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append("procName:" + this.mProcessName + "]");
        return sb.toString();
    }
}
