package com.ximalaya.ting.android.framework;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.ximalaya.ting.android.downloadservice.base.IDownloadService;
import com.ximalaya.ting.android.framework.c.h;
import com.ximalaya.ting.android.framework.c.n;
import com.ximalaya.ting.android.framework.g.k;
import com.ximalaya.ting.android.opensdk.util.j;
import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseApplication extends com.ximalaya.ting.android.patch.c.a {
    public static Context mAppInstance;
    private static SoftReference<Activity> mMainActivityReference;
    private static SoftReference<Activity> mTopActivityReference;
    public static BaseApplication sInstance;
    public static long startTime;
    protected boolean hasInit;
    private com.ximalaya.ting.android.framework.g.a mActivityManagerDetacher;

    protected abstract void exitApp();

    public abstract void initApp();

    public BaseApplication(Application application, long j, Intent intent) {
        super(application, j, intent);
        this.hasInit = false;
    }

    public static final Context getMyApplicationContext() {
        return mAppInstance;
    }

    public static Activity getTopActivity() {
        Activity activity;
        SoftReference<Activity> softReference = mTopActivityReference;
        if (softReference == null || (activity = softReference.get()) == null || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    public static Activity getOptActivity() {
        Activity mainActivity = getMainActivity();
        if (mainActivity != null && !mainActivity.isFinishing()) {
            return mainActivity;
        }
        Activity topActivity = getTopActivity();
        if (topActivity == null || topActivity.isFinishing()) {
            return null;
        }
        return topActivity;
    }

    public static Activity getMainActivity() {
        Activity activity;
        SoftReference<Activity> softReference = mMainActivityReference;
        if (softReference == null || (activity = softReference.get()) == null || activity.isFinishing()) {
            return null;
        }
        return activity;
    }

    public static void setTopActivity(Activity activity) {
        mTopActivityReference = new SoftReference<>(activity);
    }

    public static void setMainActivity(Activity activity) {
        mMainActivityReference = new SoftReference<>(activity);
    }

    public static final boolean isTopActivityAvaliable() {
        Activity activity;
        SoftReference<Activity> softReference = mTopActivityReference;
        return (softReference == null || (activity = softReference.get()) == null || activity.isFinishing()) ? false : true;
    }

    @Override // com.ximalaya.ting.android.patch.c.a
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        mAppInstance = this.realApplication;
    }

    public boolean quickStart() {
        if (Build.VERSION.SDK_INT >= 21) {
            return false;
        }
        String strFj = com.ximalaya.ting.android.opensdk.util.c.fj(this.realApplication);
        return !TextUtils.isEmpty(strFj) && strFj.contains(":mini");
    }

    @Override // com.ximalaya.ting.android.patch.c.a
    public void onCreate() {
        super.onCreate();
        if (quickStart()) {
            return;
        }
        mAppInstance = this.realApplication;
        startTime = System.currentTimeMillis();
        d.Iu().clearCache(this.realApplication);
        if (quickStart()) {
            return;
        }
        System.setProperty("java.util.Arrays.useLegacyMergeSort", "true");
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.realApplication)) {
            this.mActivityManagerDetacher = new com.ximalaya.ting.android.framework.g.a();
            this.realApplication.registerActivityLifecycleCallbacks(this.mActivityManagerDetacher);
        }
        registerFrameworkServiceClass();
    }

    private void registerFrameworkServiceClass() {
        com.ximalaya.ting.android.routeservice.a.arl().init(this.realApplication);
        if (com.ximalaya.ting.android.opensdk.util.c.fk(this.realApplication)) {
            com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.c.c.class, com.ximalaya.ting.android.framework.c.a.c.class);
        } else {
            com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.c.b.class, com.ximalaya.ting.android.framework.c.a.b.class);
        }
        com.ximalaya.ting.android.routeservice.a.arl().a(com.ximalaya.ting.android.routeservice.service.d.a.class, n.class);
    }

    public final void init() {
        if (this.hasInit) {
            return;
        }
        this.hasInit = true;
        initApp();
    }

    public final void exit() {
        this.hasInit = false;
        j.execute(new Runnable() { // from class: com.ximalaya.ting.android.framework.BaseApplication.1
            @Override // java.lang.Runnable
            public void run() {
                if (k.KB() > 52428800) {
                    h.Jv();
                }
            }
        });
        exitApp();
    }

    @Override // com.ximalaya.ting.android.patch.c.a
    public void onLowMemory() {
        super.onLowMemory();
        if (quickStart()) {
            return;
        }
        if (com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.realApplication)) {
            com.ximalaya.ting.android.framework.g.n.cx(this.realApplication);
        }
        if (this.hasInit || !com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.realApplication)) {
            return;
        }
        ((IDownloadService) com.ximalaya.ting.android.routeservice.a.arl().x(IDownloadService.class)).destroy();
    }

    @Override // com.ximalaya.ting.android.patch.c.a
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (!quickStart() && com.ximalaya.ting.android.opensdk.util.c.isMainProcess(this.realApplication)) {
            com.ximalaya.ting.android.framework.g.n.F(this.realApplication, i);
        }
    }

    @TargetApi(14)
    public int getAppCount() {
        com.ximalaya.ting.android.framework.g.a aVar = this.mActivityManagerDetacher;
        if (aVar != null) {
            return aVar.getAppCount();
        }
        return 0;
    }

    public void addAppStatusListener(com.ximalaya.ting.android.framework.g.a.InterfaceC0191a interfaceC0191a) {
        com.ximalaya.ting.android.framework.g.a aVar = this.mActivityManagerDetacher;
        if (aVar != null) {
            aVar.addAppStatusListener(interfaceC0191a);
        }
    }

    public void removeAppStatusListener(com.ximalaya.ting.android.framework.g.a.InterfaceC0191a interfaceC0191a) {
        com.ximalaya.ting.android.framework.g.a aVar = this.mActivityManagerDetacher;
        if (aVar != null) {
            aVar.removeAppStatusListener(interfaceC0191a);
        }
    }

    public void addActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        com.ximalaya.ting.android.framework.g.a aVar = this.mActivityManagerDetacher;
        if (aVar != null) {
            aVar.addActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public void removeActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        com.ximalaya.ting.android.framework.g.a aVar = this.mActivityManagerDetacher;
        if (aVar != null) {
            aVar.removeActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }
}
