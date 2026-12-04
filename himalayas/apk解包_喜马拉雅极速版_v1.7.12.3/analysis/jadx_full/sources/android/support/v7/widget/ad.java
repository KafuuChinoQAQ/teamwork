package android.support.v7.widget;

import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class ad {
    public static final Rect aiq = new Rect();
    private static Class<?> air;

    static {
        if (Build.VERSION.SDK_INT >= 18) {
            try {
                air = Class.forName("android.graphics.Insets");
            } catch (ClassNotFoundException unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    public static Rect w(Drawable drawable) {
        if (air != null) {
            try {
                Drawable drawableL = android.support.v4.a.a.a.l(drawable);
                Object objInvoke = drawableL.getClass().getMethod("getOpticalInsets", new Class[0]).invoke(drawableL, new Object[0]);
                if (objInvoke != null) {
                    Rect rect = new Rect();
                    for (Field field : air.getFields()) {
                        switch (field.getName()) {
                            case "left":
                                rect.left = field.getInt(objInvoke);
                                break;
                            case "top":
                                rect.top = field.getInt(objInvoke);
                                break;
                            case "right":
                                rect.right = field.getInt(objInvoke);
                                break;
                            case "bottom":
                                rect.bottom = field.getInt(objInvoke);
                                break;
                        }
                    }
                    return rect;
                }
            } catch (Exception unused) {
                Log.e("DrawableUtils", "Couldn't obtain the optical insets. Ignoring.");
            }
        }
        return aiq;
    }

    static void x(Drawable drawable) {
        if (Build.VERSION.SDK_INT == 21 && "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName())) {
            z(drawable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean y(Drawable drawable) {
        if (Build.VERSION.SDK_INT < 15 && (drawable instanceof InsetDrawable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 15 && (drawable instanceof GradientDrawable)) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 17 && (drawable instanceof LayerDrawable)) {
            return false;
        }
        if (drawable instanceof DrawableContainer) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
                return true;
            }
            for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
                if (!y(drawable2)) {
                    return false;
                }
            }
            return true;
        }
        if (drawable instanceof android.support.v4.a.a.f) {
            return y(((android.support.v4.a.a.f) drawable).gE());
        }
        if (drawable instanceof android.support.v7.d.a.a) {
            return y(((android.support.v7.d.a.a) drawable).gE());
        }
        if (drawable instanceof ScaleDrawable) {
            return y(((ScaleDrawable) drawable).getDrawable());
        }
        return true;
    }

    private static void z(Drawable drawable) {
        int[] state = drawable.getState();
        if (state == null || state.length == 0) {
            drawable.setState(az.ka);
        } else {
            drawable.setState(az.EMPTY_STATE_SET);
        }
        drawable.setState(state);
    }

    public static PorterDuff.Mode a(int i, PorterDuff.Mode mode) {
        if (i == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
