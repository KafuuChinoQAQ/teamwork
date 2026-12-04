package android.support.v4.e;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static Method KA;
    private static Method KB;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                KB = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
                return;
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
        try {
            Class<?> cls = Class.forName("libcore.icu.ICU");
            if (cls != null) {
                KA = cls.getMethod("getScript", String.class);
                KB = cls.getMethod("addLikelySubtags", String.class);
            }
        } catch (Exception e2) {
            KA = null;
            KB = null;
            Log.w("ICUCompat", e2);
        }
    }

    public static String a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return ((Locale) KB.invoke(null, locale)).getScript();
            } catch (IllegalAccessException e) {
                Log.w("ICUCompat", e);
                return locale.getScript();
            } catch (InvocationTargetException e2) {
                Log.w("ICUCompat", e2);
                return locale.getScript();
            }
        }
        String strB = b(locale);
        if (strB != null) {
            return getScript(strB);
        }
        return null;
    }

    private static String getScript(String str) {
        try {
            if (KA != null) {
                return (String) KA.invoke(null, str);
            }
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
        }
        return null;
    }

    private static String b(Locale locale) {
        String string = locale.toString();
        try {
            if (KB != null) {
                return (String) KB.invoke(null, string);
            }
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
        }
        return string;
    }
}
