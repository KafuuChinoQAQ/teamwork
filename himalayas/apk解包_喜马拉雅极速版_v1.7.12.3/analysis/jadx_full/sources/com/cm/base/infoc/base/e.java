package com.cm.base.infoc.base;

import android.app.Activity;
import android.app.Application;
import android.content.ContentValues;
import android.os.Bundle;
import com.cm.base.infoc.e.h;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f2508a;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        h.a(" onActivityResumed name:" + activity.getLocalClassName());
        c cVarXa = c.xa();
        h.a("======== onResume name:".concat(String.valueOf(activity.getLocalClassName())));
        cVarXa.k = System.currentTimeMillis();
        if (cVarXa.k - cVarXa.l > com.umeng.commonsdk.proguard.c.d) {
            String strA = com.cm.base.infoc.e.c.a();
            cVarXa.g = strA;
            h.a("setSessionid:".concat(String.valueOf(strA)));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        h.a(" onActivityPaused name:" + activity.getLocalClassName());
        this.f2508a = System.currentTimeMillis();
        final c cVarXa = c.xa();
        String localClassName = activity.getLocalClassName();
        h.a("======== onPause name:".concat(String.valueOf(localClassName)));
        cVarXa.l = System.currentTimeMillis();
        if (com.cm.base.infoc.a.h()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("resume_time", Long.valueOf(cVarXa.k));
            contentValues.put("pause_time", Long.valueOf(cVarXa.l));
            contentValues.put("activity_name", localClassName);
            com.cm.base.infoc.c.e eVar = new com.cm.base.infoc.c.e();
            eVar.f2513a = 7;
            eVar.aLj = contentValues;
            eVar.c = "86";
            c.xa().a(eVar);
        }
        h.a("onPause 事件尝试检查缓存数据:".concat(String.valueOf(localClassName)));
        cVarXa.b(new com.cm.base.infoc.b.b() { // from class: com.cm.base.infoc.base.c.7
            @Override // com.cm.base.infoc.b.b
            public final void a() {
            }

            AnonymousClass7() {
            }
        });
    }
}
