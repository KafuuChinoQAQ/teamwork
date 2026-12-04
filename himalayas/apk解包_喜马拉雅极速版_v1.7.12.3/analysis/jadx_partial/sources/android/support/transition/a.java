package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
class a {
    private static final d wn;

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            wn = new c();
        } else {
            wn = new b();
        }
    }

    static void a(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        wn.a(animator, animatorListenerAdapter);
    }

    static void b(Animator animator) {
        wn.b(animator);
    }

    static void c(Animator animator) {
        wn.c(animator);
    }
}
