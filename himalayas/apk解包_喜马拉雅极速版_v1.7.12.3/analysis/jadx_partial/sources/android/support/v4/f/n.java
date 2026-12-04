package android.support.v4.f;

/* JADX INFO: loaded from: classes.dex */
public class n<E> implements Cloneable {
    private static final Object Le = new Object();
    private int[] LB;
    private boolean Lf;
    private Object[] Lh;
    private int bj;

    public n() {
        this(10);
    }

    public n(int i) {
        this.Lf = false;
        if (i == 0) {
            this.LB = c.La;
            this.Lh = c.Lc;
        } else {
            int iBL = c.bL(i);
            this.LB = new int[iBL];
            this.Lh = new Object[iBL];
        }
        this.bj = 0;
    }

    /* JADX INFO: renamed from: hB, reason: merged with bridge method [inline-methods] */
    public n<E> clone() {
        try {
            n<E> nVar = (n) super.clone();
            try {
                nVar.LB = (int[]) this.LB.clone();
                nVar.Lh = (Object[]) this.Lh.clone();
                return nVar;
            } catch (CloneNotSupportedException unused) {
                return nVar;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    public E get(int i) {
        return get(i, null);
    }

    public E get(int i, E e) {
        int iA = c.a(this.LB, this.bj, i);
        if (iA >= 0) {
            Object[] objArr = this.Lh;
            if (objArr[iA] != Le) {
                return (E) objArr[iA];
            }
        }
        return e;
    }

    public void delete(int i) {
        int iA = c.a(this.LB, this.bj, i);
        if (iA >= 0) {
            Object[] objArr = this.Lh;
            Object obj = objArr[iA];
            Object obj2 = Le;
            if (obj != obj2) {
                objArr[iA] = obj2;
                this.Lf = true;
            }
        }
    }

    public void remove(int i) {
        delete(i);
    }

    private void gc() {
        int i = this.bj;
        int[] iArr = this.LB;
        Object[] objArr = this.Lh;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != Le) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.Lf = false;
        this.bj = i2;
    }

    public void put(int i, E e) {
        int iA = c.a(this.LB, this.bj, i);
        if (iA >= 0) {
            this.Lh[iA] = e;
            return;
        }
        int iA2 = iA ^ (-1);
        if (iA2 < this.bj) {
            Object[] objArr = this.Lh;
            if (objArr[iA2] == Le) {
                this.LB[iA2] = i;
                objArr[iA2] = e;
                return;
            }
        }
        if (this.Lf && this.bj >= this.LB.length) {
            gc();
            iA2 = c.a(this.LB, this.bj, i) ^ (-1);
        }
        int i2 = this.bj;
        if (i2 >= this.LB.length) {
            int iBL = c.bL(i2 + 1);
            int[] iArr = new int[iBL];
            Object[] objArr2 = new Object[iBL];
            int[] iArr2 = this.LB;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.Lh;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.LB = iArr;
            this.Lh = objArr2;
        }
        int i3 = this.bj;
        if (i3 - iA2 != 0) {
            int[] iArr3 = this.LB;
            int i4 = iA2 + 1;
            System.arraycopy(iArr3, iA2, iArr3, i4, i3 - iA2);
            Object[] objArr4 = this.Lh;
            System.arraycopy(objArr4, iA2, objArr4, i4, this.bj - iA2);
        }
        this.LB[iA2] = i;
        this.Lh[iA2] = e;
        this.bj++;
    }

    public int size() {
        if (this.Lf) {
            gc();
        }
        return this.bj;
    }

    public int keyAt(int i) {
        if (this.Lf) {
            gc();
        }
        return this.LB[i];
    }

    public E valueAt(int i) {
        if (this.Lf) {
            gc();
        }
        return (E) this.Lh[i];
    }

    public int indexOfKey(int i) {
        if (this.Lf) {
            gc();
        }
        return c.a(this.LB, this.bj, i);
    }

    public void clear() {
        int i = this.bj;
        Object[] objArr = this.Lh;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.bj = 0;
        this.Lf = false;
    }

    public void append(int i, E e) {
        int i2 = this.bj;
        if (i2 != 0 && i <= this.LB[i2 - 1]) {
            put(i, e);
            return;
        }
        if (this.Lf && this.bj >= this.LB.length) {
            gc();
        }
        int i3 = this.bj;
        if (i3 >= this.LB.length) {
            int iBL = c.bL(i3 + 1);
            int[] iArr = new int[iBL];
            Object[] objArr = new Object[iBL];
            int[] iArr2 = this.LB;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.Lh;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.LB = iArr;
            this.Lh = objArr;
        }
        this.LB[i3] = i;
        this.Lh[i3] = e;
        this.bj = i3 + 1;
    }

    public String toString() {
        if (size() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.bj * 28);
        sb.append('{');
        for (int i = 0; i < this.bj; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(keyAt(i));
            sb.append('=');
            E eValueAt = valueAt(i);
            if (eValueAt != this) {
                sb.append(eValueAt);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
