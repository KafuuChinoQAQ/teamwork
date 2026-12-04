package com.tencent.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class g extends v.a.AbstractC0157a<g> {
    public int bli;
    public int blj;
    public int blk;
    public int bll;
    public short[] blm;
    public b[] bln;
    public a[] blo;

    public g(int i, int i2, int i3, int i4, int i5, short[] sArr, b[] bVarArr, a[] aVarArr) {
        super(i);
        this.bli = i2;
        this.blj = i3;
        this.blk = i4;
        this.bll = i5;
        this.blm = sArr;
        this.bln = bVarArr;
        this.blo = aVarArr;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(g gVar) {
        int iBn = com.tencent.a.a.a.b.c.bn(this.bli, gVar.bli);
        if (iBn != 0) {
            return iBn;
        }
        int iBn2 = com.tencent.a.a.a.b.c.bn(this.blj, gVar.blj);
        if (iBn2 != 0) {
            return iBn2;
        }
        int iBn3 = com.tencent.a.a.a.b.c.bn(this.blk, gVar.blk);
        if (iBn3 != 0) {
            return iBn3;
        }
        int iBn4 = com.tencent.a.a.a.b.c.bn(this.bll, gVar.bll);
        if (iBn4 != 0) {
            return iBn4;
        }
        int iA = com.tencent.a.a.a.b.c.a(this.blm, gVar.blm);
        if (iA != 0) {
            return iA;
        }
        int iA2 = com.tencent.a.a.a.b.c.a(this.bln, gVar.bln);
        return iA2 != 0 ? iA2 : com.tencent.a.a.a.b.c.a(this.blo, gVar.blo);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return com.tencent.a.a.a.b.e.hash(Integer.valueOf(this.bli), Integer.valueOf(this.blj), Integer.valueOf(this.blk), Integer.valueOf(this.bll), this.blm, this.bln, this.blo);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof g) && compareTo((g) obj) == 0;
    }

    public static class b implements Comparable<b> {
        public int bls;
        public int blt;
        public int blu;

        public b(int i, int i2, int i3) {
            this.bls = i;
            this.blt = i2;
            this.blu = i3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iBn = com.tencent.a.a.a.b.c.bn(this.bls, bVar.bls);
            if (iBn != 0) {
                return iBn;
            }
            int iBn2 = com.tencent.a.a.a.b.c.bn(this.blt, bVar.blt);
            return iBn2 != 0 ? iBn2 : com.tencent.a.a.a.b.c.bn(this.blu, bVar.blu);
        }
    }

    public static class a implements Comparable<a> {
        public int[] blp;
        public int[] blq;
        public int blr;
        public int offset;

        public a(int[] iArr, int[] iArr2, int i, int i2) {
            this.blp = iArr;
            this.blq = iArr2;
            this.blr = i;
            this.offset = i2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            int iB = com.tencent.a.a.a.b.c.b(this.blp, aVar.blp);
            if (iB != 0) {
                return iB;
            }
            int iB2 = com.tencent.a.a.a.b.c.b(this.blq, aVar.blq);
            return iB2 != 0 ? iB2 : com.tencent.a.a.a.b.c.bn(this.blr, aVar.blr);
        }
    }
}
