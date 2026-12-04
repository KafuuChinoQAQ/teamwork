package android.support.v4.f;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends m<K, V> implements Map<K, V> {
    h<K, V> KP;

    public a() {
    }

    public a(int i) {
        super(i);
    }

    public a(m mVar) {
        super(mVar);
    }

    private h<K, V> hr() {
        if (this.KP == null) {
            this.KP = new h<K, V>() { // from class: android.support.v4.f.a.1
                @Override // android.support.v4.f.h
                protected int hs() {
                    return a.this.bj;
                }

                @Override // android.support.v4.f.h
                protected Object D(int i, int i2) {
                    return a.this.KY[(i << 1) + i2];
                }

                @Override // android.support.v4.f.h
                protected int ap(Object obj) {
                    return a.this.indexOfKey(obj);
                }

                @Override // android.support.v4.f.h
                protected int aq(Object obj) {
                    return a.this.indexOfValue(obj);
                }

                @Override // android.support.v4.f.h
                protected Map<K, V> ht() {
                    return a.this;
                }

                @Override // android.support.v4.f.h
                protected void d(K k, V v) {
                    a.this.put(k, v);
                }

                @Override // android.support.v4.f.h
                protected V c(int i, V v) {
                    return a.this.setValueAt(i, v);
                }

                @Override // android.support.v4.f.h
                protected void bJ(int i) {
                    a.this.removeAt(i);
                }

                @Override // android.support.v4.f.h
                protected void hu() {
                    a.this.clear();
                }
            };
        }
        return this.KP;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        ensureCapacity(this.bj + map.size());
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public boolean retainAll(Collection<?> collection) {
        return h.c(this, collection);
    }

    @Override // java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return hr().hy();
    }

    @Override // java.util.Map
    public Set<K> keySet() {
        return hr().hz();
    }

    @Override // java.util.Map
    public Collection<V> values() {
        return hr().hA();
    }
}
