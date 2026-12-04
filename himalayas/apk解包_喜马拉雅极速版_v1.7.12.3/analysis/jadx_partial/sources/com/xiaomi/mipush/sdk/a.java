package com.xiaomi.mipush.sdk;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.xiaomi.push.eu;
import com.xiaomi.push.ev;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<String> f4415a = new HashSet();

    private static void a(Application application) {
        application.registerActivityLifecycleCallbacks(new a());
    }

    public static void a(Context context) {
        a((Application) context.getApplicationContext());
    }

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
    public void onActivityResumed(Activity activity) {
        ev evVarA;
        String packageName;
        String strM282a;
        int i;
        String str;
        Intent intent = activity.getIntent();
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("messageId");
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if (TextUtils.isEmpty(stringExtra) || intExtra <= 0 || this.f4415a.contains(stringExtra)) {
            return;
        }
        this.f4415a.add(stringExtra);
        if (intExtra == 3000) {
            evVarA = ev.a(activity.getApplicationContext());
            packageName = activity.getPackageName();
            strM282a = eu.m282a(intExtra);
            i = 3008;
            str = "App calls by business message is visiable";
        } else {
            if (intExtra != 1000) {
                return;
            }
            evVarA = ev.a(activity.getApplicationContext());
            packageName = activity.getPackageName();
            strM282a = eu.m282a(intExtra);
            i = 1008;
            str = "app calls by notification message is visiable";
        }
        evVarA.a(packageName, strM282a, stringExtra, i, str);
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
}
