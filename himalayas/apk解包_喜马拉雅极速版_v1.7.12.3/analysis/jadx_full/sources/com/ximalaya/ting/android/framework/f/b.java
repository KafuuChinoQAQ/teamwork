package com.ximalaya.ting.android.framework.f;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class b {
    private static final Class<?>[] bvl = {Byte.TYPE, Short.TYPE, Character.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE};
    private static final Map<Class<?>, Class<?>> bvm = new HashMap();
    private static final Map<Class<?>, Class<?>> bvn;

    private static boolean jq(int i) {
        return (i & 7) == 0;
    }

    static {
        bvm.put(Boolean.TYPE, Boolean.class);
        bvm.put(Byte.TYPE, Byte.class);
        bvm.put(Character.TYPE, Character.class);
        bvm.put(Short.TYPE, Short.class);
        bvm.put(Integer.TYPE, Integer.class);
        bvm.put(Long.TYPE, Long.class);
        bvm.put(Double.TYPE, Double.class);
        bvm.put(Float.TYPE, Float.class);
        bvm.put(Void.TYPE, Void.TYPE);
        bvn = new HashMap();
        for (Class<?> cls : bvm.keySet()) {
            Class<?> cls2 = bvm.get(cls);
            if (!cls.equals(cls2)) {
                bvn.put(cls2, cls);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean c(AccessibleObject accessibleObject) {
        if (accessibleObject == 0 || accessibleObject.isAccessible()) {
            return false;
        }
        Member member = (Member) accessibleObject;
        if (!accessibleObject.isAccessible() && Modifier.isPublic(member.getModifiers()) && jq(member.getDeclaringClass().getModifiers())) {
            try {
                accessibleObject.setAccessible(true);
                return true;
            } catch (SecurityException unused) {
            }
        }
        return false;
    }
}
