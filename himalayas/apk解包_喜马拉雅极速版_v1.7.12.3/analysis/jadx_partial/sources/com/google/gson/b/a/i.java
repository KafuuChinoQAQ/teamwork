package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.t;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i implements w {
    private final com.google.gson.b.b.b aQQ = com.google.gson.b.b.b.zI();
    private final com.google.gson.e aQy;
    private final com.google.gson.b.c constructorConstructor;
    private final com.google.gson.b.d excluder;
    private final d jsonAdapterFactory;

    public i(com.google.gson.b.c cVar, com.google.gson.e eVar, com.google.gson.b.d dVar, d dVar2) {
        this.constructorConstructor = cVar;
        this.aQy = eVar;
        this.excluder = dVar;
        this.jsonAdapterFactory = dVar2;
    }

    public boolean a(Field field, boolean z) {
        return a(field, z, this.excluder);
    }

    static boolean a(Field field, boolean z, com.google.gson.b.d dVar) {
        return (dVar.a(field.getType(), z) || dVar.a(field, z)) ? false : true;
    }

    private List<String> b(Field field) {
        com.google.gson.a.c cVar = (com.google.gson.a.c) field.getAnnotation(com.google.gson.a.c.class);
        if (cVar == null) {
            return Collections.singletonList(this.aQy.a(field));
        }
        String strValue = cVar.value();
        String[] strArrZk = cVar.zk();
        if (strArrZk.length == 0) {
            return Collections.singletonList(strValue);
        }
        ArrayList arrayList = new ArrayList(strArrZk.length + 1);
        arrayList.add(strValue);
        for (String str : strArrZk) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // com.google.gson.w
    public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        if (Object.class.isAssignableFrom(rawType)) {
            return new a(this.constructorConstructor.a(aVar), a(gson, (com.google.gson.c.a<?>) aVar, (Class<?>) rawType));
        }
        return null;
    }

    private b a(final Gson gson, final Field field, String str, final com.google.gson.c.a<?> aVar, boolean z, boolean z2) {
        final boolean zL = com.google.gson.b.k.l(aVar.getRawType());
        com.google.gson.a.b bVar = (com.google.gson.a.b) field.getAnnotation(com.google.gson.a.b.class);
        v<?> vVarA = bVar != null ? this.jsonAdapterFactory.a(this.constructorConstructor, gson, aVar, bVar) : null;
        final boolean z3 = vVarA != null;
        if (vVarA == null) {
            vVarA = gson.getAdapter(aVar);
        }
        final v<?> vVar = vVarA;
        return new b(str, z, z2) { // from class: com.google.gson.b.a.i.1
            @Override // com.google.gson.b.a.i.b
            void a(com.google.gson.d.c cVar, Object obj) throws IllegalAccessException, IOException {
                (z3 ? vVar : new m(gson, vVar, aVar.getType())).a(cVar, field.get(obj));
            }

            @Override // com.google.gson.b.a.i.b
            void a(com.google.gson.d.a aVar2, Object obj) throws IllegalAccessException, IOException {
                Object objB = vVar.b(aVar2);
                if (objB == null && zL) {
                    return;
                }
                field.set(obj, objB);
            }

            @Override // com.google.gson.b.a.i.b
            public boolean aP(Object obj) throws IllegalAccessException, IOException {
                return this.aSp && field.get(obj) != obj;
            }
        };
    }

    private Map<String, b> a(Gson gson, com.google.gson.c.a<?> aVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type type = aVar.getType();
        com.google.gson.c.a<?> aVar2 = aVar;
        Class<?> rawType = cls;
        while (rawType != Object.class) {
            Field[] declaredFields = rawType.getDeclaredFields();
            int length = declaredFields.length;
            boolean z = false;
            int i = 0;
            while (i < length) {
                Field field = declaredFields[i];
                boolean zA = a(field, true);
                boolean zA2 = a(field, z);
                if (zA || zA2) {
                    this.aQQ.a(field);
                    Type typeA = com.google.gson.b.b.a(aVar2.getType(), rawType, field.getGenericType());
                    List<String> listB = b(field);
                    int size = listB.size();
                    b bVar = null;
                    int i2 = 0;
                    while (i2 < size) {
                        String str = listB.get(i2);
                        boolean z2 = i2 != 0 ? false : zA;
                        b bVar2 = bVar;
                        int i3 = i2;
                        int i4 = size;
                        List<String> list = listB;
                        Field field2 = field;
                        bVar = bVar2 == null ? (b) linkedHashMap.put(str, a(gson, field, str, com.google.gson.c.a.get(typeA), z2, zA2)) : bVar2;
                        i2 = i3 + 1;
                        zA = z2;
                        listB = list;
                        size = i4;
                        field = field2;
                    }
                    b bVar3 = bVar;
                    if (bVar3 != null) {
                        throw new IllegalArgumentException(type + " declares multiple JSON fields named " + bVar3.name);
                    }
                }
                i++;
                z = false;
            }
            aVar2 = com.google.gson.c.a.get(com.google.gson.b.b.a(aVar2.getType(), rawType, rawType.getGenericSuperclass()));
            rawType = aVar2.getRawType();
        }
        return linkedHashMap;
    }

    static abstract class b {
        final boolean aSp;
        final boolean aSq;
        final String name;

        abstract void a(com.google.gson.d.a aVar, Object obj) throws IllegalAccessException, IOException;

        abstract void a(com.google.gson.d.c cVar, Object obj) throws IllegalAccessException, IOException;

        abstract boolean aP(Object obj) throws IllegalAccessException, IOException;

        protected b(String str, boolean z, boolean z2) {
            this.name = str;
            this.aSp = z;
            this.aSq = z2;
        }
    }

    public static final class a<T> extends v<T> {
        private final com.google.gson.b.i<T> aRQ;
        private final Map<String, b> aSo;

        a(com.google.gson.b.i<T> iVar, Map<String, b> map) {
            this.aRQ = iVar;
            this.aSo = map;
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.google.gson.v
        public T b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            T tZm = this.aRQ.zm();
            try {
                aVar.beginObject();
                while (aVar.hasNext()) {
                    b bVar = this.aSo.get(aVar.nextName());
                    if (bVar == null || !bVar.aSq) {
                        aVar.skipValue();
                    } else {
                        bVar.a(aVar, tZm);
                    }
                }
                aVar.endObject();
                return tZm;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new t(e2);
            }
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.zH();
                return;
            }
            cVar.zF();
            try {
                for (b bVar : this.aSo.values()) {
                    if (bVar.aP(t)) {
                        cVar.cb(bVar.name);
                        bVar.a(cVar, t);
                    }
                }
                cVar.zG();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }
}
