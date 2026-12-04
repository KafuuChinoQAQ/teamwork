package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class b implements w {
    private final com.google.gson.b.c constructorConstructor;

    public b(com.google.gson.b.c cVar) {
        this.constructorConstructor = cVar;
    }

    @Override // com.google.gson.w
    public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
        Type type = aVar.getType();
        Class<? super T> rawType = aVar.getRawType();
        if (!Collection.class.isAssignableFrom(rawType)) {
            return null;
        }
        Type typeA = com.google.gson.b.b.a(type, (Class<?>) rawType);
        return new a(gson, typeA, gson.getAdapter(com.google.gson.c.a.get(typeA)), this.constructorConstructor.a(aVar));
    }

    private static final class a<E> extends v<Collection<E>> {
        private final v<E> aRP;
        private final com.google.gson.b.i<? extends Collection<E>> aRQ;

        public a(Gson gson, Type type, v<E> vVar, com.google.gson.b.i<? extends Collection<E>> iVar) {
            this.aRP = new m(gson, vVar, type);
            this.aRQ = iVar;
        }

        @Override // com.google.gson.v
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public Collection<E> b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            Collection<E> collectionZm = this.aRQ.zm();
            aVar.beginArray();
            while (aVar.hasNext()) {
                collectionZm.add(this.aRP.b(aVar));
            }
            aVar.endArray();
            return collectionZm;
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                cVar.zH();
                return;
            }
            cVar.zD();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.aRP.a(cVar, it.next());
            }
            cVar.zE();
        }
    }
}
