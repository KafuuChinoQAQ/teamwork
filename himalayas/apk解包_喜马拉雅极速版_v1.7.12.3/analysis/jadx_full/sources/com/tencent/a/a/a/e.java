package com.tencent.a.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class e extends v.a.AbstractC0157a<e> {
    public a[] bkT;
    public a[] bkU;
    public b[] bkV;
    public b[] bkW;

    public e(int i, a[] aVarArr, a[] aVarArr2, b[] bVarArr, b[] bVarArr2) {
        super(i);
        this.bkT = aVarArr;
        this.bkU = aVarArr2;
        this.bkV = bVarArr;
        this.bkW = bVarArr2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(e eVar) {
        int iA = com.tencent.a.a.a.b.c.a(this.bkT, eVar.bkT);
        if (iA != 0) {
            return iA;
        }
        int iA2 = com.tencent.a.a.a.b.c.a(this.bkU, eVar.bkU);
        if (iA2 != 0) {
            return iA2;
        }
        int iA3 = com.tencent.a.a.a.b.c.a(this.bkV, eVar.bkV);
        return iA3 != 0 ? iA3 : com.tencent.a.a.a.b.c.a(this.bkW, eVar.bkW);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public int hashCode() {
        return com.tencent.a.a.a.b.e.hash(this.bkT, this.bkU, this.bkV, this.bkW);
    }

    @Override // com.tencent.a.a.a.v.a.AbstractC0157a
    public boolean equals(Object obj) {
        return (obj instanceof e) && compareTo((e) obj) == 0;
    }

    public static class a implements Comparable<a> {
        public int bkX;
        public int bkY;

        public a(int i, int i2) {
            this.bkX = i;
            this.bkY = i2;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            int iBm = com.tencent.a.a.a.b.c.bm(this.bkX, aVar.bkX);
            return iBm != 0 ? iBm : com.tencent.a.a.a.b.c.bn(this.bkY, aVar.bkY);
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && compareTo((a) obj) == 0;
        }

        public int hashCode() {
            return com.tencent.a.a.a.b.e.hash(Integer.valueOf(this.bkX), Integer.valueOf(this.bkY));
        }
    }

    public static class b implements Comparable<b> {
        public int bkY;
        public int bkZ;
        public int bla;

        public b(int i, int i2, int i3) {
            this.bkZ = i;
            this.bkY = i2;
            this.bla = i3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iBm = com.tencent.a.a.a.b.c.bm(this.bkZ, bVar.bkZ);
            if (iBm != 0) {
                return iBm;
            }
            int iBn = com.tencent.a.a.a.b.c.bn(this.bkY, bVar.bkY);
            return iBn != 0 ? iBn : com.tencent.a.a.a.b.c.bn(this.bla, bVar.bla);
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && compareTo((b) obj) == 0;
        }

        public int hashCode() {
            return com.tencent.a.a.a.b.e.hash(Integer.valueOf(this.bkZ), Integer.valueOf(this.bkY), Integer.valueOf(this.bla));
        }
    }
}
