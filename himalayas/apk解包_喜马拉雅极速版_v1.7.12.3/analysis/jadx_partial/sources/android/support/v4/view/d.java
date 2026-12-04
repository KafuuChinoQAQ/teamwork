package android.support.v4.view;

import android.os.Build;
import android.util.Log;
import android.view.LayoutInflater;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static Field LL;
    private static boolean LM;
    static final b LN;

    static void a(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!LM) {
            try {
                LL = LayoutInflater.class.getDeclaredField("mFactory2");
                LL.setAccessible(true);
            } catch (NoSuchFieldException e) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 Could not find field 'mFactory2' on class " + LayoutInflater.class.getName() + "; inflation may have unexpected results.", e);
            }
            LM = true;
        }
        Field field = LL;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException e2) {
                Log.e("LayoutInflaterCompatHC", "forceSetFactory2 could not set the Factory2 on LayoutInflater " + layoutInflater + "; inflation may have unexpected results.", e2);
            }
        }
    }

    static class b {
        b() {
        }

        public void b(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
            layoutInflater.setFactory2(factory2);
            LayoutInflater.Factory factory = layoutInflater.getFactory();
            if (factory instanceof LayoutInflater.Factory2) {
                d.a(layoutInflater, (LayoutInflater.Factory2) factory);
            } else {
                d.a(layoutInflater, factory2);
            }
        }
    }

    static class a extends b {
        a() {
        }

        @Override // android.support.v4.view.d.b
        public void b(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
            layoutInflater.setFactory2(factory2);
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            LN = new a();
        } else {
            LN = new b();
        }
    }

    public static void b(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        LN.b(layoutInflater, factory2);
    }
}
