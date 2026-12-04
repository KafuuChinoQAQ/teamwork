package android.arch.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h {
    private static Map<Class, Integer> bR = new HashMap();
    private static Map<Class, List<Constructor<? extends b>>> bS = new HashMap();

    static GenericLifecycleObserver k(Object obj) {
        if (obj instanceof FullLifecycleObserver) {
            return new FullLifecycleObserverAdapter((FullLifecycleObserver) obj);
        }
        if (obj instanceof GenericLifecycleObserver) {
            return (GenericLifecycleObserver) obj;
        }
        Class<?> cls = obj.getClass();
        if (f(cls) == 2) {
            List<Constructor<? extends b>> list = bS.get(cls);
            if (list.size() == 1) {
                return new SingleGeneratedAdapterObserver(a(list.get(0), obj));
            }
            b[] bVarArr = new b[list.size()];
            for (int i = 0; i < list.size(); i++) {
                bVarArr[i] = a(list.get(i), obj);
            }
            return new CompositeGeneratedAdaptersObserver(bVarArr);
        }
        return new ReflectiveGenericLifecycleObserver(obj);
    }

    private static b a(Constructor<? extends b> constructor, Object obj) {
        try {
            return constructor.newInstance(obj);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    private static Constructor<? extends b> e(Class<?> cls) {
        try {
            Package r0 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r0 != null ? r0.getName() : "";
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            String strN = N(canonicalName);
            if (!name.isEmpty()) {
                strN = name + "." + strN;
            }
            Constructor declaredConstructor = Class.forName(strN).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }

    private static int f(Class<?> cls) {
        if (bR.containsKey(cls)) {
            return bR.get(cls).intValue();
        }
        int iG = g(cls);
        bR.put(cls, Integer.valueOf(iG));
        return iG;
    }

    private static int g(Class<?> cls) {
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends b> constructorE = e(cls);
        if (constructorE != null) {
            bS.put(cls, Collections.singletonList(constructorE));
            return 2;
        }
        if (a.bs.b(cls)) {
            return 1;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        ArrayList arrayList = null;
        if (h(superclass)) {
            if (f(superclass) == 1) {
                return 1;
            }
            arrayList = new ArrayList(bS.get(superclass));
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (h(cls2)) {
                if (f(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.addAll(bS.get(cls2));
            }
        }
        if (arrayList == null) {
            return 1;
        }
        bS.put(cls, arrayList);
        return 2;
    }

    private static boolean h(Class<?> cls) {
        return cls != null && d.class.isAssignableFrom(cls);
    }

    public static String N(String str) {
        return str.replace(".", "_") + "_LifecycleAdapter";
    }
}
