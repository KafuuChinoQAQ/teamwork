package android.support.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class h implements i {
    private static Class<?> xW;
    private static boolean xX;
    private static Method xY;
    private static boolean xZ;
    private static Method ya;
    private static boolean yb;
    private final View yc;

    @Override // android.support.transition.i
    public void a(ViewGroup viewGroup, View view) {
    }

    static class a implements i.a {
        a() {
        }

        @Override // android.support.transition.i.a
        public i a(View view, ViewGroup viewGroup, Matrix matrix) {
            h.es();
            if (h.xY != null) {
                try {
                    return new h((View) h.xY.invoke(null, view, viewGroup, matrix));
                } catch (IllegalAccessException unused) {
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e.getCause());
                }
            }
            return null;
        }

        @Override // android.support.transition.i.a
        public void L(View view) {
            h.et();
            if (h.ya != null) {
                try {
                    h.ya.invoke(null, view);
                } catch (IllegalAccessException unused) {
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e.getCause());
                }
            }
        }
    }

    private h(View view) {
        this.yc = view;
    }

    @Override // android.support.transition.i
    public void setVisibility(int i) {
        this.yc.setVisibility(i);
    }

    private static void er() {
        if (xX) {
            return;
        }
        try {
            xW = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException e) {
            Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e);
        }
        xX = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void es() {
        if (xZ) {
            return;
        }
        try {
            er();
            xY = xW.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
            xY.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e);
        }
        xZ = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void et() {
        if (yb) {
            return;
        }
        try {
            er();
            ya = xW.getDeclaredMethod("removeGhost", View.class);
            ya.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e);
        }
        yb = true;
    }
}
