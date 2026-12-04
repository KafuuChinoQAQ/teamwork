package com.google.gson;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes.dex */
public final class Gson {
    static final boolean DEFAULT_COMPLEX_MAP_KEYS = false;
    static final boolean DEFAULT_ESCAPE_HTML = true;
    static final boolean DEFAULT_JSON_NON_EXECUTABLE = false;
    static final boolean DEFAULT_LENIENT = false;
    static final boolean DEFAULT_PRETTY_PRINT = false;
    static final boolean DEFAULT_SERIALIZE_NULLS = false;
    static final boolean DEFAULT_SPECIALIZE_FLOAT_VALUES = false;
    private static final String JSON_NON_EXECUTABLE_PREFIX = ")]}'\n";
    private static final com.google.gson.c.a<?> NULL_KEY_SURROGATE = com.google.gson.c.a.get(Object.class);
    final List<w> builderFactories;
    final List<w> builderHierarchyFactories;
    private final ThreadLocal<Map<com.google.gson.c.a<?>, a<?>>> calls;
    final boolean complexMapKeySerialization;
    private final com.google.gson.b.c constructorConstructor;
    final String datePattern;
    final int dateStyle;
    final com.google.gson.b.d excluder;
    final List<w> factories;
    final e fieldNamingStrategy;
    final boolean generateNonExecutableJson;
    final boolean htmlSafe;
    final Map<Type, g<?>> instanceCreators;
    private final com.google.gson.b.a.d jsonAdapterFactory;
    final boolean lenient;
    final u longSerializationPolicy;
    final boolean prettyPrinting;
    final boolean serializeNulls;
    final boolean serializeSpecialFloatingPointValues;
    final int timeStyle;
    private final Map<com.google.gson.c.a<?>, v<?>> typeTokenCache;

    public Gson() {
        this(com.google.gson.b.d.aQY, d.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, u.DEFAULT, null, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList());
    }

    Gson(com.google.gson.b.d dVar, e eVar, Map<Type, g<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, u uVar, String str, int i, int i2, List<w> list, List<w> list2, List<w> list3) {
        this.calls = new ThreadLocal<>();
        this.typeTokenCache = new ConcurrentHashMap();
        this.excluder = dVar;
        this.fieldNamingStrategy = eVar;
        this.instanceCreators = map;
        this.constructorConstructor = new com.google.gson.b.c(map);
        this.serializeNulls = z;
        this.complexMapKeySerialization = z2;
        this.generateNonExecutableJson = z3;
        this.htmlSafe = z4;
        this.prettyPrinting = z5;
        this.lenient = z6;
        this.serializeSpecialFloatingPointValues = z7;
        this.longSerializationPolicy = uVar;
        this.datePattern = str;
        this.dateStyle = i;
        this.timeStyle = i2;
        this.builderFactories = list;
        this.builderHierarchyFactories = list2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.google.gson.b.a.n.aTx);
        arrayList.add(com.google.gson.b.a.h.aRM);
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(com.google.gson.b.a.n.aTc);
        arrayList.add(com.google.gson.b.a.n.aSL);
        arrayList.add(com.google.gson.b.a.n.aSF);
        arrayList.add(com.google.gson.b.a.n.aSH);
        arrayList.add(com.google.gson.b.a.n.aSJ);
        v<Number> vVarLongAdapter = longAdapter(uVar);
        arrayList.add(com.google.gson.b.a.n.a(Long.TYPE, Long.class, vVarLongAdapter));
        arrayList.add(com.google.gson.b.a.n.a(Double.TYPE, Double.class, doubleAdapter(z7)));
        arrayList.add(com.google.gson.b.a.n.a(Float.TYPE, Float.class, floatAdapter(z7)));
        arrayList.add(com.google.gson.b.a.n.aSW);
        arrayList.add(com.google.gson.b.a.n.aSN);
        arrayList.add(com.google.gson.b.a.n.aSP);
        arrayList.add(com.google.gson.b.a.n.a(AtomicLong.class, atomicLongAdapter(vVarLongAdapter)));
        arrayList.add(com.google.gson.b.a.n.a(AtomicLongArray.class, atomicLongArrayAdapter(vVarLongAdapter)));
        arrayList.add(com.google.gson.b.a.n.aSR);
        arrayList.add(com.google.gson.b.a.n.aSY);
        arrayList.add(com.google.gson.b.a.n.aTe);
        arrayList.add(com.google.gson.b.a.n.aTg);
        arrayList.add(com.google.gson.b.a.n.a(BigDecimal.class, com.google.gson.b.a.n.aTa));
        arrayList.add(com.google.gson.b.a.n.a(BigInteger.class, com.google.gson.b.a.n.aTb));
        arrayList.add(com.google.gson.b.a.n.aTi);
        arrayList.add(com.google.gson.b.a.n.aTk);
        arrayList.add(com.google.gson.b.a.n.aTo);
        arrayList.add(com.google.gson.b.a.n.aTq);
        arrayList.add(com.google.gson.b.a.n.aTv);
        arrayList.add(com.google.gson.b.a.n.aTm);
        arrayList.add(com.google.gson.b.a.n.aSC);
        arrayList.add(com.google.gson.b.a.c.aRM);
        arrayList.add(com.google.gson.b.a.n.aTt);
        arrayList.add(com.google.gson.b.a.k.aRM);
        arrayList.add(com.google.gson.b.a.j.aRM);
        arrayList.add(com.google.gson.b.a.n.aTr);
        arrayList.add(com.google.gson.b.a.a.aRM);
        arrayList.add(com.google.gson.b.a.n.aSA);
        arrayList.add(new com.google.gson.b.a.b(this.constructorConstructor));
        arrayList.add(new com.google.gson.b.a.g(this.constructorConstructor, z2));
        this.jsonAdapterFactory = new com.google.gson.b.a.d(this.constructorConstructor);
        arrayList.add(this.jsonAdapterFactory);
        arrayList.add(com.google.gson.b.a.n.aTy);
        arrayList.add(new com.google.gson.b.a.i(this.constructorConstructor, eVar, dVar, this.jsonAdapterFactory));
        this.factories = Collections.unmodifiableList(arrayList);
    }

    public f newBuilder() {
        return new f(this);
    }

    public com.google.gson.b.d excluder() {
        return this.excluder;
    }

    public e fieldNamingStrategy() {
        return this.fieldNamingStrategy;
    }

    public boolean serializeNulls() {
        return this.serializeNulls;
    }

    public boolean htmlSafe() {
        return this.htmlSafe;
    }

    private v<Number> doubleAdapter(boolean z) {
        if (z) {
            return com.google.gson.b.a.n.aSU;
        }
        return new v<Number>() { // from class: com.google.gson.Gson.1
            @Override // com.google.gson.v
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Double b(com.google.gson.d.a aVar) throws IOException {
                if (aVar.zw() == com.google.gson.d.b.NULL) {
                    aVar.nextNull();
                    return null;
                }
                return Double.valueOf(aVar.nextDouble());
            }

            @Override // com.google.gson.v
            public void a(com.google.gson.d.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.zH();
                } else {
                    Gson.checkValidFloatingPoint(number.doubleValue());
                    cVar.b(number);
                }
            }
        };
    }

    private v<Number> floatAdapter(boolean z) {
        if (z) {
            return com.google.gson.b.a.n.aST;
        }
        return new v<Number>() { // from class: com.google.gson.Gson.2
            @Override // com.google.gson.v
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public Float b(com.google.gson.d.a aVar) throws IOException {
                if (aVar.zw() == com.google.gson.d.b.NULL) {
                    aVar.nextNull();
                    return null;
                }
                return Float.valueOf((float) aVar.nextDouble());
            }

            @Override // com.google.gson.v
            public void a(com.google.gson.d.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.zH();
                } else {
                    Gson.checkValidFloatingPoint(number.floatValue());
                    cVar.b(number);
                }
            }
        };
    }

    static void checkValidFloatingPoint(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private static v<Number> longAdapter(u uVar) {
        if (uVar == u.DEFAULT) {
            return com.google.gson.b.a.n.aSS;
        }
        return new v<Number>() { // from class: com.google.gson.Gson.3
            @Override // com.google.gson.v
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public Number b(com.google.gson.d.a aVar) throws IOException {
                if (aVar.zw() == com.google.gson.d.b.NULL) {
                    aVar.nextNull();
                    return null;
                }
                return Long.valueOf(aVar.nextLong());
            }

            @Override // com.google.gson.v
            public void a(com.google.gson.d.c cVar, Number number) throws IOException {
                if (number == null) {
                    cVar.zH();
                } else {
                    cVar.cc(number.toString());
                }
            }
        };
    }

    private static v<AtomicLong> atomicLongAdapter(final v<Number> vVar) {
        return new v<AtomicLong>() { // from class: com.google.gson.Gson.4
            @Override // com.google.gson.v
            public void a(com.google.gson.d.c cVar, AtomicLong atomicLong) throws IOException {
                vVar.a(cVar, Long.valueOf(atomicLong.get()));
            }

            @Override // com.google.gson.v
            /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
            public AtomicLong b(com.google.gson.d.a aVar) throws IOException {
                return new AtomicLong(((Number) vVar.b(aVar)).longValue());
            }
        }.zg();
    }

    private static v<AtomicLongArray> atomicLongArrayAdapter(final v<Number> vVar) {
        return new v<AtomicLongArray>() { // from class: com.google.gson.Gson.5
            @Override // com.google.gson.v
            public void a(com.google.gson.d.c cVar, AtomicLongArray atomicLongArray) throws IOException {
                cVar.zD();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    vVar.a(cVar, Long.valueOf(atomicLongArray.get(i)));
                }
                cVar.zE();
            }

            @Override // com.google.gson.v
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public AtomicLongArray b(com.google.gson.d.a aVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                aVar.beginArray();
                while (aVar.hasNext()) {
                    arrayList.add(Long.valueOf(((Number) vVar.b(aVar)).longValue()));
                }
                aVar.endArray();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            }
        }.zg();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public <T> v<T> getAdapter(com.google.gson.c.a<T> aVar) {
        v<T> vVar = (v) this.typeTokenCache.get(aVar == null ? NULL_KEY_SURROGATE : aVar);
        if (vVar != null) {
            return vVar;
        }
        Map<com.google.gson.c.a<?>, a<?>> map = this.calls.get();
        boolean z = false;
        if (map == null) {
            map = new HashMap<>();
            this.calls.set(map);
            z = true;
        }
        a<?> aVar2 = map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a<?> aVar3 = new a<>();
            map.put(aVar, aVar3);
            Iterator<w> it = this.factories.iterator();
            while (it.hasNext()) {
                v<T> vVarA = it.next().a(this, aVar);
                if (vVarA != null) {
                    aVar3.a(vVarA);
                    this.typeTokenCache.put(aVar, vVarA);
                    map.remove(aVar);
                    if (z) {
                        this.calls.remove();
                    }
                    return vVarA;
                }
            }
            throw new IllegalArgumentException("GSON (2.8.5) cannot handle " + aVar);
        } catch (Throwable th) {
            map.remove(aVar);
            if (z) {
                this.calls.remove();
            }
            throw th;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public <T> v<T> getDelegateAdapter(w wVar, com.google.gson.c.a<T> aVar) {
        if (!this.factories.contains(wVar)) {
            wVar = this.jsonAdapterFactory;
        }
        boolean z = false;
        for (w wVar2 : this.factories) {
            if (z) {
                v<T> vVarA = wVar2.a(this, aVar);
                if (vVarA != null) {
                    return vVarA;
                }
            } else if (wVar2 == wVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public <T> v<T> getAdapter(Class<T> cls) {
        return getAdapter(com.google.gson.c.a.get((Class) cls));
    }

    public k toJsonTree(Object obj) {
        if (obj == null) {
            return m.aQC;
        }
        return toJsonTree(obj, obj.getClass());
    }

    public k toJsonTree(Object obj, Type type) {
        com.google.gson.b.a.f fVar = new com.google.gson.b.a.f();
        toJson(obj, type, fVar);
        return fVar.zB();
    }

    public String toJson(Object obj) {
        if (obj == null) {
            return toJson((k) m.aQC);
        }
        return toJson(obj, obj.getClass());
    }

    public String toJson(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        toJson(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void toJson(Object obj, Appendable appendable) throws l {
        if (obj != null) {
            toJson(obj, obj.getClass(), appendable);
        } else {
            toJson((k) m.aQC, appendable);
        }
    }

    public void toJson(Object obj, Type type, Appendable appendable) throws l {
        try {
            toJson(obj, type, newJsonWriter(com.google.gson.b.l.a(appendable)));
        } catch (IOException e) {
            throw new l(e);
        }
    }

    public void toJson(Object obj, Type type, com.google.gson.d.c cVar) throws l {
        v adapter = getAdapter(com.google.gson.c.a.get(type));
        boolean zIsLenient = cVar.isLenient();
        cVar.setLenient(true);
        boolean zZU = cVar.zU();
        cVar.bk(this.htmlSafe);
        boolean zZV = cVar.zV();
        cVar.bl(this.serializeNulls);
        try {
            try {
                adapter.a(cVar, obj);
                cVar.setLenient(zIsLenient);
                cVar.bk(zZU);
                cVar.bl(zZV);
            } catch (IOException e) {
                throw new l(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            cVar.setLenient(zIsLenient);
            cVar.bk(zZU);
            cVar.bl(zZV);
            throw th;
        }
    }

    public String toJson(k kVar) {
        StringWriter stringWriter = new StringWriter();
        toJson(kVar, (Appendable) stringWriter);
        return stringWriter.toString();
    }

    public void toJson(k kVar, Appendable appendable) throws l {
        try {
            toJson(kVar, newJsonWriter(com.google.gson.b.l.a(appendable)));
        } catch (IOException e) {
            throw new l(e);
        }
    }

    public com.google.gson.d.c newJsonWriter(Writer writer) throws IOException {
        if (this.generateNonExecutableJson) {
            writer.write(JSON_NON_EXECUTABLE_PREFIX);
        }
        com.google.gson.d.c cVar = new com.google.gson.d.c(writer);
        if (this.prettyPrinting) {
            cVar.setIndent("  ");
        }
        cVar.bl(this.serializeNulls);
        return cVar;
    }

    public com.google.gson.d.a newJsonReader(Reader reader) {
        com.google.gson.d.a aVar = new com.google.gson.d.a(reader);
        aVar.setLenient(this.lenient);
        return aVar;
    }

    public void toJson(k kVar, com.google.gson.d.c cVar) throws l {
        boolean zIsLenient = cVar.isLenient();
        cVar.setLenient(true);
        boolean zZU = cVar.zU();
        cVar.bk(this.htmlSafe);
        boolean zZV = cVar.zV();
        cVar.bl(this.serializeNulls);
        try {
            try {
                com.google.gson.b.l.a(kVar, cVar);
                cVar.setLenient(zIsLenient);
                cVar.bk(zZU);
                cVar.bl(zZV);
            } catch (IOException e) {
                throw new l(e);
            } catch (AssertionError e2) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            cVar.setLenient(zIsLenient);
            cVar.bk(zZU);
            cVar.bl(zZV);
            throw th;
        }
    }

    public <T> T fromJson(String str, Class<T> cls) throws t {
        return (T) com.google.gson.b.k.s(cls).cast(fromJson(str, (Type) cls));
    }

    public <T> T fromJson(String str, Type type) throws t {
        if (str == null) {
            return null;
        }
        return (T) fromJson(new StringReader(str), type);
    }

    public <T> T fromJson(Reader reader, Class<T> cls) throws t, l {
        com.google.gson.d.a aVarNewJsonReader = newJsonReader(reader);
        Object objFromJson = fromJson(aVarNewJsonReader, cls);
        assertFullConsumption(objFromJson, aVarNewJsonReader);
        return (T) com.google.gson.b.k.s(cls).cast(objFromJson);
    }

    public <T> T fromJson(Reader reader, Type type) throws t, l {
        com.google.gson.d.a aVarNewJsonReader = newJsonReader(reader);
        T t = (T) fromJson(aVarNewJsonReader, type);
        assertFullConsumption(t, aVarNewJsonReader);
        return t;
    }

    private static void assertFullConsumption(Object obj, com.google.gson.d.a aVar) {
        if (obj != null) {
            try {
                if (aVar.zw() == com.google.gson.d.b.END_DOCUMENT) {
                } else {
                    throw new l("JSON document was not fully consumed.");
                }
            } catch (com.google.gson.d.d e) {
                throw new t(e);
            } catch (IOException e2) {
                throw new l(e2);
            }
        }
    }

    public <T> T fromJson(com.google.gson.d.a aVar, Type type) throws t, l {
        boolean zIsLenient = aVar.isLenient();
        boolean z = true;
        aVar.setLenient(true);
        try {
            try {
                try {
                    aVar.zw();
                    z = false;
                    T tB = getAdapter(com.google.gson.c.a.get(type)).b(aVar);
                    aVar.setLenient(zIsLenient);
                    return tB;
                } catch (IOException e) {
                    throw new t(e);
                } catch (IllegalStateException e2) {
                    throw new t(e2);
                }
            } catch (EOFException e3) {
                if (!z) {
                    throw new t(e3);
                }
                aVar.setLenient(zIsLenient);
                return null;
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.8.5): " + e4.getMessage(), e4);
            }
        } catch (Throwable th) {
            aVar.setLenient(zIsLenient);
            throw th;
        }
    }

    public <T> T fromJson(k kVar, Class<T> cls) throws t {
        return (T) com.google.gson.b.k.s(cls).cast(fromJson(kVar, (Type) cls));
    }

    public <T> T fromJson(k kVar, Type type) throws t {
        if (kVar == null) {
            return null;
        }
        return (T) fromJson(new com.google.gson.b.a.e(kVar), type);
    }

    static class a<T> extends v<T> {
        private v<T> aQx;

        a() {
        }

        public void a(v<T> vVar) {
            if (this.aQx != null) {
                throw new AssertionError();
            }
            this.aQx = vVar;
        }

        @Override // com.google.gson.v
        public T b(com.google.gson.d.a aVar) throws IOException {
            v<T> vVar = this.aQx;
            if (vVar == null) {
                throw new IllegalStateException();
            }
            return vVar.b(aVar);
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, T t) throws IOException {
            v<T> vVar = this.aQx;
            if (vVar == null) {
                throw new IllegalStateException();
            }
            vVar.a(cVar, t);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.serializeNulls + ",factories:" + this.factories + ",instanceCreators:" + this.constructorConstructor + "}";
    }
}
