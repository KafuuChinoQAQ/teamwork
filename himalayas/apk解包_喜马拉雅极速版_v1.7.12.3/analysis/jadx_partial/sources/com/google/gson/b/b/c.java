package com.google.gson.b.b;

import com.google.gson.l;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class c extends b {
    private static Class aTN;
    private final Object aTO = zJ();
    private final Field aTP = zK();

    c() {
    }

    @Override // com.google.gson.b.b.b
    public void a(AccessibleObject accessibleObject) {
        if (b(accessibleObject)) {
            return;
        }
        try {
            accessibleObject.setAccessible(true);
        } catch (SecurityException e) {
            throw new l("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
        }
    }

    boolean b(AccessibleObject accessibleObject) {
        if (this.aTO != null && this.aTP != null) {
            try {
                aTN.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.aTO, accessibleObject, Long.valueOf(((Long) aTN.getMethod("objectFieldOffset", Field.class).invoke(this.aTO, this.aTP)).longValue()), true);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    private static Object zJ() {
        try {
            aTN = Class.forName("sun.misc.Unsafe");
            Field declaredField = aTN.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    private static Field zK() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }
}
