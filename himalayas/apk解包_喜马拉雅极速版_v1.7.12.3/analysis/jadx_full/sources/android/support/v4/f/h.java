package android.support.v4.f;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class h<K, V> {
    h<K, V>.b Lp;
    h<K, V>.c Lq;
    h<K, V>.e Lr;

    protected abstract Object D(int i, int i2);

    protected abstract int ap(Object obj);

    protected abstract int aq(Object obj);

    protected abstract void bJ(int i);

    protected abstract V c(int i, V v);

    protected abstract void d(K k, V v);

    protected abstract int hs();

    protected abstract Map<K, V> ht();

    protected abstract void hu();

    h() {
    }

    final class a<T> implements Iterator<T> {
        int Bq;
        final int Ls;
        boolean Lt = false;
        int bj;

        a(int i) {
            this.Ls = i;
            this.bj = h.this.hs();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.Bq < this.bj;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t = (T) h.this.D(this.Bq, this.Ls);
            this.Bq++;
            this.Lt = true;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.Lt) {
                throw new IllegalStateException();
            }
            this.Bq--;
            this.bj--;
            this.Lt = false;
            h.this.bJ(this.Bq);
        }
    }

    final class d implements Iterator<Map.Entry<K, V>>, Map.Entry<K, V> {
        int Lv;
        boolean Lw = false;
        int Bq = -1;

        d() {
            this.Lv = h.this.hs() - 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.Bq < this.Lv;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: ah, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.Bq++;
            this.Lw = true;
            return this;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.Lw) {
                throw new IllegalStateException();
            }
            h.this.bJ(this.Bq);
            this.Bq--;
            this.Lv--;
            this.Lw = false;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            if (!this.Lw) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (K) h.this.D(this.Bq, 0);
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            if (!this.Lw) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (V) h.this.D(this.Bq, 1);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            if (!this.Lw) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            return (V) h.this.c(this.Bq, v);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!this.Lw) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return android.support.v4.f.c.e(entry.getKey(), h.this.D(this.Bq, 0)) && android.support.v4.f.c.e(entry.getValue(), h.this.D(this.Bq, 1));
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            if (!this.Lw) {
                throw new IllegalStateException("This container does not support retaining Map.Entry objects");
            }
            Object objD = h.this.D(this.Bq, 0);
            Object objD2 = h.this.D(this.Bq, 1);
            return (objD == null ? 0 : objD.hashCode()) ^ (objD2 != null ? objD2.hashCode() : 0);
        }

        public String toString() {
            return getKey() + "=" + getValue();
        }
    }

    final class b implements Set<Map.Entry<K, V>> {
        b() {
        }

        @Override // java.util.Set, java.util.Collection
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends Map.Entry<K, V>> collection) {
            int iHs = h.this.hs();
            for (Map.Entry<K, V> entry : collection) {
                h.this.d(entry.getKey(), entry.getValue());
            }
            return iHs != h.this.hs();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            h.this.hu();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            int iAp = h.this.ap(entry.getKey());
            if (iAp < 0) {
                return false;
            }
            return android.support.v4.f.c.e(h.this.D(iAp, 1), entry.getValue());
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return h.this.hs() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return new d();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return h.this.hs();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return h.a(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iHs = h.this.hs() - 1; iHs >= 0; iHs--) {
                Object objD = h.this.D(iHs, 0);
                Object objD2 = h.this.D(iHs, 1);
                iHashCode += (objD == null ? 0 : objD.hashCode()) ^ (objD2 == null ? 0 : objD2.hashCode());
            }
            return iHashCode;
        }
    }

    final class c implements Set<K> {
        c() {
        }

        @Override // java.util.Set, java.util.Collection
        public boolean add(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean addAll(Collection<? extends K> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Set, java.util.Collection
        public void clear() {
            h.this.hu();
        }

        @Override // java.util.Set, java.util.Collection
        public boolean contains(Object obj) {
            return h.this.ap(obj) >= 0;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            return h.a(h.this.ht(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean isEmpty() {
            return h.this.hs() == 0;
        }

        @Override // java.util.Set, java.util.Collection, java.lang.Iterable
        public Iterator<K> iterator() {
            return new a(0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean remove(Object obj) {
            int iAp = h.this.ap(obj);
            if (iAp < 0) {
                return false;
            }
            h.this.bJ(iAp);
            return true;
        }

        @Override // java.util.Set, java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            return h.b(h.this.ht(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            return h.c(h.this.ht(), collection);
        }

        @Override // java.util.Set, java.util.Collection
        public int size() {
            return h.this.hs();
        }

        @Override // java.util.Set, java.util.Collection
        public Object[] toArray() {
            return h.this.bO(0);
        }

        @Override // java.util.Set, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) h.this.c(tArr, 0);
        }

        @Override // java.util.Set, java.util.Collection
        public boolean equals(Object obj) {
            return h.a(this, obj);
        }

        @Override // java.util.Set, java.util.Collection
        public int hashCode() {
            int iHashCode = 0;
            for (int iHs = h.this.hs() - 1; iHs >= 0; iHs--) {
                Object objD = h.this.D(iHs, 0);
                iHashCode += objD == null ? 0 : objD.hashCode();
            }
            return iHashCode;
        }
    }

    final class e implements Collection<V> {
        e() {
        }

        @Override // java.util.Collection
        public boolean add(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends V> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Collection
        public void clear() {
            h.this.hu();
        }

        @Override // java.util.Collection
        public boolean contains(Object obj) {
            return h.this.aq(obj) >= 0;
        }

        @Override // java.util.Collection
        public boolean containsAll(Collection<?> collection) {
            Iterator<?> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains(it.next())) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return h.this.hs() == 0;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return new a(1);
        }

        @Override // java.util.Collection
        public boolean remove(Object obj) {
            int iAq = h.this.aq(obj);
            if (iAq < 0) {
                return false;
            }
            h.this.bJ(iAq);
            return true;
        }

        @Override // java.util.Collection
        public boolean removeAll(Collection<?> collection) {
            int iHs = h.this.hs();
            int i = 0;
            boolean z = false;
            while (i < iHs) {
                if (collection.contains(h.this.D(i, 1))) {
                    h.this.bJ(i);
                    i--;
                    iHs--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            int iHs = h.this.hs();
            int i = 0;
            boolean z = false;
            while (i < iHs) {
                if (!collection.contains(h.this.D(i, 1))) {
                    h.this.bJ(i);
                    i--;
                    iHs--;
                    z = true;
                }
                i++;
            }
            return z;
        }

        @Override // java.util.Collection
        public int size() {
            return h.this.hs();
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return h.this.bO(1);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) h.this.c(tArr, 1);
        }
    }

    public static <K, V> boolean a(Map<K, V> map, Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!map.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static <K, V> boolean b(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            map.remove(it.next());
        }
        return size != map.size();
    }

    public static <K, V> boolean c(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it = map.keySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
            }
        }
        return size != map.size();
    }

    public Object[] bO(int i) {
        int iHs = hs();
        Object[] objArr = new Object[iHs];
        for (int i2 = 0; i2 < iHs; i2++) {
            objArr[i2] = D(i2, i);
        }
        return objArr;
    }

    public <T> T[] c(T[] tArr, int i) {
        int iHs = hs();
        if (tArr.length < iHs) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), iHs));
        }
        for (int i2 = 0; i2 < iHs; i2++) {
            tArr[i2] = D(i2, i);
        }
        if (tArr.length > iHs) {
            tArr[iHs] = null;
        }
        return tArr;
    }

    public static <T> boolean a(Set<T> set, Object obj) {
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

    public Set<Map.Entry<K, V>> hy() {
        if (this.Lp == null) {
            this.Lp = new b();
        }
        return this.Lp;
    }

    public Set<K> hz() {
        if (this.Lq == null) {
            this.Lq = new c();
        }
        return this.Lq;
    }

    public Collection<V> hA() {
        if (this.Lr == null) {
            this.Lr = new e();
        }
        return this.Lr;
    }
}
