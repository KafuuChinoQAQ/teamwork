package android.support.v7.c.a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v7.widget.k;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    private static final ThreadLocal<TypedValue> XM = new ThreadLocal<>();
    private static final WeakHashMap<Context, SparseArray<a>> XN = new WeakHashMap<>(0);
    private static final Object XO = new Object();

    public static ColorStateList l(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i);
        }
        ColorStateList colorStateListQ = q(context, i);
        if (colorStateListQ != null) {
            return colorStateListQ;
        }
        ColorStateList colorStateListP = p(context, i);
        if (colorStateListP != null) {
            a(context, i, colorStateListP);
            return colorStateListP;
        }
        return android.support.v4.content.a.l(context, i);
    }

    public static Drawable k(Context context, int i) {
        return k.mP().k(context, i);
    }

    private static ColorStateList p(Context context, int i) {
        if (r(context, i)) {
            return null;
        }
        Resources resources = context.getResources();
        try {
            return android.support.v7.c.a.a.createFromXml(resources, resources.getXml(i), context.getTheme());
        } catch (Exception e) {
            Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }

    private static ColorStateList q(Context context, int i) {
        a aVar;
        synchronized (XO) {
            SparseArray<a> sparseArray = XN.get(context);
            if (sparseArray != null && sparseArray.size() > 0 && (aVar = sparseArray.get(i)) != null) {
                if (aVar.XQ.equals(context.getResources().getConfiguration())) {
                    return aVar.XP;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    private static void a(Context context, int i, ColorStateList colorStateList) {
        synchronized (XO) {
            SparseArray<a> sparseArray = XN.get(context);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                XN.put(context, sparseArray);
            }
            sparseArray.append(i, new a(colorStateList, context.getResources().getConfiguration()));
        }
    }

    private static boolean r(Context context, int i) {
        Resources resources = context.getResources();
        TypedValue typedValueJW = jW();
        resources.getValue(i, typedValueJW, true);
        return typedValueJW.type >= 28 && typedValueJW.type <= 31;
    }

    private static TypedValue jW() {
        TypedValue typedValue = XM.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        XM.set(typedValue2);
        return typedValue2;
    }

    private static class a {
        final ColorStateList XP;
        final Configuration XQ;

        a(ColorStateList colorStateList, Configuration configuration) {
            this.XP = colorStateList;
            this.XQ = configuration;
        }
    }
}
