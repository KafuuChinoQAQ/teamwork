package android.support.transition;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
class j {
    private static final i.a yd;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            yd = new h.a();
        } else {
            yd = new g.a();
        }
    }

    static i a(View view, ViewGroup viewGroup, Matrix matrix) {
        return yd.a(view, viewGroup, matrix);
    }

    static void L(View view) {
        yd.L(view);
    }
}
