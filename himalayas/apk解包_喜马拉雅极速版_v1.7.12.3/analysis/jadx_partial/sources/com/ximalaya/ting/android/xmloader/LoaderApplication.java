package com.ximalaya.ting.android.xmloader;

import android.annotation.TargetApi;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.SystemClock;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class LoaderApplication extends Application {
    private static final String TAG = "LoaderApplication";
    private Object applicationLike;
    private long applicationStartElapsedTime;
    private final String delegateClassName;
    private Intent loadPatchResultIntent;
    private final String loaderClassName = XMPatchLoader.class.getName();
    private boolean useSafeMode;

    protected LoaderApplication(String str) {
        this.delegateClassName = str;
    }

    private void createDelegate() {
        try {
            this.applicationLike = Class.forName(this.delegateClassName, false, getClassLoader()).getConstructor(Application.class, Long.TYPE, Intent.class).newInstance(this, Long.valueOf(this.applicationStartElapsedTime), this.loadPatchResultIntent);
        } catch (Exception e) {
            throw new RuntimeException("createDelegate failed", e);
        }
    }

    private void startLoader() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Class<?> cls = Class.forName(this.loaderClassName, false, getClassLoader());
            this.loadPatchResultIntent = (Intent) cls.getDeclaredMethod("loadPatch", LoaderApplication.class).invoke(cls.getConstructor(new Class[0]).newInstance(new Object[0]), this);
            c.i(TAG, "cost time : " + (System.currentTimeMillis() - jCurrentTimeMillis) + "");
        } catch (Throwable th) {
            Intent intent = this.loadPatchResultIntent;
            if (intent != null) {
                intent.putExtra("", th);
            }
            c.i(TAG, "startLoader " + th);
        }
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        this.applicationStartElapsedTime = SystemClock.elapsedRealtime();
        startLoader();
        createDelegate();
        Object obj = this.applicationLike;
        if (obj != null) {
            try {
                Method methodB = f.b(obj.getClass(), "attachBaseContext", (Class<?>[]) new Class[]{Context.class});
                methodB.setAccessible(true);
                methodB.invoke(this.applicationLike, this);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        if (this.useSafeMode) {
            getSharedPreferences("xm_own_config_" + k.getProcessName(this), 0).edit().putInt("safe_mode_count", 0).commit();
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        Object obj = this.applicationLike;
        if (obj != null) {
            try {
                Method methodB = f.b(obj.getClass(), "onCreate", (Class<?>[]) new Class[0]);
                methodB.setAccessible(true);
                methodB.invoke(this.applicationLike, new Object[0]);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        Object obj = this.applicationLike;
        if (obj != null) {
            try {
                Method methodB = f.b(obj.getClass(), "onTerminate", (Class<?>[]) new Class[0]);
                methodB.setAccessible(true);
                methodB.invoke(this.applicationLike, new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        Object obj = this.applicationLike;
        if (obj != null) {
            try {
                Method methodB = f.b(obj.getClass(), "onLowMemory", (Class<?>[]) new Class[0]);
                methodB.setAccessible(true);
                methodB.invoke(this.applicationLike, new Object[0]);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    @TargetApi(14)
    public void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Object obj = this.applicationLike;
        if (obj != null) {
            try {
                Method methodB = f.b(obj.getClass(), "onTrimMemory", (Class<?>[]) new Class[]{Integer.TYPE});
                methodB.setAccessible(true);
                methodB.invoke(this.applicationLike, Integer.valueOf(i));
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Object obj = this.applicationLike;
        if (obj != null) {
            try {
                Method methodB = f.b(obj.getClass(), "onConfigurationChanged", (Class<?>[]) new Class[]{Configuration.class});
                methodB.setAccessible(true);
                methodB.invoke(this.applicationLike, configuration);
            } catch (Exception unused) {
            }
        }
    }

    public void setUseSafeMode(boolean z) {
        this.useSafeMode = z;
    }
}
