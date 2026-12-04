package android.support.v4.f;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class m<K, V> {
    static int LA;
    static Object[] Lx;
    static int Ly;
    static Object[] Lz;
    int[] KX;
    Object[] KY;
    int bj;

    private static int b(int[] iArr, int i, int i2) {
        try {
            return c.a(iArr, i, i2);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    int indexOf(Object obj, int i) {
        int i2 = this.bj;
        if (i2 == 0) {
            return -1;
        }
        int iB = b(this.KX, i2, i);
        if (iB < 0 || obj.equals(this.KY[iB << 1])) {
            return iB;
        }
        int i3 = iB + 1;
        while (i3 < i2 && this.KX[i3] == i) {
            if (obj.equals(this.KY[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iB - 1; i4 >= 0 && this.KX[i4] == i; i4--) {
            if (obj.equals(this.KY[i4 << 1])) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    int hv() {
        int i = this.bj;
        if (i == 0) {
            return -1;
        }
        int iB = b(this.KX, i, 0);
        if (iB < 0 || this.KY[iB << 1] == null) {
            return iB;
        }
        int i2 = iB + 1;
        while (i2 < i && this.KX[i2] == 0) {
            if (this.KY[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iB - 1; i3 >= 0 && this.KX[i3] == 0; i3--) {
            if (this.KY[i3 << 1] == null) {
                return i3;
            }
        }
        return i2 ^ (-1);
    }

    private void bK(int i) {
        if (i == 8) {
            synchronized (a.class) {
                if (Lz != null) {
                    Object[] objArr = Lz;
                    this.KY = objArr;
                    Lz = (Object[]) objArr[0];
                    this.KX = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    LA--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (a.class) {
                if (Lx != null) {
                    Object[] objArr2 = Lx;
                    this.KY = objArr2;
                    Lx = (Object[]) objArr2[0];
                    this.KX = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    Ly--;
                    return;
                }
            }
        }
        this.KX = new int[i];
        this.KY = new Object[i << 1];
    }

    private static void a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (a.class) {
                if (LA < 10) {
                    objArr[0] = Lz;
                    objArr[1] = iArr;
                    for (int i2 = (i << 1) - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    Lz = objArr;
                    LA++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (a.class) {
                if (Ly < 10) {
                    objArr[0] = Lx;
                    objArr[1] = iArr;
                    for (int i3 = (i << 1) - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    Lx = objArr;
                    Ly++;
                }
            }
        }
    }

    public m() {
        this.KX = c.La;
        this.KY = c.Lc;
        this.bj = 0;
    }

    public m(int i) {
        if (i == 0) {
            this.KX = c.La;
            this.KY = c.Lc;
        } else {
            bK(i);
        }
        this.bj = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(m<K, V> mVar) {
        this();
        if (mVar != 0) {
            a(mVar);
        }
    }

    public void clear() {
        int i = this.bj;
        if (i > 0) {
            int[] iArr = this.KX;
            Object[] objArr = this.KY;
            this.KX = c.La;
            this.KY = c.Lc;
            this.bj = 0;
            a(iArr, objArr, i);
        }
        if (this.bj > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public void ensureCapacity(int i) {
        int i2 = this.bj;
        int[] iArr = this.KX;
        if (iArr.length < i) {
            Object[] objArr = this.KY;
            bK(i);
            if (this.bj > 0) {
                System.arraycopy(iArr, 0, this.KX, 0, i2);
                System.arraycopy(objArr, 0, this.KY, 0, i2 << 1);
            }
            a(iArr, objArr, i2);
        }
        if (this.bj != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return indexOfKey(obj) >= 0;
    }

    public int indexOfKey(Object obj) {
        return obj == null ? hv() : indexOf(obj, obj.hashCode());
    }

    int indexOfValue(Object obj) {
        int i = this.bj * 2;
        Object[] objArr = this.KY;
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

    public boolean containsValue(Object obj) {
        return indexOfValue(obj) >= 0;
    }

    public V get(Object obj) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return (V) this.KY[(iIndexOfKey << 1) + 1];
        }
        return null;
    }

    public K keyAt(int i) {
        return (K) this.KY[i << 1];
    }

    public V valueAt(int i) {
        return (V) this.KY[(i << 1) + 1];
    }

    public V setValueAt(int i, V v) {
        int i2 = (i << 1) + 1;
        Object[] objArr = this.KY;
        V v2 = (V) objArr[i2];
        objArr[i2] = v;
        return v2;
    }

    public boolean isEmpty() {
        return this.bj <= 0;
    }

    public V put(K k, V v) {
        int i;
        int iIndexOf;
        int i2 = this.bj;
        if (k == null) {
            iIndexOf = hv();
            i = 0;
        } else {
            int iHashCode = k.hashCode();
            i = iHashCode;
            iIndexOf = indexOf(k, iHashCode);
        }
        if (iIndexOf >= 0) {
            int i3 = (iIndexOf << 1) + 1;
            Object[] objArr = this.KY;
            V v2 = (V) objArr[i3];
            objArr[i3] = v;
            return v2;
        }
        int i4 = iIndexOf ^ (-1);
        if (i2 >= this.KX.length) {
            int i5 = 4;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 >= 4) {
                i5 = 8;
            }
            int[] iArr = this.KX;
            Object[] objArr2 = this.KY;
            bK(i5);
            if (i2 != this.bj) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.KX;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr2, 0, this.KY, 0, objArr2.length);
            }
            a(iArr, objArr2, i2);
        }
        if (i4 < i2) {
            int[] iArr3 = this.KX;
            int i6 = i4 + 1;
            System.arraycopy(iArr3, i4, iArr3, i6, i2 - i4);
            Object[] objArr3 = this.KY;
            System.arraycopy(objArr3, i4 << 1, objArr3, i6 << 1, (this.bj - i4) << 1);
        }
        int i7 = this.bj;
        if (i2 == i7) {
            int[] iArr4 = this.KX;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                Object[] objArr4 = this.KY;
                int i8 = i4 << 1;
                objArr4[i8] = k;
                objArr4[i8 + 1] = v;
                this.bj = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public void a(m<? extends K, ? extends V> mVar) {
        int i = mVar.bj;
        ensureCapacity(this.bj + i);
        if (this.bj != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(mVar.keyAt(i2), mVar.valueAt(i2));
            }
        } else if (i > 0) {
            System.arraycopy(mVar.KX, 0, this.KX, 0, i);
            System.arraycopy(mVar.KY, 0, this.KY, 0, i << 1);
            this.bj = i;
        }
    }

    public V remove(Object obj) {
        int iIndexOfKey = indexOfKey(obj);
        if (iIndexOfKey >= 0) {
            return removeAt(iIndexOfKey);
        }
        return null;
    }

    public V removeAt(int i) {
        int i2;
        Object[] objArr = this.KY;
        int i3 = i << 1;
        V v = (V) objArr[i3 + 1];
        int i4 = this.bj;
        if (i4 <= 1) {
            a(this.KX, objArr, i4);
            this.KX = c.La;
            this.KY = c.Lc;
            i2 = 0;
        } else {
            i2 = i4 - 1;
            int[] iArr = this.KX;
            if (iArr.length > 8 && i4 < iArr.length / 3) {
                int i5 = i4 > 8 ? i4 + (i4 >> 1) : 8;
                int[] iArr2 = this.KX;
                Object[] objArr2 = this.KY;
                bK(i5);
                if (i4 != this.bj) {
                    throw new ConcurrentModificationException();
                }
                if (i > 0) {
                    System.arraycopy(iArr2, 0, this.KX, 0, i);
                    System.arraycopy(objArr2, 0, this.KY, 0, i3);
                }
                if (i < i2) {
                    int i6 = i + 1;
                    int i7 = i2 - i;
                    System.arraycopy(iArr2, i6, this.KX, i, i7);
                    System.arraycopy(objArr2, i6 << 1, this.KY, i3, i7 << 1);
                }
            } else {
                if (i < i2) {
                    int[] iArr3 = this.KX;
                    int i8 = i + 1;
                    int i9 = i2 - i;
                    System.arraycopy(iArr3, i8, iArr3, i, i9);
                    Object[] objArr3 = this.KY;
                    System.arraycopy(objArr3, i8 << 1, objArr3, i3, i9 << 1);
                }
                Object[] objArr4 = this.KY;
                int i10 = i2 << 1;
                objArr4[i10] = null;
                objArr4[i10 + 1] = null;
            }
        }
        if (i4 != this.bj) {
            throw new ConcurrentModificationException();
        }
        this.bj = i2;
        return v;
    }

    public int size() {
        return this.bj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (size() != mVar.size()) {
                return false;
            }
            for (int i = 0; i < this.bj; i++) {
                try {
                    K kKeyAt = keyAt(i);
                    V vValueAt = valueAt(i);
                    Object obj2 = mVar.get(kKeyAt);
                    if (vValueAt == null) {
                        if (obj2 != null || !mVar.containsKey(kKeyAt)) {
                            return false;
                        }
                    } else if (!vValueAt.equals(obj2)) {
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
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (size() != map.size()) {
            return false;
        }
        for (int i2 = 0; i2 < this.bj; i2++) {
            try {
                K kKeyAt2 = keyAt(i2);
                V vValueAt2 = valueAt(i2);
                Object obj3 = map.get(kKeyAt2);
                if (vValueAt2 == null) {
                    if (obj3 != null || !map.containsKey(kKeyAt2)) {
                        return false;
                    }
                } else if (!vValueAt2.equals(obj3)) {
                    return false;
                }
            } catch (ClassCastException unused3) {
                return false;
            } catch (NullPointerException unused4) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int[] iArr = this.KX;
        Object[] objArr = this.KY;
        int i = this.bj;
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

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.bj * 28);
        sb.append('{');
        for (int i = 0; i < this.bj; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            K kKeyAt = keyAt(i);
            if (kKeyAt != this) {
                sb.append(kKeyAt);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            V vValueAt = valueAt(i);
            if (vValueAt != this) {
                sb.append(vValueAt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
