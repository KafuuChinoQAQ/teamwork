package android.support.transition;

import android.animation.Animator;
import android.graphics.Matrix;
import android.os.Build;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
class k {
    private static final n ye;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            ye = new m();
        } else {
            ye = new l();
        }
    }

    static void f(ImageView imageView) {
        ye.f(imageView);
    }

    static void b(ImageView imageView, Matrix matrix) {
        ye.b(imageView, matrix);
    }

    static void a(ImageView imageView, Animator animator) {
        ye.a(imageView, animator);
    }
}
