package com.cmcm.cmgame.a.a;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.cmcm.cmgame.activity.H5GameActivity;
import com.cmcm.cmgame.activity.PermissionRequestActivity;
import com.cmcm.cmgame.gamedata.b.i;
import com.cmcm.cmgame.utils.ah;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final f aMB = new f();

    private f() {
    }

    public static final boolean b(Application application) {
        a.b.b.c.i(application, "application");
        boolean z = false;
        try {
            Field declaredField = Application.class.getDeclaredField("mLoadedApk");
            a.b.b.c.h(declaredField, "mLoadedApkField");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(application);
            Field declaredField2 = obj.getClass().getDeclaredField("mActivityThread");
            a.b.b.c.h(declaredField2, "mActivityThreadField");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Field declaredField3 = obj2.getClass().getDeclaredField("mActivities");
            a.b.b.c.h(declaredField3, "mActivitiesField");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(obj2);
            if (obj3 instanceof Map) {
                Iterator it = ((Map) obj3).entrySet().iterator();
                while (it.hasNext()) {
                    Object value = ((Map.Entry) it.next()).getValue();
                    Field declaredField4 = value.getClass().getDeclaredField("activity");
                    a.b.b.c.h(declaredField4, "activityField");
                    declaredField4.setAccessible(true);
                    Object obj4 = declaredField4.get(value);
                    if (obj4 != null) {
                        Activity activity = (Activity) obj4;
                        Log.d("TTReward", "activity name = " + activity.getPackageName() + Constants.ACCEPT_TIME_SEPARATOR_SP + activity.getLocalClassName());
                        if (a.b.b.c.m("com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity", activity.getLocalClassName())) {
                            try {
                                activity.finish();
                                z = true;
                            } catch (Exception e) {
                                e = e;
                                z = true;
                            }
                        }
                    } else {
                        throw new a.c("null cannot be cast to non-null type android.app.Activity");
                    }
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return z;
    }

    static final class a implements PermissionRequestActivity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f2545a;
        final /* synthetic */ i aMC;
        final /* synthetic */ com.cmcm.cmgame.report.a.C0098a aMD;

        a(Context context, i iVar, com.cmcm.cmgame.report.a.C0098a c0098a) {
            this.f2545a = context;
            this.aMC = iVar;
            this.aMD = c0098a;
        }

        @Override // com.cmcm.cmgame.activity.PermissionRequestActivity.a
        public final void a() {
            H5GameActivity.c(this.f2545a, this.aMC, this.aMD);
        }
    }

    public static final void a(Context context, i iVar, com.cmcm.cmgame.report.a.C0098a c0098a) {
        a.b.b.c.i(context, com.umeng.analytics.pro.b.Q);
        a.b.b.c.i(iVar, "gameInfo");
        if (!ah.b()) {
            PermissionRequestActivity.a(context, new a(context, iVar, c0098a), 1);
        } else {
            H5GameActivity.c(context, iVar, c0098a);
        }
    }
}
