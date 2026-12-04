package android.support.transition;

import android.animation.PropertyValuesHolder;
import android.graphics.Path;
import android.graphics.PointF;
import android.os.Build;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
class u {
    private static final x yr;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            yr = new w();
        } else {
            yr = new v();
        }
    }

    static PropertyValuesHolder a(Property<?, PointF> property, Path path) {
        return yr.a(property, path);
    }
}
