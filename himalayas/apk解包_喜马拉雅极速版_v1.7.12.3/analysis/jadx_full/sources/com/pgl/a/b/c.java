package com.pgl.a.b;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class<?>, Class<?>> f2949a = new HashMap();

    public static class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<? extends T> f2950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final T f2951b;
    }

    static {
        f2949a.put(Boolean.class, Boolean.TYPE);
        f2949a.put(Byte.class, Byte.TYPE);
        f2949a.put(Character.class, Character.TYPE);
        f2949a.put(Short.class, Short.TYPE);
        f2949a.put(Integer.class, Integer.TYPE);
        f2949a.put(Float.class, Float.TYPE);
        f2949a.put(Long.class, Long.TYPE);
        f2949a.put(Double.class, Double.TYPE);
        f2949a.put(Boolean.TYPE, Boolean.TYPE);
        f2949a.put(Byte.TYPE, Byte.TYPE);
        f2949a.put(Character.TYPE, Character.TYPE);
        f2949a.put(Short.TYPE, Short.TYPE);
        f2949a.put(Integer.TYPE, Integer.TYPE);
        f2949a.put(Float.TYPE, Float.TYPE);
        f2949a.put(Long.TYPE, Long.TYPE);
        f2949a.put(Double.TYPE, Double.TYPE);
    }

    private static Method a(Class<?> cls, String str, Class... clsArr) throws NoSuchMethodException {
        Method methodA = a(cls.getDeclaredMethods(), str, (Class<?>[]) clsArr);
        if (methodA != null) {
            methodA.setAccessible(true);
            return methodA;
        }
        if (cls.getSuperclass() != null) {
            return a(cls.getSuperclass(), str, clsArr);
        }
        throw new NoSuchMethodException();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private static Method a(Method[] methodArr, String str, Class<?>[] clsArr) {
        if (str == null) {
            throw new NullPointerException("Method name must not be null.");
        }
        for (Method method : methodArr) {
            if (method.getName().equals(str) && a(method.getParameterTypes(), clsArr)) {
                return method;
            }
        }
        return null;
    }

    private static boolean a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr == null) {
            return clsArr2 == null || clsArr2.length == 0;
        }
        if (clsArr2 == null) {
            return clsArr.length == 0;
        }
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i = 0; i < clsArr.length; i++) {
            if (!clsArr[i].isAssignableFrom(clsArr2[i]) && (!f2949a.containsKey(clsArr[i]) || !f2949a.get(clsArr[i]).equals(f2949a.get(clsArr2[i])))) {
                return false;
            }
        }
        return true;
    }

    private static Class<?>[] a(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null || !(obj instanceof a)) {
                clsArr[i] = obj == null ? null : obj.getClass();
            } else {
                clsArr[i] = ((a) obj).f2950a;
            }
        }
        return clsArr;
    }

    public static void b(String str, String str2, Object... objArr) {
        try {
            c(Class.forName(str), str2, objArr);
        } catch (Exception unused) {
        }
    }

    public static void c(Class<?> cls, String str, Object... objArr) throws IllegalAccessException, InvocationTargetException {
        a(cls, str, a(objArr)).invoke(null, g(objArr));
    }

    private static Object[] g(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Object[] objArr2 = new Object[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null || !(obj instanceof a)) {
                objArr2[i] = obj;
            } else {
                objArr2[i] = ((a) obj).f2951b;
            }
        }
        return objArr2;
    }
}
