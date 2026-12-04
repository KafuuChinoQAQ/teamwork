package android.support.v4.f;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b<E> implements Collection<E>, Set<E> {
    private static final int[] KR = new int[0];
    private static final Object[] KS = new Object[0];
    private static Object[] KT;
    private static int KU;
    private static Object[] KV;
    private static int KW;
    private h<E, E> KP;
    private int[] KX;
    private Object[] KY;
    private int bj;

    private int indexOf(Object obj, int i) {
        int i2 = this.bj;
        if (i2 == 0) {
            return -1;
        }
        int iA = c.a(this.KX, i2, i);
        if (iA < 0 || obj.equals(this.KY[iA])) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.KX[i3] == i) {
            if (obj.equals(this.KY[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.KX[i4] == i; i4--) {
            if (obj.equals(this.KY[i4])) {
                return i4;
            }
        }
        return i3 ^ (-1);
    }

    private int hv() {
        int i = this.bj;
        if (i == 0) {
            return -1;
        }
        int iA = c.a(this.KX, i, 0);
        if (iA < 0 || this.KY[iA] == null) {
            return iA;
        }
        int i2 = iA + 1;
        while (i2 < i && this.KX[i2] == 0) {
            if (this.KY[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iA - 1; i3 >= 0 && this.KX[i3] == 0; i3--) {
            if (this.KY[i3] == null) {
                return i3;
            }
        }
        return i2 ^ (-1);
    }

    private void bK(int i) {
        if (i == 8) {
            synchronized (b.class) {
                if (KV != null) {
                    Object[] objArr = KV;
                    this.KY = objArr;
                    KV = (Object[]) objArr[0];
                    this.KX = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    KW--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (b.class) {
                if (KT != null) {
                    Object[] objArr2 = KT;
                    this.KY = objArr2;
                    KT = (Object[]) objArr2[0];
                    this.KX = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    KU--;
                    return;
                }
            }
        }
        this.KX = new int[i];
        this.KY = new Object[i];
    }

    private static void a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (KW < 10) {
                    objArr[0] = KV;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    KV = objArr;
                    KW++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (b.class) {
                if (KU < 10) {
                    objArr[0] = KT;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    KT = objArr;
                    KU++;
                }
            }
        }
    }

    public b() {
        this(0);
    }

    public b(int i) {
        if (i == 0) {
            this.KX = KR;
            this.KY = KS;
        } else {
            bK(i);
        }
        this.bj = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.bj;
        if (i != 0) {
            a(this.KX, this.KY, i);
            this.KX = KR;
            this.KY = KS;
            this.bj = 0;
        }
    }

    public void ensureCapacity(int i) {
        int[] iArr = this.KX;
        if (iArr.length < i) {
            Object[] objArr = this.KY;
            bK(i);
            int i2 = this.bj;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.KX, 0, i2);
                System.arraycopy(objArr, 0, this.KY, 0, this.bj);
            }
            a(iArr, objArr, this.bj);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    public int indexOf(Object obj) {
        return obj == null ? hv() : indexOf(obj, obj.hashCode());
    }

    public E valueAt(int i) {
        return (E) this.KY[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.bj <= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e) {
        int i;
        int iIndexOf;
        if (e == null) {
            iIndexOf = hv();
            i = 0;
        } else {
            int iHashCode = e.hashCode();
            i = iHashCode;
            iIndexOf = indexOf(e, iHashCode);
        }
        if (iIndexOf >= 0) {
            return false;
        }
        int i2 = iIndexOf ^ (-1);
        int i3 = this.bj;
        if (i3 >= this.KX.length) {
            int i4 = 4;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i4 = 8;
            }
            int[] iArr = this.KX;
            Object[] objArr = this.KY;
            bK(i4);
            int[] iArr2 = this.KX;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.KY, 0, objArr.length);
            }
            a(iArr, objArr, this.bj);
        }
        int i5 = this.bj;
        if (i2 < i5) {
            int[] iArr3 = this.KX;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.KY;
            System.arraycopy(objArr2, i2, objArr2, i6, this.bj - i2);
        }
        this.KX[i2] = i;
        this.KY[i2] = e;
        this.bj++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public E removeAt(int i) {
        Object[] objArr = this.KY;
        E e = (E) objArr[i];
        int i2 = this.bj;
        if (i2 <= 1) {
            a(this.KX, objArr, i2);
            this.KX = KR;
            this.KY = KS;
            this.bj = 0;
        } else {
            int[] iArr = this.KX;
            if (iArr.length > 8 && i2 < iArr.length / 3) {
                int i3 = i2 > 8 ? i2 + (i2 >> 1) : 8;
                int[] iArr2 = this.KX;
                Object[] objArr2 = this.KY;
                bK(i3);
                this.bj--;
                if (i > 0) {
                    System.arraycopy(iArr2, 0, this.KX, 0, i);
                    System.arraycopy(objArr2, 0, this.KY, 0, i);
                }
                int i4 = this.bj;
                if (i < i4) {
                    int i5 = i + 1;
                    System.arraycopy(iArr2, i5, this.KX, i, i4 - i);
                    System.arraycopy(objArr2, i5, this.KY, i, this.bj - i);
                }
            } else {
                this.bj--;
                int i6 = this.bj;
                if (i < i6) {
                    int[] iArr3 = this.KX;
                    int i7 = i + 1;
                    System.arraycopy(iArr3, i7, iArr3, i, i6 - i);
                    Object[] objArr3 = this.KY;
                    System.arraycopy(objArr3, i7, objArr3, i, this.bj - i);
                }
                this.KY[this.bj] = null;
            }
        }
        return e;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.bj;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.bj;
        Object[] objArr = new Object[i];
        System.arraycopy(this.KY, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.bj) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.bj));
        }
        System.arraycopy(this.KY, 0, tArr, 0, this.bj);
        int length = tArr.length;
        int i = this.bj;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (size() != set.size()) {
            return false;
        }
        for (int i = 0; i < this.bj; i++) {
            try {
                if (!set.contains(valueAt(i))) {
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

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.KX;
        int i = this.bj;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.bj * 14);
        sb.append('{');
        for (int i = 0; i < this.bj; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E eValueAt = valueAt(i);
            if (eValueAt != this) {
                sb.append(eValueAt);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    private h<E, E> hr() {
        if (this.KP == null) {
            this.KP = new h<E, E>() { // from class: android.support.v4.f.b.1
                @Override // android.support.v4.f.h
                protected int hs() {
                    return b.this.bj;
                }

                @Override // android.support.v4.f.h
                protected Object D(int i, int i2) {
                    return b.this.KY[i];
                }

                @Override // android.support.v4.f.h
                protected int ap(Object obj) {
                    return b.this.indexOf(obj);
                }

                @Override // android.support.v4.f.h
                protected int aq(Object obj) {
                    return b.this.indexOf(obj);
                }

                @Override // android.support.v4.f.h
                protected Map<E, E> ht() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // android.support.v4.f.h
                protected void d(E e, E e2) {
                    b.this.add(e);
                }

                @Override // android.support.v4.f.h
                protected E c(int i, E e) {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // android.support.v4.f.h
                protected void bJ(int i) {
                    b.this.removeAt(i);
                }

                @Override // android.support.v4.f.h
                protected void hu() {
                    b.this.clear();
                }
            };
        }
        return this.KP;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return hr().hz().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        ensureCapacity(this.bj + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.bj - 1; i >= 0; i--) {
            if (!collection.contains(this.KY[i])) {
                removeAt(i);
                z = true;
            }
        }
        return z;
    }
}
