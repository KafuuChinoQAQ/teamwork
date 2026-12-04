package android.support.transition;

import android.animation.LayoutTransition;
import android.util.Log;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class ao implements aq {
    private static LayoutTransition Ad;
    private static Field Ae;
    private static boolean Af;
    private static Method Ag;
    private static boolean Ah;

    ao() {
    }

    @Override // android.support.transition.aq
    public am j(ViewGroup viewGroup) {
        return ak.i(viewGroup);
    }

    @Override // android.support.transition.aq
    public void c(ViewGroup viewGroup, boolean z) {
        boolean z2 = false;
        if (Ad == null) {
            Ad = new LayoutTransition() { // from class: android.support.transition.ao.1
                @Override // android.animation.LayoutTransition
                public boolean isChangingLayout() {
                    return true;
                }
            };
            Ad.setAnimator(2, null);
            Ad.setAnimator(0, null);
            Ad.setAnimator(1, null);
            Ad.setAnimator(3, null);
            Ad.setAnimator(4, null);
        }
        if (z) {
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null) {
                if (layoutTransition.isRunning()) {
                    a(layoutTransition);
                }
                if (layoutTransition != Ad) {
                    viewGroup.setTag(y.a.transition_layout_save, layoutTransition);
                }
            }
            viewGroup.setLayoutTransition(Ad);
            return;
        }
        viewGroup.setLayoutTransition(null);
        if (!Af) {
            try {
                Ae = ViewGroup.class.getDeclaredField("mLayoutSuppressed");
                Ae.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewGroupUtilsApi14", "Failed to access mLayoutSuppressed field by reflection");
            }
            Af = true;
        }
        Field field = Ae;
        if (field != null) {
            try {
                boolean z3 = field.getBoolean(viewGroup);
                if (z3) {
                    try {
                        Ae.setBoolean(viewGroup, false);
                    } catch (IllegalAccessException unused2) {
                        z2 = z3;
                        Log.i("ViewGroupUtilsApi14", "Failed to get mLayoutSuppressed field by reflection");
                    }
                }
                z2 = z3;
            } catch (IllegalAccessException unused3) {
            }
        }
        if (z2) {
            viewGroup.requestLayout();
        }
        LayoutTransition layoutTransition2 = (LayoutTransition) viewGroup.getTag(y.a.transition_layout_save);
        if (layoutTransition2 != null) {
            viewGroup.setTag(y.a.transition_layout_save, null);
            viewGroup.setLayoutTransition(layoutTransition2);
        }
    }

    private static void a(LayoutTransition layoutTransition) {
        if (!Ah) {
            try {
                Ag = LayoutTransition.class.getDeclaredMethod("cancel", new Class[0]);
                Ag.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            }
            Ah = true;
        }
        Method method = Ag;
        if (method != null) {
            try {
                method.invoke(layoutTransition, new Object[0]);
            } catch (IllegalAccessException unused2) {
                Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
            } catch (InvocationTargetException unused3) {
                Log.i("ViewGroupUtilsApi14", "Failed to invoke cancel method by reflection");
            }
        }
    }
}
