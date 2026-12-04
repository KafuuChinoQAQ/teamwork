package com.tencent.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public class d extends v.a.AbstractC0157a<d> {
    public int bkP;
    public int[][] bkQ;
    public int[][] bkR;
    public int[][] bkS;

    public d(int i, int i2, int[][] iArr, int[][] iArr2, int[][] iArr3) {
        super(i);
        this.bkP = i2;
        this.bkQ = iArr;
        this.bkR = iArr2;
        this.bkS = iArr3;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(d dVar) {
        int i = this.bkP;
        int i2 = dVar.bkP;
        if (i != i2) {
            return com.tencent.a.a.a.b.c.bm(i, i2);
        }
        int length = this.bkQ.length;
        int length2 = this.bkR.length;
        int length3 = this.bkS.length;
        int length4 = dVar.bkQ.length;
        int length5 = dVar.bkR.length;
        int length6 = dVar.bkS.length;
        if (length != length4) {
            return com.tencent.a.a.a.b.c.bn(length, length4);
        }
        if (length2 != length5) {
            return com.tencent.a.a.a.b.c.bn(length2, length5);
        }
        if (length3 != length6) {
            return com.tencent.a.a.a.b.c.bn(length3, length6);
        }
        for (int i3 = 0; i3 < length; i3++) {
            int[][] iArr = this.bkQ;
            int i4 = iArr[i3][0];
            int i5 = iArr[i3][1];
            int[][] iArr2 = dVar.bkQ;
            int i6 = iArr2[i3][0];
            int i7 = iArr2[i3][1];
            if (i4 != i6) {
                return com.tencent.a.a.a.b.c.bm(i4, i6);
            }
            if (i5 != i7) {
                return com.tencent.a.a.a.b.c.bn(i5, i7);
            }
        }
        for (int i8 = 0; i8 < length2; i8++) {
            int[][] iArr3 = this.bkR;
            int i9 = iArr3[i8][0];
            int i10 = iArr3[i8][1];
            int[][] iArr4 = dVar.bkR;
            int i11 = iArr4[i8][0];
            int i12 = iArr4[i8][1];
            if (i9 != i11) {
                return com.tencent.a.a.a.b.c.bm(i9, i11);
            }
            if (i10 != i12) {
                return com.tencent.a.a.a.b.c.bn(i10, i12);
            }
        }
        for (int i13 = 0; i13 < length3; i13++) {
            int[][] iArr5 = this.bkS;
            int i14 = iArr5[i13][0];
            int i15 = iArr5[i13][1];
            int[][] iArr6 = dVar.bkS;
            int i16 = iArr6[i13][0];
            int i17 = iArr6[i13][1];
            if (i14 != i16) {
                return com.tencent.a.a.a.b.c.bm(i14, i16);
            }
            if (i15 != i17) {
                return com.tencent.a.a.a.b.c.bn(i15, i17);
            }
        }
        return 0;
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return com.tencent.a.a.a.b.e.hash(Integer.valueOf(this.bkP), this.bkQ, this.bkR, this.bkS);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof d) && compareTo((d) obj) == 0;
    }
}
