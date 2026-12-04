package com.google.gson.b;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class h<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean XH = !h.class.desiredAssertionStatus();
    private static final Comparator<Comparable> aRm = new Comparator<Comparable>() { // from class: com.google.gson.b.h.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };
    Comparator<? super K> aRn;
    d<K, V> aRo;
    final d<K, V> aRp;
    private h<K, V>.a aRq;
    private h<K, V>.b aRr;
    int modCount;
    int size;

    public h() {
        this(aRm);
    }

    public h(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.aRp = new d<>();
        this.aRn = comparator == null ? aRm : comparator;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        d<K, V> dVarAN = aN(obj);
        if (dVarAN != null) {
            return dVarAN.value;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return aN(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        d<K, V> dVarB = b((Object) k, true);
        V v2 = dVarB.value;
        dVarB.value = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.aRo = null;
        this.size = 0;
        this.modCount++;
        d<K, V> dVar = this.aRp;
        dVar.aRB = dVar;
        dVar.aRv = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        d<K, V> dVarAO = aO(obj);
        if (dVarAO != null) {
            return dVarAO.value;
        }
        return null;
    }

    d<K, V> b(K k, boolean z) {
        int iCompare;
        d<K, V> dVar;
        Comparator<? super K> comparator = this.aRn;
        d<K, V> dVar2 = this.aRo;
        if (dVar2 != null) {
            Comparable comparable = comparator == aRm ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    iCompare = comparable.compareTo(dVar2.aRC);
                } else {
                    iCompare = comparator.compare(k, dVar2.aRC);
                }
                if (iCompare == 0) {
                    return dVar2;
                }
                d<K, V> dVar3 = iCompare < 0 ? dVar2.aRz : dVar2.aRA;
                if (dVar3 == null) {
                    break;
                }
                dVar2 = dVar3;
            }
        } else {
            iCompare = 0;
        }
        if (!z) {
            return null;
        }
        d<K, V> dVar4 = this.aRp;
        if (dVar2 == null) {
            if (comparator == aRm && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            dVar = new d<>(dVar2, k, dVar4, dVar4.aRB);
            this.aRo = dVar;
        } else {
            dVar = new d<>(dVar2, k, dVar4, dVar4.aRB);
            if (iCompare < 0) {
                dVar2.aRz = dVar;
            } else {
                dVar2.aRA = dVar;
            }
            b((d) dVar2, true);
        }
        this.size++;
        this.modCount++;
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    d<K, V> aN(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return b(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    d<K, V> b(Map.Entry<?, ?> entry) {
        d<K, V> dVarAN = aN(entry.getKey());
        if (dVarAN != null && e(dVarAN.value, entry.getValue())) {
            return dVarAN;
        }
        return null;
    }

    private boolean e(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    void a(d<K, V> dVar, boolean z) {
        int i;
        if (z) {
            dVar.aRB.aRv = dVar.aRv;
            dVar.aRv.aRB = dVar.aRB;
        }
        d<K, V> dVar2 = dVar.aRz;
        d<K, V> dVar3 = dVar.aRA;
        d<K, V> dVar4 = dVar.aRy;
        int i2 = 0;
        if (dVar2 != null && dVar3 != null) {
            d<K, V> dVarZu = dVar2.height > dVar3.height ? dVar2.zu() : dVar3.zt();
            a((d) dVarZu, false);
            d<K, V> dVar5 = dVar.aRz;
            if (dVar5 != null) {
                i = dVar5.height;
                dVarZu.aRz = dVar5;
                dVar5.aRy = dVarZu;
                dVar.aRz = null;
            } else {
                i = 0;
            }
            d<K, V> dVar6 = dVar.aRA;
            if (dVar6 != null) {
                i2 = dVar6.height;
                dVarZu.aRA = dVar6;
                dVar6.aRy = dVarZu;
                dVar.aRA = null;
            }
            dVarZu.height = Math.max(i, i2) + 1;
            a(dVar, dVarZu);
            return;
        }
        if (dVar2 != null) {
            a(dVar, dVar2);
            dVar.aRz = null;
        } else if (dVar3 != null) {
            a(dVar, dVar3);
            dVar.aRA = null;
        } else {
            a(dVar, (d) null);
        }
        b((d) dVar4, false);
        this.size--;
        this.modCount++;
    }

    d<K, V> aO(Object obj) {
        d<K, V> dVarAN = aN(obj);
        if (dVarAN != null) {
            a((d) dVarAN, true);
        }
        return dVarAN;
    }

    private void a(d<K, V> dVar, d<K, V> dVar2) {
        d<K, V> dVar3 = dVar.aRy;
        dVar.aRy = null;
        if (dVar2 != null) {
            dVar2.aRy = dVar3;
        }
        if (dVar3 != null) {
            if (dVar3.aRz == dVar) {
                dVar3.aRz = dVar2;
                return;
            } else {
                if (!XH && dVar3.aRA != dVar) {
                    throw new AssertionError();
                }
                dVar3.aRA = dVar2;
                return;
            }
        }
        this.aRo = dVar2;
    }

    private void b(d<K, V> dVar, boolean z) {
        while (dVar != null) {
            d<K, V> dVar2 = dVar.aRz;
            d<K, V> dVar3 = dVar.aRA;
            int i = dVar2 != null ? dVar2.height : 0;
            int i2 = dVar3 != null ? dVar3.height : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                d<K, V> dVar4 = dVar3.aRz;
                d<K, V> dVar5 = dVar3.aRA;
                int i4 = (dVar4 != null ? dVar4.height : 0) - (dVar5 != null ? dVar5.height : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    a(dVar);
                } else {
                    if (!XH && i4 != 1) {
                        throw new AssertionError();
                    }
                    b((d) dVar3);
                    a(dVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                d<K, V> dVar6 = dVar2.aRz;
                d<K, V> dVar7 = dVar2.aRA;
                int i5 = (dVar6 != null ? dVar6.height : 0) - (dVar7 != null ? dVar7.height : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    b((d) dVar);
                } else {
                    if (!XH && i5 != -1) {
                        throw new AssertionError();
                    }
                    a(dVar2);
                    b((d) dVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                dVar.height = i + 1;
                if (z) {
                    return;
                }
            } else {
                if (!XH && i3 != -1 && i3 != 1) {
                    throw new AssertionError();
                }
                dVar.height = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            dVar = dVar.aRy;
        }
    }

    private void a(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.aRz;
        d<K, V> dVar3 = dVar.aRA;
        d<K, V> dVar4 = dVar3.aRz;
        d<K, V> dVar5 = dVar3.aRA;
        dVar.aRA = dVar4;
        if (dVar4 != null) {
            dVar4.aRy = dVar;
        }
        a(dVar, dVar3);
        dVar3.aRz = dVar;
        dVar.aRy = dVar3;
        dVar.height = Math.max(dVar2 != null ? dVar2.height : 0, dVar4 != null ? dVar4.height : 0) + 1;
        dVar3.height = Math.max(dVar.height, dVar5 != null ? dVar5.height : 0) + 1;
    }

    private void b(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.aRz;
        d<K, V> dVar3 = dVar.aRA;
        d<K, V> dVar4 = dVar2.aRz;
        d<K, V> dVar5 = dVar2.aRA;
        dVar.aRz = dVar5;
        if (dVar5 != null) {
            dVar5.aRy = dVar;
        }
        a(dVar, dVar2);
        dVar2.aRA = dVar;
        dVar.aRy = dVar2;
        dVar.height = Math.max(dVar3 != null ? dVar3.height : 0, dVar5 != null ? dVar5.height : 0) + 1;
        dVar2.height = Math.max(dVar.height, dVar4 != null ? dVar4.height : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        h<K, V>.a aVar = this.aRq;
        if (aVar != null) {
            return aVar;
        }
        h<K, V>.a aVar2 = new a();
        this.aRq = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        h<K, V>.b bVar = this.aRr;
        if (bVar != null) {
            return bVar;
        }
        h<K, V>.b bVar2 = new b();
        this.aRr = bVar2;
        return bVar2;
    }

    static final class d<K, V> implements Map.Entry<K, V> {
        d<K, V> aRA;
        d<K, V> aRB;
        final K aRC;
        d<K, V> aRv;
        d<K, V> aRy;
        d<K, V> aRz;
        int height;
        V value;

        d() {
            this.aRC = null;
            this.aRB = this;
            this.aRv = this;
        }

        d(d<K, V> dVar, K k, d<K, V> dVar2, d<K, V> dVar3) {
            this.aRy = dVar;
            this.aRC = k;
            this.height = 1;
            this.aRv = dVar2;
            this.aRB = dVar3;
            dVar3.aRv = this;
            dVar2.aRB = this;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.aRC;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.value;
            this.value = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.aRC;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.value;
            if (v == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.aRC;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.value;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        public String toString() {
            return this.aRC + "=" + this.value;
        }

        public d<K, V> zt() {
            d<K, V> dVar = this;
            for (d<K, V> dVar2 = this.aRz; dVar2 != null; dVar2 = dVar2.aRz) {
                dVar = dVar2;
            }
            return dVar;
        }

        public d<K, V> zu() {
            d<K, V> dVar = this;
            for (d<K, V> dVar2 = this.aRA; dVar2 != null; dVar2 = dVar2.aRA) {
                dVar = dVar2;
            }
            return dVar;
        }
    }

    private abstract class c<T> implements Iterator<T> {
        d<K, V> aRv;
        d<K, V> aRw = null;
        int aRx;

        c() {
            this.aRv = h.this.aRp.aRv;
            this.aRx = h.this.modCount;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.aRv != h.this.aRp;
        }

        final d<K, V> zs() {
            d<K, V> dVar = this.aRv;
            if (dVar == h.this.aRp) {
                throw new NoSuchElementException();
            }
            if (h.this.modCount != this.aRx) {
                throw new ConcurrentModificationException();
            }
            this.aRv = dVar.aRv;
            this.aRw = dVar;
            return dVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            d<K, V> dVar = this.aRw;
            if (dVar == null) {
                throw new IllegalStateException();
            }
            h.this.a((d) dVar, true);
            this.aRw = null;
            this.aRx = h.this.modCount;
        }
    }

    class a extends AbstractSet<Map.Entry<K, V>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new h<K, V>.c<Map.Entry<K, V>>() { // from class: com.google.gson.b.h.a.1
                {
                    h hVar = h.this;
                }

                @Override // java.util.Iterator
                /* JADX INFO: renamed from: ah, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> next() {
                    return zs();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && h.this.b((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            d<K, V> dVarB;
            if (!(obj instanceof Map.Entry) || (dVarB = h.this.b((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            h.this.a((d) dVarB, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }
    }

    final class b extends AbstractSet<K> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return h.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new h<K, V>.c<K>() { // from class: com.google.gson.b.h.b.1
                {
                    h hVar = h.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return zs().aRC;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return h.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return h.this.aO(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            h.this.clear();
        }
    }

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }
}
