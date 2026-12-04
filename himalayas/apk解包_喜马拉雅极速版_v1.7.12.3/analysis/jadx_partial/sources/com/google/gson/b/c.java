package com.google.gson.b;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private final com.google.gson.b.b.b aQQ = com.google.gson.b.b.b.zI();
    private final Map<Type, com.google.gson.g<?>> instanceCreators;

    public c(Map<Type, com.google.gson.g<?>> map) {
        this.instanceCreators = map;
    }

    public <T> i<T> a(com.google.gson.c.a<T> aVar) {
        final Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        final com.google.gson.g<?> gVar = this.instanceCreators.get(type);
        if (gVar != null) {
            return new i<T>() { // from class: com.google.gson.b.c.1
                @Override // com.google.gson.b.i
                public T zm() {
                    return (T) gVar.c(type);
                }
            };
        }
        final com.google.gson.g<?> gVar2 = this.instanceCreators.get(rawType);
        if (gVar2 != null) {
            return new i<T>() { // from class: com.google.gson.b.c.7
                @Override // com.google.gson.b.i
                public T zm() {
                    return (T) gVar2.c(type);
                }
            };
        }
        i<T> iVarN = n(rawType);
        if (iVarN != null) {
            return iVarN;
        }
        i<T> iVarC = c(type, rawType);
        return iVarC != null ? iVarC : d(type, rawType);
    }

    private <T> i<T> n(Class<? super T> cls) {
        try {
            final Constructor<? super T> declaredConstructor = cls.getDeclaredConstructor(new Class[0]);
            if (!declaredConstructor.isAccessible()) {
                this.aQQ.a(declaredConstructor);
            }
            return new i<T>() { // from class: com.google.gson.b.c.8
                @Override // com.google.gson.b.i
                public T zm() {
                    try {
                        return (T) declaredConstructor.newInstance(null);
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    } catch (InstantiationException e2) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e2);
                    } catch (InvocationTargetException e3) {
                        throw new RuntimeException("Failed to invoke " + declaredConstructor + " with no args", e3.getTargetException());
                    }
                }
            };
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    private <T> i<T> c(final Type type, Class<? super T> cls) {
        if (Collection.class.isAssignableFrom(cls)) {
            if (SortedSet.class.isAssignableFrom(cls)) {
                return new i<T>() { // from class: com.google.gson.b.c.9
                    @Override // com.google.gson.b.i
                    public T zm() {
                        return (T) new TreeSet();
                    }
                };
            }
            if (EnumSet.class.isAssignableFrom(cls)) {
                return new i<T>() { // from class: com.google.gson.b.c.10
                    @Override // com.google.gson.b.i
                    public T zm() {
                        Type type2 = type;
                        if (type2 instanceof ParameterizedType) {
                            Type type3 = ((ParameterizedType) type2).getActualTypeArguments()[0];
                            if (type3 instanceof Class) {
                                return (T) EnumSet.noneOf((Class) type3);
                            }
                            throw new com.google.gson.l("Invalid EnumSet type: " + type.toString());
                        }
                        throw new com.google.gson.l("Invalid EnumSet type: " + type.toString());
                    }
                };
            }
            if (Set.class.isAssignableFrom(cls)) {
                return new i<T>() { // from class: com.google.gson.b.c.11
                    @Override // com.google.gson.b.i
                    public T zm() {
                        return (T) new LinkedHashSet();
                    }
                };
            }
            if (Queue.class.isAssignableFrom(cls)) {
                return new i<T>() { // from class: com.google.gson.b.c.12
                    @Override // com.google.gson.b.i
                    public T zm() {
                        return (T) new ArrayDeque();
                    }
                };
            }
            return new i<T>() { // from class: com.google.gson.b.c.13
                @Override // com.google.gson.b.i
                public T zm() {
                    return (T) new ArrayList();
                }
            };
        }
        if (!Map.class.isAssignableFrom(cls)) {
            return null;
        }
        if (ConcurrentNavigableMap.class.isAssignableFrom(cls)) {
            return new i<T>() { // from class: com.google.gson.b.c.14
                @Override // com.google.gson.b.i
                public T zm() {
                    return (T) new ConcurrentSkipListMap();
                }
            };
        }
        if (ConcurrentMap.class.isAssignableFrom(cls)) {
            return new i<T>() { // from class: com.google.gson.b.c.2
                @Override // com.google.gson.b.i
                public T zm() {
                    return (T) new ConcurrentHashMap();
                }
            };
        }
        if (SortedMap.class.isAssignableFrom(cls)) {
            return new i<T>() { // from class: com.google.gson.b.c.3
                @Override // com.google.gson.b.i
                public T zm() {
                    return (T) new TreeMap();
                }
            };
        }
        if ((type instanceof ParameterizedType) && !String.class.isAssignableFrom(com.google.gson.c.a.get(((ParameterizedType) type).getActualTypeArguments()[0]).getRawType())) {
            return new i<T>() { // from class: com.google.gson.b.c.4
                @Override // com.google.gson.b.i
                public T zm() {
                    return (T) new LinkedHashMap();
                }
            };
        }
        return new i<T>() { // from class: com.google.gson.b.c.5
            @Override // com.google.gson.b.i
            public T zm() {
                return (T) new h();
            }
        };
    }

    private <T> i<T> d(final Type type, final Class<? super T> cls) {
        return new i<T>() { // from class: com.google.gson.b.c.6
            private final m aQU = m.zv();

            @Override // com.google.gson.b.i
            public T zm() {
                try {
                    return (T) this.aQU.t(cls);
                } catch (Exception e) {
                    throw new RuntimeException("Unable to invoke no-args constructor for " + type + ". Registering an InstanceCreator with Gson for this type may fix this problem.", e);
                }
            }
        };
    }

    public String toString() {
        return this.instanceCreators.toString();
    }
}
