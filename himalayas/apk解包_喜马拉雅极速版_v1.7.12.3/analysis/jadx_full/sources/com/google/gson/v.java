package com.google.gson;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class v<T> {
    public abstract void a(com.google.gson.d.c cVar, T t) throws IOException;

    public abstract T b(com.google.gson.d.a aVar) throws IOException;

    public final v<T> zg() {
        return new v<T>() { // from class: com.google.gson.v.1
            @Override // com.google.gson.v
            public void a(com.google.gson.d.c cVar, T t) throws IOException {
                if (t == null) {
                    cVar.zH();
                } else {
                    v.this.a(cVar, t);
                }
            }

            @Override // com.google.gson.v
            public T b(com.google.gson.d.a aVar) throws IOException {
                if (aVar.zw() == com.google.gson.d.b.NULL) {
                    aVar.nextNull();
                    return null;
                }
                return (T) v.this.b(aVar);
            }
        };
    }

    public final k toJsonTree(T t) {
        try {
            com.google.gson.b.a.f fVar = new com.google.gson.b.a.f();
            a(fVar, t);
            return fVar.zB();
        } catch (IOException e) {
            throw new l(e);
        }
    }
}
