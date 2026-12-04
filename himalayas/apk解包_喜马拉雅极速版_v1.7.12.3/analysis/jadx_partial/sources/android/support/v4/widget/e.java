package android.support.v4.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.CompoundButton;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final c Qb;

    static {
        if (Build.VERSION.SDK_INT >= 23) {
            Qb = new b();
        } else if (Build.VERSION.SDK_INT >= 21) {
            Qb = new a();
        } else {
            Qb = new c();
        }
    }

    static class c {
        private static Field Qc;
        private static boolean Qd;

        c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(CompoundButton compoundButton, ColorStateList colorStateList) {
            if (compoundButton instanceof n) {
                ((n) compoundButton).setSupportButtonTintList(colorStateList);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(CompoundButton compoundButton, PorterDuff.Mode mode) {
            if (compoundButton instanceof n) {
                ((n) compoundButton).setSupportButtonTintMode(mode);
            }
        }

        public Drawable a(CompoundButton compoundButton) {
            if (!Qd) {
                try {
                    Qc = CompoundButton.class.getDeclaredField("mButtonDrawable");
                    Qc.setAccessible(true);
                } catch (NoSuchFieldException e) {
                    Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e);
                }
                Qd = true;
            }
            Field field = Qc;
            if (field != null) {
                try {
                    return (Drawable) field.get(compoundButton);
                } catch (IllegalAccessException e2) {
                    Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e2);
                    Qc = null;
                }
            }
            return null;
        }
    }

    static class a extends c {
        a() {
        }

        @Override // android.support.v4.widget.e.c
        public void a(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        @Override // android.support.v4.widget.e.c
        public void a(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    static class b extends a {
        b() {
        }

        @Override // android.support.v4.widget.e.c
        public Drawable a(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    public static void a(CompoundButton compoundButton, ColorStateList colorStateList) {
        Qb.a(compoundButton, colorStateList);
    }

    public static void a(CompoundButton compoundButton, PorterDuff.Mode mode) {
        Qb.a(compoundButton, mode);
    }

    public static Drawable a(CompoundButton compoundButton) {
        return Qb.a(compoundButton);
    }
}
