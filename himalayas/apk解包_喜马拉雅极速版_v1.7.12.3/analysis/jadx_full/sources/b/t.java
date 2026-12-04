package b;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class t extends f {
    final transient byte[][] dSN;
    final transient int[] dSO;

    t(c cVar, int i) {
        super(null);
        x.b(cVar.size, 0L, i);
        int i2 = 0;
        r rVar = cVar.dSl;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (rVar.limit == rVar.pos) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += rVar.limit - rVar.pos;
            i4++;
            rVar = rVar.dSK;
        }
        this.dSN = new byte[i4][];
        this.dSO = new int[i4 * 2];
        r rVar2 = cVar.dSl;
        int i5 = 0;
        while (i2 < i) {
            this.dSN[i5] = rVar2.data;
            i2 += rVar2.limit - rVar2.pos;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.dSO;
            iArr[i5] = i2;
            iArr[this.dSN.length + i5] = rVar2.pos;
            rVar2.dSI = true;
            i5++;
            rVar2 = rVar2.dSK;
        }
    }

    @Override // b.f
    public String aFU() {
        return aGx().aFU();
    }

    @Override // b.f
    public String aFV() {
        return aGx().aFV();
    }

    @Override // b.f
    public String aFZ() {
        return aGx().aFZ();
    }

    @Override // b.f
    public f aGa() {
        return aGx().aGa();
    }

    @Override // b.f
    public f aFW() {
        return aGx().aFW();
    }

    @Override // b.f
    public f aFX() {
        return aGx().aFX();
    }

    @Override // b.f
    public f aFY() {
        return aGx().aFY();
    }

    @Override // b.f
    public f cO(int i, int i2) {
        return aGx().cO(i, i2);
    }

    @Override // b.f
    public byte getByte(int i) {
        x.b(this.dSO[this.dSN.length - 1], i, 1L);
        int iPa = pa(i);
        int i2 = iPa == 0 ? 0 : this.dSO[iPa - 1];
        int[] iArr = this.dSO;
        byte[][] bArr = this.dSN;
        return bArr[iPa][(i - i2) + iArr[bArr.length + iPa]];
    }

    private int pa(int i) {
        int iBinarySearch = Arrays.binarySearch(this.dSO, 0, this.dSN.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    @Override // b.f
    public int size() {
        return this.dSO[this.dSN.length - 1];
    }

    @Override // b.f
    public byte[] toByteArray() {
        int[] iArr = this.dSO;
        byte[][] bArr = this.dSN;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.dSO;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.dSN[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // b.f
    void a(c cVar) {
        int length = this.dSN.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.dSO;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            r rVar = new r(this.dSN[i], i3, (i3 + i4) - i2, true, false);
            if (cVar.dSl == null) {
                rVar.dSL = rVar;
                rVar.dSK = rVar;
                cVar.dSl = rVar;
            } else {
                cVar.dSl.dSL.a(rVar);
            }
            i++;
            i2 = i4;
        }
        cVar.size += (long) i2;
    }

    @Override // b.f
    public boolean a(int i, f fVar, int i2, int i3) {
        if (i < 0 || i > size() - i3) {
            return false;
        }
        int iPa = pa(i);
        while (i3 > 0) {
            int i4 = iPa == 0 ? 0 : this.dSO[iPa - 1];
            int iMin = Math.min(i3, ((this.dSO[iPa] - i4) + i4) - i);
            int[] iArr = this.dSO;
            byte[][] bArr = this.dSN;
            if (!fVar.c(i2, bArr[iPa], (i - i4) + iArr[bArr.length + iPa], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iPa++;
        }
        return true;
    }

    @Override // b.f
    public boolean c(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > size() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iPa = pa(i);
        while (i3 > 0) {
            int i4 = iPa == 0 ? 0 : this.dSO[iPa - 1];
            int iMin = Math.min(i3, ((this.dSO[iPa] - i4) + i4) - i);
            int[] iArr = this.dSO;
            byte[][] bArr2 = this.dSN;
            if (!x.a(bArr2[iPa], (i - i4) + iArr[bArr2.length + iPa], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iPa++;
        }
        return true;
    }

    private f aGx() {
        return new f(toByteArray());
    }

    @Override // b.f
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.size() == size() && a(0, fVar, 0, size())) {
                return true;
            }
        }
        return false;
    }

    @Override // b.f
    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        int length = this.dSN.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.dSN[i2];
            int[] iArr = this.dSO;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.hashCode = i3;
        return i3;
    }

    @Override // b.f
    public String toString() {
        return aGx().toString();
    }

    private Object writeReplace() {
        return aGx();
    }
}
