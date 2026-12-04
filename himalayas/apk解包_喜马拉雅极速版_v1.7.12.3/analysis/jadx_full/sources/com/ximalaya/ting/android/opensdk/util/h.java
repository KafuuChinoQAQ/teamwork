package com.ximalaya.ting.android.opensdk.util;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    public static Object b(Object obj, String str, Object[] objArr, Class<?>[] clsArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Class<?>[] clsArrA = c.a(clsArr);
        Object[] objArrN = c.n(objArr);
        Method method = obj.getClass().getMethod(str, clsArrA);
        if (method == null) {
            throw new NoSuchMethodException("No such accessible method: " + str + "() on object: " + obj.getClass().getName());
        }
        return method.invoke(obj, objArrN);
    }

    public static Object a(Class cls, String str, Object[] objArr, Class<?>[] clsArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (cls == null) {
            return null;
        }
        Class<?>[] clsArrA = c.a(clsArr);
        Object[] objArrN = c.n(objArr);
        Method method = cls.getMethod(str, clsArrA);
        if (method == null) {
            throw new NoSuchMethodException("No such accessible method: " + str + "() on object: " + cls.getName());
        }
        return method.invoke(null, objArrN);
    }
}
