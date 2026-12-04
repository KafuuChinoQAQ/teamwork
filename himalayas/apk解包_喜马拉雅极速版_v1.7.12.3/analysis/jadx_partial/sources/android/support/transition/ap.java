package android.support.transition;

import android.util.Log;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class ap extends ao {
    private static Method Aj;
    private static boolean Ak;

    ap() {
    }

    @Override // android.support.transition.ao, android.support.transition.aq
    public am j(ViewGroup viewGroup) {
        return new al(viewGroup);
    }

    @Override // android.support.transition.ao, android.support.transition.aq
    public void c(ViewGroup viewGroup, boolean z) {
        eI();
        Method method = Aj;
        if (method != null) {
            try {
                method.invoke(viewGroup, Boolean.valueOf(z));
            } catch (IllegalAccessException e) {
                Log.i("ViewUtilsApi18", "Failed to invoke suppressLayout method", e);
            } catch (InvocationTargetException e2) {
                Log.i("ViewUtilsApi18", "Error invoking suppressLayout method", e2);
            }
        }
    }

    private void eI() {
        if (Ak) {
            return;
        }
        try {
            Aj = ViewGroup.class.getDeclaredMethod("suppressLayout", Boolean.TYPE);
            Aj.setAccessible(true);
        } catch (NoSuchMethodException e) {
            Log.i("ViewUtilsApi18", "Failed to retrieve suppressLayout method", e);
        }
        Ak = true;
    }
}
