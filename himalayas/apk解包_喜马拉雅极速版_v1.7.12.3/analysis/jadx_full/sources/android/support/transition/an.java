package android.support.transition;

import android.os.Build;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
class an {
    private static final aq Ac;

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            Ac = new ap();
        } else {
            Ac = new ao();
        }
    }

    static am j(ViewGroup viewGroup) {
        return Ac.j(viewGroup);
    }

    static void c(ViewGroup viewGroup, boolean z) {
        Ac.c(viewGroup, z);
    }
}
