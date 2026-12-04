package android.support.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class ay extends ax {
    private static Method AC;
    private static boolean AD;
    private static Method AE;
    private static boolean AF;
    private static Method AG;
    private static boolean AH;

    ay() {
    }

    @Override // android.support.transition.av, android.support.transition.ba
    public void a(View view, Matrix matrix) {
        eM();
        Method method = AC;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @Override // android.support.transition.av, android.support.transition.ba
    public void b(View view, Matrix matrix) {
        eN();
        Method method = AE;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    @Override // android.support.transition.av, android.support.transition.ba
    public void c(View view, Matrix matrix) {
        eO();
        Method method = AG;
        if (method != null) {
            try {
                method.invoke(view, matrix);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e.getCause());
            } catch (InvocationTargetException unused) {
            }
        }
    }

    private void eM() {
        if (AD) {
            return;
        }
        try {
            AC = View.class.getDeclaredMethod("transformMatrixToGlobal", Matrix.class);
            AC.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("ViewUtilsApi21", "Failed to retrieve transformMatrixToGlobal method", e);
        }
        AD = true;
    }

    private void eN() {
        if (AF) {
            return;
        }
        try {
            AE = View.class.getDeclaredMethod("transformMatrixToLocal", Matrix.class);
            AE.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("ViewUtilsApi21", "Failed to retrieve transformMatrixToLocal method", e);
        }
        AF = true;
    }

    private void eO() {
        if (AH) {
            return;
        }
        try {
            AG = View.class.getDeclaredMethod("setAnimationMatrix", Matrix.class);
            AG.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("ViewUtilsApi21", "Failed to retrieve setAnimationMatrix method", e);
        }
        AH = true;
    }
}
