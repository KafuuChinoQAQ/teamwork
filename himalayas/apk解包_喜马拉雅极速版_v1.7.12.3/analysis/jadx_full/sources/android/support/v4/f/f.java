package android.support.v4.f;

/* JADX INFO: loaded from: classes.dex */
public class f<E> implements Cloneable {
    private static final Object Le = new Object();
    private boolean Lf;
    private long[] Lg;
    private Object[] Lh;
    private int bj;

    public f() {
        this(10);
    }

    public f(int i) {
        this.Lf = false;
        if (i == 0) {
            this.Lg = c.Lb;
            this.Lh = c.Lc;
        } else {
            int iBM = c.bM(i);
            this.Lg = new long[iBM];
            this.Lh = new Object[iBM];
        }
        this.bj = 0;
    }

    /* JADX INFO: renamed from: hx, reason: merged with bridge method [inline-methods] */
    public f<E> clone() {
        try {
            f<E> fVar = (f) super.clone();
            try {
                fVar.Lg = (long[]) this.Lg.clone();
                fVar.Lh = (Object[]) this.Lh.clone();
                return fVar;
            } catch (CloneNotSupportedException unused) {
                return fVar;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    public E get(long j) {
        return get(j, null);
    }

    public E get(long j, E e) {
        int iA = c.a(this.Lg, this.bj, j);
        if (iA >= 0) {
            Object[] objArr = this.Lh;
            if (objArr[iA] != Le) {
                return (E) objArr[iA];
            }
        }
        return e;
    }

    public void delete(long j) {
        int iA = c.a(this.Lg, this.bj, j);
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

    public void removeAt(int i) {
        Object[] objArr = this.Lh;
        Object obj = objArr[i];
        Object obj2 = Le;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.Lf = true;
        }
    }

    private void gc() {
        int i = this.bj;
        long[] jArr = this.Lg;
        Object[] objArr = this.Lh;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != Le) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.Lf = false;
        this.bj = i2;
    }

    public void put(long j, E e) {
        int iA = c.a(this.Lg, this.bj, j);
        if (iA >= 0) {
            this.Lh[iA] = e;
            return;
        }
        int iA2 = iA ^ (-1);
        if (iA2 < this.bj) {
            Object[] objArr = this.Lh;
            if (objArr[iA2] == Le) {
                this.Lg[iA2] = j;
                objArr[iA2] = e;
                return;
            }
        }
        if (this.Lf && this.bj >= this.Lg.length) {
            gc();
            iA2 = c.a(this.Lg, this.bj, j) ^ (-1);
        }
        int i = this.bj;
        if (i >= this.Lg.length) {
            int iBM = c.bM(i + 1);
            long[] jArr = new long[iBM];
            Object[] objArr2 = new Object[iBM];
            long[] jArr2 = this.Lg;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.Lh;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.Lg = jArr;
            this.Lh = objArr2;
        }
        int i2 = this.bj;
        if (i2 - iA2 != 0) {
            long[] jArr3 = this.Lg;
            int i3 = iA2 + 1;
            System.arraycopy(jArr3, iA2, jArr3, i3, i2 - iA2);
            Object[] objArr4 = this.Lh;
            System.arraycopy(objArr4, iA2, objArr4, i3, this.bj - iA2);
        }
        this.Lg[iA2] = j;
        this.Lh[iA2] = e;
        this.bj++;
    }

    public int size() {
        if (this.Lf) {
            gc();
        }
        return this.bj;
    }

    public long keyAt(int i) {
        if (this.Lf) {
            gc();
        }
        return this.Lg[i];
    }

    public E valueAt(int i) {
        if (this.Lf) {
            gc();
        }
        return (E) this.Lh[i];
    }

    public int indexOfKey(long j) {
        if (this.Lf) {
            gc();
        }
        return c.a(this.Lg, this.bj, j);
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
