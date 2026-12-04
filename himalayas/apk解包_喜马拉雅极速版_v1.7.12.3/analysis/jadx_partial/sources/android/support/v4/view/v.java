package android.support.v4.view;

import android.os.Build;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class v {
    static final c MP;

    static class c {
        c() {
        }

        public boolean m(ViewGroup viewGroup) {
            Boolean bool = (Boolean) viewGroup.getTag(android.support.a.a.c.tag_transition_group);
            return ((bool == null || !bool.booleanValue()) && viewGroup.getBackground() == null && t.au(viewGroup) == null) ? false : true;
        }
    }

    static class a extends c {
        a() {
        }
    }

    static class b extends a {
        b() {
        }

        @Override // android.support.v4.view.v.c
        public boolean m(ViewGroup viewGroup) {
            return viewGroup.isTransitionGroup();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            MP = new b();
        } else if (Build.VERSION.SDK_INT >= 18) {
            MP = new a();
        } else {
            MP = new c();
        }
    }

    public static boolean m(ViewGroup viewGroup) {
        return MP.m(viewGroup);
    }
}
