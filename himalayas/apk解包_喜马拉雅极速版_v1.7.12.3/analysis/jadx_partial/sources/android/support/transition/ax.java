package android.support.transition;

import android.util.Log;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class ax extends aw {
    private static Method AA;
    private static boolean AB;
    private static Method Ay;
    private static boolean Az;

    @Override // android.support.transition.av, android.support.transition.ba
    public void Z(View view) {
    }

    @Override // android.support.transition.av, android.support.transition.ba
    public void aa(View view) {
    }

    ax() {
    }

    @Override // android.support.transition.av, android.support.transition.ba
    public void e(View view, float f) {
        eK();
        Method method = Ay;
        if (method != null) {
            try {
                method.invoke(view, Float.valueOf(f));
                return;
            } catch (IllegalAccessException unused) {
                return;
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        view.setAlpha(f);
    }

    @Override // android.support.transition.av, android.support.transition.ba
    public float Y(View view) {
        eL();
        Method method = AA;
        if (method != null) {
            try {
                return ((Float) method.invoke(view, new Object[0])).floatValue();
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return super.Y(view);
    }

    private void eK() {
        if (Az) {
            return;
        }
        try {
            Ay = View.class.getDeclaredMethod("setTransitionAlpha", Float.TYPE);
            Ay.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("ViewUtilsApi19", "Failed to retrieve setTransitionAlpha method", e);
        }
        Az = true;
    }

    private void eL() {
        if (AB) {
            return;
        }
        try {
            AA = View.class.getDeclaredMethod("getTransitionAlpha", new Class[0]);
            AA.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("ViewUtilsApi19", "Failed to retrieve getTransitionAlpha method", e);
        }
        AB = true;
    }
}
