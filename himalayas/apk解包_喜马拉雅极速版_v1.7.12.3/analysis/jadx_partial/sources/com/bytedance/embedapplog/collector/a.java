package com.bytedance.embedapplog.collector;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.embedapplog.IPicker;
import com.bytedance.embedapplog.a.e;
import com.bytedance.embedapplog.d.h;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f1222a = 0;
    private static h aEk = null;
    private static h aEl = null;
    private static final HashSet<Integer> aEn = new HashSet<>(8);
    private static long d = 0;
    private static String e = null;
    private static long f = 0;
    private static String g = null;
    private static int h = -1;
    private static Object i;
    private static Object j;
    private final IPicker aEm;

    public static void a(Object obj) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public a(IPicker iPicker) {
        this.aEm = iPicker;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        aEk = b(activity.getClass().getName(), "", System.currentTimeMillis(), e);
        aEk.k = !aEn.remove(Integer.valueOf(activity.hashCode())) ? 1 : 0;
        if (activity.isChild()) {
            return;
        }
        try {
            h = activity.getWindow().getDecorView().hashCode();
            i = activity;
        } catch (Exception e2) {
            com.bytedance.embedapplog.util.h.a(e2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (aEl != null) {
            a(j);
        }
        h hVar = aEk;
        if (hVar != null) {
            e = hVar.j;
            d = System.currentTimeMillis();
            a(aEk, d);
            aEk = null;
            if (activity.isChild()) {
                return;
            }
            h = -1;
            i = null;
        }
    }

    public static h b(String str, String str2, long j2, String str3) {
        h hVar = new h();
        if (!TextUtils.isEmpty(str2)) {
            hVar.j = str + Constants.COLON_SEPARATOR + str2;
        } else {
            hVar.j = str;
        }
        hVar.f1223a = j2;
        hVar.h = -1L;
        if (str3 == null) {
            str3 = "";
        }
        hVar.i = str3;
        e.a(hVar);
        return hVar;
    }

    public static h a(h hVar, long j2) {
        h hVar2 = (h) hVar.clone();
        hVar2.f1223a = j2;
        long j3 = j2 - hVar.f1223a;
        if (j3 >= 0) {
            hVar2.h = j3;
        } else {
            com.bytedance.embedapplog.util.h.a(null);
        }
        e.a(hVar2);
        return hVar2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        IPicker iPicker;
        f1222a++;
        if (f1222a != 1 || (iPicker = this.aEm) == null) {
            return;
        }
        iPicker.show(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (e != null) {
            f1222a--;
            if (f1222a <= 0) {
                e = null;
                g = null;
                f = 0L;
                d = 0L;
                IPicker iPicker = this.aEm;
                if (iPicker != null) {
                    iPicker.show(false);
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        aEn.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        aEn.add(Integer.valueOf(activity.hashCode()));
    }
}
