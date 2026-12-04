package com.ximalaya.ting.android.framework.g;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(14)
public class a implements Application.ActivityLifecycleCallbacks {
    private int bvQ = 0;
    private List<InterfaceC0191a> bvR = new ArrayList();
    private Set<Application.ActivityLifecycleCallbacks> bvS = new android.support.v4.f.b();

    /* JADX INFO: renamed from: com.ximalaya.ting.android.framework.g.a$a, reason: collision with other inner class name */
    public interface InterfaceC0191a {
        void r(Activity activity);

        void s(Activity activity);
    }

    @TargetApi(14)
    public int getAppCount() {
        return this.bvQ;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        try {
            for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.bvS) {
                if (activityLifecycleCallbacks != null) {
                    activityLifecycleCallbacks.onActivityDestroyed(activity);
                }
            }
            q(activity);
        } catch (IllegalAccessException e) {
            com.ximalaya.ting.android.xmutil.d.log("Samsung activity leak fix did not work, probably activity has leaked" + e);
        } catch (NoSuchFieldException e2) {
            com.ximalaya.ting.android.xmutil.d.log("Samsung activity leak fix has to be removed as ActivityManager field has changed" + e2);
        }
    }

    private void q(Activity activity) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = ((ActivityManager) activity.getSystemService("activity")).getClass().getDeclaredField("mContext");
        int modifiers = declaredField.getModifiers();
        if ((modifiers | 8) == modifiers) {
            declaredField.setAccessible(true);
            if (declaredField.get(null) == activity) {
                declaredField.set(null, null);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.bvS) {
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityCreated(activity, bundle);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (this.bvQ == 0) {
            for (InterfaceC0191a interfaceC0191a : this.bvR) {
                if (interfaceC0191a != null) {
                    interfaceC0191a.r(activity);
                }
            }
            com.ximalaya.ting.android.opensdk.player.a.eS(activity).ale();
        }
        this.bvQ++;
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.bvS) {
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityStarted(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.bvS) {
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityResumed(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.bvS) {
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityPaused(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        this.bvQ--;
        if (this.bvQ == 0) {
            for (InterfaceC0191a interfaceC0191a : this.bvR) {
                if (interfaceC0191a != null) {
                    interfaceC0191a.s(activity);
                }
            }
        }
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.bvS) {
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivityStopped(activity);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        for (Application.ActivityLifecycleCallbacks activityLifecycleCallbacks : this.bvS) {
            if (activityLifecycleCallbacks != null) {
                activityLifecycleCallbacks.onActivitySaveInstanceState(activity, bundle);
            }
        }
    }

    public void addAppStatusListener(InterfaceC0191a interfaceC0191a) {
        if (interfaceC0191a == null || this.bvR.contains(interfaceC0191a)) {
            return;
        }
        this.bvR.add(interfaceC0191a);
    }

    public void removeAppStatusListener(InterfaceC0191a interfaceC0191a) {
        if (interfaceC0191a != null) {
            this.bvR.remove(interfaceC0191a);
        }
    }

    public void addActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        Set<Application.ActivityLifecycleCallbacks> set;
        if (activityLifecycleCallbacks == null || (set = this.bvS) == null) {
            return;
        }
        set.add(activityLifecycleCallbacks);
    }

    public void removeActivityLifecycleCallbacks(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        Set<Application.ActivityLifecycleCallbacks> set;
        if (activityLifecycleCallbacks == null || (set = this.bvS) == null) {
            return;
        }
        set.remove(activityLifecycleCallbacks);
    }
}
