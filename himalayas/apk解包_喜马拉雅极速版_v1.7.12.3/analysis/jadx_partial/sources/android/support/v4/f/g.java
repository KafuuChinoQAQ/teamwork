package android.support.v4.f;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g<K, V> {
    private final LinkedHashMap<K, V> Li;
    private int Lj;
    private int Lk;
    private int Ll;
    private int Lm;
    private int Ln;
    private int Lo;
    private int size;

    protected V create(K k) {
        return null;
    }

    protected void entryRemoved(boolean z, K k, V v, V v2) {
    }

    protected int sizeOf(K k, V v) {
        return 1;
    }

    public g(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.Lj = i;
        this.Li = new LinkedHashMap<>(0, 0.75f, true);
    }

    public final V get(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v = this.Li.get(k);
            if (v != null) {
                this.Ln++;
                return v;
            }
            this.Lo++;
            V vCreate = create(k);
            if (vCreate == null) {
                return null;
            }
            synchronized (this) {
                this.Ll++;
                vPut = this.Li.put(k, vCreate);
                if (vPut != null) {
                    this.Li.put(k, vPut);
                } else {
                    this.size += f(k, vCreate);
                }
            }
            if (vPut != null) {
                entryRemoved(false, k, vCreate, vPut);
                return vPut;
            }
            trimToSize(this.Lj);
            return vCreate;
        }
    }

    public final V put(K k, V v) {
        V vPut;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.Lk++;
            this.size += f(k, v);
            vPut = this.Li.put(k, v);
            if (vPut != null) {
                this.size -= f(k, vPut);
            }
        }
        if (vPut != null) {
            entryRemoved(false, k, vPut, v);
        }
        trimToSize(this.Lj);
        return vPut;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void trimToSize(int i) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                if (this.size < 0 || (this.Li.isEmpty() && this.size != 0)) {
                    break;
                }
                if (this.size > i && !this.Li.isEmpty()) {
                    Map.Entry<K, V> next = this.Li.entrySet().iterator().next();
                    key = next.getKey();
                    value = next.getValue();
                    this.Li.remove(key);
                    this.size -= f(key, value);
                    this.Lm++;
                }
                return;
            }
            entryRemoved(true, key, value, null);
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    private int f(K k, V v) {
        int iSizeOf = sizeOf(k, v);
        if (iSizeOf >= 0) {
            return iSizeOf;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    public final synchronized String toString() {
        int i;
        i = this.Ln + this.Lo;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.Lj), Integer.valueOf(this.Ln), Integer.valueOf(this.Lo), Integer.valueOf(i != 0 ? (this.Ln * 100) / i : 0));
    }
}
