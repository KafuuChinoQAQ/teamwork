package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.s;
import com.google.gson.v;
import com.google.gson.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements w {
    private final com.google.gson.b.c constructorConstructor;

    public d(com.google.gson.b.c cVar) {
        this.constructorConstructor = cVar;
    }

    @Override // com.google.gson.w
    public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
        com.google.gson.a.b bVar = (com.google.gson.a.b) aVar.getRawType().getAnnotation(com.google.gson.a.b.class);
        if (bVar == null) {
            return null;
        }
        return (v<T>) a(this.constructorConstructor, gson, aVar, bVar);
    }

    v<?> a(com.google.gson.b.c cVar, Gson gson, com.google.gson.c.a<?> aVar, com.google.gson.a.b bVar) {
        v<?> lVar;
        Object objZm = cVar.a(com.google.gson.c.a.get((Class) bVar.value())).zm();
        if (objZm instanceof v) {
            lVar = (v) objZm;
        } else if (objZm instanceof w) {
            lVar = ((w) objZm).a(gson, aVar);
        } else {
            boolean z = objZm instanceof s;
            if (z || (objZm instanceof com.google.gson.j)) {
                lVar = new l<>(z ? (s) objZm : null, objZm instanceof com.google.gson.j ? (com.google.gson.j) objZm : null, gson, aVar, null);
            } else {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objZm.getClass().getName() + " as a @JsonAdapter for " + aVar.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
        }
        return (lVar == null || !bVar.zj()) ? lVar : lVar.zg();
    }
}
