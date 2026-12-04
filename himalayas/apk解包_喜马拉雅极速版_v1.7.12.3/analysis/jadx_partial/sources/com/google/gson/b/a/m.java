package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.v;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes.dex */
final class m<T> extends v<T> {
    private final v<T> aQx;
    private final Gson aSy;
    private final Type type;

    m(Gson gson, v<T> vVar, Type type) {
        this.aSy = gson;
        this.aQx = vVar;
        this.type = type;
    }

    @Override // com.google.gson.v
    public T b(com.google.gson.d.a aVar) throws IOException {
        return this.aQx.b(aVar);
    }

    @Override // com.google.gson.v
    public void a(com.google.gson.d.c cVar, T t) throws IOException {
        v<T> adapter = this.aQx;
        Type typeA = a(this.type, t);
        if (typeA != this.type) {
            adapter = this.aSy.getAdapter(com.google.gson.c.a.get(typeA));
            if (adapter instanceof i.a) {
                v<T> vVar = this.aQx;
                if (!(vVar instanceof i.a)) {
                    adapter = vVar;
                }
            }
        }
        adapter.a(cVar, t);
    }

    private Type a(Type type, Object obj) {
        if (obj != null) {
            return (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class)) ? obj.getClass() : type;
        }
        return type;
    }
}
