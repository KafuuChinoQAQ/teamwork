package okhttp3.internal.h;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class e<T> {
    private final Class<?> dRK;
    private final String dRL;
    private final Class[] dRM;

    e(Class<?> cls, String str, Class... clsArr) {
        this.dRK = cls;
        this.dRL = str;
        this.dRM = clsArr;
    }

    public boolean bK(T t) {
        return z(t.getClass()) != null;
    }

    public Object a(T t, Object... objArr) throws InvocationTargetException {
        Method methodZ = z(t.getClass());
        if (methodZ == null) {
            return null;
        }
        try {
            return methodZ.invoke(t, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    public Object b(T t, Object... objArr) {
        try {
            return a(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public Object invoke(T t, Object... objArr) throws InvocationTargetException {
        Method methodZ = z(t.getClass());
        if (methodZ == null) {
            throw new AssertionError("Method " + this.dRL + " not supported for object " + t);
        }
        try {
            return methodZ.invoke(t, objArr);
        } catch (IllegalAccessException e) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodZ);
            assertionError.initCause(e);
            throw assertionError;
        }
    }

    public Object c(T t, Object... objArr) {
        try {
            return invoke(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    private Method z(Class<?> cls) {
        Class<?> cls2;
        String str = this.dRL;
        if (str == null) {
            return null;
        }
        Method methodC = c(cls, str, this.dRM);
        if (methodC == null || (cls2 = this.dRK) == null || cls2.isAssignableFrom(methodC.getReturnType())) {
            return methodC;
        }
        return null;
    }

    private static Method c(Class<?> cls, String str, Class[] clsArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
                return method;
            } catch (NoSuchMethodException unused) {
                return method;
            }
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }
}
