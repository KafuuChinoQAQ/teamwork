package android.support.v4.widget;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.TextView;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    static final g Tg;

    static class g {
        private static Field Th;
        private static boolean Ti;
        private static Field Tj;
        private static boolean Tk;

        g() {
        }

        public void a(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        }

        private static Field ah(String str) {
            Field declaredField = null;
            try {
                declaredField = TextView.class.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException unused) {
                Log.e("TextViewCompatBase", "Could not retrieve " + str + " field.");
                return declaredField;
            }
        }

        private static int a(Field field, TextView textView) {
            try {
                return field.getInt(textView);
            } catch (IllegalAccessException unused) {
                Log.d("TextViewCompatBase", "Could not retrieve value of " + field.getName() + " field.");
                return -1;
            }
        }

        public int b(TextView textView) {
            if (!Tk) {
                Tj = ah("mMaxMode");
                Tk = true;
            }
            Field field = Tj;
            if (field == null || a(field, textView) != 1) {
                return -1;
            }
            if (!Ti) {
                Th = ah("mMaximum");
                Ti = true;
            }
            Field field2 = Th;
            if (field2 != null) {
                return a(field2, textView);
            }
            return -1;
        }

        public void b(TextView textView, int i) {
            textView.setTextAppearance(textView.getContext(), i);
        }

        public Drawable[] c(TextView textView) {
            return textView.getCompoundDrawables();
        }
    }

    static class a extends g {
        a() {
        }

        @Override // android.support.v4.widget.m.g
        public int b(TextView textView) {
            return textView.getMaxLines();
        }
    }

    static class b extends a {
        b() {
        }

        @Override // android.support.v4.widget.m.g
        public void a(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            boolean z = textView.getLayoutDirection() == 1;
            Drawable drawable5 = z ? drawable3 : drawable;
            if (!z) {
                drawable = drawable3;
            }
            textView.setCompoundDrawables(drawable5, drawable2, drawable, drawable4);
        }

        @Override // android.support.v4.widget.m.g
        public Drawable[] c(TextView textView) {
            boolean z = textView.getLayoutDirection() == 1;
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            if (z) {
                Drawable drawable = compoundDrawables[2];
                Drawable drawable2 = compoundDrawables[0];
                compoundDrawables[0] = drawable;
                compoundDrawables[2] = drawable2;
            }
            return compoundDrawables;
        }
    }

    static class c extends b {
        c() {
        }

        @Override // android.support.v4.widget.m.b, android.support.v4.widget.m.g
        public void a(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
            textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        }

        @Override // android.support.v4.widget.m.b, android.support.v4.widget.m.g
        public Drawable[] c(TextView textView) {
            return textView.getCompoundDrawablesRelative();
        }
    }

    static class d extends c {
        d() {
        }

        @Override // android.support.v4.widget.m.g
        public void b(TextView textView, int i) {
            textView.setTextAppearance(i);
        }
    }

    static class e extends d {
        e() {
        }
    }

    static class f extends e {
        f() {
        }
    }

    static {
        if (android.support.v4.os.a.hi()) {
            Tg = new f();
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            Tg = new e();
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            Tg = new d();
            return;
        }
        if (Build.VERSION.SDK_INT >= 18) {
            Tg = new c();
            return;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            Tg = new b();
        } else if (Build.VERSION.SDK_INT >= 16) {
            Tg = new a();
        } else {
            Tg = new g();
        }
    }

    public static void a(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        Tg.a(textView, drawable, drawable2, drawable3, drawable4);
    }

    public static int b(TextView textView) {
        return Tg.b(textView);
    }

    public static void b(TextView textView, int i) {
        Tg.b(textView, i);
    }

    public static Drawable[] c(TextView textView) {
        return Tg.c(textView);
    }
}
