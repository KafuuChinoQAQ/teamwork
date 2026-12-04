package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.q;
import com.umeng.commonsdk.proguard.t;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class t<T extends t<?, ?>, F extends q> implements j<T, F> {
    private static final Map<Class<? extends aq>, ar> c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Object f4120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected F f4121b;

    protected abstract F a(short s);

    protected abstract Object a(ai aiVar, ad adVar) throws p;

    protected abstract Object a(ai aiVar, short s) throws p;

    protected abstract void a(ai aiVar) throws p;

    protected abstract void b(ai aiVar) throws p;

    protected abstract void b(F f, Object obj) throws ClassCastException;

    protected abstract ad c(F f);

    protected abstract an d();

    protected t() {
        this.f4121b = null;
        this.f4120a = null;
    }

    static {
        c.put(as.class, new b());
        c.put(at.class, new d());
    }

    protected t(F f, Object obj) {
        a(f, obj);
    }

    protected t(t<T, F> tVar) {
        if (!tVar.getClass().equals(getClass())) {
            throw new ClassCastException();
        }
        this.f4121b = tVar.f4121b;
        this.f4120a = a(tVar.f4120a);
    }

    private static Object a(Object obj) {
        if (obj instanceof j) {
            return ((j) obj).deepCopy();
        }
        if (obj instanceof ByteBuffer) {
            return k.d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return a((List) obj);
        }
        if (obj instanceof Set) {
            return a((Set) obj);
        }
        return obj instanceof Map ? a((Map<Object, Object>) obj) : obj;
    }

    private static Map a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            map2.put(a(entry.getKey()), a(entry.getValue()));
        }
        return map2;
    }

    private static Set a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(a(it.next()));
        }
        return hashSet;
    }

    private static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public F a() {
        return this.f4121b;
    }

    public Object b() {
        return this.f4120a;
    }

    public Object a(F f) {
        if (f != this.f4121b) {
            throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.f4121b);
        }
        return b();
    }

    public Object a(int i) {
        return a(a((short) i));
    }

    public boolean c() {
        return this.f4121b != null;
    }

    public boolean b(F f) {
        return this.f4121b == f;
    }

    public boolean b(int i) {
        return b(a((short) i));
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void read(ai aiVar) throws p {
        c.get(aiVar.D()).b().b(aiVar, this);
    }

    public void a(F f, Object obj) {
        b(f, obj);
        this.f4121b = f;
        this.f4120a = obj;
    }

    public void a(int i, Object obj) {
        a(a((short) i), obj);
    }

    @Override // com.umeng.commonsdk.proguard.j
    public void write(ai aiVar) throws p {
        c.get(aiVar.D()).b().a(aiVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        if (a() != null) {
            Object objB = b();
            sb.append(c(a()).f4071a);
            sb.append(Constants.COLON_SEPARATOR);
            if (objB instanceof ByteBuffer) {
                k.a((ByteBuffer) objB, sb);
            } else {
                sb.append(objB.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.commonsdk.proguard.j
    public final void clear() {
        this.f4121b = null;
        this.f4120a = null;
    }

    private static class b implements ar {
        private b() {
        }

        @Override // com.umeng.commonsdk.proguard.ar
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    private static class a extends as<t> {
        private a() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(ai aiVar, t tVar) throws p {
            tVar.f4121b = null;
            tVar.f4120a = null;
            aiVar.j();
            ad adVarL = aiVar.l();
            tVar.f4120a = tVar.a(aiVar, adVarL);
            if (tVar.f4120a != null) {
                tVar.f4121b = (F) tVar.a(adVarL.c);
            }
            aiVar.m();
            aiVar.l();
            aiVar.k();
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ai aiVar, t tVar) throws p {
            if (tVar.a() == null || tVar.b() == null) {
                throw new aj("Cannot write a TUnion with no set value!");
            }
            aiVar.a(tVar.d());
            aiVar.a(tVar.c(tVar.f4121b));
            tVar.a(aiVar);
            aiVar.c();
            aiVar.d();
            aiVar.b();
        }
    }

    private static class d implements ar {
        private d() {
        }

        @Override // com.umeng.commonsdk.proguard.ar
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    private static class c extends at<t> {
        private c() {
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(ai aiVar, t tVar) throws p {
            tVar.f4121b = null;
            tVar.f4120a = null;
            short sV = aiVar.v();
            tVar.f4120a = tVar.a(aiVar, sV);
            if (tVar.f4120a != null) {
                tVar.f4121b = (F) tVar.a(sV);
            }
        }

        @Override // com.umeng.commonsdk.proguard.aq
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(ai aiVar, t tVar) throws p {
            if (tVar.a() == null || tVar.b() == null) {
                throw new aj("Cannot write a TUnion with no set value!");
            }
            aiVar.a(tVar.f4121b.a());
            tVar.b(aiVar);
        }
    }
}
