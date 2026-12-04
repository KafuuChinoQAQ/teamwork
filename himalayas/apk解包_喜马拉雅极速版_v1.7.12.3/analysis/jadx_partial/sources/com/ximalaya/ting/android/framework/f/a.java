package com.ximalaya.ting.android.framework.f;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static Map<String, Field> bvk = new HashMap();

    private static String b(Class<?> cls, String str) {
        return cls.toString() + "#" + str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static Field a(Class<?> cls, String str, boolean z) {
        Field field;
        d.a(cls != null, "The class must not be null", new Object[0]);
        d.a(!TextUtils.isEmpty(str), "The field name must not be blank/empty", new Object[0]);
        String strB = b(cls, str);
        synchronized (bvk) {
            field = bvk.get(strB);
        }
        if (field != null) {
            if (z && !field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!Modifier.isPublic(declaredField.getModifiers())) {
                    if (!z) {
                        continue;
                    } else {
                        declaredField.setAccessible(true);
                    }
                }
                synchronized (bvk) {
                    bvk.put(strB, declaredField);
                }
                return declaredField;
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field2 = null;
        Iterator<Class<?>> it = c.w(cls).iterator();
        while (it.hasNext()) {
            try {
                Field field3 = it.next().getField(str);
                d.a(field2 == null, "Reference to field %s is ambiguous relative to %s; a matching field exists on two or more implemented interfaces.", str, cls);
                field2 = field3;
            } catch (NoSuchFieldException unused2) {
            }
        }
        synchronized (bvk) {
            bvk.put(strB, field2);
        }
        return field2;
    }

    public static Object a(Field field, Object obj, boolean z) throws IllegalAccessException {
        d.a(field != null, "The field must not be null", new Object[0]);
        if (z && !field.isAccessible()) {
            field.setAccessible(true);
        } else {
            b.c(field);
        }
        return field.get(obj);
    }

    public static Object g(Object obj, String str) throws IllegalAccessException {
        d.a(obj != null, "target object must not be null", new Object[0]);
        Class<?> cls = obj.getClass();
        Field fieldA = a(cls, str, true);
        d.a(fieldA != null, "Cannot locate field %s on %s", str, cls);
        return a(fieldA, obj, false);
    }
}
