package com.ximalaya.ting.android.patch.c;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public long applicationStartElapsedTime;
    public Intent loadPatchResultIntent;
    public Application realApplication;

    public void attachBaseContext(Context context) {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onCreate() {
    }

    public void onLowMemory() {
    }

    public void onTerminate() {
    }

    public void onTrimMemory(int i) {
    }

    public a(Application application, long j, Intent intent) {
        this.realApplication = application;
        this.applicationStartElapsedTime = j;
        this.loadPatchResultIntent = intent;
    }

    public Application getApplication() {
        return this.realApplication;
    }

    public Context getApplicationContext() {
        return this.realApplication.getApplicationContext();
    }

    public Resources getResources(Resources resources) {
        return this.realApplication.getResources();
    }

    public ClassLoader getClassLoader(ClassLoader classLoader) {
        return this.realApplication.getClassLoader();
    }

    public AssetManager getAssets(AssetManager assetManager) {
        return this.realApplication.getAssets();
    }

    public Object getSystemService(String str, Object obj) {
        return this.realApplication.getSystemService(str);
    }

    public Context getBaseContext(Context context) {
        return this.realApplication.getBaseContext();
    }

    public long getApplicationStartElapsedTime() {
        return this.applicationStartElapsedTime;
    }
}
