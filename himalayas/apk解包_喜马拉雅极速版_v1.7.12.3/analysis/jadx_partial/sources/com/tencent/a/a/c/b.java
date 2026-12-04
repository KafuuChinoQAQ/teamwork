package com.tencent.a.a.c;

/* JADX INFO: loaded from: classes.dex */
public class b implements Cloneable {
    private static final int[] bmP = new int[0];
    private int[] LB;
    private int bj;
    private int[] bmS;

    public static int cS(int i) {
        if (i <= 4) {
            return 8;
        }
        return i + (i >> 1);
    }

    public b() {
        this(10);
    }

    public b(int i) {
        if (i == 0) {
            int[] iArr = bmP;
            this.LB = iArr;
            this.bmS = iArr;
        } else {
            this.LB = new int[i];
            this.bmS = new int[this.LB.length];
        }
        this.bj = 0;
    }

    /* JADX INFO: renamed from: GR, reason: merged with bridge method [inline-methods] */
    public b clone() {
        try {
            b bVar = (b) super.clone();
            try {
                bVar.LB = (int[]) this.LB.clone();
                bVar.bmS = (int[]) this.bmS.clone();
                return bVar;
            } catch (CloneNotSupportedException unused) {
                return bVar;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    public void put(int i, int i2) {
        int iA = a(this.LB, this.bj, i);
        if (iA >= 0) {
            this.bmS[iA] = i2;
            return;
        }
        int i3 = iA ^ (-1);
        this.LB = b(this.LB, this.bj, i3, i);
        this.bmS = b(this.bmS, this.bj, i3, i2);
        this.bj++;
    }

    public int size() {
        return this.bj;
    }

    public int keyAt(int i) {
        return this.LB[i];
    }

    public int valueAt(int i) {
        return this.bmS[i];
    }

    public int indexOfKey(int i) {
        return a(this.LB, this.bj, i);
    }

    public void clear() {
        this.bj = 0;
    }

    public void append(int i, int i2) {
        int i3 = this.bj;
        if (i3 != 0 && i <= this.LB[i3 - 1]) {
            put(i, i2);
            return;
        }
        this.LB = f(this.LB, this.bj, i);
        this.bmS = f(this.bmS, this.bj, i2);
        this.bj++;
    }

    private int a(int[] iArr, int i, int i2) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return i4 ^ (-1);
    }

    private int[] f(int[] iArr, int i, int i2) {
        if (i > iArr.length) {
            throw new IllegalArgumentException("Bad currentSize, originalSize: " + iArr.length + " currentSize: " + i);
        }
        if (i + 1 > iArr.length) {
            int[] iArr2 = new int[cS(i)];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            iArr = iArr2;
        }
        iArr[i] = i2;
        return iArr;
    }

    private int[] b(int[] iArr, int i, int i2, int i3) {
        if (i > iArr.length) {
            throw new IllegalArgumentException("Bad currentSize, originalSize: " + iArr.length + " currentSize: " + i);
        }
        if (i + 1 <= iArr.length) {
            System.arraycopy(iArr, i2, iArr, i2 + 1, i - i2);
            iArr[i2] = i3;
            return iArr;
        }
        int[] iArr2 = new int[cS(i)];
        System.arraycopy(iArr, 0, iArr2, 0, i2);
        iArr2[i2] = i3;
        System.arraycopy(iArr, i2, iArr2, i2 + 1, iArr.length - i2);
        return iArr2;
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
            sb.append(valueAt(i));
        }
        sb.append('}');
        return sb.toString();
    }
}
