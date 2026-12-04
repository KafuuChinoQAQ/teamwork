package android.arch.a.b;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b<K, V> implements Iterable<Map.Entry<K, V>> {
    private c<K, V> bg;
    private c<K, V> bh;
    private WeakHashMap<f<K, V>, Boolean> bi = new WeakHashMap<>();
    private int bj = 0;

    interface f<K, V> {
        void c(c<K, V> cVar);
    }

    protected c<K, V> i(K k) {
        c<K, V> cVar = this.bg;
        while (cVar != null && !cVar.bk.equals(k)) {
            cVar = cVar.bm;
        }
        return cVar;
    }

    public V putIfAbsent(K k, V v) {
        c<K, V> cVarI = i(k);
        if (cVarI != null) {
            return cVarI.bl;
        }
        c(k, v);
        return null;
    }

    protected c<K, V> c(K k, V v) {
        c<K, V> cVar = new c<>(k, v);
        this.bj++;
        c<K, V> cVar2 = this.bh;
        if (cVar2 == null) {
            this.bg = cVar;
            this.bh = this.bg;
            return cVar;
        }
        cVar2.bm = cVar;
        cVar.bn = cVar2;
        this.bh = cVar;
        return cVar;
    }

    public V remove(K k) {
        c<K, V> cVarI = i(k);
        if (cVarI == null) {
            return null;
        }
        this.bj--;
        if (!this.bi.isEmpty()) {
            Iterator<f<K, V>> it = this.bi.keySet().iterator();
            while (it.hasNext()) {
                it.next().c(cVarI);
            }
        }
        if (cVarI.bn != null) {
            cVarI.bn.bm = cVarI.bm;
        } else {
            this.bg = cVarI.bm;
        }
        if (cVarI.bm != null) {
            cVarI.bm.bn = cVarI.bn;
        } else {
            this.bh = cVarI.bn;
        }
        cVarI.bm = null;
        cVarI.bn = null;
        return cVarI.bl;
    }

    public int size() {
        return this.bj;
    }

    @Override // java.lang.Iterable
    public Iterator<Map.Entry<K, V>> iterator() {
        a aVar = new a(this.bg, this.bh);
        this.bi.put(aVar, false);
        return aVar;
    }

    public Iterator<Map.Entry<K, V>> descendingIterator() {
        C0000b c0000b = new C0000b(this.bh, this.bg);
        this.bi.put(c0000b, false);
        return c0000b;
    }

    public b<K, V>.d ae() {
        b<K, V>.d dVar = new d();
        this.bi.put(dVar, false);
        return dVar;
    }

    public Map.Entry<K, V> af() {
        return this.bg;
    }

    public Map.Entry<K, V> ag() {
        return this.bh;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (size() != bVar.size()) {
            return false;
        }
        Iterator<Map.Entry<K, V>> it = iterator();
        Iterator<Map.Entry<K, V>> it2 = bVar.iterator();
        while (it.hasNext() && it2.hasNext()) {
            Map.Entry<K, V> next = it.next();
            Map.Entry<K, V> next2 = it2.next();
            if ((next == null && next2 != null) || (next != null && !next.equals(next2))) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Iterator<Map.Entry<K, V>> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private static abstract class e<K, V> implements f<K, V>, Iterator<Map.Entry<K, V>> {
        c<K, V> bm;
        c<K, V> br;

        abstract c<K, V> a(c<K, V> cVar);

        abstract c<K, V> b(c<K, V> cVar);

        e(c<K, V> cVar, c<K, V> cVar2) {
            this.br = cVar2;
            this.bm = cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.bm != null;
        }

        @Override // android.arch.a.b.b.f
        public void c(c<K, V> cVar) {
            if (this.br == cVar && cVar == this.bm) {
                this.bm = null;
                this.br = null;
            }
            c<K, V> cVar2 = this.br;
            if (cVar2 == cVar) {
                this.br = b(cVar2);
            }
            if (this.bm == cVar) {
                this.bm = ai();
            }
        }

        private c<K, V> ai() {
            c<K, V> cVar = this.bm;
            c<K, V> cVar2 = this.br;
            if (cVar == cVar2 || cVar2 == null) {
                return null;
            }
            return a(cVar);
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: ah, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            c<K, V> cVar = this.bm;
            this.bm = ai();
            return cVar;
        }
    }

    static class a<K, V> extends e<K, V> {
        a(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // android.arch.a.b.b.e
        c<K, V> a(c<K, V> cVar) {
            return cVar.bm;
        }

        @Override // android.arch.a.b.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.bn;
        }
    }

    /* JADX INFO: renamed from: android.arch.a.b.b$b, reason: collision with other inner class name */
    private static class C0000b<K, V> extends e<K, V> {
        C0000b(c<K, V> cVar, c<K, V> cVar2) {
            super(cVar, cVar2);
        }

        @Override // android.arch.a.b.b.e
        c<K, V> a(c<K, V> cVar) {
            return cVar.bn;
        }

        @Override // android.arch.a.b.b.e
        c<K, V> b(c<K, V> cVar) {
            return cVar.bm;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public class d implements f<K, V>, Iterator<Map.Entry<K, V>> {
        private c<K, V> bo;
        private boolean bp;

        private d() {
            this.bp = true;
        }

        @Override // android.arch.a.b.b.f
        public void c(c<K, V> cVar) {
            c<K, V> cVar2 = this.bo;
            if (cVar == cVar2) {
                this.bo = cVar2.bn;
                this.bp = this.bo == null;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.bp) {
                return b.this.bg != null;
            }
            c<K, V> cVar = this.bo;
            return (cVar == null || cVar.bm == null) ? false : true;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: ah, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (this.bp) {
                this.bp = false;
                this.bo = b.this.bg;
            } else {
                c<K, V> cVar = this.bo;
                this.bo = cVar != null ? cVar.bm : null;
            }
            return this.bo;
        }
    }

    static class c<K, V> implements Map.Entry<K, V> {
        final K bk;
        final V bl;
        c<K, V> bm;
        c<K, V> bn;

        c(K k, V v) {
            this.bk = k;
            this.bl = v;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.bk;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.bl;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public String toString() {
            return this.bk + "=" + this.bl;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.bk.equals(cVar.bk) && this.bl.equals(cVar.bl);
        }
    }
}
