package com.tencent.a.a.c;

/* JADX INFO: loaded from: classes.dex */
public class a implements Cloneable {
    private static final int[] bmP = new int[0];
    private static final boolean[] bmQ = new boolean[0];
    private int[] LB;
    private int bj;
    private boolean[] bmR;

    private static int cS(int i) {
        if (i <= 4) {
            return 8;
        }
        return i + (i >> 1);
    }

    public a() {
        this(10);
    }

    public a(int i) {
        if (i == 0) {
            this.LB = bmP;
            this.bmR = bmQ;
        } else {
            this.LB = new int[i];
            this.bmR = new boolean[i];
        }
        this.bj = 0;
    }

    /* JADX INFO: renamed from: GQ, reason: merged with bridge method [inline-methods] */
    public a clone() {
        try {
            a aVar = (a) super.clone();
            try {
                aVar.LB = (int[]) this.LB.clone();
                aVar.bmR = (boolean[]) this.bmR.clone();
                return aVar;
            } catch (CloneNotSupportedException unused) {
                return aVar;
            }
        } catch (CloneNotSupportedException unused2) {
            return null;
        }
    }

    public void put(int i, boolean z) {
        int iA = a(this.LB, this.bj, i);
        if (iA >= 0) {
            this.bmR[iA] = z;
            return;
        }
        int i2 = iA ^ (-1);
        this.LB = b(this.LB, this.bj, i2, i);
        this.bmR = a(this.bmR, this.bj, i2, z);
        this.bj++;
    }

    public int size() {
        return this.bj;
    }

    public int keyAt(int i) {
        return this.LB[i];
    }

    public boolean valueAt(int i) {
        return this.bmR[i];
    }

    public int indexOfKey(int i) {
        return a(this.LB, this.bj, i);
    }

    public boolean iF(int i) {
        return indexOfKey(i) >= 0;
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

    private boolean[] a(boolean[] zArr, int i, int i2, boolean z) {
        if (i > zArr.length) {
            throw new IllegalArgumentException("Bad currentSize, originalSize: " + zArr.length + " currentSize: " + i);
        }
        if (i + 1 <= zArr.length) {
            System.arraycopy(zArr, i2, zArr, i2 + 1, i - i2);
            zArr[i2] = z;
            return zArr;
        }
        boolean[] zArr2 = new boolean[cS(i)];
        System.arraycopy(zArr, 0, zArr2, 0, i2);
        zArr2[i2] = z;
        System.arraycopy(zArr, i2, zArr2, i2 + 1, zArr.length - i2);
        return zArr2;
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
