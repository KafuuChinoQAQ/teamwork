package com.ximalaya.ting.android.firework;

import android.app.Activity;
import android.support.v4.app.Fragment;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static Throwable ajc$initFailureCause;
    public static final a bqw = null;
    private int bqv = 0;
    private long aYT = 0;

    static {
        try {
            ajc$postClinit();
        } catch (Throwable th) {
            ajc$initFailureCause = th;
        }
    }

    public static a HT() {
        a aVar = bqw;
        if (aVar != null) {
            return aVar;
        }
        throw new org.a.a.b("com.ximalaya.ting.android.firework.FireworkAgent", ajc$initFailureCause);
    }

    private static void ajc$postClinit() {
        bqw = new a();
    }

    public static void onFragmentResume(Object obj) {
        if (obj instanceof Fragment) {
            Fragment fragment = (Fragment) obj;
            if (fragment.isHidden() || !d.isParentFraVisible(fragment)) {
                return;
            }
            realVisible(fragment);
        }
    }

    public static void onFragmentPause(Object obj) {
        if (obj instanceof Fragment) {
            Fragment fragment = (Fragment) obj;
            if (!fragment.getUserVisibleHint() || fragment.isHidden()) {
                return;
            }
            realHidden(fragment);
        }
    }

    public static void setFragmentUserVisibleHint(Object obj, boolean z) {
        if (obj instanceof Fragment) {
            Fragment fragment = (Fragment) obj;
            if (z) {
                realVisible(fragment);
            } else {
                realHidden(fragment);
            }
        }
    }

    public static void onFragmentHiddenChanged(Object obj, boolean z) {
        if (obj instanceof Fragment) {
            Fragment fragment = (Fragment) obj;
            if (!z) {
                realVisible(fragment);
            } else {
                realHidden(fragment);
            }
        }
    }

    public static void onActivityPause(Activity activity) {
        b.HU().ba(activity);
    }

    public static void onActivityResume(Activity activity) {
        b.HU().aZ(activity);
    }

    public static void d(View view, String str) {
        if (view == null) {
            return;
        }
        view.setTag(c.a.firework_page_logic_name, str);
    }

    private static void realVisible(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        if (fragment.getUserVisibleHint() && fragment.isResumed() && d.isParentFraVisible(fragment)) {
            b.HU().aZ(fragment);
        }
    }

    private static void realHidden(Fragment fragment) {
        b.HU().ba(fragment);
    }

    public void a(org.a.a.a aVar) {
        if (aVar.getTarget() instanceof Activity) {
            if (this.bqv == 0 || aVar.getTarget().hashCode() != this.bqv || com.ximalaya.ting.android.d.a.currentTimeMillis() - this.aYT > 500) {
                this.bqv = aVar.getTarget().hashCode();
                this.aYT = com.ximalaya.ting.android.d.a.currentTimeMillis();
                b.HU().onBackPressed();
            }
        }
    }
}
