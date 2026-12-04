package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.q;
import com.google.gson.t;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class g implements w {
    final boolean complexMapKeySerialization;
    private final com.google.gson.b.c constructorConstructor;

    public g(com.google.gson.b.c cVar, boolean z) {
        this.constructorConstructor = cVar;
        this.complexMapKeySerialization = z;
    }

    @Override // com.google.gson.w
    public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
        Type type = aVar.getType();
        if (!Map.class.isAssignableFrom(aVar.getRawType())) {
            return null;
        }
        Type[] typeArrB = com.google.gson.b.b.b(type, com.google.gson.b.b.h(type));
        return new a(gson, typeArrB[0], a(gson, typeArrB[0]), typeArrB[1], gson.getAdapter(com.google.gson.c.a.get(typeArrB[1])), this.constructorConstructor.a(aVar));
    }

    private v<?> a(Gson gson, Type type) {
        if (type == Boolean.TYPE || type == Boolean.class) {
            return n.aSE;
        }
        return gson.getAdapter(com.google.gson.c.a.get(type));
    }

    private final class a<K, V> extends v<Map<K, V>> {
        private final com.google.gson.b.i<? extends Map<K, V>> aRQ;
        private final v<K> aSc;
        private final v<V> aSd;

        public a(Gson gson, Type type, v<K> vVar, Type type2, v<V> vVar2, com.google.gson.b.i<? extends Map<K, V>> iVar) {
            this.aSc = new m(gson, vVar, type);
            this.aSd = new m(gson, vVar2, type2);
            this.aRQ = iVar;
        }

        @Override // com.google.gson.v
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public Map<K, V> b(com.google.gson.d.a aVar) throws IOException {
            com.google.gson.d.b bVarZw = aVar.zw();
            if (bVarZw == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            Map<K, V> mapZm = this.aRQ.zm();
            if (bVarZw == com.google.gson.d.b.BEGIN_ARRAY) {
                aVar.beginArray();
                while (aVar.hasNext()) {
                    aVar.beginArray();
                    K kB = this.aSc.b(aVar);
                    if (mapZm.put(kB, this.aSd.b(aVar)) != null) {
                        throw new t("duplicate key: " + kB);
                    }
                    aVar.endArray();
                }
                aVar.endArray();
            } else {
                aVar.beginObject();
                while (aVar.hasNext()) {
                    com.google.gson.b.f.aRl.i(aVar);
                    K kB2 = this.aSc.b(aVar);
                    if (mapZm.put(kB2, this.aSd.b(aVar)) != null) {
                        throw new t("duplicate key: " + kB2);
                    }
                }
                aVar.endObject();
            }
            return mapZm;
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Map<K, V> map) throws IOException {
            if (map == null) {
                cVar.zH();
                return;
            }
            if (!g.this.complexMapKeySerialization) {
                cVar.zF();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    cVar.cb(String.valueOf(entry.getKey()));
                    this.aSd.a(cVar, entry.getValue());
                }
                cVar.zG();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            int i = 0;
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                com.google.gson.k jsonTree = this.aSc.toJsonTree(entry2.getKey());
                arrayList.add(jsonTree);
                arrayList2.add(entry2.getValue());
                z |= jsonTree.yY() || jsonTree.yZ();
            }
            if (z) {
                cVar.zD();
                int size = arrayList.size();
                while (i < size) {
                    cVar.zD();
                    com.google.gson.b.l.a((com.google.gson.k) arrayList.get(i), cVar);
                    this.aSd.a(cVar, (V) arrayList2.get(i));
                    cVar.zE();
                    i++;
                }
                cVar.zE();
                return;
            }
            cVar.zF();
            int size2 = arrayList.size();
            while (i < size2) {
                cVar.cb(c((com.google.gson.k) arrayList.get(i)));
                this.aSd.a(cVar, (V) arrayList2.get(i));
                i++;
            }
            cVar.zG();
        }

        private String c(com.google.gson.k kVar) {
            if (kVar.za()) {
                q qVarZe = kVar.ze();
                if (qVarZe.isNumber()) {
                    return String.valueOf(qVarZe.yV());
                }
                if (qVarZe.isBoolean()) {
                    return Boolean.toString(qVarZe.getAsBoolean());
                }
                if (qVarZe.isString()) {
                    return qVarZe.yW();
                }
                throw new AssertionError();
            }
            if (kVar.zb()) {
                return "null";
            }
            throw new AssertionError();
        }
    }
}
