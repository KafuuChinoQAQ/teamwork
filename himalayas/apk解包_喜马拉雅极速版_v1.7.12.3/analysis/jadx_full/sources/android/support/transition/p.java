package android.support.transition;

import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Build;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
class p {
    private static final s yj;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            yj = new r();
        } else {
            yj = new q();
        }
    }

    static <T> ObjectAnimator a(T t, Property<T, PointF> property, Path path) {
        return yj.a(t, property, path);
    }
}
