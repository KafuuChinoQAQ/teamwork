package com.google.gson.b;

import com.google.gson.Gson;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d implements w, Cloneable {
    public static final d aQY = new d();
    private boolean aRc;
    private double aQZ = -1.0d;
    private int aRa = 136;
    private boolean aRb = true;
    private List<com.google.gson.b> aRd = Collections.emptyList();
    private List<com.google.gson.b> aRe = Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: zn, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.google.gson.w
    public <T> v<T> a(final Gson gson, final com.google.gson.c.a<T> aVar) {
        Class<? super T> rawType = aVar.getRawType();
        boolean zO = o(rawType);
        final boolean z = zO || b(rawType, true);
        final boolean z2 = zO || b(rawType, false);
        if (z || z2) {
            return new v<T>() { // from class: com.google.gson.b.d.1
                private v<T> aQx;

                @Override // com.google.gson.v
                public T b(com.google.gson.d.a aVar2) throws IOException {
                    if (z2) {
                        aVar2.skipValue();
                        return null;
                    }
                    return zo().b(aVar2);
                }

                @Override // com.google.gson.v
                public void a(com.google.gson.d.c cVar, T t) throws IOException {
                    if (z) {
                        cVar.zH();
                    } else {
                        zo().a(cVar, t);
                    }
                }

                private v<T> zo() {
                    v<T> vVar = this.aQx;
                    if (vVar != null) {
                        return vVar;
                    }
                    v<T> delegateAdapter = gson.getDelegateAdapter(d.this, aVar);
                    this.aQx = delegateAdapter;
                    return delegateAdapter;
                }
            };
        }
        return null;
    }

    public boolean a(Field field, boolean z) {
        com.google.gson.a.a aVar;
        if ((this.aRa & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.aQZ != -1.0d && !a((com.google.gson.a.d) field.getAnnotation(com.google.gson.a.d.class), (com.google.gson.a.e) field.getAnnotation(com.google.gson.a.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.aRc && ((aVar = (com.google.gson.a.a) field.getAnnotation(com.google.gson.a.a.class)) == null || (!z ? aVar.zi() : aVar.zh()))) {
            return true;
        }
        if ((!this.aRb && q(field.getType())) || p(field.getType())) {
            return true;
        }
        List<com.google.gson.b> list = z ? this.aRd : this.aRe;
        if (list.isEmpty()) {
            return false;
        }
        com.google.gson.c cVar = new com.google.gson.c(field);
        Iterator<com.google.gson.b> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().a(cVar)) {
                return true;
            }
        }
        return false;
    }

    private boolean o(Class<?> cls) {
        if (this.aQZ == -1.0d || a((com.google.gson.a.d) cls.getAnnotation(com.google.gson.a.d.class), (com.google.gson.a.e) cls.getAnnotation(com.google.gson.a.e.class))) {
            return (!this.aRb && q(cls)) || p(cls);
        }
        return true;
    }

    public boolean a(Class<?> cls, boolean z) {
        return o(cls) || b(cls, z);
    }

    private boolean b(Class<?> cls, boolean z) {
        Iterator<com.google.gson.b> it = (z ? this.aRd : this.aRe).iterator();
        while (it.hasNext()) {
            if (it.next().m(cls)) {
                return true;
            }
        }
        return false;
    }

    private boolean p(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    private boolean q(Class<?> cls) {
        return cls.isMemberClass() && !r(cls);
    }

    private boolean r(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean a(com.google.gson.a.d dVar, com.google.gson.a.e eVar) {
        return a(dVar) && a(eVar);
    }

    private boolean a(com.google.gson.a.d dVar) {
        return dVar == null || dVar.zl() <= this.aQZ;
    }

    private boolean a(com.google.gson.a.e eVar) {
        return eVar == null || eVar.zl() > this.aQZ;
    }
}
