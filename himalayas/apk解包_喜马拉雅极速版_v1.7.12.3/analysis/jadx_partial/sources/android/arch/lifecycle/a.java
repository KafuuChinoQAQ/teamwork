package android.arch.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class a {
    static a bs = new a();
    private final Map<Class, C0001a> bt = new HashMap();
    private final Map<Class, Boolean> bu = new HashMap();

    a() {
    }

    boolean b(Class cls) {
        if (this.bu.containsKey(cls)) {
            return this.bu.get(cls).booleanValue();
        }
        Method[] methodArrC = c(cls);
        for (Method method : methodArrC) {
            if (((l) method.getAnnotation(l.class)) != null) {
                a(cls, methodArrC);
                return true;
            }
        }
        this.bu.put(cls, false);
        return false;
    }

    private Method[] c(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
        }
    }

    C0001a d(Class cls) {
        C0001a c0001a = this.bt.get(cls);
        return c0001a != null ? c0001a : a(cls, null);
    }

    private void a(Map<b, c.a> map, b bVar, c.a aVar, Class cls) {
        c.a aVar2 = map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.by.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    private C0001a a(Class cls, Method[] methodArr) {
        int i;
        C0001a c0001aD;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (c0001aD = d(superclass)) != null) {
            map.putAll(c0001aD.bw);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry<b, c.a> entry : d(cls2).bw.entrySet()) {
                a(map, entry.getKey(), entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = c(cls);
        }
        boolean z = false;
        for (Method method : methodArr) {
            l lVar = (l) method.getAnnotation(l.class);
            if (lVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i = 0;
                } else {
                    if (!parameterTypes[0].isAssignableFrom(e.class)) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i = 1;
                }
                c.a aVarAr = lVar.ar();
                if (parameterTypes.length > 1) {
                    if (!parameterTypes[1].isAssignableFrom(c.a.class)) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarAr != c.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                a(map, new b(i, method), aVarAr, cls);
                z = true;
            }
        }
        C0001a c0001a = new C0001a(map);
        this.bt.put(cls, c0001a);
        this.bu.put(cls, Boolean.valueOf(z));
        return c0001a;
    }

    /* JADX INFO: renamed from: android.arch.lifecycle.a$a, reason: collision with other inner class name */
    static class C0001a {
        final Map<c.a, List<b>> bv = new HashMap();
        final Map<b, c.a> bw;

        C0001a(Map<b, c.a> map) {
            this.bw = map;
            for (Map.Entry<b, c.a> entry : map.entrySet()) {
                c.a value = entry.getValue();
                List<b> arrayList = this.bv.get(value);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.bv.put(value, arrayList);
                }
                arrayList.add(entry.getKey());
            }
        }

        void a(e eVar, c.a aVar, Object obj) {
            a(this.bv.get(aVar), eVar, aVar, obj);
            a(this.bv.get(c.a.ON_ANY), eVar, aVar, obj);
        }

        private static void a(List<b> list, e eVar, c.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    list.get(size).b(eVar, aVar, obj);
                }
            }
        }
    }

    static class b {
        final int bx;
        final Method by;

        b(int i, Method method) {
            this.bx = i;
            this.by = method;
            this.by.setAccessible(true);
        }

        void b(e eVar, c.a aVar, Object obj) {
            try {
                switch (this.bx) {
                    case 0:
                        this.by.invoke(obj, new Object[0]);
                        return;
                    case 1:
                        this.by.invoke(obj, eVar);
                        return;
                    case 2:
                        this.by.invoke(obj, eVar, aVar);
                        return;
                    default:
                        return;
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (InvocationTargetException e2) {
                throw new RuntimeException("Failed to call observer method", e2.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.bx == bVar.bx && this.by.getName().equals(bVar.by.getName());
        }

        public int hashCode() {
            return (this.bx * 31) + this.by.getName().hashCode();
        }
    }
}
