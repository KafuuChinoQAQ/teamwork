package com.ximalaya.ting.android.host.manager.b;

import android.app.Activity;
import android.content.Context;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.activity.MainActivity;
import com.ximalaya.ting.android.xmutil.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public static List<WeakReference<Activity>> bXa = new ArrayList();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void C(Activity activity) {
        Activity activity2;
        boolean z = false;
        for (WeakReference<Activity> weakReference : bXa) {
            if (weakReference != null && (activity2 = weakReference.get()) != null && activity2 == activity) {
                z = true;
            }
        }
        if (!z) {
            d.i("ActivityManagerStack", "add activity " + activity.getClass());
            bXa.add(new WeakReference<>(activity));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void D(Activity activity) {
        Activity activity2;
        Iterator<WeakReference<Activity>> it = bXa.iterator();
        while (it.hasNext()) {
            WeakReference<Activity> next = it.next();
            if (next != null && (activity2 = next.get()) != null && activity2 == activity) {
                d.i("ActivityManagerStack", "remove activity " + activity.getClass());
                it.remove();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized void dg(Context context) {
        Activity activity;
        Iterator<WeakReference<Activity>> it = bXa.iterator();
        boolean z = false;
        while (it.hasNext()) {
            WeakReference<Activity> next = it.next();
            if (next != null && (activity = next.get()) != null) {
                it.remove();
                if (activity instanceof MainActivity) {
                    z = true;
                    ((MainActivity) activity).Mh();
                } else {
                    activity.finish();
                }
                d.i("ActivityManagerStack", "finish activity " + activity.getClass());
            }
        }
        if (!z) {
            BaseApplication.sInstance.exit();
        }
    }
}
