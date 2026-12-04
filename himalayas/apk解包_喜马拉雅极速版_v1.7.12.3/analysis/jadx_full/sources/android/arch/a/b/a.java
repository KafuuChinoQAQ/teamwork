package android.arch.a.b;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class a<K, V> extends b<K, V> {
    private HashMap<K, b.c<K, V>> bf = new HashMap<>();

    @Override // android.arch.a.b.b
    protected b.c<K, V> i(K k) {
        return this.bf.get(k);
    }

    @Override // android.arch.a.b.b
    public V putIfAbsent(K k, V v) {
        b.c<K, V> cVarI = i(k);
        if (cVarI != null) {
            return cVarI.bl;
        }
        this.bf.put(k, c(k, v));
        return null;
    }

    @Override // android.arch.a.b.b
    public V remove(K k) {
        V v = (V) super.remove(k);
        this.bf.remove(k);
        return v;
    }

    public boolean contains(K k) {
        return this.bf.containsKey(k);
    }

    public Map.Entry<K, V> j(K k) {
        if (contains(k)) {
            return this.bf.get(k).bn;
        }
        return null;
    }
}
