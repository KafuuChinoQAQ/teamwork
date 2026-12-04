package com.cm.base.infoc.e;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class i<K, V> {
    i<K, V>.b aLr;
    i<K, V>.c aLs;
    i<K, V>.e aLt;

    protected abstract int a();

    protected abstract V a(int i, V v);

    protected abstract void a(int i);

    protected abstract int aI(Object obj);

    protected abstract int aJ(Object obj);

    protected abstract Map<K, V> b();

    protected abstract Object bc(int i, int i2);

    protected abstract void c();

    protected abstract void i(K k, V v);

    i() {
    }

    final class a<T> implements Iterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f2527a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2528b;
        int c;
        boolean d = false;

        a(int i) {
            this.f2527a = i;
            this.f2528b = i.this.a();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.c < this.f2528b;
        }

        @Override // java.util.Iterator
        public final T next() {
            T t = (T) i.this.bc(this.c, this.f2527a);
            this.c++;
            this.d = true;
            return t;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.d) {
                throw new IllegalStateException();
            }
            this.c--;
            this.f2528b--;
            this.d = false;
            i.this.a(this.c);
        }
    }

    final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2529a;
        boolean c = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2530b = -1;

        d() {
            this.f2529a = i.this.a() - 1;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f2530b < this.f2529a;
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (!this.c) {
                throw new IllegalStateException();
            }
            this.f2530b--;
            this.f2529a--;
            this.c = false;
            i.this.a(this.f2530b);
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            if (!this.c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (K) i.this.bc(this.f2530b, 0);
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            if (!this.c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (V) i.this.bc(this.f2530b, 1);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V v) {
            if (!this.c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (V) i.this.a(this.f2530b, v);
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!this.c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return k.a(entry.getKey(), i.this.bc(this.f2530b, 0)) && k.a(entry.getValue(), i.this.bc(this.f2530b, 1));
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            if (!this.c) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objBc = i.this.bc(this.f2530b, 0);
            Object objBc2 = i.this.bc(this.f2530b, 1);
            return (objBc == null ? 0 : objBc.hashCode()) ^ (objBc2 != null ? objBc2.hashCode() : 0);
        }

        public final String toString() {
            return getKey() + "=" + getValue();
        }

        @Override // java.util.Iterator
        public final /* bridge */ /* synthetic */ Object next() {
            this.f2530b++;
            this.c = true;
            return this;
        }
    }

    final class b implements Set<Map.Entry<K, V>> {
        b() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int iA = i.this.a();
            for (Map.Entry<K, V> entry : collection) {
                i.this.i(entry.getKey(), entry.getValue());
            }
            return iA != i.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            i.this.c();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iAI = i.this.aI(entry.getKey());
            if (iAI < 0) {
                return false;
            }
            return k.a(i.this.bc(iAI, 1), entry.getValue());
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return i.this.a() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return i.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            return i.b(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            int iHashCode = 0;
            for (int iA = i.this.a() - 1; iA >= 0; iA--) {
                Object objBc = i.this.bc(iA, 0);
                Object objBc2 = i.this.bc(iA, 1);
                iHashCode += (objBc == null ? 0 : objBc.hashCode()) ^ (objBc2 == null ? 0 : objBc2.hashCode());
            }
            return iHashCode;
        }

        @Override // java.util.Set, java.util.Collection
        public final /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException();
        }
    }

    final class c implements Set<K> {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public final void clear() {
            i.this.c();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean contains(Object obj) {
            return i.this.aI(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Map<K, V> mapB = i.this.b();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!mapB.containsKey(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean isEmpty() {
            return i.this.a() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<K> iterator() {
            return new a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean remove(Object obj) {
            int iAI = i.this.aI(obj);
            if (iAI < 0) {
                return false;
            }
            i.this.a(iAI);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            Map<K, V> mapB = i.this.b();
            int size = mapB.size();
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                mapB.remove(it.next());
            }
            return size != mapB.size();
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            Map<K, V> mapB = i.this.b();
            int size = mapB.size();
            Iterator<K> it = mapB.keySet().iterator();
            while (it.hasNext()) {
                if (!collection.contains(it.next())) {
                    it.remove();
                }
            }
            return size != mapB.size();
        }

        @Override // java.util.Set, java.util.Collection
        public final int size() {
            return i.this.a();
        }

        @Override // java.util.Set, java.util.Collection
        public final Object[] toArray() {
            return i.this.fG(0);
        }

        @Override // java.util.Set, java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) i.this.a(tArr, 0);
        }

        @Override // java.util.Set, java.util.Collection
        public final boolean equals(Object obj) {
            return i.b(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public final int hashCode() {
            int iHashCode = 0;
            for (int iA = i.this.a() - 1; iA >= 0; iA--) {
                Object objBc = i.this.bc(iA, 0);
                iHashCode += objBc == null ? 0 : objBc.hashCode();
            }
            return iHashCode;
        }
    }

    final class e implements Collection<V> {
        e() {
        }

        @Override // java.util.Collection
        public final boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public final void clear() {
            i.this.c();
        }

        @Override // java.util.Collection
        public final boolean contains(Object obj) {
            return i.this.aJ(obj) >= 0;
        }

        @Override // java.util.Collection
        public final boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            return i.this.a() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Iterator<V> iterator() {
            return new a(1);
        }

        @Override // java.util.Collection
        public final boolean remove(Object obj) {
            int iAJ = i.this.aJ(obj);
            if (iAJ < 0) {
                return false;
            }
            i.this.a(iAJ);
            return true;
        }

        @Override // java.util.Collection
        public final boolean removeAll(Collection<?> collection) {
            int iA = i.this.a();
            int i = 0;
            boolean z = false;
            while (i < iA) {
                if (collection.contains(i.this.bc(i, 1))) {
                    i.this.a(i);
                    i--;
                    iA--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public final boolean retainAll(Collection<?> collection) {
            int iA = i.this.a();
            int i = 0;
            boolean z = false;
            while (i < iA) {
                if (!collection.contains(i.this.bc(i, 1))) {
                    i.this.a(i);
                    i--;
                    iA--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public final int size() {
            return i.this.a();
        }

        @Override // java.util.Collection
        public final Object[] toArray() {
            return i.this.fG(1);
        }

        @Override // java.util.Collection
        public final <T> T[] toArray(T[] tArr) {
            return (T[]) i.this.a(tArr, 1);
        }
    }

    public final Object[] fG(int i) {
        int iA = a();
        Object[] objArr = new Object[iA];
        for (int i2 = 0; i2 < iA; i2++) {
            objArr[i2] = bc(i2, i);
        }
        return objArr;
    }

    public final <T> T[] a(T[] tArr, int i) {
        int iA = a();
        if (tArr.length < iA) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iA));
        }
        for (int i2 = 0; i2 < iA; i2++) {
            tArr[i2] = bc(i2, i);
        }
        if (tArr.length > iA) {
            tArr[iA] = null;
        }
        return tArr;
    }

    public static <T> boolean b(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set2 = (Set) obj;
        try {
            return set.size() == set2.size() && set.containsAll(set2);
        } catch (ClassCastException unused) {
            return false;
        } catch (NullPointerException unused2) {
            return false;
        }
    }
}
