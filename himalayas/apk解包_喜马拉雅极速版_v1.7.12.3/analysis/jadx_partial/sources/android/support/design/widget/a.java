package android.support.design.widget;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
class a {
    static final Interpolator lw = new LinearInterpolator();
    static final Interpolator lx = new android.support.v4.view.b.b();
    static final Interpolator ly = new android.support.v4.view.b.a();
    static final Interpolator lz = new android.support.v4.view.b.c();
    static final Interpolator lA = new DecelerateInterpolator();

    static float a(float f, float f2, float f3) {
        return f + (f3 * (f2 - f));
    }

    static int a(int i, int i2, float f) {
        return i + Math.round(f * (i2 - i));
    }
}
