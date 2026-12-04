package android.support.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.util.Property;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
class au {
    private static final ba As;
    private static Field At;
    private static boolean Au;
    static final Property<View, Float> Av;
    static final Property<View, Rect> Aw;

    static {
        if (Build.VERSION.SDK_INT >= 22) {
            As = new az();
        } else if (Build.VERSION.SDK_INT >= 21) {
            As = new ay();
        } else if (Build.VERSION.SDK_INT >= 19) {
            As = new ax();
        } else if (Build.VERSION.SDK_INT >= 18) {
            As = new aw();
        } else {
            As = new av();
        }
        Av = new Property<View, Float>(Float.class, "translationAlpha") { // from class: android.support.transition.au.1
            @Override // android.util.Property
            /* JADX INFO: renamed from: ab, reason: merged with bridge method [inline-methods] */
            public Float get(View view) {
                return Float.valueOf(au.Y(view));
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void set(View view, Float f) {
                au.e(view, f.floatValue());
            }
        };
        Aw = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: android.support.transition.au.2
            @Override // android.util.Property
            /* JADX INFO: renamed from: ac, reason: merged with bridge method [inline-methods] */
            public Rect get(View view) {
                return android.support.v4.view.t.aG(view);
            }

            @Override // android.util.Property
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void set(View view, Rect rect) {
                android.support.v4.view.t.f(view, rect);
            }
        };
    }

    static at W(View view) {
        return As.W(view);
    }

    static be X(View view) {
        return As.X(view);
    }

    static void e(View view, float f) {
        As.e(view, f);
    }

    static float Y(View view) {
        return As.Y(view);
    }

    static void Z(View view) {
        As.Z(view);
    }

    static void aa(View view) {
        As.aa(view);
    }

    static void p(View view, int i) {
        eJ();
        Field field = At;
        if (field != null) {
            try {
                At.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused) {
            }
        }
    }

    static void a(View view, Matrix matrix) {
        As.a(view, matrix);
    }

    static void b(View view, Matrix matrix) {
        As.b(view, matrix);
    }

    static void c(View view, Matrix matrix) {
        As.c(view, matrix);
    }

    static void f(View view, int i, int i2, int i3, int i4) {
        As.f(view, i, i2, i3, i4);
    }

    private static void eJ() {
        if (Au) {
            return;
        }
        try {
            At = View.class.getDeclaredField("mViewFlags");
            At.setAccessible(true);
        } catch (NoSuchFieldException unused) {
            Log.i("ViewUtils", "fetchViewFlagsField: ");
        }
        Au = true;
    }
}
