package com.bytedance.sdk.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.a.c.b;
import com.bytedance.sdk.a.c.f;
import com.bytedance.sdk.a.d.n;
import com.bytedance.sdk.a.d.o;
import com.bytedance.sdk.a.d.q;
import com.bytedance.sdk.a.d.r;
import com.bytedance.sdk.a.e.d;
import com.bytedance.sdk.a.e.g;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static b aEA = null;
    private static com.bytedance.sdk.a.c.a aEB = null;
    public static q aEz = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f1239b = null;
    private static boolean d = true;

    public static o as(Context context) {
        return n.as(context);
    }

    public static o a(Context context, com.bytedance.sdk.a.g.a aVar) {
        return n.a(context, aVar);
    }

    public static String b(Context context) {
        try {
            if (TextUtils.isEmpty(f1239b)) {
                File file = new File(context.getCacheDir(), "VAdNetSdk");
                file.mkdirs();
                f1239b = file.getAbsolutePath();
            }
        } catch (Throwable th) {
            r.a(th, "init adnetsdk default directory error ", new Object[0]);
        }
        return f1239b;
    }

    public static void a(q qVar) {
        aEz = qVar;
    }

    public static void a(b bVar) {
        aEA = bVar;
    }

    public static b uO() {
        b bVar = aEA;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalArgumentException("sITTNetDepend is null");
    }

    public static void a(boolean z) {
        d = z;
    }

    public static boolean b() {
        return d;
    }

    public static void c() {
        d.a(d.a.DEBUG);
    }

    public static void a(com.bytedance.sdk.a.c.a aVar) {
        aEB = aVar;
    }

    public static com.bytedance.sdk.a.c.a uP() {
        return aEB;
    }

    public static void a(Context context, Application application, boolean z) {
        if (context == null) {
            throw new IllegalArgumentException("tryInitAdTTNet context is null");
        }
        f.uW().a(context, g.b(context));
        if (g.a(context) || (!g.b(context) && z)) {
            com.bytedance.sdk.a.a.a.at(context).c();
            com.bytedance.sdk.a.a.a.at(context).a();
        }
        if (g.b(context)) {
            com.bytedance.sdk.a.a.a.at(context);
            if (application != null) {
                application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.sdk.a.a.1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityCreated(Activity activity, Bundle bundle) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityDestroyed(Activity activity) {
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPaused(Activity activity) {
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

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(Activity activity) {
                        a.a(activity);
                    }
                });
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.sdk.a.a$2] */
    public static void a(Activity activity) {
        if (activity == null) {
            return;
        }
        final Context applicationContext = activity.getApplicationContext();
        new Thread("load_config") { // from class: com.bytedance.sdk.a.a.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                com.bytedance.sdk.a.a.a.at(applicationContext).c();
                com.bytedance.sdk.a.a.a.at(applicationContext);
                com.bytedance.sdk.a.a.a.b(applicationContext);
            }
        }.start();
    }
}
