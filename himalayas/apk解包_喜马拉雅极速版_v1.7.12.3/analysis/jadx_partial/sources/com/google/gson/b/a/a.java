package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a<E> extends v<Object> {
    public static final w aRM = new w() { // from class: com.google.gson.b.a.a.1
        @Override // com.google.gson.w
        public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
            Type type = aVar.getType();
            if (!(type instanceof GenericArrayType) && (!(type instanceof Class) || !((Class) type).isArray())) {
                return null;
            }
            Type typeJ = com.google.gson.b.b.j(type);
            return new a(gson, gson.getAdapter(com.google.gson.c.a.get(typeJ)), com.google.gson.b.b.h(typeJ));
        }
    };
    private final Class<E> aRN;
    private final v<E> aRO;

    public a(Gson gson, v<E> vVar, Class<E> cls) {
        this.aRO = new m(gson, vVar, cls);
        this.aRN = cls;
    }

    @Override // com.google.gson.v
    public Object b(com.google.gson.d.a aVar) throws IOException {
        if (aVar.zw() == com.google.gson.d.b.NULL) {
            aVar.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        aVar.beginArray();
        while (aVar.hasNext()) {
            arrayList.add(this.aRO.b(aVar));
        }
        aVar.endArray();
        int size = arrayList.size();
        Object objNewInstance = Array.newInstance((Class<?>) this.aRN, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }

    @Override // com.google.gson.v
    public void a(com.google.gson.d.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.zH();
            return;
        }
        cVar.zD();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.aRO.a(cVar, (E) Array.get(obj, i));
        }
        cVar.zE();
    }
}
