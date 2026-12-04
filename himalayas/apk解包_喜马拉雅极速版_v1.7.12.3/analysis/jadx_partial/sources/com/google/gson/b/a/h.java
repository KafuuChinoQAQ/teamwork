package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class h extends v<Object> {
    public static final w aRM = new w() { // from class: com.google.gson.b.a.h.1
        @Override // com.google.gson.w
        public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
            if (aVar.getRawType() == Object.class) {
                return new h(gson);
            }
            return null;
        }
    };
    private final Gson aSf;

    h(Gson gson) {
        this.aSf = gson;
    }

    @Override // com.google.gson.v
    public Object b(com.google.gson.d.a aVar) throws IOException {
        switch (aVar.zw()) {
            case BEGIN_ARRAY:
                ArrayList arrayList = new ArrayList();
                aVar.beginArray();
                while (aVar.hasNext()) {
                    arrayList.add(b(aVar));
                }
                aVar.endArray();
                return arrayList;
            case BEGIN_OBJECT:
                com.google.gson.b.h hVar = new com.google.gson.b.h();
                aVar.beginObject();
                while (aVar.hasNext()) {
                    hVar.put(aVar.nextName(), b(aVar));
                }
                aVar.endObject();
                return hVar;
            case STRING:
                return aVar.nextString();
            case NUMBER:
                return Double.valueOf(aVar.nextDouble());
            case BOOLEAN:
                return Boolean.valueOf(aVar.nextBoolean());
            case NULL:
                aVar.nextNull();
                return null;
            default:
                throw new IllegalStateException();
        }
    }

    @Override // com.google.gson.v
    public void a(com.google.gson.d.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.zH();
            return;
        }
        v adapter = this.aSf.getAdapter(obj.getClass());
        if (adapter instanceof h) {
            cVar.zF();
            cVar.zG();
        } else {
            adapter.a(cVar, obj);
        }
    }
}
