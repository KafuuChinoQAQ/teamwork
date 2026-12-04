package com.cm.base.infoc.e;

import com.cm.base.infoc.e.i.b;
import com.cm.base.infoc.e.i.c;
import com.cm.base.infoc.e.i.e;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a<K, V> implements Map<K, V> {
    static Object[] aLn;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static Object[] f2522b;
    static int c;
    static int e;
    Object[] aLo;
    i<K, V> aLp;
    int[] g;
    int i;
    public static final a aLb = new a((byte) 0);
    static final int[] f = new int[0];

    final int c(Object obj, int i) {
        int i2 = this.i;
        if (i2 == 0) {
            return -1;
        }
        int iE = d.e(this.g, i2, i);
        if (iE < 0 || obj.equals(this.aLo[iE << 1])) {
            return iE;
        }
        int i3 = iE + 1;
        while (i3 < i2 && this.g[i3] == i) {
            if (obj.equals(this.aLo[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iE - 1; i4 >= 0 && this.g[i4] == i; i4--) {
            if (obj.equals(this.aLo[i4 << 1])) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    final int a() {
        int i = this.i;
        if (i == 0) {
            return -1;
        }
        int iE = d.e(this.g, i, 0);
        if (iE < 0 || this.aLo[iE << 1] == null) {
            return iE;
        }
        int i2 = iE + 1;
        while (i2 < i && this.g[i2] == 0) {
            if (this.aLo[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iE - 1; i3 >= 0 && this.g[i3] == 0; i3--) {
            if (this.aLo[i3 << 1] == null) {
                return i3;
            }
        }
        return i2 ^ (-1);
    }

    private void b(int i) {
        if (this.g == f) {
            throw new UnsupportedOperationException("ArrayMap is immutable");
        }
        if (i == 8) {
            synchronized (a.class) {
                if (aLn != null) {
                    Object[] objArr = aLn;
                    this.aLo = objArr;
                    aLn = (Object[]) objArr[0];
                    this.g = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    e--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (a.class) {
                if (f2522b != null) {
                    Object[] objArr2 = f2522b;
                    this.aLo = objArr2;
                    f2522b = (Object[]) objArr2[0];
                    this.g = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    c--;
                    return;
                }
            }
        }
        this.g = new int[i];
        this.aLo = new Object[i << 1];
    }

    private static void b(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (a.class) {
                if (e < 10) {
                    objArr[0] = aLn;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    aLn = objArr;
                    e++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (a.class) {
                if (c < 10) {
                    objArr[0] = f2522b;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    f2522b = objArr;
                    c++;
                }
            }
        }
    }

    public a() {
        this.g = d.f2523b;
        this.aLo = d.aLn;
        this.i = 0;
    }

    private a(byte b2) {
        this.g = f;
        this.aLo = d.aLn;
        this.i = 0;
    }

    @Override // java.util.Map
    public final void clear() {
        int i = this.i;
        if (i > 0) {
            b(this.g, this.aLo, i);
            this.g = d.f2523b;
            this.aLo = d.aLn;
            this.i = 0;
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return a() >= 0;
        }
        return c(obj, obj.hashCode()) >= 0;
    }

    final int aI(Object obj) {
        int i = this.i * 2;
        Object[] objArr = this.aLo;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return aI(obj) >= 0;
    }

    @Override // java.util.Map
    public final V get(Object obj) {
        int iA = obj == null ? a() : c(obj, obj.hashCode());
        if (iA >= 0) {
            return (V) this.aLo[(iA << 1) + 1];
        }
        return null;
    }

    private K fE(int i) {
        return (K) this.aLo[i << 1];
    }

    private V fF(int i) {
        return (V) this.aLo[(i << 1) + 1];
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.i <= 0;
    }

    @Override // java.util.Map
    public final V put(K k, V v) {
        int i;
        int iC;
        if (k == null) {
            iC = a();
            i = 0;
        } else {
            int iHashCode = k.hashCode();
            i = iHashCode;
            iC = c(k, iHashCode);
        }
        if (iC >= 0) {
            int i2 = (iC << 1) + 1;
            Object[] objArr = this.aLo;
            V v2 = (V) objArr[i2];
            objArr[i2] = v;
            return v2;
        }
        int i3 = iC ^ (-1);
        int i4 = this.i;
        if (i4 >= this.g.length) {
            int i5 = 4;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 >= 4) {
                i5 = 8;
            }
            int[] iArr = this.g;
            Object[] objArr2 = this.aLo;
            b(i5);
            int[] iArr2 = this.g;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.aLo, 0, objArr2.length);
            }
            b(iArr, objArr2, this.i);
        }
        int i6 = this.i;
        if (i3 < i6) {
            int[] iArr3 = this.g;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr3 = this.aLo;
            System.arraycopy(objArr3, i3 << 1, objArr3, i7 << 1, (this.i - i3) << 1);
        }
        this.g[i3] = i;
        Object[] objArr4 = this.aLo;
        int i8 = i3 << 1;
        objArr4[i8] = k;
        objArr4[i8 + 1] = v;
        this.i++;
        return null;
    }

    @Override // java.util.Map
    public final V remove(Object obj) {
        int iA = obj == null ? a() : c(obj, obj.hashCode());
        if (iA >= 0) {
            return a(iA);
        }
        return null;
    }

    public final V a(int i) {
        Object[] objArr = this.aLo;
        int i2 = i << 1;
        V v = (V) objArr[i2 + 1];
        int i3 = this.i;
        if (i3 <= 1) {
            b(this.g, objArr, i3);
            this.g = d.f2523b;
            this.aLo = d.aLn;
            this.i = 0;
        } else {
            int[] iArr = this.g;
            if (iArr.length > 8 && i3 < iArr.length / 3) {
                int i4 = i3 > 8 ? i3 + (i3 >> 1) : 8;
                int[] iArr2 = this.g;
                Object[] objArr2 = this.aLo;
                b(i4);
                this.i--;
                if (i > 0) {
                    System.arraycopy(iArr2, 0, this.g, 0, i);
                    System.arraycopy(objArr2, 0, this.aLo, 0, i2);
                }
                int i5 = this.i;
                if (i < i5) {
                    int i6 = i + 1;
                    System.arraycopy(iArr2, i6, this.g, i, i5 - i);
                    System.arraycopy(objArr2, i6 << 1, this.aLo, i2, (this.i - i) << 1);
                }
            } else {
                this.i--;
                int i7 = this.i;
                if (i < i7) {
                    int[] iArr3 = this.g;
                    int i8 = i + 1;
                    System.arraycopy(iArr3, i8, iArr3, i, i7 - i);
                    Object[] objArr3 = this.aLo;
                    System.arraycopy(objArr3, i8 << 1, objArr3, i2, (this.i - i) << 1);
                }
                Object[] objArr4 = this.aLo;
                int i9 = this.i;
                objArr4[i9 << 1] = null;
                objArr4[(i9 << 1) + 1] = null;
            }
        }
        return v;
    }

    @Override // java.util.Map
    public final int size() {
        return this.i;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        for (int i = 0; i < this.i; i++) {
            try {
                K kFE = fE(i);
                V vFF = fF(i);
                Object obj2 = map.get(kFE);
                if (vFF == null) {
                    if (obj2 != null || !map.containsKey(kFE)) {
                        return false;
                    }
                } else if (!vFF.equals(obj2)) {
                    return false;
                }
            } catch (ClassCastException unused) {
                return false;
            } catch (NullPointerException unused2) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Map
    public final int hashCode() {
        int[] iArr = this.g;
        Object[] objArr = this.aLo;
        int i = this.i;
        int i2 = 0;
        int iHashCode = 0;
        int i3 = 1;
        while (i2 < i) {
            Object obj = objArr[i3];
            iHashCode += (obj == null ? 0 : obj.hashCode()) ^ iArr[i2];
            i2++;
            i3 += 2;
        }
        return iHashCode;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.i * 28);
        sb.append('{');
        for (int i = 0; i < this.i; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K kFE = fE(i);
            if (kFE != this) {
                sb.append(kFE);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vFF = fF(i);
            if (vFF != this) {
                sb.append(vFF);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    private i<K, V> xh() {
        if (this.aLp == null) {
            this.aLp = new i<K, V>() { // from class: com.cm.base.infoc.e.a.1
                @Override // com.cm.base.infoc.e.i
                protected final int a() {
                    return a.this.i;
                }

                @Override // com.cm.base.infoc.e.i
                protected final Object bc(int i, int i2) {
                    return a.this.aLo[(i << 1) + i2];
                }

                @Override // com.cm.base.infoc.e.i
                protected final int aI(Object obj) {
                    return obj == null ? a.this.a() : a.this.c(obj, obj.hashCode());
                }

                @Override // com.cm.base.infoc.e.i
                protected final int aJ(Object obj) {
                    return a.this.aI(obj);
                }

                @Override // com.cm.base.infoc.e.i
                protected final Map<K, V> b() {
                    return a.this;
                }

                @Override // com.cm.base.infoc.e.i
                protected final void i(K k, V v) {
                    a.this.put(k, v);
                }

                @Override // com.cm.base.infoc.e.i
                protected final V a(int i, V v) {
                    a aVar = a.this;
                    int i2 = (i << 1) + 1;
                    V v2 = (V) aVar.aLo[i2];
                    aVar.aLo[i2] = v;
                    return v2;
                }

                @Override // com.cm.base.infoc.e.i
                protected final void a(int i) {
                    a.this.a(i);
                }

                @Override // com.cm.base.infoc.e.i
                protected final void c() {
                    a.this.clear();
                }
            };
        }
        return this.aLp;
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        int size = this.i + map.size();
        int[] iArr = this.g;
        if (iArr.length < size) {
            Object[] objArr = this.aLo;
            b(size);
            int i = this.i;
            if (i > 0) {
                System.arraycopy(iArr, 0, this.g, 0, i);
                System.arraycopy(objArr, 0, this.aLo, 0, this.i << 1);
            }
            b(iArr, objArr, this.i);
        }
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        i<K, V> iVarXh = xh();
        if (iVarXh.aLr == null) {
            iVarXh.aLr = iVarXh.new b();
        }
        return iVarXh.aLr;
    }

    @Override // java.util.Map
    public final Set<K> keySet() {
        i<K, V> iVarXh = xh();
        if (iVarXh.aLs == null) {
            iVarXh.aLs = iVarXh.new c();
        }
        return iVarXh.aLs;
    }

    @Override // java.util.Map
    public final Collection<V> values() {
        i<K, V> iVarXh = xh();
        if (iVarXh.aLt == null) {
            iVarXh.aLt = iVarXh.new e();
        }
        return iVarXh.aLt;
    }
}
