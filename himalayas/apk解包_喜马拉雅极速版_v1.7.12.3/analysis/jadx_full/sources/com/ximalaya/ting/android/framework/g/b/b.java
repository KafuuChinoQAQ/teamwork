package com.ximalaya.ting.android.framework.g.b;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.ximalaya.ting.android.framework.BaseApplication;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class b implements Application.ActivityLifecycleCallbacks {
    private static volatile b bxk;
    private WeakReference<a> bxm;
    private String bxl = "";
    private boolean bxn = false;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    public static b KL() {
        if (bxk == null) {
            synchronized (b.class) {
                if (bxk == null) {
                    bxk = new b();
                }
            }
        }
        return bxk;
    }

    public void a(Activity activity, a aVar) {
        Application application;
        Log.e("SuperToast==", "registerLifecycle");
        if (activity == null) {
            return;
        }
        if (!this.bxn && BaseApplication.sInstance != null && (application = BaseApplication.sInstance.realApplication) != null && com.ximalaya.ting.android.framework.g.b.isMainProcess(application)) {
            application.registerActivityLifecycleCallbacks(this);
            this.bxn = true;
        }
        y(activity);
        this.bxl = activity.getClass().getName();
        this.bxm = new WeakReference<>(aVar);
    }

    public void x(Activity activity) {
        Log.e("SuperToast==", "unRegisterLifecycle");
        if (activity == null || TextUtils.isEmpty(this.bxl)) {
            return;
        }
        if (this.bxl.equals(activity.getClass().getName())) {
            this.bxl = "";
            this.bxm.clear();
            this.bxm = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Log.e("SuperToast==", "onActivityPaused");
        y(activity);
    }

    private void y(Activity activity) {
        WeakReference<a> weakReference;
        a aVar;
        if (activity == null || TextUtils.isEmpty(this.bxl)) {
            return;
        }
        if (!this.bxl.equals(activity.getClass().getName()) || (weakReference = this.bxm) == null || (aVar = weakReference.get()) == null) {
            return;
        }
        aVar.KJ();
    }
}
